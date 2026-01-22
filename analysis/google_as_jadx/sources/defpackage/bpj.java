package defpackage;
/* compiled from: PG */
/* renamed from: bpj  reason: default package */
/* loaded from: classes.dex */
public final class bpj {
    public static final lgq a;
    public final lgh b;
    public final lgh c;
    public final lgh d;
    public final boolean e;

    static {
        lgq.o("url", "email", "phone");
        a = lgq.s("address", "email", "phone", "url", "date", "datetime", "flight");
    }

    public bpj() {
        throw null;
    }

    public static bpj a(lgh lghVar) {
        ije ijeVar = new ije();
        ijeVar.f(false);
        ijeVar.b = null;
        ijeVar.c = lghVar;
        ijeVar.a = null;
        return ijeVar.d();
    }

    public static bpj b(lgh lghVar) {
        ije ijeVar = new ije();
        ijeVar.f(true);
        ijeVar.b = lghVar;
        return ijeVar.d();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpj) {
            bpj bpjVar = (bpj) obj;
            lgh lghVar = this.b;
            if (lghVar != null ? lghVar.equals(bpjVar.b) : bpjVar.b == null) {
                lgh lghVar2 = this.c;
                if (lghVar2 != null ? lghVar2.equals(bpjVar.c) : bpjVar.c == null) {
                    lgh lghVar3 = this.d;
                    if (lghVar3 != null ? lghVar3.equals(bpjVar.d) : bpjVar.d == null) {
                        if (this.e == bpjVar.e) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i;
        lgh lghVar = this.b;
        int i2 = 0;
        if (lghVar == null) {
            hashCode = 0;
        } else {
            hashCode = lghVar.hashCode();
        }
        lgh lghVar2 = this.c;
        if (lghVar2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = lghVar2.hashCode();
        }
        int i3 = hashCode ^ 1000003;
        lgh lghVar3 = this.d;
        if (lghVar3 != null) {
            i2 = lghVar3.hashCode();
        }
        int i4 = ((((i3 * 1000003) ^ hashCode2) * 1000003) ^ i2) * 1000003;
        if (true != this.e) {
            i = 1237;
        } else {
            i = 1231;
        }
        return i ^ i4;
    }

    public final String toString() {
        lgh lghVar = this.d;
        lgh lghVar2 = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(lghVar2);
        String valueOf3 = String.valueOf(lghVar);
        return "AiaiEntityConfig{hints=" + valueOf + ", includedEntityTypes=" + valueOf2 + ", excludedEntityTypes=" + valueOf3 + ", useHints=" + this.e + "}";
    }

    public bpj(lgh lghVar, lgh lghVar2, lgh lghVar3, boolean z) {
        this.b = lghVar;
        this.c = lghVar2;
        this.d = lghVar3;
        this.e = z;
    }
}
