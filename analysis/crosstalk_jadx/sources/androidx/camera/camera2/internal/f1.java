package androidx.camera.camera2.internal;

import android.content.Context;
import android.media.CamcorderProfile;
import android.util.Pair;
import android.util.Size;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class f1 implements androidx.camera.core.impl.c0 {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, v2> f1792a;

    /* renamed from: b  reason: collision with root package name */
    private final d f1793b;

    /* loaded from: classes.dex */
    class a implements d {
        a() {
        }

        @Override // androidx.camera.camera2.internal.d
        public CamcorderProfile a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        @Override // androidx.camera.camera2.internal.d
        public boolean b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    f1(Context context, d dVar, Object obj, Set<String> set) {
        this.f1792a = new HashMap();
        w0.h.k(dVar);
        this.f1793b = dVar;
        c(context, obj instanceof androidx.camera.camera2.internal.compat.x0 ? (androidx.camera.camera2.internal.compat.x0) obj : androidx.camera.camera2.internal.compat.x0.a(context), set);
    }

    public f1(Context context, Object obj, Set<String> set) {
        this(context, new a(), obj, set);
    }

    private void c(Context context, androidx.camera.camera2.internal.compat.x0 x0Var, Set<String> set) {
        w0.h.k(context);
        for (String str : set) {
            this.f1792a.put(str, new v2(context, str, x0Var, this.f1793b));
        }
    }

    @Override // androidx.camera.core.impl.c0
    public Pair<Map<androidx.camera.core.impl.u2<?>, androidx.camera.core.impl.k2>, Map<androidx.camera.core.impl.a, androidx.camera.core.impl.k2>> a(int i10, String str, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.u2<?>, List<Size>> map) {
        w0.h.b(!map.isEmpty(), "No new use cases to be bound.");
        v2 v2Var = this.f1792a.get(str);
        if (v2Var != null) {
            return v2Var.y(i10, list, map);
        }
        throw new IllegalArgumentException("No such camera id in supported combination list: " + str);
    }

    @Override // androidx.camera.core.impl.c0
    public androidx.camera.core.impl.m2 b(int i10, String str, int i11, Size size) {
        v2 v2Var = this.f1792a.get(str);
        if (v2Var != null) {
            return v2Var.I(i10, i11, size);
        }
        return null;
    }
}
