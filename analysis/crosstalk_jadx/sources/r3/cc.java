package r3;

import android.content.Context;
/* loaded from: classes.dex */
public final class cc implements pb {

    /* renamed from: a  reason: collision with root package name */
    private j5.b f14259a;

    /* renamed from: b  reason: collision with root package name */
    private final j5.b f14260b;

    /* renamed from: c  reason: collision with root package name */
    private final rb f14261c;

    public cc(Context context, rb rbVar) {
        this.f14261c = rbVar;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f6278g;
        k2.t.f(context);
        final i2.g g10 = k2.t.c().g(aVar);
        if (aVar.a().contains(i2.b.b("json"))) {
            this.f14259a = new c5.u(new j5.b() { // from class: r3.zb
                @Override // j5.b
                public final Object get() {
                    return i2.g.this.a("FIREBASE_ML_SDK", byte[].class, i2.b.b("json"), new i2.e() { // from class: r3.bc
                        @Override // i2.e
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f14260b = new c5.u(new j5.b() { // from class: r3.ac
            @Override // j5.b
            public final Object get() {
                return i2.g.this.a("FIREBASE_ML_SDK", byte[].class, i2.b.b("proto"), new i2.e() { // from class: r3.yb
                    @Override // i2.e
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static i2.c b(rb rbVar, ob obVar) {
        return i2.c.e(obVar.d(rbVar.a(), false));
    }

    @Override // r3.pb
    public final void a(ob obVar) {
        j5.b bVar;
        if (this.f14261c.a() == 0) {
            bVar = this.f14259a;
            if (bVar == null) {
                return;
            }
        } else {
            bVar = this.f14260b;
        }
        ((i2.f) bVar.get()).a(b(this.f14261c, obVar));
    }
}
