import json, numpy as np
D=json.load(open(r"C:\Users\PC\OneDrive\Desktop\Claude CODE\Projetos\Mod Minecraft Talassofobia\modelo\leviatan_v6_animado.bbmodel",encoding="utf8"))
E={e["uuid"]:e for e in D["elements"]}; B=[]
def w(n,p):
    i=len(B); B.append((n["name"],n["uuid"],np.array(n["origin"],float),n.get("rotation") or [0,0,0],p,[]))
    for c in n["children"]:
        if isinstance(c,dict): w(c,i)
        else:
            e=E[c]; f,t=e["from"],e["to"]
            B[i][5].append([(x,y,z) for x in(f[0],t[0]) for y in(f[1],t[1]) for z in(f[2],t[2])])
for r in D["outliner"]: w(r,-1)
def rot(r):
    x,y,z=np.radians([-r[0],-r[1],r[2]])      # arquivo < 5.0: X e Y invertidos
    c,s=np.cos,np.sin
    X=np.array([[1,0,0],[0,c(x),-s(x)],[0,s(x),c(x)]]);Y=np.array([[c(y),0,s(y)],[0,1,0],[-s(y),0,c(y)]]);Z=np.array([[c(z),-s(z),0],[s(z),c(z),0],[0,0,1]])
    return Z@Y@X
def pose(an,T):
    A=next(a for a in D["animations"] if a["name"]==an)["animators"]; M=[]; P=[]
    for n,u,o,r,p,cs in B:
        q={"rotation":np.zeros(3),"position":np.zeros(3)}
        for ch in q:
            k=sorted(((k["time"],[float(k["data_points"][0][c]) for c in "xyz"]) for k in A.get(u,{}).get("keyframes",[]) if k["channel"]==ch),key=lambda v:v[0])
            if k: q[ch]=np.array([np.interp(T,[a for a,_ in k],[b[i] for _,b in k]) for i in range(3)])
        R=rot(np.array(r,float)+q["rotation"]); o2=o+q["position"]
        if p<0: m=(R,o2)
        else:
            Rp,tp=M[p]; m=(Rp@R,Rp@(o2-B[p][2])+tp)
        M.append(m)
        if cs: P.append((n,(np.array(cs).reshape(-1,3)-o)@m[0].T+m[1]))
    return P
e=28.37/16
P=pose("nado",1); a=np.vstack([p for _,p in P]); print("nado blocos min",(a.min(0)*e).round(),"max",(a.max(0)*e).round())
c=np.vstack([p for n,p in P if "nadadeira" not in n]); print("sem nadadeiras y",(c[:,1].min()*e).round(),(c[:,1].max()*e).round())
print(" t | bico(y,-z) | cabeca min/max y | nuca y | cauda min/max y")
for t in list(range(6,30,4))+list(range(106,126,4))+list(range(150,192,3))+list(range(240,281,5)):
    P=pose("salto",t/20)
    h=np.vstack([p for n,p in P if n in("cabeca","dentes","dentes_2","mandibula","papo","sobrancelha","dentes_3","dentes_4")]); i=h[:,1].argmin(); k=np.vstack([p for n,p in P if n.startswith("cauda")])
    b=np.vstack([p for n,p in P if n=="corpo1"])
    print(t,(h[i,1]*e).round(),(-h[i,2]*e).round(),"|",(h[:,1].min()*e).round(),(h[:,1].max()*e).round(),"|",(b[:,1].mean()*e).round(),(-b[:,2].mean()*e).round(),"|",(k[:,1].min()*e).round(),(k[:,1].max()*e).round())