package i8;
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    public final Object f9699a;

    /* renamed from: b  reason: collision with root package name */
    public final y7.l<Throwable, o7.r> f9700b;

    /* JADX WARN: Multi-variable type inference failed */
    public a0(Object obj, y7.l<? super Throwable, o7.r> lVar) {
        this.f9699a = obj;
        this.f9700b = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            return kotlin.jvm.internal.k.a(this.f9699a, a0Var.f9699a) && kotlin.jvm.internal.k.a(this.f9700b, a0Var.f9700b);
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.f9699a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f9700b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.f9699a + ", onCancellation=" + this.f9700b + ')';
    }
}
