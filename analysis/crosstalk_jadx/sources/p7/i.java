package p7;

import java.util.Arrays;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i extends h {
    public static <T> List<T> c(T[] tArr) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        List<T> a10 = k.a(tArr);
        kotlin.jvm.internal.k.d(a10, "asList(this)");
        return a10;
    }

    public static final <T> T[] d(T[] tArr, T[] destination, int i10, int i11, int i12) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        kotlin.jvm.internal.k.e(destination, "destination");
        System.arraycopy(tArr, i11, destination, i10, i12 - i11);
        return destination;
    }

    public static /* synthetic */ Object[] e(Object[] objArr, Object[] objArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = objArr.length;
        }
        return d(objArr, objArr2, i10, i11, i12);
    }

    public static byte[] f(byte[] bArr, int i10, int i11) {
        kotlin.jvm.internal.k.e(bArr, "<this>");
        g.b(i11, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i10, i11);
        kotlin.jvm.internal.k.d(copyOfRange, "copyOfRange(this, fromIndex, toIndex)");
        return copyOfRange;
    }

    public static final <T> void g(T[] tArr, T t9, int i10, int i11) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        Arrays.fill(tArr, i10, i11, t9);
    }

    public static final <T> void h(T[] tArr) {
        kotlin.jvm.internal.k.e(tArr, "<this>");
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }
}
