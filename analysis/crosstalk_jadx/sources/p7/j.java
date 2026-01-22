package p7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class j extends i {
    public static final <T> boolean i(T[] tArr, T t9) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        return o(tArr, t9) >= 0;
    }

    public static <T> List<T> j(T[] tArr) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        return (List) k(tArr, new ArrayList());
    }

    public static final <C extends Collection<? super T>, T> C k(T[] tArr, C destination) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        kotlin.jvm.internal.k.e(destination, "destination");
        for (T t9 : tArr) {
            if (t9 != null) {
                destination.add(t9);
            }
        }
        return destination;
    }

    public static <T> T l(T[] tArr) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        if (tArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return tArr[0];
    }

    public static final <T> int m(T[] tArr) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        return tArr.length - 1;
    }

    public static <T> T n(T[] tArr, int i10) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        if (i10 < 0 || i10 > m(tArr)) {
            return null;
        }
        return tArr[i10];
    }

    public static final <T> int o(T[] tArr, T t9) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        int i10 = 0;
        if (t9 == null) {
            int length = tArr.length;
            while (i10 < length) {
                if (tArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i10 < length2) {
            if (kotlin.jvm.internal.k.a(t9, tArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static char p(char[] cArr) {
        kotlin.jvm.internal.k.e(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            if (length == 1) {
                return cArr[0];
            }
            throw new IllegalArgumentException("Array has more than one element.");
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static <T> T q(T[] tArr) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static <T> List<T> r(T[] tArr) {
        List<T> d10;
        List<T> b10;
        kotlin.jvm.internal.k.e(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            d10 = n.d();
            return d10;
        } else if (length != 1) {
            return s(tArr);
        } else {
            b10 = m.b(tArr[0]);
            return b10;
        }
    }

    public static final <T> List<T> s(T[] tArr) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        return new ArrayList(n.c(tArr));
    }
}
