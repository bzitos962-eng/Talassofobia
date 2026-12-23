"""blender -b --factory-startup --python converter_sons.py -- pasta_wav pasta_ogg : .wav -> .ogg mono (formato do Minecraft)"""
import glob, os, sys
import aud
ent, sai = sys.argv[sys.argv.index("--") + 1:]
os.makedirs(sai, exist_ok=True)
for f in sorted(glob.glob(os.path.join(ent, "*.wav"))):
    o = os.path.join(sai, os.path.splitext(os.path.basename(f))[0] + ".ogg")
    aud.Sound(f).write(o, 44100, 1, aud.FORMAT_S16, aud.CONTAINER_OGG, aud.CODEC_VORBIS, 112000)
    print("ogg", os.path.basename(o), os.path.getsize(o) // 1024, "KB")