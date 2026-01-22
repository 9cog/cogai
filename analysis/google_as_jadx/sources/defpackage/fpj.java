package defpackage;
/* compiled from: PG */
/* renamed from: fpj  reason: default package */
/* loaded from: classes.dex */
class fpj extends fpw {
    public final String a;
    public final lgq b;

    public fpj(String str, lgq lgqVar) {
        if (str != null) {
            this.a = str;
            if (lgqVar != null) {
                this.b = lgqVar;
                return;
            }
            throw new NullPointerException("Null blocks");
        }
        throw new NullPointerException("Null text");
    }

    @Override // defpackage.fpw
    public final lgq a() {
        return this.b;
    }

    @Override // defpackage.fpw
    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fpw) {
            fpw fpwVar = (fpw) obj;
            if (this.a.equals(fpwVar.b()) && hie.T(this.b, fpwVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        String obj = this.b.toString();
        return "ScreenText{text=" + this.a + ", blocks=" + obj + "}";
    }
}
