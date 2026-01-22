package androidx.camera.core.impl;

import android.content.Context;
import android.util.Pair;
import android.util.Size;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public interface c0 {

    /* loaded from: classes.dex */
    public interface a {
        c0 a(Context context, Object obj, Set<String> set);
    }

    Pair<Map<u2<?>, k2>, Map<androidx.camera.core.impl.a, k2>> a(int i10, String str, List<androidx.camera.core.impl.a> list, Map<u2<?>, List<Size>> map);

    m2 b(int i10, String str, int i11, Size size);
}
