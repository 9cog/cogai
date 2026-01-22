package androidx.camera.core.impl;

import android.util.Size;
import androidx.camera.core.impl.t0;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final /* synthetic */ class m1 {
    static {
        t0.a<Integer> aVar = n1.f2361h;
    }

    public static int a(n1 n1Var, int i10) {
        return ((Integer) n1Var.d(n1.f2363j, Integer.valueOf(i10))).intValue();
    }

    public static List b(n1 n1Var, List list) {
        List list2 = (List) n1Var.d(n1.f2370q, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    public static Size c(n1 n1Var, Size size) {
        return (Size) n1Var.d(n1.f2366m, size);
    }

    public static Size d(n1 n1Var, Size size) {
        return (Size) n1Var.d(n1.f2367n, size);
    }

    public static int e(n1 n1Var, int i10) {
        return ((Integer) n1Var.d(n1.f2364k, Integer.valueOf(i10))).intValue();
    }

    public static i0.c f(n1 n1Var) {
        return (i0.c) n1Var.a(n1.f2369p);
    }

    public static i0.c g(n1 n1Var, i0.c cVar) {
        return (i0.c) n1Var.d(n1.f2369p, cVar);
    }

    public static List h(n1 n1Var, List list) {
        return (List) n1Var.d(n1.f2368o, list);
    }

    public static int i(n1 n1Var) {
        return ((Integer) n1Var.a(n1.f2361h)).intValue();
    }

    public static Size j(n1 n1Var, Size size) {
        return (Size) n1Var.d(n1.f2365l, size);
    }

    public static int k(n1 n1Var, int i10) {
        return ((Integer) n1Var.d(n1.f2362i, Integer.valueOf(i10))).intValue();
    }

    public static boolean l(n1 n1Var) {
        return n1Var.b(n1.f2361h);
    }

    public static void m(n1 n1Var) {
        boolean H = n1Var.H();
        boolean z9 = n1Var.x(null) != null;
        if (H && z9) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (n1Var.F(null) != null) {
            if (H || z9) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }
}
