package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
final class q3 implements x3 {

    /* renamed from: a  reason: collision with root package name */
    private final m3 f6900a;

    /* renamed from: b  reason: collision with root package name */
    private final o4 f6901b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f6902c;

    /* renamed from: d  reason: collision with root package name */
    private final t1 f6903d;

    private q3(o4 o4Var, t1 t1Var, m3 m3Var) {
        this.f6901b = o4Var;
        this.f6902c = t1Var.c(m3Var);
        this.f6903d = t1Var;
        this.f6900a = m3Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q3 j(o4 o4Var, t1 t1Var, m3 m3Var) {
        return new q3(o4Var, t1Var, m3Var);
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final void a(Object obj) {
        this.f6901b.g(obj);
        this.f6903d.b(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final Object b() {
        m3 m3Var = this.f6900a;
        return m3Var instanceof g2 ? ((g2) m3Var).m() : m3Var.c().b();
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final boolean c(Object obj) {
        this.f6903d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final int d(Object obj) {
        int hashCode = this.f6901b.d(obj).hashCode();
        if (this.f6902c) {
            this.f6903d.a(obj);
            throw null;
        }
        return hashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final int e(Object obj) {
        o4 o4Var = this.f6901b;
        int b10 = o4Var.b(o4Var.d(obj));
        if (this.f6902c) {
            this.f6903d.a(obj);
            throw null;
        }
        return b10;
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final void f(Object obj, Object obj2) {
        z3.v(this.f6901b, obj, obj2);
        if (this.f6902c) {
            this.f6903d.a(obj2);
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final boolean g(Object obj, Object obj2) {
        o4 o4Var = this.f6901b;
        if (o4Var.d(obj).equals(o4Var.d(obj2))) {
            if (this.f6902c) {
                this.f6903d.a(obj);
                this.f6903d.a(obj2);
                throw null;
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final void h(Object obj, h5 h5Var) {
        this.f6903d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.x3
    public final void i(Object obj, byte[] bArr, int i10, int i11, r0 r0Var) {
        g2 g2Var = (g2) obj;
        if (g2Var.zzc == p4.c()) {
            g2Var.zzc = p4.f();
        }
        e2 e2Var = (e2) obj;
        throw null;
    }
}
