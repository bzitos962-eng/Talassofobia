import sys, zipfile
a, b = sys.argv[1:3]
d = open(a, 'rb').read(); i = d.rfind(b'PK\x05\x06'); n = int.from_bytes(d[i+20:i+22], 'little')
import io
z = zipfile.ZipFile(io.BytesIO(d[:i+22+n]))
with zipfile.ZipFile(b, 'w', zipfile.ZIP_STORED) as o:
    for x in z.namelist():
        if not x.endswith('/') and not x.startswith('META-INF/'): o.writestr(x, z.read(x))
print(len(z.namelist()))
