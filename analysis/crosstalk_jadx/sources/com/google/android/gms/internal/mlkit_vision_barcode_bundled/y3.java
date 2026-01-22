package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
public class y3 {

    /* renamed from: c  reason: collision with root package name */
    private static final s2 f6757c = s2.f6665b;

    /* renamed from: a  reason: collision with root package name */
    protected volatile t4 f6758a;

    /* renamed from: b  reason: collision with root package name */
    private volatile f2 f6759b;

    public final int a() {
        if (this.f6759b != null) {
            return ((b2) this.f6759b).f6499i.length;
        }
        if (this.f6758a != null) {
            return this.f6758a.c();
        }
        return 0;
    }

    public final f2 b() {
        if (this.f6759b != null) {
            return this.f6759b;
        }
        synchronized (this) {
            if (this.f6759b != null) {
                return this.f6759b;
            }
            this.f6759b = this.f6758a == null ? f2.f6535f : this.f6758a.e();
            return this.f6759b;
        }
    }

    public final t4 c(t4 t4Var) {
        t4 t4Var2 = this.f6758a;
        this.f6759b = null;
        this.f6758a = t4Var;
        return t4Var2;
    }

    protected final void d(t4 t4Var) {
        if (this.f6758a != null) {
            return;
        }
        synchronized (this) {
            if (this.f6758a == null) {
                try {
                    this.f6758a = t4Var;
                    this.f6759b = f2.f6535f;
                } catch (s3 unused) {
                    this.f6758a = t4Var;
                    this.f6759b = f2.f6535f;
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y3) {
            y3 y3Var = (y3) obj;
            t4 t4Var = this.f6758a;
            t4 t4Var2 = y3Var.f6758a;
            if (t4Var == null && t4Var2 == null) {
                return b().equals(y3Var.b());
            }
            if (t4Var == null || t4Var2 == null) {
                if (t4Var != null) {
                    y3Var.d(t4Var.j());
                    return t4Var.equals(y3Var.f6758a);
                }
                d(t4Var2.j());
                return this.f6758a.equals(t4Var2);
            }
            return t4Var.equals(t4Var2);
        }
        return false;
    }

    public int hashCode() {
        return 1;
    }
}
