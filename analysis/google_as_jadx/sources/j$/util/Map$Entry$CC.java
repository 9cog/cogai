package j$.util;

import java.util.Map;
/* renamed from: j$.util.Map$Entry$-CC  reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class Map$Entry$CC {
    public static <K, V> java.util.Comparator<Map.Entry<K, V>> comparingByValue(java.util.Comparator<? super V> comparator) {
        Objects.requireNonNull(comparator);
        return new C0049b(4, comparator);
    }
}
