"""Converte .bbmodel (Modded Entity) em Java para o MCreator (NeoForge 1.21.1, nomes Mojang).
Uso: python exportar_java.py <pasta models do projeto MCreator> modelo.bbmodel [...]
Gera mojmap-1.21.x/Model<Nome>.java e animations/<Nome>Animation.java (pastas que o MCreator reconhece). Mesmas contas do exportador do Blockbench, mas divide o codigo em
metodos pequenos, porque o Java recusa metodo com mais de 64 KB."""
import json, math, os, re, sys

POR_METODO = 60          # canais de animacao por metodo
BLOCOS = 40              # ossos por metodo


def n(v):
    s = f"{round(v, 4):.4f}".rstrip("0").rstrip(".")
    return ("0" if s in ("-0", "") else s) + ("F" if "." in s else ".0F")


def ident(s):
    s = re.sub(r"\W", "_", s)
    return "_" + s if s[0].isdigit() else s


def classe(nome):
    return "".join(p[:1].upper() + p[1:] for p in re.split(r"[_\W]+", nome))


def caixa(e, o):
    a, b = e["from"], e["to"]
    u, v = e.get("uv_offset", [0, 0])
    inf = e.get("inflate", 0)
    esp = ".mirror()" if e.get("mirror_uv") else ""
    fim = ".mirror(false)" if esp else ""
    return (f".texOffs({int(u)}, {int(v)}){esp}.addBox({n(o[0] - b[0])}, {n(o[1] - b[1])}, {n(a[2] - o[2])}, "
            f"{n(b[0] - a[0])}, {n(b[1] - a[1])}, {n(b[2] - a[2])}, new CubeDeformation({n(inf)})){fim}")


def pose(o, pai, r):
    x, z = -(o[0] - pai[0]) if pai else -o[0], o[2] - pai[2] if pai else o[2]
    y = -(o[1] - pai[1]) if pai else 24 - o[1]
    if any(r):
        return f"PartPose.offsetAndRotation({n(x)}, {n(y)}, {n(z)}, {n(-math.radians(r[0]))}, {n(-math.radians(r[1]))}, {n(math.radians(r[2]))})"
    return f"PartPose.offset({n(x)}, {n(y)}, {n(z)})"


