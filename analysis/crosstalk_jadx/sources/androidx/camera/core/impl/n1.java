package androidx.camera.core.impl;

import android.util.Pair;
import android.util.Size;
import androidx.camera.core.impl.t0;
import java.util.List;
/* loaded from: classes.dex */
public interface n1 extends d2 {

    /* renamed from: h  reason: collision with root package name */
    public static final t0.a<Integer> f2361h = t0.a.a("camerax.core.imageOutput.targetAspectRatio", x.a.class);

    /* renamed from: i  reason: collision with root package name */
    public static final t0.a<Integer> f2362i;

    /* renamed from: j  reason: collision with root package name */
    public static final t0.a<Integer> f2363j;

    /* renamed from: k  reason: collision with root package name */
    public static final t0.a<Integer> f2364k;

    /* renamed from: l  reason: collision with root package name */
    public static final t0.a<Size> f2365l;

    /* renamed from: m  reason: collision with root package name */
    public static final t0.a<Size> f2366m;

    /* renamed from: n  reason: collision with root package name */
    public static final t0.a<Size> f2367n;

    /* renamed from: o  reason: collision with root package name */
    public static final t0.a<List<Pair<Integer, Size[]>>> f2368o;

    /* renamed from: p  reason: collision with root package name */
    public static final t0.a<i0.c> f2369p;

    /* renamed from: q  reason: collision with root package name */
    public static final t0.a<List<Size>> f2370q;

    static {
        Class cls = Integer.TYPE;
        f2362i = t0.a.a("camerax.core.imageOutput.targetRotation", cls);
        f2363j = t0.a.a("camerax.core.imageOutput.appTargetRotation", cls);
        f2364k = t0.a.a("camerax.core.imageOutput.mirrorMode", cls);
        f2365l = t0.a.a("camerax.core.imageOutput.targetResolution", Size.class);
        f2366m = t0.a.a("camerax.core.imageOutput.defaultResolution", Size.class);
        f2367n = t0.a.a("camerax.core.imageOutput.maxResolution", Size.class);
        f2368o = t0.a.a("camerax.core.imageOutput.supportedResolutions", List.class);
        f2369p = t0.a.a("camerax.core.imageOutput.resolutionSelector", i0.c.class);
        f2370q = t0.a.a("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    i0.c F(i0.c cVar);

    boolean H();

    int J();

    int O(int i10);

    int P(int i10);

    Size e(Size size);

    List<Pair<Integer, Size[]>> h(List<Pair<Integer, Size[]>> list);

    i0.c i();

    List<Size> k(List<Size> list);

    Size s(Size size);

    Size x(Size size);

    int y(int i10);
}
