package androidx.camera.core.impl;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class o2 {

    /* renamed from: b  reason: collision with root package name */
    private static final o2 f2371b = new o2(new ArrayMap());

    /* renamed from: a  reason: collision with root package name */
    protected final Map<String, Object> f2372a;

    /* JADX INFO: Access modifiers changed from: protected */
    public o2(Map<String, Object> map) {
        this.f2372a = map;
    }

    public static o2 a(Pair<String, Object> pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new o2(arrayMap);
    }

    public static o2 b() {
        return f2371b;
    }

    public static o2 c(o2 o2Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : o2Var.e()) {
            arrayMap.put(str, o2Var.d(str));
        }
        return new o2(arrayMap);
    }

    public Object d(String str) {
        return this.f2372a.get(str);
    }

    public Set<String> e() {
        return this.f2372a.keySet();
    }

    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}
