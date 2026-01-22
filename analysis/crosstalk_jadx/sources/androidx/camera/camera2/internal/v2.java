package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.k2;
import androidx.camera.core.impl.m2;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
final class v2 {

    /* renamed from: g  reason: collision with root package name */
    private final String f2124g;

    /* renamed from: h  reason: collision with root package name */
    private final d f2125h;

    /* renamed from: i  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.f0 f2126i;

    /* renamed from: j  reason: collision with root package name */
    private final u.f f2127j;

    /* renamed from: k  reason: collision with root package name */
    private final int f2128k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f2129l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f2130m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f2131n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f2132o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f2133p;

    /* renamed from: q  reason: collision with root package name */
    androidx.camera.core.impl.n2 f2134q;

    /* renamed from: s  reason: collision with root package name */
    private final b2 f2136s;

    /* renamed from: v  reason: collision with root package name */
    private final c2 f2139v;

    /* renamed from: a  reason: collision with root package name */
    private final List<androidx.camera.core.impl.l2> f2118a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<androidx.camera.core.impl.l2> f2119b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final List<androidx.camera.core.impl.l2> f2120c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final Map<b, List<androidx.camera.core.impl.l2>> f2121d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final List<androidx.camera.core.impl.l2> f2122e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final List<androidx.camera.core.impl.l2> f2123f = new ArrayList();

    /* renamed from: r  reason: collision with root package name */
    List<Integer> f2135r = new ArrayList();

    /* renamed from: t  reason: collision with root package name */
    private final u.s f2137t = new u.s();

