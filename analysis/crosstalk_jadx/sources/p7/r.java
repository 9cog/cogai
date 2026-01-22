package p7;

import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
class r extends q {
    public static final <T extends Comparable<? super T>> void j(List<T> list) {
        kotlin.jvm.internal.k.e(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }
}
