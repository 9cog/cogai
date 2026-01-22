package w0;
/* loaded from: classes.dex */
public class f<T> implements e<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Object[] f15828a;

    /* renamed from: b  reason: collision with root package name */
    private int f15829b;

    public f(int i10) {
        if (!(i10 > 0)) {
            throw new IllegalArgumentException("The max pool size must be > 0".toString());
        }
        this.f15828a = new Object[i10];
    }

    private final boolean c(T t9) {
        int i10 = this.f15829b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f15828a[i11] == t9) {
                return true;
            }
        }
        return false;
    }

    @Override // w0.e
    public boolean a(T instance) {
        kotlin.jvm.internal.k.e(instance, "instance");
        if (!c(instance)) {
            int i10 = this.f15829b;
            Object[] objArr = this.f15828a;
            if (i10 < objArr.length) {
                objArr[i10] = instance;
                this.f15829b = i10 + 1;
                return true;
            }
            return false;
        }
        throw new IllegalStateException("Already in the pool!".toString());
    }

    @Override // w0.e
    public T b() {
        int i10 = this.f15829b;
        if (i10 > 0) {
            int i11 = i10 - 1;
            T t9 = (T) this.f15828a[i11];
            kotlin.jvm.internal.k.c(t9, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
            this.f15828a[i11] = null;
            this.f15829b--;
            return t9;
        }
        return null;
    }
}
