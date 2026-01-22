package defpackage;
/* compiled from: PG */
/* renamed from: irz  reason: default package */
/* loaded from: classes.dex */
public final class irz extends iqw {
    public final ixw a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public irz(String str, ixw ixwVar) {
        super(r0.toString());
        StringBuilder sb = new StringBuilder();
        int i = ixwVar.d;
        sb.append((Object) hgz.l(i));
        if (i == 4) {
            sb.append(" ");
            sb.append(ixwVar.a);
        }
        String str2 = ixwVar.b;
        if (str2 != null) {
            sb.append(": ");
            sb.append(str2);
        }
        sb.append(", url: ");
        sb.append(str);
        this.a = ixwVar;
    }

    @Override // defpackage.iqw
    public final boolean a() {
        if (this.a.d == 2) {
            return true;
        }
        return false;
    }

    @Override // defpackage.iqw
    public final boolean b() {
        ixw ixwVar = this.a;
        int i = ixwVar.a;
        if ((i >= 400 && i < 500) || ixwVar.d == 3) {
            return true;
        }
        return false;
    }
}
