package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
public class s2 {

    /* renamed from: c  reason: collision with root package name */
    private static final s1 f6920c = s1.f6918c;

    /* renamed from: a  reason: collision with root package name */
    protected volatile m3 f6921a;

    /* renamed from: b  reason: collision with root package name */
    private volatile f1 f6922b;

    public final int a() {
        if (this.f6922b != null) {
            return ((b1) this.f6922b).f6774i.length;
        }
        if (this.f6921a != null) {
            return this.f6921a.f();
        }
        return 0;
    }

    public final f1 b() {
        if (this.f6922b != null) {
            return this.f6922b;
        }
        synchronized (this) {
            if (this.f6922b != null) {
                return this.f6922b;
            }
            this.f6922b = this.f6921a == null ? f1.f6798f : this.f6921a.zzb();
            return this.f6922b;
        }
    }

    protected final void c(m3 m3Var) {
        if (this.f6921a != null) {
            return;
        }
        synchronized (this) {
            if (this.f6921a != null) {
                return;
            }
            try {
                this.f6921a = m3Var;
                this.f6922b = f1.f6798f;
            } catch (q2 unused) {
                this.f6921a = m3Var;
                this.f6922b = f1.f6798f;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s2) {
            s2 s2Var = (s2) obj;
            m3 m3Var = this.f6921a;
            m3 m3Var2 = s2Var.f6921a;
            if (m3Var == null && m3Var2 == null) {
                return b().equals(s2Var.b());
            }
            if (m3Var == null || m3Var2 == null) {
                if (m3Var != null) {
                    s2Var.c(m3Var.e());
                    return m3Var.equals(s2Var.f6921a);
                }
                c(m3Var2.e());
                return this.f6921a.equals(m3Var2);
            }
            return m3Var.equals(m3Var2);
        }
        return false;
    }

    public int hashCode() {
        return 1;
    }
}
