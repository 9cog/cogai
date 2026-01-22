package q3;

import android.content.Context;
/* loaded from: classes.dex */
public final class ai implements hh {

    /* renamed from: a  reason: collision with root package name */
    private j5.b f12843a;

    /* renamed from: b  reason: collision with root package name */
    private final j5.b f12844b;

    /* renamed from: c  reason: collision with root package name */
    private final jh f12845c;

    public ai(Context context, jh jhVar) {
        this.f12845c = jhVar;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f6278g;
        k2.t.f(context);
        final i2.g g10 = k2.t.c().g(aVar);
        if (aVar.a().contains(i2.b.b("json"))) {
            this.f12843a = new c5.u(new j5.b() { // from class: q3.xh
                @Override // j5.b
                public final Object get() {
                    return i2.g.this.a("FIREBASE_ML_SDK", byte[].class, i2.b.b("json"), new i2.e() { // from class: q3.zh
                        @Override // i2.e
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f12844b = new c5.u(new j5.b() { // from class: q3.yh
            @Override // j5.b
            public final Object get() {
                return i2.g.this.a("FIREBASE_ML_SDK", byte[].class, i2.b.b("proto"), new i2.e() { // from class: q3.wh
                    @Override // i2.e
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static i2.c b(jh jhVar, gh ghVar) {
        int a10 = jhVar.a();
        int zza = ghVar.zza();
        byte[] d10 = ghVar.d(a10, false);
        return zza != 0 ? i2.c.d(d10) : i2.c.e(d10);
    }

    @Override // q3.hh
    public final void a(gh ghVar) {
        j5.b bVar;
        if (this.f12845c.a() == 0) {
            bVar = this.f12843a;
            if (bVar == null) {
                return;
            }
        } else {
            bVar = this.f12844b;
        }
        ((i2.f) bVar.get()).a(b(this.f12845c, ghVar));
    }
}
