package defpackage;
/* compiled from: PG */
/* renamed from: iuu  reason: default package */
/* loaded from: classes.dex */
public final class iuu implements irj {
    private final ilm a;

    public iuu(ilm ilmVar) {
        this.a = ilmVar;
    }

    @Override // defpackage.irj
    public final void a(final ily ilyVar, final String str, final inc incVar, final long j, final long j2) {
        this.a.c(new ihn() { // from class: iuq
            @Override // defpackage.ihn
            public final void a(Object obj) {
                ((irj) obj).a(ily.this, str, incVar, j, j2);
            }
        });
    }

    @Override // defpackage.irj
    public final void f(ily ilyVar, String str, inc incVar, long j) {
        this.a.c(new iur(ilyVar, str, incVar, j, 0));
    }

    @Override // defpackage.irj
    public final void g(final ily ilyVar, final String str, final inc incVar, final Throwable th) {
        this.a.c(new ihn() { // from class: iut
            @Override // defpackage.ihn
            public final void a(Object obj) {
                ((irj) obj).g(ily.this, str, incVar, th);
            }
        });
    }

    @Override // defpackage.irj
    public final void h(final ily ilyVar, final String str, final inc incVar, final long j, final imf imfVar) {
        this.a.c(new ihn() { // from class: iup
            @Override // defpackage.ihn
            public final void a(Object obj) {
                ((irj) obj).h(ily.this, str, incVar, j, imfVar);
            }
        });
    }

    @Override // defpackage.irj
    public final void i(ily ilyVar, String str, inc incVar, long j) {
        this.a.c(new iur(ilyVar, str, incVar, j, 1));
    }

    @Override // defpackage.irj
    public final void t(final ily ilyVar, final boolean z) {
        this.a.c(new ihn() { // from class: ius
            @Override // defpackage.ihn
            public final void a(Object obj) {
                ((irj) obj).t(ily.this, z);
            }
        });
    }

    @Override // defpackage.irj
    public final void x(String str, inc incVar, itq itqVar, long j) {
        throw null;
    }
}
