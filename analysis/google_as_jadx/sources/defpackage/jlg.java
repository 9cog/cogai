package defpackage;
/* compiled from: PG */
/* renamed from: jlg  reason: default package */
/* loaded from: classes.dex */
public final class jlg {
    public final lgq a;
    public final lgq b;
    public final lgq c;

    public jlg() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jlg) {
            jlg jlgVar = (jlg) obj;
            if (hie.T(this.a, jlgVar.a) && hie.T(this.b, jlgVar.b) && hie.T(this.c, jlgVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        lgq lgqVar = this.c;
        lgq lgqVar2 = this.b;
        String obj = this.a.toString();
        String obj2 = lgqVar2.toString();
        String obj3 = lgqVar.toString();
        return "AllLanguagePacks{downloadable=" + obj + ", pending=" + obj2 + ", installed=" + obj3 + "}";
    }

    public jlg(lgq lgqVar, lgq lgqVar2, lgq lgqVar3) {
        if (lgqVar == null) {
            throw new NullPointerException("Null downloadable");
        }
        this.a = lgqVar;
        if (lgqVar2 != null) {
            this.b = lgqVar2;
            if (lgqVar3 != null) {
                this.c = lgqVar3;
                return;
            }
            throw new NullPointerException("Null installed");
        }
        throw new NullPointerException("Null pending");
    }
}
