package defpackage;
/* compiled from: PG */
/* renamed from: hxd  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hxd implements lzb {
    public final /* synthetic */ to a;
    public final /* synthetic */ tt b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    private final /* synthetic */ int h;

    public /* synthetic */ hxd(hxf hxfVar, huw huwVar, hug hugVar, to toVar, tt ttVar, int i, hxw hxwVar, int i2) {
        this.h = i2;
        this.g = hxfVar;
        this.d = huwVar;
        this.e = hugVar;
        this.a = toVar;
        this.b = ttVar;
        this.c = i;
        this.f = hxwVar;
    }

    @Override // defpackage.lzb
    public final man a() {
        boolean z;
        if (this.h != 0) {
            Object obj = this.d;
            huw huwVar = (huw) obj;
            kzi kziVar = huwVar.h;
            Object obj2 = this.e;
            if (kziVar.e()) {
                try {
                    ((hux) ((huw) obj).h.b()).a((hug) obj2);
                } catch (Exception e) {
                    iey.j(e, "%s: Delegate onComplete failed for group %s, showing failure notification.", "DownloadListener", ((hug) obj2).c);
                    z = true;
                }
            }
            z = false;
            Object obj3 = this.g;
            if (huwVar.k == 2) {
                to toVar = this.a;
                toVar.b.clear();
                if (z) {
                    int i = this.c;
                    tt ttVar = this.b;
                    toVar.n = "status";
                    toVar.e(hfc.m(((hxf) obj3).k.a));
                    toVar.g(false);
                    toVar.i(17301642);
                    toVar.h(0, 0, false);
                    ttVar.a(i, toVar.a());
                } else {
                    new tt(((hxf) obj3).k.a).d.cancel(null, huwVar.a.hashCode());
                }
            }
            Object obj4 = this.f;
            hxf hxfVar = (hxf) obj3;
            ((igx) hxfVar.k.f.b()).i(huwVar.a);
            return hxfVar.k.i.i(((hxw) obj4).a);
        }
        huw huwVar2 = (huw) this.e;
        int i2 = huwVar2.k;
        Object obj5 = this.d;
        if (i2 == 2) {
            int i3 = this.c;
            tt ttVar2 = this.b;
            to toVar2 = this.a;
            toVar2.b.clear();
            toVar2.n = "status";
            toVar2.e(hfc.m(((hxf) obj5).k.a));
            toVar2.g(false);
            toVar2.i(17301642);
            toVar2.h(0, 0, false);
            ttVar2.a(i3, toVar2.a());
        }
        if (huwVar2.h.e()) {
            ((hux) huwVar2.h.b()).b((Throwable) this.f);
        }
        Object obj6 = this.g;
        hxf hxfVar2 = (hxf) obj5;
        ((igx) hxfVar2.k.f.b()).i(huwVar2.a);
        return hxfVar2.k.i.i(((hxw) obj6).a);
    }

    public /* synthetic */ hxd(hxf hxfVar, huw huwVar, to toVar, tt ttVar, int i, Throwable th, hxw hxwVar, int i2) {
        this.h = i2;
        this.d = hxfVar;
        this.e = huwVar;
        this.a = toVar;
        this.b = ttVar;
        this.c = i;
        this.f = th;
        this.g = hxwVar;
    }
}
