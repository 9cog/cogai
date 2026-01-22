package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
/* loaded from: classes.dex */
final class c2 {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.f0 f1643a;

    /* renamed from: b  reason: collision with root package name */
    private final s.b f1644b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f1645c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a {
        static x.z a(androidx.camera.camera2.internal.compat.f0 f0Var) {
            Long l10 = (Long) f0Var.a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
            if (l10 != null) {
                return s.a.b(l10.longValue());
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c2(androidx.camera.camera2.internal.compat.f0 f0Var) {
        this.f1643a = f0Var;
        this.f1644b = s.b.a(f0Var);
        int[] iArr = (int[]) f0Var.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z9 = false;
        if (iArr != null) {
            int length = iArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                } else if (iArr[i10] == 18) {
                    z9 = true;
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.f1645c = z9;
    }

    private static boolean a(x.z zVar, x.z zVar2) {
        w0.h.n(zVar2.e(), "Fully specified range is not actually fully specified.");
        if (zVar.b() == 2 && zVar2.b() == 1) {
            return false;
        }
        if (zVar.b() == 2 || zVar.b() == 0 || zVar.b() == zVar2.b()) {
            return zVar.a() == 0 || zVar.a() == zVar2.a();
        }
        return false;
    }

    private static boolean b(x.z zVar, x.z zVar2, Set<x.z> set) {
        if (set.contains(zVar2)) {
            return a(zVar, zVar2);
        }
        x.r0.a("DynamicRangeResolver", String.format("Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  %s\nCandidate dynamic range:\n  %s", zVar, zVar2));
        return false;
    }

    private static x.z c(x.z zVar, Collection<x.z> collection, Set<x.z> set) {
        if (zVar.b() == 1) {
            return null;
        }
        for (x.z zVar2 : collection) {
            w0.h.l(zVar2, "Fully specified DynamicRange cannot be null.");
            int b10 = zVar2.b();
            w0.h.n(zVar2.e(), "Fully specified DynamicRange must have fully defined encoding.");
            if (b10 != 1 && b(zVar, zVar2, set)) {
                return zVar2;
            }
        }
        return null;
    }

    private static boolean e(x.z zVar) {
        return Objects.equals(zVar, x.z.f16055c);
    }

    private static boolean f(x.z zVar) {
        return zVar.b() == 2 || (zVar.b() != 0 && zVar.a() == 0) || (zVar.b() == 0 && zVar.a() != 0);
    }

    private x.z h(x.z zVar, Set<x.z> set, Set<x.z> set2, Set<x.z> set3, String str) {
        String format;
        x.z zVar2;
        if (zVar.e()) {
            if (set.contains(zVar)) {
                return zVar;
            }
            return null;
        }
        int b10 = zVar.b();
        int a10 = zVar.a();
        if (b10 == 1 && a10 == 0) {
            x.z zVar3 = x.z.f16056d;
            if (set.contains(zVar3)) {
                return zVar3;
            }
            return null;
        }
        x.z c10 = c(zVar, set2, set);
        if (c10 != null) {
            format = String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", str, zVar, c10);
        } else {
            c10 = c(zVar, set3, set);
            if (c10 != null) {
                format = String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", str, zVar, c10);
            } else {
                c10 = x.z.f16056d;
                if (!b(zVar, c10, set)) {
                    if (b10 == 2 && (a10 == 10 || a10 == 0)) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        if (Build.VERSION.SDK_INT >= 33) {
                            zVar2 = a.a(this.f1643a);
                            if (zVar2 != null) {
                                linkedHashSet.add(zVar2);
                            }
                        } else {
                            zVar2 = null;
                        }
                        linkedHashSet.add(x.z.f16058f);
                        c10 = c(zVar, linkedHashSet, set);
                        if (c10 != null) {
                            Object[] objArr = new Object[4];
                            objArr[0] = str;
                            objArr[1] = c10.equals(zVar2) ? "recommended" : "required";
                            objArr[2] = zVar;
                            objArr[3] = c10;
                            format = String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", objArr);
                        }
                    }
                    Iterator<x.z> it = set.iterator();
                    while (it.hasNext()) {
                        c10 = it.next();
                        w0.h.n(c10.e(), "Candidate dynamic range must be fully specified.");
                        if (!c10.equals(x.z.f16056d) && a(zVar, c10)) {
                            format = String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", str, zVar, c10);
                        }
                    }
                    return null;
                }
                format = String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", str, zVar, c10);
            }
        }
        x.r0.a("DynamicRangeResolver", format);
        return c10;
    }

    private x.z i(Set<x.z> set, Set<x.z> set2, Set<x.z> set3, androidx.camera.core.impl.u2<?> u2Var, Set<x.z> set4) {
        x.z g10 = u2Var.g();
        x.z h10 = h(g10, set4, set2, set3, u2Var.G());
        if (h10 != null) {
            j(set4, h10, this.f1644b);
            return h10;
        }
        throw new IllegalArgumentException(String.format("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", u2Var.G(), g10, TextUtils.join("\n  ", set), TextUtils.join("\n  ", set4)));
    }

    private static void j(Set<x.z> set, x.z zVar, s.b bVar) {
        w0.h.n(!set.isEmpty(), "Cannot update already-empty constraints.");
        Set<x.z> b10 = bVar.b(zVar);
        if (b10.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(set);
        set.retainAll(b10);
        if (set.isEmpty()) {
            throw new IllegalArgumentException(String.format("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  %s\nConstraints:\n  %s\nExisting constraints:\n  %s", zVar, TextUtils.join("\n  ", b10), TextUtils.join("\n  ", hashSet)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.f1645c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<androidx.camera.core.impl.u2<?>, x.z> g(List<androidx.camera.core.impl.a> list, List<androidx.camera.core.impl.u2<?>> list2, List<Integer> list3) {
        LinkedHashSet<x.z> linkedHashSet = new LinkedHashSet();
        for (androidx.camera.core.impl.a aVar : list) {
            linkedHashSet.add(aVar.c());
        }
        Set<x.z> c10 = this.f1644b.c();
        HashSet hashSet = new HashSet(c10);
        for (x.z zVar : linkedHashSet) {
            j(hashSet, zVar, this.f1644b);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Integer num : list3) {
            androidx.camera.core.impl.u2<?> u2Var = list2.get(num.intValue());
            x.z g10 = u2Var.g();
            if (e(g10)) {
                arrayList3.add(u2Var);
            } else if (f(g10)) {
                arrayList2.add(u2Var);
            } else {
                arrayList.add(u2Var);
            }
        }
        HashMap hashMap = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList<androidx.camera.core.impl.u2<?>> arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        for (androidx.camera.core.impl.u2<?> u2Var2 : arrayList4) {
            x.z i10 = i(c10, linkedHashSet, linkedHashSet2, u2Var2, hashSet);
            hashMap.put(u2Var2, i10);
            if (!linkedHashSet.contains(i10)) {
                linkedHashSet2.add(i10);
            }
        }
        return hashMap;
    }
}