def converte(arq, saida):
    d = json.load(open(arq, encoding="utf-8"))
    nome = classe(os.path.splitext(os.path.basename(arq))[0])
    cubos = {e["uuid"]: e for e in d["elements"] if e.get("type", "cube") == "cube"}
    ossos, nomes, feitos = [], {}, 0                 # (nome, nome do pai, [caixas], pose)

    def osso(g, pai, opai):
        nonlocal feitos
        if g["name"] in nomes:
            raise SystemExit(f"{nome}: osso repetido {g['name']}")
        nomes[g["name"]] = g["uuid"]
        o, soltas, giradas = g["origin"], [], []
        for c in g["children"]:
            if isinstance(c, str) and c in cubos:
                e = cubos[c]
                (giradas if any(e.get("rotation", [0, 0, 0])) else soltas).append(e)
                feitos += 1
        ossos.append((g["name"], pai, [caixa(e, o) for e in soltas], pose(o, opai, g.get("rotation", [0, 0, 0]))))
        por = {}
        for e in giradas:                            # cubos com o mesmo giro dividem um osso auxiliar
            por.setdefault((tuple(e["origin"]), tuple(e["rotation"])), []).append(e)
        for i, ((oe, r), es) in enumerate(por.items(), 1):
            nr = f"{g['name']}_r{i}"
            if nr in nomes:
                raise SystemExit(f"{nome}: osso repetido {nr}")
            nomes[nr] = None
            ossos.append((nr, g["name"], [caixa(e, oe) for e in es], pose(oe, o, r)))
        for c in g["children"]:
            if isinstance(c, dict):
                osso(c, g["name"], o)

    raizes = [g for g in d["outliner"] if isinstance(g, dict)]
    for g in raizes:
        osso(g, None, None)
    if feitos != len(cubos):
        raise SystemExit(f"{nome}: {len(cubos) - feitos} cubos fora dos ossos")
    grupos = [ossos[i:i + BLOCOS] for i in range(0, len(ossos), BLOCOS)]
    r = d["resolution"]
    j = ["import net.minecraft.world.entity.Entity;", "import net.minecraft.resources.ResourceLocation;", "import net.minecraft.client.model.EntityModel;"]
    j += [f"import net.minecraft.client.model.geom.{c};" for c in ("ModelLayerLocation", "ModelPart", "PartPose")]
    j += [f"import net.minecraft.client.model.geom.builders.{c};" for c in ("CubeDeformation", "CubeListBuilder", "LayerDefinition", "MeshDefinition", "PartDefinition")]
    j += ["import com.mojang.blaze3d.vertex.PoseStack;", "import com.mojang.blaze3d.vertex.VertexConsumer;", "import java.util.HashMap;", "import java.util.Map;", ""]
    j += [f"// Gerado de {os.path.basename(arq)} por exportar_java.py", f"public class Model{nome}<T extends Entity> extends EntityModel<T> {{",
          f'\tpublic static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("modid", "model_{nome.lower()}"), "main");']
    j += [f"\tpublic final ModelPart {ident(g['name'])};" for g in raizes]
    j += ["", f"\tpublic Model{nome}(ModelPart root) {{"] + [f"\t\tthis.{ident(g['name'])} = root.getChild(\"{g['name']}\");" for g in raizes] + ["\t}", ""]
    j += ["\tpublic static LayerDefinition createBodyLayer() {", "\t\tMeshDefinition meshdefinition = new MeshDefinition();",
          "\t\tMap<String, PartDefinition> p = new HashMap<>();", '\t\tp.put("", meshdefinition.getRoot());']
    j += [f"\t\tparte{i}(p);" for i in range(len(grupos))]
    j += [f"\t\treturn LayerDefinition.create(meshdefinition, {r['width']}, {r['height']});", "\t}", "",
          "\tprivate static void osso(Map<String, PartDefinition> p, String pai, String nome, CubeListBuilder cubos, PartPose pose) {",
          "\t\tp.put(nome, p.get(pai).addOrReplaceChild(nome, cubos, pose));", "\t}"]
    for i, gr in enumerate(grupos):
        j += ["", f"\tprivate static void parte{i}(Map<String, PartDefinition> p) {{"]
        for no, pai, cx, ps in gr:
            j.append(f'\t\tosso(p, "{pai or ""}", "{no}", CubeListBuilder.create(){"".join(cx)}, {ps});')
        j.append("\t}")
    j += ["", "\t@Override", "\tpublic void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {", "\t}", "",
          "\t@Override", "\tpublic void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {"]
    j += [f"\t\t{ident(g['name'])}.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);" for g in raizes] + ["\t}", "}", ""]
    os.makedirs(os.path.join(saida, "animations"), exist_ok=True)
    os.makedirs(os.path.join(saida, "mojmap-1.21.x"), exist_ok=True)
    open(os.path.join(saida, "mojmap-1.21.x", f"Model{nome}.java"), "w", encoding="utf-8", newline="\n").write("\n".join(j))

    # O arquivo 4.10 ja guarda os giros com o sinal do Java; o Blockbench 5 inverte ao abrir e inverte de novo ao exportar.
    if d["meta"]["format_version"] >= "5":
        raise SystemExit(f"{nome}: formato {d['meta']['format_version']} usa outro sinal nas animacoes")
    a = [f"import net.minecraft.client.animation.{c};" for c in ("AnimationChannel", "AnimationDefinition", "Keyframe", "KeyframeAnimations")]
    a += ["", f"public class {nome}Animation {{"]
    corpo, total = [], 0
    tipos = {"rotation": ("ROTATION", "degreeVec"), "position": ("POSITION", "posVec"), "scale": ("SCALE", "scaleVec")}
    for an in d.get("animations", []):
        canais = []
        for uid, t in an["animators"].items():
            if t.get("type", "bone") != "bone" or not t["keyframes"]:
                continue
            if t["name"] not in nomes:
                raise SystemExit(f"{nome}: animacao de osso que nao existe {t['name']}")
            for canal, (tipo, vec) in tipos.items():
                ks = sorted((k for k in t["keyframes"] if k["channel"] == canal), key=lambda k: k["time"])
                if not ks:
                    continue
                total += len(ks)
                itens = []
                for k in ks:
                    v = [float(k["data_points"][0][e]) for e in "xyz"]
                    inter = "CATMULLROM" if k["interpolation"] == "catmullrom" else "LINEAR"
                    itens.append(f"new Keyframe({n(k['time'])}, KeyframeAnimations.{vec}({', '.join(n(q) for q in v)}), AnimationChannel.Interpolations.{inter})")
                canais.append(f'\t\tb.addAnimation("{t["name"]}", new AnimationChannel(AnimationChannel.Targets.{tipo},\n\t\t\t\t' + ",\n\t\t\t\t".join(itens) + "));")
        na = ident(an["name"])
        a.append(f"\tpublic static final AnimationDefinition {na} = criar_{na}();")
        laco = ".looping()" if an["loop"] == "loop" else ""
        partes = [canais[i:i + POR_METODO] for i in range(0, len(canais), POR_METODO)]
        corpo += ["", f"\tprivate static AnimationDefinition criar_{na}() {{", f"\t\tAnimationDefinition.Builder b = AnimationDefinition.Builder.withLength({n(an['length'])}){laco};"]
        corpo += [f"\t\t{na}_{i}(b);" for i in range(len(partes))] + ["\t\treturn b.build();", "\t}"]
        for i, p in enumerate(partes):
            corpo += ["", f"\tprivate static void {na}_{i}(AnimationDefinition.Builder b) {{"] + p + ["\t}"]
    if corpo:
        open(os.path.join(saida, "animations", f"{nome}Animation.java"), "w", encoding="utf-8", newline="\n").write("\n".join(a + corpo + ["}", ""]))
    print(nome, len(cubos), "cubos", len(ossos), "ossos", total, "quadros-chave")


if __name__ == "__main__":
    for f in sys.argv[2:]:
        converte(f, sys.argv[1])
