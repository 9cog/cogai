package defpackage;
/* compiled from: PG */
/* renamed from: ovf  reason: default package */
/* loaded from: classes.dex */
public final class ovf {
    private final oyl a;
    private long b;

    public ovf(oyl oylVar) {
        ogo.e(oylVar, "source");
        this.a = oylVar;
        this.b = 262144L;
    }

    public final String a() {
        String o = this.a.o(this.b);
        this.b -= o.length();
        return o;
    }

    public final oth b() {
        ftc ftcVar = new ftc(null, null);
        while (true) {
            String a = a();
            if (a.length() != 0) {
                int E = ogy.E(a, ':', 1, 4);
                if (E != -1) {
                    String substring = a.substring(0, E);
                    ogo.d(substring, "substring(...)");
                    String substring2 = a.substring(E + 1);
                    ogo.d(substring2, "substring(...)");
                    ftcVar.U(substring, substring2);
                } else if (a.charAt(0) == ':') {
                    String substring3 = a.substring(1);
                    ogo.d(substring3, "substring(...)");
                    ftcVar.U("", substring3);
                } else {
                    ftcVar.U("", a);
                }
            } else {
                return ftcVar.T();
            }
        }
    }
}
