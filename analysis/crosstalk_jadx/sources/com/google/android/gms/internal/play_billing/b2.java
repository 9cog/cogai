package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
final class b2 implements k3 {

    /* renamed from: a  reason: collision with root package name */
    private static final b2 f6775a = new b2();

    private b2() {
    }

    public static b2 c() {
        return f6775a;
    }

    @Override // com.google.android.gms.internal.play_billing.k3
    public final j3 a(Class cls) {
        if (g2.class.isAssignableFrom(cls)) {
            try {
                return (j3) g2.l(cls.asSubclass(g2.class)).z(3, null, null);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
            }
        }
        throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.k3
    public final boolean b(Class cls) {
        return g2.class.isAssignableFrom(cls);
    }
}
