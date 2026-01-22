package w0;
/* loaded from: classes.dex */
public class d<F, S> {

    /* renamed from: a  reason: collision with root package name */
    public final F f15826a;

    /* renamed from: b  reason: collision with root package name */
    public final S f15827b;

    public d(F f10, S s9) {
        this.f15826a = f10;
        this.f15827b = s9;
    }

    public static <A, B> d<A, B> a(A a10, B b10) {
        return new d<>(a10, b10);
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            return c.a(dVar.f15826a, this.f15826a) && c.a(dVar.f15827b, this.f15827b);
        }
        return false;
    }

    public int hashCode() {
        F f10 = this.f15826a;
        int hashCode = f10 == null ? 0 : f10.hashCode();
        S s9 = this.f15827b;
        return hashCode ^ (s9 != null ? s9.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f15826a + " " + this.f15827b + "}";
    }
}
