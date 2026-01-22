package i2;
/* loaded from: classes.dex */
public abstract class c<T> {
    public static <T> c<T> d(T t9) {
        return new a(null, t9, d.DEFAULT);
    }

    public static <T> c<T> e(T t9) {
        return new a(null, t9, d.VERY_LOW);
    }

    public abstract Integer a();

    public abstract T b();

    public abstract d c();
}
