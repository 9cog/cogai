package x;

import x.r;
/* loaded from: classes.dex */
final class c extends r.a {

    /* renamed from: a  reason: collision with root package name */
    private final int f15913a;

    /* renamed from: b  reason: collision with root package name */
    private final Throwable f15914b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(int i10, Throwable th) {
        this.f15913a = i10;
        this.f15914b = th;
    }

    @Override // x.r.a
    public Throwable c() {
        return this.f15914b;
    }

    @Override // x.r.a
    public int d() {
        return this.f15913a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r.a) {
            r.a aVar = (r.a) obj;
            if (this.f15913a == aVar.d()) {
                Throwable th = this.f15914b;
                Throwable c10 = aVar.c();
                if (th == null) {
                    if (c10 == null) {
                        return true;
                    }
                } else if (th.equals(c10)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i10 = (this.f15913a ^ 1000003) * 1000003;
        Throwable th = this.f15914b;
        return i10 ^ (th == null ? 0 : th.hashCode());
    }

    public String toString() {
        return "StateError{code=" + this.f15913a + ", cause=" + this.f15914b + "}";
    }
}
