package defpackage;
/* compiled from: PG */
/* renamed from: edu  reason: default package */
/* loaded from: classes.dex */
public final class edu implements ecy {
    public static final lph a = flf.a;
    public final iwp c;
    private String f = "";
    public final String b = "model-reader";
    public int d = -1;
    public final hmg e = new hmg((Object) (-1));

    public edu(iwp iwpVar) {
        this.c = iwpVar;
    }

    @Override // defpackage.ecy
    public final iwp a() {
        return this.c;
    }

    @Override // defpackage.ecy
    public final synchronized void b(String str) {
        this.f = str;
    }

    @Override // defpackage.ecy
    public final synchronized void c(int i) {
        inc incVar;
        this.d = i;
        if (!d(i)) {
            inv b = this.c.b(this.b);
            int i2 = -1;
            if (b != null && !b.e().isEmpty() && (incVar = b.a) != null) {
                this.c.c(this.b);
                i2 = incVar.a();
            }
            int i3 = this.d;
            if (i2 == i3) {
                i = i3;
            } else {
                String replaceFirst = this.f.replaceFirst("%d", Integer.toString(i));
                iwp iwpVar = this.c;
                inc c = inc.c(this.b, i);
                int i4 = lgq.d;
                iwpVar.d(c, new iks(replaceFirst, null, 0, 0, 0, 0, 0, lmc.a, ilx.a), new edt(this, 0));
                return;
            }
        }
        this.e.f(Integer.valueOf(i));
    }

    @Override // defpackage.ecy
    public final boolean d(int i) {
        if (i <= 99999) {
            return true;
        }
        return false;
    }

    @Override // defpackage.eda
    public final String e() {
        return this.b;
    }

    @Override // defpackage.eda
    public final hmg f() {
        return this.e;
    }
}
