package defpackage;
/* compiled from: PG */
/* renamed from: hvc  reason: default package */
/* loaded from: classes.dex */
public final class hvc {
    public boolean a;
    public byte b;
    private boolean c;
    private kzi d;
    private kzi e;
    private kzi f;
    private kzi g;
    private boolean h;

    public hvc() {
        throw null;
    }

    public final hvd a() {
        if (this.b != 15) {
            StringBuilder sb = new StringBuilder();
            if ((this.b & 1) == 0) {
                sb.append(" includeAllGroups");
            }
            if ((this.b & 2) == 0) {
                sb.append(" groupWithNoAccountOnly");
            }
            if ((this.b & 4) == 0) {
                sb.append(" preserveZipDirectories");
            }
            if ((this.b & 8) == 0) {
                sb.append(" verifyIsolatedStructure");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        hvd hvdVar = new hvd(this.c, this.d, this.e, this.f, this.g, this.h, this.a);
        if (hvdVar.a) {
            hgz.aa(true);
            hgz.aa(true);
            hgz.aa(true);
            hgz.aa(true);
            hgz.aa(true);
        } else {
            hgz.ab(false, "Request must provide a group name prefix or a source to filter by");
        }
        return hvdVar;
    }

    public final void b(boolean z) {
        this.c = z;
        this.b = (byte) (this.b | 1);
    }

    public final void c(boolean z) {
        this.h = z;
        this.b = (byte) (this.b | 4);
    }

    public hvc(byte[] bArr) {
        kyi kyiVar = kyi.a;
        this.d = kyiVar;
        this.e = kyiVar;
        this.f = kyiVar;
        this.g = kyiVar;
    }
}
