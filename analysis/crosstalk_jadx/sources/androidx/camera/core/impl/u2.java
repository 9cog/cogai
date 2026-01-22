package androidx.camera.core.impl;

import android.util.Range;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.v2;
import androidx.camera.core.w;
/* loaded from: classes.dex */
public interface u2<T extends androidx.camera.core.w> extends c0.k<T>, c0.o, l1 {
    public static final t0.a<v2.b> A;

    /* renamed from: r  reason: collision with root package name */
    public static final t0.a<h2> f2406r = t0.a.a("camerax.core.useCase.defaultSessionConfig", h2.class);

    /* renamed from: s  reason: collision with root package name */
    public static final t0.a<q0> f2407s = t0.a.a("camerax.core.useCase.defaultCaptureConfig", q0.class);

    /* renamed from: t  reason: collision with root package name */
    public static final t0.a<h2.d> f2408t = t0.a.a("camerax.core.useCase.sessionConfigUnpacker", h2.d.class);

    /* renamed from: u  reason: collision with root package name */
    public static final t0.a<q0.b> f2409u = t0.a.a("camerax.core.useCase.captureConfigUnpacker", q0.b.class);

    /* renamed from: v  reason: collision with root package name */
    public static final t0.a<Integer> f2410v = t0.a.a("camerax.core.useCase.surfaceOccupancyPriority", Integer.TYPE);

    /* renamed from: w  reason: collision with root package name */
    public static final t0.a<x.q> f2411w = t0.a.a("camerax.core.useCase.cameraSelector", x.q.class);

    /* renamed from: x  reason: collision with root package name */
    public static final t0.a<Range<Integer>> f2412x = t0.a.a("camerax.core.useCase.targetFrameRate", Range.class);

    /* renamed from: y  reason: collision with root package name */
    public static final t0.a<Boolean> f2413y;

    /* renamed from: z  reason: collision with root package name */
    public static final t0.a<Boolean> f2414z;

    /* loaded from: classes.dex */
    public interface a<T extends androidx.camera.core.w, C extends u2<T>, B> extends x.a0<T> {
        C b();
    }

    static {
        Class cls = Boolean.TYPE;
        f2413y = t0.a.a("camerax.core.useCase.zslDisabled", cls);
        f2414z = t0.a.a("camerax.core.useCase.highResolutionDisabled", cls);
        A = t0.a.a("camerax.core.useCase.captureType", v2.b.class);
    }

    v2.b D();

    Range<Integer> E(Range<Integer> range);

    int I(int i10);

    x.q K(x.q qVar);

    h2.d N(h2.d dVar);

    boolean m(boolean z9);

    h2 n(h2 h2Var);

    q0.b r(q0.b bVar);

    boolean t(boolean z9);

    int u();

    q0 w(q0 q0Var);
}
