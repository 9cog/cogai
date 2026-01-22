package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.v2;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class t2 {

    /* renamed from: a  reason: collision with root package name */
    public static final t0.a<Long> f2087a = t0.a.a("camera2.streamSpec.streamUseCase", Long.TYPE);

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Long, Set<v2.b>> f2088b;

    /* renamed from: c  reason: collision with root package name */
    private static final Map<Long, Set<v2.b>> f2089c;

    static {
        HashMap hashMap = new HashMap();
        f2088b = hashMap;
        HashMap hashMap2 = new HashMap();
        f2089c = hashMap2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            v2.b bVar = v2.b.PREVIEW;
            hashSet.add(bVar);
            hashMap.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(bVar);
            hashSet2.add(v2.b.IMAGE_ANALYSIS);
            hashMap.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            v2.b bVar2 = v2.b.IMAGE_CAPTURE;
            hashSet3.add(bVar2);
            hashMap.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            v2.b bVar3 = v2.b.VIDEO_CAPTURE;
            hashSet4.add(bVar3);
            hashMap.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(bVar);
            hashSet5.add(bVar2);
            hashSet5.add(bVar3);
            hashMap2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(bVar);
            hashSet6.add(bVar3);
            hashMap2.put(3L, hashSet6);
        }
    }

    public static boolean a(Map<Integer, androidx.camera.core.impl.a> map, Map<Integer, androidx.camera.core.impl.u2<?>> map2, List<androidx.camera.core.impl.m2> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            long f10 = list.get(i10).f();
            if (map.containsKey(Integer.valueOf(i10))) {
                androidx.camera.core.impl.a aVar = map.get(Integer.valueOf(i10));
                if (!g(aVar.b().size() == 1 ? aVar.b().get(0) : v2.b.STREAM_SHARING, f10, aVar.b())) {
                    return false;
                }
            } else if (!map2.containsKey(Integer.valueOf(i10))) {
                throw new AssertionError("SurfaceConfig does not map to any use case");
            } else {
                androidx.camera.core.impl.u2<?> u2Var = map2.get(Integer.valueOf(i10));
                if (!g(u2Var.D(), f10, u2Var.D() == v2.b.STREAM_SHARING ? ((j0.f) u2Var).R() : Collections.emptyList())) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean b(Set<Long> set, Set<Long> set2) {
        for (Long l10 : set2) {
            if (!set.contains(l10)) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(androidx.camera.camera2.internal.compat.f0 f0Var, List<androidx.camera.core.impl.m2> list) {
        long[] jArr;
        if (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) f0Var.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (long j10 : jArr) {
            hashSet.add(Long.valueOf(j10));
        }
        for (androidx.camera.core.impl.m2 m2Var : list) {
            if (!hashSet.contains(Long.valueOf(m2Var.f()))) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(List<androidx.camera.core.impl.a> list, List<androidx.camera.core.impl.u2<?>> list2) {
        for (androidx.camera.core.impl.a aVar : list) {
            if (j(aVar.e(), aVar.b().get(0))) {
                return true;
            }
        }
        for (androidx.camera.core.impl.u2<?> u2Var : list2) {
            if (j(u2Var, u2Var.D())) {
                return true;
            }
        }
        return false;
    }

    public static r.a e(androidx.camera.core.impl.u2<?> u2Var) {
        androidx.camera.core.impl.u1 V = androidx.camera.core.impl.u1.V();
        t0.a<?> aVar = r.a.I;
        if (u2Var.b(aVar)) {
            V.v(aVar, (Long) u2Var.a(aVar));
        }
        t0.a<?> aVar2 = androidx.camera.core.impl.u2.f2413y;
        if (u2Var.b(aVar2)) {
            V.v(aVar2, (Boolean) u2Var.a(aVar2));
        }
        t0.a<?> aVar3 = androidx.camera.core.impl.j1.H;
        if (u2Var.b(aVar3)) {
            V.v(aVar3, (Integer) u2Var.a(aVar3));
        }
        t0.a<?> aVar4 = androidx.camera.core.impl.l1.f2347f;
        if (u2Var.b(aVar4)) {
            V.v(aVar4, (Integer) u2Var.a(aVar4));
        }
        return new r.a(V);
    }

    private static androidx.camera.core.impl.t0 f(androidx.camera.core.impl.t0 t0Var, long j10) {
        t0.a<Long> aVar = f2087a;
        if (t0Var.b(aVar) && ((Long) t0Var.a(aVar)).longValue() == j10) {
            return null;
        }
        androidx.camera.core.impl.u1 W = androidx.camera.core.impl.u1.W(t0Var);
        W.v(aVar, Long.valueOf(j10));
        return new r.a(W);
    }

    private static boolean g(v2.b bVar, long j10, List<v2.b> list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (bVar != v2.b.STREAM_SHARING) {
            Map<Long, Set<v2.b>> map = f2088b;
            return map.containsKey(Long.valueOf(j10)) && map.get(Long.valueOf(j10)).contains(bVar);
        }
        Map<Long, Set<v2.b>> map2 = f2089c;
        if (map2.containsKey(Long.valueOf(j10))) {
            Set<v2.b> set = map2.get(Long.valueOf(j10));
            if (list.size() != set.size()) {
                return false;
            }
            for (v2.b bVar2 : list) {
                if (!set.contains(bVar2)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean h(androidx.camera.camera2.internal.compat.f0 f0Var) {
        long[] jArr;
        return (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) f0Var.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
        if (r9 != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
        o();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        if (r9 != false) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean i(List<androidx.camera.core.impl.a> list, List<androidx.camera.core.impl.u2<?>> list2, Set<Long> set) {
        boolean z9;
        boolean z10;
        HashSet hashSet = new HashSet();
        Iterator<androidx.camera.core.impl.a> it = list.iterator();
        if (it.hasNext()) {
            androidx.camera.core.impl.a next = it.next();
            androidx.camera.core.impl.t0 e10 = next.e();
            t0.a<Long> aVar = r.a.I;
            if (!e10.b(aVar) || ((Long) next.e().a(aVar)).longValue() == 0) {
                z9 = false;
                z10 = true;
                for (androidx.camera.core.impl.u2<?> u2Var : list2) {
                    t0.a<?> aVar2 = r.a.I;
                    if (u2Var.b(aVar2)) {
                        long longValue = ((Long) u2Var.a(aVar2)).longValue();
                        if (longValue != 0) {
                            if (z10) {
                                o();
                            }
                            hashSet.add(Long.valueOf(longValue));
                            z9 = true;
                        }
                    }
                }
                return !z10 && b(set, hashSet);
            }
            z9 = true;
        } else {
            z9 = false;
        }
        z10 = false;
        while (r10.hasNext()) {
        }
        if (z10) {
            return false;
        }
    }

    private static boolean j(androidx.camera.core.impl.t0 t0Var, v2.b bVar) {
        if (((Boolean) t0Var.d(androidx.camera.core.impl.u2.f2413y, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        t0.a<Integer> aVar = androidx.camera.core.impl.j1.H;
        return t0Var.b(aVar) && k3.b(bVar, ((Integer) t0Var.a(aVar)).intValue()) == 5;
    }

    public static boolean k(androidx.camera.camera2.internal.compat.f0 f0Var, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.u2<?>, androidx.camera.core.impl.k2> map, Map<androidx.camera.core.impl.a, androidx.camera.core.impl.k2> map2) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        ArrayList<androidx.camera.core.impl.u2> arrayList = new ArrayList(map.keySet());
        for (androidx.camera.core.impl.a aVar : list) {
            w0.h.k(aVar.e());
        }
        for (androidx.camera.core.impl.u2 u2Var : arrayList) {
            w0.h.k(((androidx.camera.core.impl.k2) w0.h.k(map.get(u2Var))).d());
        }
        long[] jArr = (long[]) f0Var.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
        if (jArr != null && jArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (long j10 : jArr) {
                hashSet.add(Long.valueOf(j10));
            }
            if (i(list, arrayList, hashSet)) {
                for (androidx.camera.core.impl.a aVar2 : list) {
                    androidx.camera.core.impl.t0 e10 = aVar2.e();
                    androidx.camera.core.impl.t0 f10 = f(e10, ((Long) e10.a(r.a.I)).longValue());
                    if (f10 != null) {
                        map2.put(aVar2, aVar2.i(f10));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    androidx.camera.core.impl.u2<?> u2Var2 = (androidx.camera.core.impl.u2) it.next();
                    androidx.camera.core.impl.k2 k2Var = map.get(u2Var2);
                    androidx.camera.core.impl.t0 d10 = k2Var.d();
                    androidx.camera.core.impl.t0 f11 = f(d10, ((Long) d10.a(r.a.I)).longValue());
                    if (f11 != null) {
                        map.put(u2Var2, k2Var.f().d(f11).a());
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void l(Map<androidx.camera.core.impl.u2<?>, androidx.camera.core.impl.k2> map, Map<androidx.camera.core.impl.a, androidx.camera.core.impl.k2> map2, Map<Integer, androidx.camera.core.impl.a> map3, Map<Integer, androidx.camera.core.impl.u2<?>> map4, List<androidx.camera.core.impl.m2> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            long f10 = list.get(i10).f();
            if (map3.containsKey(Integer.valueOf(i10))) {
                androidx.camera.core.impl.a aVar = map3.get(Integer.valueOf(i10));
                androidx.camera.core.impl.t0 f11 = f(aVar.e(), f10);
                if (f11 != null) {
                    map2.put(aVar, aVar.i(f11));
                }
            } else if (!map4.containsKey(Integer.valueOf(i10))) {
                throw new AssertionError("SurfaceConfig does not map to any use case");
            } else {
                androidx.camera.core.impl.u2<?> u2Var = map4.get(Integer.valueOf(i10));
                androidx.camera.core.impl.k2 k2Var = map.get(u2Var);
                androidx.camera.core.impl.t0 f12 = f(k2Var.d(), f10);
                if (f12 != null) {
                    map.put(u2Var, k2Var.f().d(f12).a());
                }
            }
        }
    }

    public static void m(Collection<androidx.camera.core.impl.h2> collection, Collection<androidx.camera.core.impl.u2<?>> collection2, Map<androidx.camera.core.impl.x0, Long> map) {
        boolean z9;
        ArrayList arrayList = new ArrayList(collection2);
        Iterator<androidx.camera.core.impl.h2> it = collection.iterator();
        while (true) {
            z9 = true;
            if (!it.hasNext()) {
                z9 = false;
                break;
            }
            androidx.camera.core.impl.h2 next = it.next();
            androidx.camera.core.impl.t0 d10 = next.d();
            t0.a<Long> aVar = f2087a;
            if (!d10.b(aVar) || next.k().size() == 1) {
                if (next.d().b(aVar)) {
                    break;
                }
            } else {
                x.r0.c("Camera2CameraImpl", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(next.k().size())));
                return;
            }
        }
        if (z9) {
            int i10 = 0;
            for (androidx.camera.core.impl.h2 h2Var : collection) {
                if (((androidx.camera.core.impl.u2) arrayList.get(i10)).D() == v2.b.METERING_REPEATING) {
                    map.put(h2Var.k().get(0), 1L);
                } else {
                    androidx.camera.core.impl.t0 d11 = h2Var.d();
                    t0.a<Long> aVar2 = f2087a;
                    if (d11.b(aVar2)) {
                        map.put(h2Var.k().get(0), (Long) h2Var.d().a(aVar2));
                    }
                }
                i10++;
            }
        }
    }

    public static boolean n(v2.b bVar) {
        return bVar.a() == 0 && bVar.b() == 8;
    }

    private static void o() {
        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
    }
}
