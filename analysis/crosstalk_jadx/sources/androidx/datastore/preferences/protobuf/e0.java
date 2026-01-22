package androidx.datastore.preferences.protobuf;
/* loaded from: classes.dex */
public class e0 {

    /* renamed from: e  reason: collision with root package name */
    private static final p f3803e = p.b();

    /* renamed from: a  reason: collision with root package name */
    private h f3804a;

    /* renamed from: b  reason: collision with root package name */
    private p f3805b;

    /* renamed from: c  reason: collision with root package name */
    protected volatile r0 f3806c;

    /* renamed from: d  reason: collision with root package name */
    private volatile h f3807d;

    protected void a(r0 r0Var) {
        h hVar;
        if (this.f3806c != null) {
            return;
        }
        synchronized (this) {
            if (this.f3806c != null) {
                return;
            }
            try {
                if (this.f3804a != null) {
                    this.f3806c = r0Var.j().a(this.f3804a, this.f3805b);
                    hVar = this.f3804a;
                } else {
                    this.f3806c = r0Var;
                    hVar = h.f3818f;
                }
                this.f3807d = hVar;
            } catch (b0 unused) {
                this.f3806c = r0Var;
                this.f3807d = h.f3818f;
            }
        }
    }

    public int b() {
        if (this.f3807d != null) {
            return this.f3807d.size();
        }
        h hVar = this.f3804a;
        if (hVar != null) {
            return hVar.size();
        }
        if (this.f3806c != null) {
            return this.f3806c.f();
        }
        return 0;
    }

    public r0 c(r0 r0Var) {
        a(r0Var);
        return this.f3806c;
    }

    public r0 d(r0 r0Var) {
        r0 r0Var2 = this.f3806c;
        this.f3804a = null;
        this.f3807d = null;
        this.f3806c = r0Var;
        return r0Var2;
    }

    public h e() {
        if (this.f3807d != null) {
            return this.f3807d;
        }
        h hVar = this.f3804a;
        if (hVar != null) {
            return hVar;
        }
        synchronized (this) {
            if (this.f3807d != null) {
                return this.f3807d;
            }
            this.f3807d = this.f3806c == null ? h.f3818f : this.f3806c.e();
            return this.f3807d;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            r0 r0Var = this.f3806c;
            r0 r0Var2 = e0Var.f3806c;
            return (r0Var == null && r0Var2 == null) ? e().equals(e0Var.e()) : (r0Var == null || r0Var2 == null) ? r0Var != null ? r0Var.equals(e0Var.c(r0Var.c())) : c(r0Var2.c()).equals(r0Var2) : r0Var.equals(r0Var2);
        }
        return false;
    }

    public int hashCode() {
        return 1;
    }
}
