package p7;

import java.util.Collection;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class n extends m {
    public static final <T> Collection<T> c(T[] tArr) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        return new d(tArr, false);
    }

    public static <T> List<T> d() {
        return x.f12649e;
    }

    public static <T> int e(List<? extends T> list) {
        kotlin.jvm.internal.k.e(list, "<this>");
        return list.size() - 1;
    }

    public static <T> List<T> f(T... elements) {
        List<T> d10;
        List<T> c10;
        kotlin.jvm.internal.k.e(elements, "elements");
        if (elements.length > 0) {
            c10 = i.c(elements);
            return c10;
        }
        d10 = d();
        return d10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> g(List<? extends T> list) {
        List<T> d10;
        List<T> b10;
        kotlin.jvm.internal.k.e(list, "<this>");
        int size = list.size();
        if (size == 0) {
            d10 = d();
            return d10;
        } else if (size != 1) {
            return list;
        } else {
            b10 = m.b(list.get(0));
            return b10;
        }
    }

    public static void h() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
