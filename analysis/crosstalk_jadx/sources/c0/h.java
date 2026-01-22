package c0;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.f0;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.utils.a;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import x.r0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private final f0 f5800a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5801b;

    /* renamed from: c  reason: collision with root package name */
    private final int f5802c;

    /* renamed from: d  reason: collision with root package name */
    private final Rational f5803d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f5804e;

    /* renamed from: f  reason: collision with root package name */
    private final i f5805f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(f0 f0Var, Size size) {
        this.f5800a = f0Var;
        this.f5801b = f0Var.a();
        this.f5802c = f0Var.f();
        Rational h10 = size != null ? h(size) : i(f0Var);
        this.f5803d = h10;
        boolean z9 = true;
        if (h10 != null && h10.getNumerator() < h10.getDenominator()) {
            z9 = false;
        }
        this.f5804e = z9;
        this.f5805f = new i(f0Var, h10);
    }

    private LinkedHashMap<Rational, List<Size>> a(List<Size> list, i0.a aVar) {
        return b(o(list), aVar);
    }

    private LinkedHashMap<Rational, List<Size>> b(Map<Rational, List<Size>> map, i0.a aVar) {
        Rational n10 = n(aVar.b(), this.f5804e);
        if (aVar.a() == 0) {
            Rational n11 = n(aVar.b(), this.f5804e);
            Iterator it = new ArrayList(map.keySet()).iterator();
            while (it.hasNext()) {
                Rational rational = (Rational) it.next();
                if (!rational.equals(n11)) {
                    map.remove(rational);
                }
            }
        }
        ArrayList<Rational> arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList, new a.C0020a(n10, this.f5803d));
        LinkedHashMap<Rational, List<Size>> linkedHashMap = new LinkedHashMap<>();
        for (Rational rational2 : arrayList) {
            linkedHashMap.put(rational2, map.get(rational2));
        }
        return linkedHashMap;
    }

    private List<Size> c(List<Size> list, i0.c cVar, int i10) {
        if (cVar.a() == 1) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            arrayList.addAll(this.f5800a.g(i10));
            Collections.sort(arrayList, new androidx.camera.core.impl.utils.d(true));
            return arrayList;
        }
        return list;
    }

    private static void d(LinkedHashMap<Rational, List<Size>> linkedHashMap, Size size) {
        int a10 = g0.d.a(size);
        for (Rational rational : linkedHashMap.keySet()) {
            List<Size> list = linkedHashMap.get(rational);
            ArrayList arrayList = new ArrayList();
            for (Size size2 : list) {
                if (g0.d.a(size2) <= a10) {
                    arrayList.add(size2);
                }
            }
            list.clear();
            list.addAll(arrayList);
        }
    }

    private List<Size> e(List<Size> list, i0.b bVar, int i10) {
        if (bVar == null) {
            return list;
        }
        List<Size> a10 = bVar.a(new ArrayList(list), androidx.camera.core.impl.utils.c.a(androidx.camera.core.impl.utils.c.b(i10), this.f5801b, this.f5802c == 1));
        if (list.containsAll(a10)) {
            return a10;
        }
        throw new IllegalArgumentException("The returned sizes list of the resolution filter must be a subset of the provided sizes list.");
    }

    private static void f(LinkedHashMap<Rational, List<Size>> linkedHashMap, i0.d dVar) {
        if (dVar == null) {
            return;
        }
        for (Rational rational : linkedHashMap.keySet()) {
            g(linkedHashMap.get(rational), dVar);
        }
    }

    private static void g(List<Size> list, i0.d dVar) {
        if (list.isEmpty()) {
            return;
        }
        Integer valueOf = Integer.valueOf(dVar.b());
        if (dVar.equals(i0.d.f9662c)) {
            return;
        }
        Size a10 = dVar.a();
        int intValue = valueOf.intValue();
        if (intValue == 0) {
            s(list, a10);
        } else if (intValue == 1) {
            q(list, a10, true);
        } else if (intValue == 2) {
            q(list, a10, false);
        } else if (intValue == 3) {
            r(list, a10, true);
        } else if (intValue != 4) {
        } else {
            r(list, a10, false);
        }
    }

    private Rational h(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    private Rational i(f0 f0Var) {
        List<Size> k10 = f0Var.k(RecognitionOptions.QR_CODE);
        if (k10.isEmpty()) {
            return null;
        }
        Size size = (Size) Collections.max(k10, new androidx.camera.core.impl.utils.d());
        return new Rational(size.getWidth(), size.getHeight());
    }

    private List<Size> j(int i10, n1 n1Var) {
        Size[] sizeArr;
        List<Pair<Integer, Size[]>> h10 = n1Var.h(null);
        if (h10 != null) {
            for (Pair<Integer, Size[]> pair : h10) {
                if (((Integer) pair.first).intValue() == i10) {
                    sizeArr = (Size[]) pair.second;
                    break;
                }
            }
        }
        sizeArr = null;
        if (sizeArr == null) {
            return null;
        }
        return Arrays.asList(sizeArr);
    }

    private List<Size> k(u2<?> u2Var) {
        int l10 = u2Var.l();
        List<Size> j10 = j(l10, (n1) u2Var);
        if (j10 == null) {
            j10 = this.f5800a.k(l10);
        }
        ArrayList arrayList = new ArrayList(j10);
        Collections.sort(arrayList, new androidx.camera.core.impl.utils.d(true));
        if (arrayList.isEmpty()) {
            r0.k("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + l10 + ".");
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<Rational> l(List<Size> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(androidx.camera.core.impl.utils.a.f2415a);
        arrayList.add(androidx.camera.core.impl.utils.a.f2417c);
        for (Size size : list) {
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList.contains(rational)) {
                boolean z9 = false;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (androidx.camera.core.impl.utils.a.a(size, (Rational) it.next())) {
                            z9 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (!z9) {
                    arrayList.add(rational);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Rational n(int i10, boolean z9) {
        if (i10 != -1) {
            if (i10 == 0) {
                return z9 ? androidx.camera.core.impl.utils.a.f2415a : androidx.camera.core.impl.utils.a.f2416b;
            } else if (i10 == 1) {
                return z9 ? androidx.camera.core.impl.utils.a.f2417c : androidx.camera.core.impl.utils.a.f2418d;
            } else {
                r0.c("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i10);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<Rational, List<Size>> o(List<Size> list) {
        HashMap hashMap = new HashMap();
        for (Rational rational : l(list)) {
            hashMap.put(rational, new ArrayList());
        }
        for (Size size : list) {
            for (Rational rational2 : hashMap.keySet()) {
                if (androidx.camera.core.impl.utils.a.a(size, rational2)) {
                    ((List) hashMap.get(rational2)).add(size);
                }
            }
        }
        return hashMap;
    }

    private List<Size> p(u2<?> u2Var) {
        i0.c i10 = ((n1) u2Var).i();
        List<Size> k10 = k(u2Var);
        if (!u2Var.m(false)) {
            k10 = c(k10, i10, u2Var.l());
        }
        LinkedHashMap<Rational, List<Size>> a10 = a(k10, i10.b());
        n1 n1Var = (n1) u2Var;
        Size e10 = n1Var.e(null);
        if (e10 != null) {
            d(a10, e10);
        }
        f(a10, i10.d());
        ArrayList arrayList = new ArrayList();
        for (List<Size> list : a10.values()) {
            for (Size size : list) {
                if (!arrayList.contains(size)) {
                    arrayList.add(size);
                }
            }
        }
        return e(arrayList, i10.c(), n1Var.O(0));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void q(List<Size> list, Size size, boolean z9) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z9) {
            list.addAll(arrayList);
        }
    }

    private static void r(List<Size> list, Size size, boolean z9) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Size size2 = list.get(i10);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z9) {
            list.addAll(arrayList);
        }
    }

    private static void s(List<Size> list, Size size) {
        boolean contains = list.contains(size);
        list.clear();
        if (contains) {
            list.add(size);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Size> m(u2<?> u2Var) {
        n1 n1Var = (n1) u2Var;
        List<Size> k10 = n1Var.k(null);
        return k10 != null ? k10 : n1Var.F(null) == null ? this.f5805f.f(k(u2Var), u2Var) : p(u2Var);
    }
}