    /* renamed from: u  reason: collision with root package name */
    private final u.p f2138u = new u.p();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i10) {
            Size[] highResolutionOutputSizes;
            highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(i10);
            return highResolutionOutputSizes;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class b {
        static b c(int i10, int i11) {
            return new c(i10, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int a();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public v2(Context context, String str, androidx.camera.camera2.internal.compat.x0 x0Var, d dVar) {
        this.f2129l = false;
        this.f2130m = false;
        this.f2131n = false;
        this.f2132o = false;
        this.f2133p = false;
        String str2 = (String) w0.h.k(str);
        this.f2124g = str2;
        this.f2125h = (d) w0.h.k(dVar);
        this.f2127j = new u.f();
        this.f2136s = b2.c(context);
        try {
            androidx.camera.camera2.internal.compat.f0 c10 = x0Var.c(str2);
            this.f2126i = c10;
            Integer num = (Integer) c10.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.f2128k = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) c10.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 3) {
                        this.f2129l = true;
                    } else if (i10 == 6) {
                        this.f2130m = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i10 == 16) {
                        this.f2133p = true;
                    }
                }
            }
            c2 c2Var = new c2(this.f2126i);
            this.f2139v = c2Var;
            j();
            if (this.f2133p) {
                l();
            }
            boolean hasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.f2131n = hasSystemFeature;
            if (hasSystemFeature) {
                h();
            }
            if (c2Var.d()) {
                g();
            }
            boolean h10 = t2.h(this.f2126i);
            this.f2132o = h10;
            if (h10) {
                i();
            }
            k();
            b();
        } catch (androidx.camera.camera2.internal.compat.j e10) {
            throw p1.a(e10);
        }
    }

    private Pair<List<androidx.camera.core.impl.m2>, Integer> A(int i10, List<androidx.camera.core.impl.a> list, List<Size> list2, List<androidx.camera.core.impl.u2<?>> list3, List<Integer> list4, int i11, Map<Integer, androidx.camera.core.impl.a> map, Map<Integer, androidx.camera.core.impl.u2<?>> map2) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.a aVar : list) {
            arrayList.add(aVar.g());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), aVar);
            }
        }
        for (int i12 = 0; i12 < list2.size(); i12++) {
            Size size = list2.get(i12);
            androidx.camera.core.impl.u2<?> u2Var = list3.get(list4.get(i12).intValue());
            int l10 = u2Var.l();
            arrayList.add(androidx.camera.core.impl.m2.h(i10, l10, size, D(l10)));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), u2Var);
            }
            i11 = C(i11, u2Var.l(), size);
        }
        return new Pair<>(arrayList, Integer.valueOf(i11));
    }

    private Range<Integer> B(List<androidx.camera.core.impl.a> list, List<androidx.camera.core.impl.u2<?>> list2, List<Integer> list3) {
        Range<Integer> range = null;
        for (androidx.camera.core.impl.a aVar : list) {
            range = E(aVar.h(), range);
        }
        for (Integer num : list3) {
            range = E(list2.get(num.intValue()).E(null), range);
        }
        return range;
    }

    private int C(int i10, int i11, Size size) {
        return Math.min(i10, o(this.f2126i, i11, size));
    }

    private Range<Integer> E(Range<Integer> range, Range<Integer> range2) {
        if (range2 == null) {
            return range;
        }
        if (range != null) {
            try {
                return range2.intersect(range);
            } catch (IllegalArgumentException unused) {
            }
        }
        return range2;
    }

    private List<Integer> F(List<androidx.camera.core.impl.u2<?>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Integer> arrayList2 = new ArrayList();
        for (androidx.camera.core.impl.u2<?> u2Var : list) {
            int I = u2Var.I(0);
            if (!arrayList2.contains(Integer.valueOf(I))) {
                arrayList2.add(Integer.valueOf(I));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        for (Integer num : arrayList2) {
            int intValue = num.intValue();
            for (androidx.camera.core.impl.u2<?> u2Var2 : list) {
                if (intValue == u2Var2.I(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(u2Var2)));
                }
            }
        }
        return arrayList;
    }

    private boolean G(b bVar, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.u2<?>, List<Size>> map) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.a aVar : list) {
            arrayList.add(aVar.g());
        }
        androidx.camera.core.impl.utils.d dVar = new androidx.camera.core.impl.utils.d();
        for (androidx.camera.core.impl.u2<?> u2Var : map.keySet()) {
            List<Size> list2 = map.get(u2Var);
            boolean z9 = (list2 == null || list2.isEmpty()) ? false : true;
            w0.h.b(z9, "No available output size is found for " + u2Var + ".");
            int l10 = u2Var.l();
            arrayList.add(androidx.camera.core.impl.m2.h(bVar.a(), l10, (Size) Collections.min(list2, dVar), D(l10)));
        }
        return c(bVar, arrayList);
    }

    private void H() {
        this.f2136s.g();
        if (this.f2134q == null) {
            k();
            return;
        }
        this.f2134q = androidx.camera.core.impl.n2.a(this.f2134q.b(), this.f2134q.j(), this.f2136s.f(), this.f2134q.h(), this.f2134q.f(), this.f2134q.d(), this.f2134q.l());
    }

    private void J(Map<Integer, Size> map, int i10) {
        Size p10 = p(this.f2126i.b().c(), i10, true);
        if (p10 != null) {
            map.put(Integer.valueOf(i10), p10);
        }
    }

    private void K(Map<Integer, Size> map, Size size, int i10) {
        if (this.f2131n) {
            Size p10 = p(this.f2126i.b().c(), i10, false);
            Integer valueOf = Integer.valueOf(i10);
            if (p10 != null) {
                size = (Size) Collections.min(Arrays.asList(size, p10), new androidx.camera.core.impl.utils.d());
            }
            map.put(valueOf, size);
        }
    }

    private void L(Map<Integer, Size> map, int i10) {
        StreamConfigurationMap streamConfigurationMap;
        if (Build.VERSION.SDK_INT < 31 || !this.f2133p || (streamConfigurationMap = (StreamConfigurationMap) this.f2126i.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) == null) {
            return;
        }
        map.put(Integer.valueOf(i10), p(streamConfigurationMap, i10, true));
    }

    private void b() {
    }

    private static Range<Integer> d(Range<Integer> range, Range<Integer> range2, Range<Integer> range3) {
        double t9 = t(range2.intersect(range));
        double t10 = t(range3.intersect(range));
        double t11 = t10 / t(range3);
        double t12 = t9 / t(range2);
        int i10 = (t10 > t9 ? 1 : (t10 == t9 ? 0 : -1));
        if (i10 > 0) {
            if (t11 >= 0.5d || t11 >= t12) {
                return range3;
            }
        } else if (i10 == 0) {
            int i11 = (t11 > t12 ? 1 : (t11 == t12 ? 0 : -1));
            if (i11 > 0) {
                return range3;
            }
            if (i11 == 0 && range3.getLower().intValue() > range2.getLower().intValue()) {
                return range3;
            }
        } else if (t12 < 0.5d && t11 > t12) {
            return range3;
        }
        return range2;
    }

    private b e(int i10, Map<androidx.camera.core.impl.u2<?>, x.z> map) {
        int x9 = x(map);
        if (i10 == 0 || x9 != 10) {
            return b.c(i10, x9);
        }
        throw new IllegalArgumentException(String.format("Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode.", this.f2124g, androidx.camera.core.impl.i0.a(i10)));
    }

    private Map<androidx.camera.core.impl.u2<?>, List<Size>> f(Map<androidx.camera.core.impl.u2<?>, List<Size>> map, b bVar, Range<Integer> range) {
        HashMap hashMap = new HashMap();
        for (androidx.camera.core.impl.u2<?> u2Var : map.keySet()) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap2 = new HashMap();
            for (Size size : map.get(u2Var)) {
                int l10 = u2Var.l();
                m2.a c10 = androidx.camera.core.impl.m2.h(bVar.a(), l10, size, D(l10)).c();
                int o10 = range != null ? o(this.f2126i, l10, size) : Integer.MAX_VALUE;
                Set set = (Set) hashMap2.get(c10);
                if (set == null) {
                    set = new HashSet();
                    hashMap2.put(c10, set);
                }
                if (!set.contains(Integer.valueOf(o10))) {
                    arrayList.add(size);
                    set.add(Integer.valueOf(o10));
                }
            }
            hashMap.put(u2Var, arrayList);
        }
        return hashMap;
    }

    private void g() {
        this.f2122e.addAll(h2.b());
    }

    private void h() {
        this.f2120c.addAll(h2.d());
    }

    private void i() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f2123f.addAll(h2.j());
        }
    }

    private void j() {
        this.f2118a.addAll(h2.a(this.f2128k, this.f2129l, this.f2130m));
        this.f2118a.addAll(this.f2127j.a(this.f2124g, this.f2128k));
    }

    private void k() {
        this.f2134q = androidx.camera.core.impl.n2.a(g0.d.f8957c, new HashMap(), this.f2136s.f(), new HashMap(), u(), new HashMap(), new HashMap());
    }

    private void l() {
        this.f2119b.addAll(h2.k());
    }

    private List<List<Size>> m(List<List<Size>> list) {
        int i10 = 1;
        for (List<Size> list2 : list) {
            i10 *= list2.size();
        }
        if (i10 != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new ArrayList());
            }
            int size = i10 / list.get(0).size();
            int i12 = i10;
            for (int i13 = 0; i13 < list.size(); i13++) {
                List<Size> list3 = list.get(i13);
                for (int i14 = 0; i14 < i10; i14++) {
                    ((List) arrayList.get(i14)).add(list3.get((i14 % i12) / size));
                }
                if (i13 < list.size() - 1) {
                    i12 = size;
                    size /= list.get(i13 + 1).size();
                }
            }
            return arrayList;
        }
        throw new IllegalArgumentException("Failed to find supported resolutions.");
    }

    private Range<Integer> n(Range<Integer> range, int i10) {
        Range<Integer>[] rangeArr;
        if (range != null && (rangeArr = (Range[]) this.f2126i.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)) != null) {
            Range<Integer> range2 = new Range<>(Integer.valueOf(Math.min(range.getLower().intValue(), i10)), Integer.valueOf(Math.min(range.getUpper().intValue(), i10)));
            Range<Integer> range3 = androidx.camera.core.impl.k2.f2344a;
            int i11 = 0;
            for (Range<Integer> range4 : rangeArr) {
                if (i10 >= range4.getLower().intValue()) {
                    if (range3.equals(androidx.camera.core.impl.k2.f2344a)) {
                        range3 = range4;
                    }
                    if (range4.equals(range2)) {
                        return range4;
                    }
                    try {
                        int t9 = t(range4.intersect(range2));
                        if (i11 == 0) {
                            i11 = t9;
                        } else {
                            if (t9 >= i11) {
                                range3 = d(range2, range3, range4);
                                i11 = t(range2.intersect(range3));
                            }
                            range4 = range3;
                        }
                    } catch (IllegalArgumentException unused) {
                        if (i11 == 0) {
                            if (s(range4, range2) >= s(range3, range2)) {
                                if (s(range4, range2) == s(range3, range2)) {
                                    if (range4.getLower().intValue() <= range3.getUpper().intValue() && t(range4) >= t(range3)) {
                                    }
                                }
                            }
                        }
                    }
                    range3 = range4;
                }
            }
            return range3;
        }
        return androidx.camera.core.impl.k2.f2344a;
    }

    static int o(androidx.camera.camera2.internal.compat.f0 f0Var, int i10, Size size) {
        try {
            return (int) (1.0E9d / ((StreamConfigurationMap) f0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(i10, size));
        } catch (Exception unused) {
            return 0;
        }
    }

    private Size p(StreamConfigurationMap streamConfigurationMap, int i10, boolean z9) {
        Size[] a10;
        Size[] outputSizes = i10 == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i10);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        androidx.camera.core.impl.utils.d dVar = new androidx.camera.core.impl.utils.d();
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), dVar);
        Size size2 = g0.d.f8955a;
        if (Build.VERSION.SDK_INT >= 23 && z9 && (a10 = a.a(streamConfigurationMap, i10)) != null && a10.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(a10), dVar);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), dVar);
    }

    private int q(List<androidx.camera.core.impl.a> list) {
        int i10 = Integer.MAX_VALUE;
        for (androidx.camera.core.impl.a aVar : list) {
            i10 = C(i10, aVar.d(), aVar.f());
        }
        return i10;
    }

    private static int s(Range<Integer> range, Range<Integer> range2) {
        w0.h.n((range.contains((Range<Integer>) range2.getUpper()) || range.contains((Range<Integer>) range2.getLower())) ? false : true, "Ranges must not intersect");
        return range.getLower().intValue() > range2.getUpper().intValue() ? range.getLower().intValue() - range2.getUpper().intValue() : range2.getLower().intValue() - range.getUpper().intValue();
    }

    private static int t(Range<Integer> range) {
        return (range.getUpper().intValue() - range.getLower().intValue()) + 1;
    }

    private Size u() {
        try {
            int parseInt = Integer.parseInt(this.f2124g);
            CamcorderProfile a10 = this.f2125h.b(parseInt, 1) ? this.f2125h.a(parseInt, 1) : null;
            return a10 != null ? new Size(a10.videoFrameWidth, a10.videoFrameHeight) : v(parseInt);
        } catch (NumberFormatException unused) {
            return w();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Size v(int i10) {
        CamcorderProfile camcorderProfile;
        Size size = g0.d.f8958d;
        int i11 = 10;
        if (!this.f2125h.b(i10, 10)) {
            i11 = 8;
            if (!this.f2125h.b(i10, 8)) {
                i11 = 12;
                if (!this.f2125h.b(i10, 12)) {
                    i11 = 6;
                    if (!this.f2125h.b(i10, 6)) {
                        i11 = 5;
                        if (!this.f2125h.b(i10, 5)) {
                            i11 = 4;
                            if (!this.f2125h.b(i10, 4)) {
                                camcorderProfile = null;
                                return camcorderProfile == null ? new Size(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight) : size;
                            }
                        }
                    }
                }
            }
        }
        camcorderProfile = this.f2125h.a(i10, i11);
        if (camcorderProfile == null) {
        }
    }

    private Size w() {
        Size[] outputSizes = this.f2126i.b().c().getOutputSizes(MediaRecorder.class);
        if (outputSizes == null) {
            return g0.d.f8958d;
        }
        Arrays.sort(outputSizes, new androidx.camera.core.impl.utils.d(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = g0.d.f8960f;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return g0.d.f8958d;
    }

    private static int x(Map<androidx.camera.core.impl.u2<?>, x.z> map) {
        for (x.z zVar : map.values()) {
            if (zVar.a() == 10) {
                return 10;
            }
        }
        return 8;
    }

    private List<androidx.camera.core.impl.l2> z(b bVar) {
        List<androidx.camera.core.impl.l2> list;
        if (this.f2121d.containsKey(bVar)) {
            return this.f2121d.get(bVar);
        }
        List<androidx.camera.core.impl.l2> arrayList = new ArrayList<>();
        if (bVar.b() != 8) {
            if (bVar.b() == 10 && bVar.a() == 0) {
                list = this.f2122e;
                arrayList.addAll(list);
            }
            this.f2121d.put(bVar, arrayList);
            return arrayList;
        }
        int a10 = bVar.a();
        if (a10 == 1) {
            arrayList = this.f2120c;
            this.f2121d.put(bVar, arrayList);
            return arrayList;
        }
        if (a10 == 2) {
            arrayList.addAll(this.f2119b);
        }
        list = this.f2118a;
        arrayList.addAll(list);
        this.f2121d.put(bVar, arrayList);
        return arrayList;
    }

    androidx.camera.core.impl.n2 D(int i10) {
        if (!this.f2135r.contains(Integer.valueOf(i10))) {
            K(this.f2134q.j(), g0.d.f8959e, i10);
            K(this.f2134q.h(), g0.d.f8961g, i10);
            J(this.f2134q.d(), i10);
            L(this.f2134q.l(), i10);
            this.f2135r.add(Integer.valueOf(i10));
        }
        return this.f2134q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.camera.core.impl.m2 I(int i10, int i11, Size size) {
        return androidx.camera.core.impl.m2.h(i10, i11, size, D(i11));
    }

    List<Size> a(List<Size> list, int i10) {
        int a10 = this.f2137t.a(this.f2124g, this.f2126i);
        Rational rational = null;
        if (a10 == 0) {
            rational = androidx.camera.core.impl.utils.a.f2415a;
        } else if (a10 == 1) {
            rational = androidx.camera.core.impl.utils.a.f2417c;
        } else if (a10 == 2) {
            Size c10 = D(RecognitionOptions.QR_CODE).c(RecognitionOptions.QR_CODE);
            rational = new Rational(c10.getWidth(), c10.getHeight());
        }
        if (rational != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Size size : list) {
                if (androidx.camera.core.impl.utils.a.a(size, rational)) {
                    arrayList.add(size);
                } else {
                    arrayList2.add(size);
                }
            }
            arrayList2.addAll(0, arrayList);
            list = arrayList2;
        }
        return this.f2138u.a(androidx.camera.core.impl.m2.e(i10), list);
    }

    boolean c(b bVar, List<androidx.camera.core.impl.m2> list) {
        boolean z9 = false;
        for (androidx.camera.core.impl.l2 l2Var : z(bVar)) {
            if (l2Var.d(list) != null) {
                z9 = true;
                continue;
            } else {
                z9 = false;
                continue;
            }
            if (z9) {
                break;
            }
        }
        return z9;
    }

    List<androidx.camera.core.impl.m2> r(b bVar, List<androidx.camera.core.impl.m2> list) {
        if (t2.n(bVar)) {
            for (androidx.camera.core.impl.l2 l2Var : this.f2123f) {
                List<androidx.camera.core.impl.m2> d10 = l2Var.d(list);
                if (d10 != null) {
                    return d10;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Pair<Map<androidx.camera.core.impl.u2<?>, androidx.camera.core.impl.k2>, Map<androidx.camera.core.impl.a, androidx.camera.core.impl.k2>> y(int i10, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.u2<?>, List<Size>> map) {
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        Range<Integer> range;
        List<Integer> list2;
        Map<androidx.camera.core.impl.u2<?>, x.z> map2;
        int i11;
        String str;
        String str2;
        HashMap hashMap4;
        List<androidx.camera.core.impl.m2> list3;
        String str3;
        String str4;
        HashMap hashMap5;
        HashMap hashMap6;
        List<Size> list4;
        List<Size> list5;
        HashMap hashMap7;
        int i12;
        int i13;
        String str5;
        H();
        ArrayList arrayList = new ArrayList(map.keySet());
        List<Integer> F = F(arrayList);
        Map<androidx.camera.core.impl.u2<?>, x.z> g10 = this.f2139v.g(list, arrayList, F);
        b e10 = e(i10, g10);
        boolean G = G(e10, list, map);
        String str6 = ".  May be attempting to bind too many use cases. Existing surfaces: ";
        String str7 = " New configs: ";
        String str8 = "No supported surface combination is found for camera device - Id : ";
        if (!G) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f2124g + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + arrayList);
        }
        Range<Integer> B = B(list, arrayList, F);
        Map<androidx.camera.core.impl.u2<?>, List<Size>> f10 = f(map, e10, B);
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : F) {
            androidx.camera.core.impl.u2<?> u2Var = arrayList.get(num.intValue());
            arrayList2.add(a(f10.get(u2Var), u2Var.l()));
        }
        List<List<Size>> m10 = m(arrayList2);
        HashMap hashMap8 = new HashMap();
        HashMap hashMap9 = new HashMap();
        HashMap hashMap10 = new HashMap();
        HashMap hashMap11 = new HashMap();
        boolean d10 = t2.d(list, arrayList);
        int q10 = q(list);
        HashMap hashMap12 = hashMap11;
        if (!this.f2132o || d10) {
            hashMap = hashMap10;
            hashMap2 = hashMap9;
            hashMap3 = hashMap8;
            range = B;
            list2 = F;
            map2 = g10;
            i11 = q10;
            str = "No supported surface combination is found for camera device - Id : ";
            str2 = " New configs: ";
            hashMap4 = hashMap12;
            list3 = null;
        } else {
            Iterator<List<Size>> it = m10.iterator();
            List<androidx.camera.core.impl.m2> list6 = null;
            while (true) {
                if (!it.hasNext()) {
                    hashMap2 = hashMap9;
                    hashMap3 = hashMap8;
                    range = B;
                    list2 = F;
                    map2 = g10;
                    i11 = q10;
                    str = str8;
                    str2 = str7;
                    str5 = str6;
                    hashMap4 = hashMap12;
                    hashMap = hashMap10;
                    break;
                }
                HashMap hashMap13 = hashMap12;
                HashMap hashMap14 = hashMap10;
                hashMap2 = hashMap9;
                hashMap3 = hashMap8;
                map2 = g10;
                Range<Integer> range2 = B;
                List<Integer> list7 = F;
                range = range2;
                str = str8;
                int i14 = q10;
                i11 = q10;
                str2 = str7;
                list2 = F;
                str5 = str6;
                list6 = r(e10, (List) A(i10, list, it.next(), arrayList, list7, i14, hashMap14, hashMap13).first);
                hashMap = hashMap14;
                hashMap4 = hashMap13;
                if (list6 != null && !t2.a(hashMap, hashMap4, list6)) {
                    list6 = null;
                }
                if (list6 != null) {
                    if (t2.c(this.f2126i, list6)) {
                        break;
                    }
                    list6 = null;
                }
                hashMap.clear();
                hashMap4.clear();
                hashMap12 = hashMap4;
                hashMap10 = hashMap;
                str6 = str5;
                str8 = str;
                str7 = str2;
                g10 = map2;
                hashMap9 = hashMap2;
                hashMap8 = hashMap3;
                B = range;
                q10 = i11;
                F = list2;
            }
            if (list6 == null && !G) {
                throw new IllegalArgumentException(str + this.f2124g + str5 + list + str2 + arrayList);
            }
            list3 = list6;
        }
        Iterator<List<Size>> it2 = m10.iterator();
        boolean z9 = false;
        List<Size> list8 = null;
        List<Size> list9 = null;
        int i15 = Integer.MAX_VALUE;
        int i16 = Integer.MAX_VALUE;
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            if (!it2.hasNext()) {
                str3 = str;
                str4 = str2;
                hashMap5 = hashMap4;
                hashMap6 = hashMap;
                list4 = list8;
                list5 = list9;
                break;
            }
            List<Size> next = it2.next();
            int i17 = i15;
            int i18 = i16;
            str4 = str2;
            hashMap5 = hashMap4;
            str3 = str;
            hashMap6 = hashMap;
            Pair<List<androidx.camera.core.impl.m2>, Integer> A = A(i10, list, next, arrayList, list2, i11, null, null);
            List<androidx.camera.core.impl.m2> list10 = (List) A.first;
            i16 = ((Integer) A.second).intValue();
            int i19 = i11;
            boolean z12 = range == null || i19 <= i16 || i16 >= range.getLower().intValue();
            if (z10 || !c(e10, list10)) {
                i12 = i18;
                i13 = Integer.MAX_VALUE;
            } else {
                i12 = i18;
                i13 = Integer.MAX_VALUE;
                if (i12 == Integer.MAX_VALUE || i12 < i16) {
                    i12 = i16;
                    list8 = next;
                }
                if (z12) {
                    if (z11) {
                        list5 = list9;
                        list4 = next;
                        i15 = i17;
                        break;
                    }
                    i12 = i16;
                    list8 = next;
                    z10 = true;
                }
            }
            if (list3 == null || z11 || r(e10, list10) == null) {
                i15 = i17;
            } else {
                if (i17 != i13 && i17 >= i16) {
                    i15 = i17;
                } else {
                    i15 = i16;
                    list9 = next;
                }
                if (z12) {
                    i15 = i16;
                    if (z10) {
                        i16 = i12;
                        list4 = list8;
                        list5 = next;
                        break;
                    }
                    list9 = next;
                    z11 = true;
                } else {
                    continue;
                }
            }
            i11 = i19;
            i16 = i12;
            hashMap = hashMap6;
            hashMap4 = hashMap5;
            str = str3;
            str2 = str4;
        }
        if (list4 == null) {
            throw new IllegalArgumentException(str3 + this.f2124g + " and Hardware level: " + this.f2128k + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + str4 + arrayList);
        }
        Range<Integer> n10 = range != null ? n(range, i16) : null;
        Iterator<androidx.camera.core.impl.u2<?>> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            androidx.camera.core.impl.u2<?> next2 = it3.next();
            List<Integer> list11 = list2;
            Map<androidx.camera.core.impl.u2<?>, x.z> map3 = map2;
            Iterator<androidx.camera.core.impl.u2<?>> it4 = it3;
            k2.a d11 = androidx.camera.core.impl.k2.a(list4.get(list11.indexOf(Integer.valueOf(arrayList.indexOf(next2))))).b((x.z) w0.h.k(map3.get(next2))).d(t2.e(next2));
            if (n10 != null) {
                d11.c(n10);
            }
            hashMap2.put(next2, d11.a());
            it3 = it4;
            list2 = list11;
            map2 = map3;
        }
        HashMap hashMap15 = hashMap2;
        if (list3 != null && i16 == i15 && list4.size() == list5.size()) {
            int i20 = 0;
            while (true) {
                if (i20 >= list4.size()) {
                    break;
                } else if (!list4.get(i20).equals(list5.get(i20))) {
                    z9 = true;
                    break;
                } else {
                    i20++;
                }
            }
            if (!z9) {
                hashMap7 = hashMap3;
                if (!t2.k(this.f2126i, list, hashMap15, hashMap7)) {
                    t2.l(hashMap15, hashMap7, hashMap6, hashMap5, list3);
                }
                return new Pair<>(hashMap15, hashMap7);
            }
        }
        hashMap7 = hashMap3;
        return new Pair<>(hashMap15, hashMap7);
    }
}
