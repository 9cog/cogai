package c0;

import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.f0;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.utils.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
class i {

    /* renamed from: a  reason: collision with root package name */
    private final int f5806a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5807b;

    /* renamed from: c  reason: collision with root package name */
    private final Rational f5808c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f5809d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(f0 f0Var, Rational rational) {
        this.f5806a = f0Var.a();
        this.f5807b = f0Var.f();
        this.f5808c = rational;
        boolean z9 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z9 = false;
        }
        this.f5809d = z9;
    }

    private static Size a(Size size, int i10, int i11, int i12) {
        return (size == null || !e(i10, i11, i12)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    private static Rational b(Size size, List<Size> list) {
        if (size == null) {
            return null;
        }
        for (Rational rational : h.l(list)) {
            if (androidx.camera.core.impl.utils.a.a(size, rational)) {
                return rational;
            }
        }
        return new Rational(size.getWidth(), size.getHeight());
    }

    private Rational c(n1 n1Var, List<Size> list) {
        if (n1Var.H()) {
            return h.n(n1Var.J(), this.f5809d);
        }
        Size d10 = d(n1Var);
        if (d10 != null) {
            return b(d10, list);
        }
        return null;
    }

    private Size d(n1 n1Var) {
        return a(n1Var.x(null), n1Var.O(0), this.f5807b, this.f5806a);
    }

    private static boolean e(int i10, int i11, int i12) {
        int a10 = androidx.camera.core.impl.utils.c.a(androidx.camera.core.impl.utils.c.b(i10), i12, 1 == i11);
        return a10 == 90 || a10 == 270;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Size> f(List<Size> list, u2<?> u2Var) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList<Size> arrayList = new ArrayList(list);
        Collections.sort(arrayList, new androidx.camera.core.impl.utils.d(true));
        ArrayList arrayList2 = new ArrayList();
        n1 n1Var = (n1) u2Var;
        Size e10 = n1Var.e(null);
        Size size = (Size) arrayList.get(0);
        if (e10 == null || g0.d.a(size) < g0.d.a(e10)) {
            e10 = size;
        }
        Size d10 = d(n1Var);
        Size size2 = g0.d.f8957c;
        int a10 = g0.d.a(size2);
        if (g0.d.a(e10) < a10) {
            size2 = g0.d.f8955a;
        } else if (d10 != null && g0.d.a(d10) < a10) {
            size2 = d10;
        }
        for (Size size3 : arrayList) {
            if (g0.d.a(size3) <= g0.d.a(e10) && g0.d.a(size3) >= g0.d.a(size2) && !arrayList2.contains(size3)) {
                arrayList2.add(size3);
            }
        }
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size2 + "\nmaxSize = " + e10 + "\ninitial size list: " + arrayList);
        }
        Rational c10 = c(n1Var, arrayList2);
        if (d10 == null) {
            d10 = n1Var.s(null);
        }
        ArrayList arrayList3 = new ArrayList();
        new HashMap();
        if (c10 == null) {
            arrayList3.addAll(arrayList2);
            if (d10 != null) {
                h.q(arrayList3, d10, true);
            }
        } else {
            Map<Rational, List<Size>> o10 = h.o(arrayList2);
            if (d10 != null) {
                for (Rational rational : o10.keySet()) {
                    h.q(o10.get(rational), d10, true);
                }
            }
            ArrayList<Rational> arrayList4 = new ArrayList(o10.keySet());
            Collections.sort(arrayList4, new a.C0020a(c10, this.f5808c));
            for (Rational rational2 : arrayList4) {
                for (Size size4 : o10.get(rational2)) {
                    if (!arrayList3.contains(size4)) {
                        arrayList3.add(size4);
                    }
                }
            }
        }
        return arrayList3;
    }
}
