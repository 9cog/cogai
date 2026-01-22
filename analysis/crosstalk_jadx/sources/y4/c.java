package y4;

import java.io.Serializable;
/* loaded from: classes.dex */
public abstract class c<T> implements Serializable {
    public static <T> c<T> a() {
        return a.f();
    }

    public static <T> c<T> b(T t9) {
        return t9 == null ? a() : new e(t9);
    }

    public static <T> c<T> c(T t9) {
        return new e(d.g(t9));
    }

    public abstract T d(T t9);

    public abstract T e();
}
