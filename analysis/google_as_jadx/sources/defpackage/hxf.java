package defpackage;
/* compiled from: PG */
/* renamed from: hxf  reason: default package */
/* loaded from: classes.dex */
final class hxf implements hux {
    final /* synthetic */ hxw a;
    final /* synthetic */ boolean b;
    final /* synthetic */ boolean c;
    final /* synthetic */ long d;
    final /* synthetic */ huw e;
    final /* synthetic */ to f;
    final /* synthetic */ int g;
    final /* synthetic */ tt h;
    final /* synthetic */ int i;
    final /* synthetic */ String j;
    final /* synthetic */ hxj k;

    public hxf(hxj hxjVar, hxw hxwVar, boolean z, boolean z2, long j, huw huwVar, to toVar, int i, tt ttVar, int i2, String str) {
        this.a = hxwVar;
        this.b = z;
        this.c = z2;
        this.d = j;
        this.e = huwVar;
        this.f = toVar;
        this.g = i;
        this.h = ttVar;
        this.i = i2;
        this.j = str;
        this.k = hxjVar;
    }

    @Override // defpackage.hux
    public final void a(hug hugVar) {
        knj.B(new hxd(this, this.e, hugVar, this.f, this.h, this.i, this.a, 1), this.k.e);
    }

    @Override // defpackage.hux
    public final void b(Throwable th) {
        knj.B(new hxd(this, this.e, this.f, this.h, this.i, th, this.a, 0), this.k.e);
    }

    @Override // defpackage.hux
    public final void c(final long j) {
        final long j2 = this.d;
        final huw huwVar = this.e;
        final to toVar = this.f;
        izc izcVar = this.k.i;
        final int i = this.g;
        man h = izcVar.h(this.a.a);
        final boolean z = this.b;
        final tt ttVar = this.h;
        final boolean z2 = this.c;
        final int i2 = this.i;
        knj.D(h, new lzc() { // from class: hxc
            @Override // defpackage.lzc
            public final man a(Object obj) {
                int i3;
                kzi kziVar = (kzi) obj;
                if (!kziVar.e()) {
                    return mai.a;
                }
                if (((man) kziVar.b()).isDone()) {
                    return mai.a;
                }
                long j3 = j;
                boolean z3 = z;
                if (!z3) {
                    if (z2) {
                        i3 = (int) ((100 * j3) / j2);
                    } else {
                        i3 = (int) j3;
                    }
                } else {
                    i3 = 0;
                }
                huw huwVar2 = huwVar;
                if (huwVar2.k == 2) {
                    int i4 = i2;
                    tt ttVar2 = ttVar;
                    int i5 = i;
                    to toVar2 = toVar;
                    toVar2.n = "progress";
                    toVar2.i(17301633);
                    toVar2.e((CharSequence) huwVar2.e.c(huwVar2.a));
                    toVar2.h(i5, i3, z3);
                    ttVar2.a(i4, toVar2.a());
                }
                if (huwVar2.h.e()) {
                    ((hux) huwVar2.h.b()).c(j3);
                }
                return mai.a;
            }
        }, this.k.e);
    }

    @Override // defpackage.hux
    public final void d() {
        man g = this.k.i.g(this.a.a);
        final huw huwVar = this.e;
        final to toVar = this.f;
        final String str = this.j;
        final tt ttVar = this.h;
        final int i = this.i;
        knj.D(g, new lzc() { // from class: hxe
            @Override // defpackage.lzc
            public final man a(Object obj) {
                boolean booleanValue = ((Boolean) obj).booleanValue();
                huw huwVar2 = huw.this;
                if (booleanValue && huwVar2.k == 2) {
                    int i2 = i;
                    tt ttVar2 = ttVar;
                    String str2 = str;
                    to toVar2 = toVar;
                    toVar2.n = "status";
                    toVar2.e(str2);
                    toVar2.i(17301633);
                    toVar2.g(true);
                    toVar2.h(0, 0, false);
                    ttVar2.a(i2, toVar2.a());
                }
                if (huwVar2.h.e()) {
                    ((hux) huwVar2.h.b()).d();
                }
                return mai.a;
            }
        }, this.k.e);
    }
}
