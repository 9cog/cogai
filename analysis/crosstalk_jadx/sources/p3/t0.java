package p3;

import android.content.Context;
/* loaded from: classes.dex */
public final class t0 implements i0 {

    /* renamed from: a  reason: collision with root package name */
    private j5.b f12576a;

    /* renamed from: b  reason: collision with root package name */
    private final j5.b f12577b;

    /* renamed from: c  reason: collision with root package name */
    private final k0 f12578c;

    public t0(Context context, k0 k0Var) {
        this.f12578c = k0Var;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f6278g;
        k2.t.f(context);
        final i2.g g10 = k2.t.c().g(aVar);
        if (aVar.a().contains(i2.b.b("json"))) {
            this.f12576a = new c5.u(new j5.b() { // from class: p3.q0
                @Override // j5.b
                public final Object get() {
                    return i2.g.this.a("FIREBASE_ML_SDK", byte[].class, i2.b.b("json"), new i2.e() { // from class: p3.s0
                        @Override // i2.e
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f12577b = new c5.u(new j5.b() { // from class: p3.r0
            @Override // j5.b
            public final Object get() {
                return i2.g.this.a("FIREBASE_ML_SDK", byte[].class, i2.b.b("proto"), new i2.e() { // from class: p3.p0
                    @Override // i2.e
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }
}
