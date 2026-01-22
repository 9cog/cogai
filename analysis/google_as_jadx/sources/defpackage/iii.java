package defpackage;
/* compiled from: PG */
/* renamed from: iii  reason: default package */
/* loaded from: classes.dex */
public final class iii implements iki {
    private final ilm a;

    public iii(ilm ilmVar) {
        this.a = ilmVar;
    }

    @Override // defpackage.iki
    public final void c(String str, Throwable th) {
        this.a.c(new iic(str, th, 0));
    }

    @Override // defpackage.iki
    public final void d(String str) {
        this.a.c(new iif(str, 1));
    }

    @Override // defpackage.ioc
    public final void e(Throwable th) {
        this.a.c(new iif(th, 0));
    }

    @Override // defpackage.ipl
    public final void j(ily ilyVar, inc incVar, String str, its itsVar) {
        this.a.c(new iih(ilyVar, incVar, str, itsVar, 0));
    }

    @Override // defpackage.ipl
    public final void k(final ily ilyVar, final int i) {
        this.a.c(new ihn() { // from class: iid
            @Override // defpackage.ihn
            public final void a(Object obj) {
                ((iki) obj).k(ily.this, i);
            }
        });
    }

    @Override // defpackage.iki
    public final void l(final inc incVar, final String str, final Throwable th) {
        this.a.c(new ihn() { // from class: iig
            @Override // defpackage.ihn
            public final void a(Object obj) {
                ((iki) obj).l(inc.this, str, th);
            }
        });
    }

    @Override // defpackage.iki
    public final void m(final ily ilyVar, final inc incVar, final String str, final boolean z) {
        this.a.c(new ihn() { // from class: iie
            @Override // defpackage.ihn
            public final void a(Object obj) {
                ((iki) obj).m(ily.this, incVar, str, z);
            }
        });
    }

    @Override // defpackage.iki
    public final void n(String str, Throwable th) {
        this.a.c(new iic(str, th, 1));
    }

    @Override // defpackage.iki
    public final void o(String str) {
        this.a.c(new iif(str, 2));
    }

    @Override // defpackage.ipl
    public final void p(String str, Throwable th) {
        this.a.c(new iic(str, th, 2));
    }

    @Override // defpackage.irv
    public final void r(ily ilyVar, inc incVar, String str, Throwable th) {
        this.a.c(new iih(ilyVar, incVar, str, th, 2));
    }

    @Override // defpackage.irv
    public final void s(ily ilyVar, inc incVar, String str, Throwable th) {
        this.a.c(new iih(ilyVar, incVar, str, th, 1));
    }
}
