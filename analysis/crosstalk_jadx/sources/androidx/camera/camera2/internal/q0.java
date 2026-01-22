package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.q0;
import androidx.camera.camera2.internal.s;
import androidx.camera.core.impl.q0;
import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import r.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class q0 {

    /* renamed from: h  reason: collision with root package name */
    private static final Set<androidx.camera.core.impl.p> f1976h = Collections.unmodifiableSet(EnumSet.of(androidx.camera.core.impl.p.PASSIVE_FOCUSED, androidx.camera.core.impl.p.PASSIVE_NOT_FOCUSED, androidx.camera.core.impl.p.LOCKED_FOCUSED, androidx.camera.core.impl.p.LOCKED_NOT_FOCUSED));

    /* renamed from: i  reason: collision with root package name */
    private static final Set<androidx.camera.core.impl.q> f1977i = Collections.unmodifiableSet(EnumSet.of(androidx.camera.core.impl.q.CONVERGED, androidx.camera.core.impl.q.UNKNOWN));

    /* renamed from: j  reason: collision with root package name */
    private static final Set<androidx.camera.core.impl.n> f1978j;

    /* renamed from: k  reason: collision with root package name */
    private static final Set<androidx.camera.core.impl.n> f1979k;

    /* renamed from: a  reason: collision with root package name */
    private final s f1980a;

    /* renamed from: b  reason: collision with root package name */
    private final u.u f1981b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f1982c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.camera.core.impl.b2 f1983d;

    /* renamed from: e  reason: collision with root package name */
    private final Executor f1984e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f1985f;

    /* renamed from: g  reason: collision with root package name */
    private int f1986g = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a implements d {

        /* renamed from: a  reason: collision with root package name */
        private final s f1987a;

        /* renamed from: b  reason: collision with root package name */
        private final u.n f1988b;

        /* renamed from: c  reason: collision with root package name */
        private final int f1989c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f1990d = false;

        a(s sVar, int i10, u.n nVar) {
            this.f1987a = sVar;
            this.f1989c = i10;
            this.f1988b = nVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object f(c.a aVar) {
            this.f1987a.y().q(aVar);
            this.f1988b.b();
            return "AePreCapture";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean g(Void r02) {
            return Boolean.TRUE;
        }

        @Override // androidx.camera.camera2.internal.q0.d
        public b5.a<Boolean> a(TotalCaptureResult totalCaptureResult) {
            if (q0.b(this.f1989c, totalCaptureResult)) {
                x.r0.a("Camera2CapturePipeline", "Trigger AE");
                this.f1990d = true;
                return b0.d.a(androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.camera2.internal.o0
                    @Override // androidx.concurrent.futures.c.InterfaceC0024c
                    public final Object a(c.a aVar) {
                        Object f10;
                        f10 = q0.a.this.f(aVar);
                        return f10;
                    }
                })).d(new n.a() { // from class: androidx.camera.camera2.internal.p0
                    @Override // n.a
                    public final Object apply(Object obj) {
                        Boolean g10;
                        g10 = q0.a.g((Void) obj);
                        return g10;
                    }
                }, a0.a.a());
            }
            return b0.f.h(Boolean.FALSE);
        }

        @Override // androidx.camera.camera2.internal.q0.d
        public boolean b() {
            return this.f1989c == 0;
        }

        @Override // androidx.camera.camera2.internal.q0.d
        public void c() {
            if (this.f1990d) {
                x.r0.a("Camera2CapturePipeline", "cancel TriggerAePreCapture");
                this.f1987a.y().c(false, true);
                this.f1988b.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b implements d {

        /* renamed from: a  reason: collision with root package name */
        private final s f1991a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f1992b = false;

        b(s sVar) {
            this.f1991a = sVar;
        }

        @Override // androidx.camera.camera2.internal.q0.d
        public b5.a<Boolean> a(TotalCaptureResult totalCaptureResult) {
            Integer num;
            b5.a<Boolean> h10 = b0.f.h(Boolean.TRUE);
            if (totalCaptureResult == null || (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) == null) {
                return h10;
            }
            int intValue = num.intValue();
            if (intValue == 1 || intValue == 2) {
                x.r0.a("Camera2CapturePipeline", "TriggerAf? AF mode auto");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    x.r0.a("Camera2CapturePipeline", "Trigger AF");
                    this.f1992b = true;
                    this.f1991a.y().r(null, false);
                }
            }
            return h10;
        }

        @Override // androidx.camera.camera2.internal.q0.d
        public boolean b() {
            return true;
        }

        @Override // androidx.camera.camera2.internal.q0.d
        public void c() {
            if (this.f1992b) {
                x.r0.a("Camera2CapturePipeline", "cancel TriggerAF");
                this.f1991a.y().c(true, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: i  reason: collision with root package name */
        private static final long f1993i;

        /* renamed from: j  reason: collision with root package name */
        private static final long f1994j;

        /* renamed from: a  reason: collision with root package name */
        private final int f1995a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f1996b;

        /* renamed from: c  reason: collision with root package name */
        private final s f1997c;

        /* renamed from: d  reason: collision with root package name */
        private final u.n f1998d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f1999e;

        /* renamed from: f  reason: collision with root package name */
        private long f2000f = f1993i;

        /* renamed from: g  reason: collision with root package name */
        final List<d> f2001g = new ArrayList();

        /* renamed from: h  reason: collision with root package name */
        private final d f2002h = new a();

        /* loaded from: classes.dex */
        class a implements d {
            a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ Boolean e(List list) {
                return Boolean.valueOf(list.contains(Boolean.TRUE));
            }

            @Override // androidx.camera.camera2.internal.q0.d
            public b5.a<Boolean> a(TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                for (d dVar : c.this.f2001g) {
                    arrayList.add(dVar.a(totalCaptureResult));
                }
                return b0.f.o(b0.f.c(arrayList), new n.a() { // from class: androidx.camera.camera2.internal.x0
                    @Override // n.a
                    public final Object apply(Object obj) {
                        Boolean e10;
                        e10 = q0.c.a.e((List) obj);
                        return e10;
                    }
                }, a0.a.a());
            }

            @Override // androidx.camera.camera2.internal.q0.d
            public boolean b() {
                for (d dVar : c.this.f2001g) {
                    if (dVar.b()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // androidx.camera.camera2.internal.q0.d
            public void c() {
                for (d dVar : c.this.f2001g) {
                    dVar.c();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b extends androidx.camera.core.impl.k {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ c.a f2004a;

            b(c.a aVar) {
                this.f2004a = aVar;
            }

            @Override // androidx.camera.core.impl.k
            public void a() {
                this.f2004a.f(new x.j0(3, "Capture request is cancelled because camera is closed", null));
            }

            @Override // androidx.camera.core.impl.k
            public void b(androidx.camera.core.impl.t tVar) {
                this.f2004a.c(null);
            }

            @Override // androidx.camera.core.impl.k
            public void c(androidx.camera.core.impl.m mVar) {
                this.f2004a.f(new x.j0(2, "Capture request failed with reason " + mVar.a(), null));
            }
        }

        static {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            f1993i = timeUnit.toNanos(1L);
            f1994j = timeUnit.toNanos(5L);
        }

        c(int i10, Executor executor, s sVar, boolean z9, u.n nVar) {
            this.f1995a = i10;
            this.f1996b = executor;
            this.f1997c = sVar;
            this.f1999e = z9;
            this.f1998d = nVar;
        }

        private void g(q0.a aVar) {
            a.C0202a c0202a = new a.C0202a();
            c0202a.e(CaptureRequest.CONTROL_AE_MODE, 3);
            aVar.e(c0202a.c());
        }

        private void h(q0.a aVar, androidx.camera.core.impl.q0 q0Var) {
            int i10 = (this.f1995a != 3 || this.f1999e) ? (q0Var.h() == -1 || q0Var.h() == 5) ? 2 : -1 : 4;
            if (i10 != -1) {
                aVar.r(i10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ b5.a j(int i10, TotalCaptureResult totalCaptureResult) {
            if (q0.b(i10, totalCaptureResult)) {
                o(f1994j);
            }
            return this.f2002h.a(totalCaptureResult);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ b5.a l(Boolean bool) {
            return Boolean.TRUE.equals(bool) ? q0.f(this.f2000f, this.f1997c, new e.a() { // from class: androidx.camera.camera2.internal.s0
                @Override // androidx.camera.camera2.internal.q0.e.a
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    boolean a10;
                    a10 = q0.a(totalCaptureResult, false);
                    return a10;
                }
            }) : b0.f.h(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ b5.a m(List list, int i10, TotalCaptureResult totalCaptureResult) {
            return p(list, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object n(q0.a aVar, c.a aVar2) {
            aVar.c(new b(aVar2));
            return "submitStillCapture";
        }

        private void o(long j10) {
            this.f2000f = j10;
        }

        void f(d dVar) {
            this.f2001g.add(dVar);
        }

        b5.a<List<Void>> i(final List<androidx.camera.core.impl.q0> list, final int i10) {
            b5.a h10 = b0.f.h(null);
            if (!this.f2001g.isEmpty()) {
                h10 = b0.d.a(this.f2002h.b() ? q0.f(0L, this.f1997c, null) : b0.f.h(null)).e(new b0.a() { // from class: androidx.camera.camera2.internal.t0
                    @Override // b0.a
                    public final b5.a apply(Object obj) {
                        b5.a j10;
                        j10 = q0.c.this.j(i10, (TotalCaptureResult) obj);
                        return j10;
                    }
                }, this.f1996b).e(new b0.a() { // from class: androidx.camera.camera2.internal.u0
                    @Override // b0.a
                    public final b5.a apply(Object obj) {
                        b5.a l10;
                        l10 = q0.c.this.l((Boolean) obj);
                        return l10;
                    }
                }, this.f1996b);
            }
            b0.d e10 = b0.d.a(h10).e(new b0.a() { // from class: androidx.camera.camera2.internal.v0
                @Override // b0.a
                public final b5.a apply(Object obj) {
                    b5.a m10;
                    m10 = q0.c.this.m(list, i10, (TotalCaptureResult) obj);
                    return m10;
                }
            }, this.f1996b);
            final d dVar = this.f2002h;
            Objects.requireNonNull(dVar);
            e10.g(new Runnable() { // from class: androidx.camera.camera2.internal.w0
                @Override // java.lang.Runnable
                public final void run() {
                    q0.d.this.c();
                }
            }, this.f1996b);
            return e10;
        }

        b5.a<List<Void>> p(List<androidx.camera.core.impl.q0> list, int i10) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (androidx.camera.core.impl.q0 q0Var : list) {
                final q0.a k10 = q0.a.k(q0Var);
                androidx.camera.core.impl.t tVar = null;
                if (q0Var.h() == 5 && !this.f1997c.H().c() && !this.f1997c.H().b()) {
                    androidx.camera.core.o f10 = this.f1997c.H().f();
                    if (f10 != null && this.f1997c.H().g(f10)) {
                        tVar = androidx.camera.core.impl.u.a(f10.x());
                    }
                }
                if (tVar != null) {
                    k10.o(tVar);
                } else {
                    h(k10, q0Var);
                }
                if (this.f1998d.c(i10)) {
                    g(k10);
                }
                arrayList.add(androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.camera2.internal.r0
                    @Override // androidx.concurrent.futures.c.InterfaceC0024c
                    public final Object a(c.a aVar) {
                        Object n10;
                        n10 = q0.c.this.n(k10, aVar);
                        return n10;
                    }
                }));
                arrayList2.add(k10.h());
            }
            this.f1997c.c0(arrayList2);
            return b0.f.c(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface d {
        b5.a<Boolean> a(TotalCaptureResult totalCaptureResult);

        boolean b();

        void c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e implements s.c {

        /* renamed from: a  reason: collision with root package name */
        private c.a<TotalCaptureResult> f2006a;

        /* renamed from: c  reason: collision with root package name */
        private final long f2008c;

        /* renamed from: d  reason: collision with root package name */
        private final a f2009d;

        /* renamed from: b  reason: collision with root package name */
        private final b5.a<TotalCaptureResult> f2007b = androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.camera2.internal.y0
            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public final Object a(c.a aVar) {
                Object d10;
                d10 = q0.e.this.d(aVar);
                return d10;
            }
        });

        /* renamed from: e  reason: collision with root package name */
        private volatile Long f2010e = null;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public interface a {
            boolean a(TotalCaptureResult totalCaptureResult);
        }

        e(long j10, a aVar) {
            this.f2008c = j10;
            this.f2009d = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object d(c.a aVar) {
            this.f2006a = aVar;
            return "waitFor3AResult";
        }

        @Override // androidx.camera.camera2.internal.s.c
        public boolean a(TotalCaptureResult totalCaptureResult) {
            Long l10 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l10 != null && this.f2010e == null) {
                this.f2010e = l10;
            }
            Long l11 = this.f2010e;
            if (0 == this.f2008c || l11 == null || l10 == null || l10.longValue() - l11.longValue() <= this.f2008c) {
                a aVar = this.f2009d;
                if (aVar == null || aVar.a(totalCaptureResult)) {
                    this.f2006a.c(totalCaptureResult);
                    return true;
                }
                return false;
            }
            this.f2006a.c(null);
            x.r0.a("Camera2CapturePipeline", "Wait for capture result timeout, current:" + l10 + " first: " + l11);
            return true;
        }

        public b5.a<TotalCaptureResult> c() {
            return this.f2007b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class f implements d {

        /* renamed from: e  reason: collision with root package name */
        private static final long f2011e = TimeUnit.SECONDS.toNanos(2);

        /* renamed from: a  reason: collision with root package name */
        private final s f2012a;

        /* renamed from: b  reason: collision with root package name */
        private final int f2013b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f2014c = false;

        /* renamed from: d  reason: collision with root package name */
        private final Executor f2015d;

        f(s sVar, int i10, Executor executor) {
            this.f2012a = sVar;
            this.f2013b = i10;
            this.f2015d = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object h(c.a aVar) {
            this.f2012a.E().g(aVar, true);
            return "TorchOn";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ b5.a j(Void r42) {
            return q0.f(f2011e, this.f2012a, new e.a() { // from class: androidx.camera.camera2.internal.c1
                @Override // androidx.camera.camera2.internal.q0.e.a
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    boolean a10;
                    a10 = q0.a(totalCaptureResult, true);
                    return a10;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean k(TotalCaptureResult totalCaptureResult) {
            return Boolean.FALSE;
        }

        @Override // androidx.camera.camera2.internal.q0.d
        public b5.a<Boolean> a(TotalCaptureResult totalCaptureResult) {
            if (q0.b(this.f2013b, totalCaptureResult)) {
                if (!this.f2012a.M()) {
                    x.r0.a("Camera2CapturePipeline", "Turn on torch");
                    this.f2014c = true;
                    return b0.d.a(androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.camera2.internal.z0
                        @Override // androidx.concurrent.futures.c.InterfaceC0024c
                        public final Object a(c.a aVar) {
                            Object h10;
                            h10 = q0.f.this.h(aVar);
                            return h10;
                        }
                    })).e(new b0.a() { // from class: androidx.camera.camera2.internal.a1
                        @Override // b0.a
                        public final b5.a apply(Object obj) {
                            b5.a j10;
                            j10 = q0.f.this.j((Void) obj);
                            return j10;
                        }
                    }, this.f2015d).d(new n.a() { // from class: androidx.camera.camera2.internal.b1
                        @Override // n.a
                        public final Object apply(Object obj) {
                            Boolean k10;
                            k10 = q0.f.k((TotalCaptureResult) obj);
                            return k10;
                        }
                    }, a0.a.a());
                }
                x.r0.a("Camera2CapturePipeline", "Torch already on, not turn on");
            }
            return b0.f.h(Boolean.FALSE);
        }

        @Override // androidx.camera.camera2.internal.q0.d
        public boolean b() {
            return this.f2013b == 0;
        }

        @Override // androidx.camera.camera2.internal.q0.d
        public void c() {
            if (this.f2014c) {
                this.f2012a.E().g(null, false);
                x.r0.a("Camera2CapturePipeline", "Turn off torch");
            }
        }
    }

    static {
        androidx.camera.core.impl.n nVar = androidx.camera.core.impl.n.CONVERGED;
        androidx.camera.core.impl.n nVar2 = androidx.camera.core.impl.n.FLASH_REQUIRED;
        androidx.camera.core.impl.n nVar3 = androidx.camera.core.impl.n.UNKNOWN;
        Set<androidx.camera.core.impl.n> unmodifiableSet = Collections.unmodifiableSet(EnumSet.of(nVar, nVar2, nVar3));
        f1978j = unmodifiableSet;
        EnumSet copyOf = EnumSet.copyOf((Collection) unmodifiableSet);
        copyOf.remove(nVar2);
        copyOf.remove(nVar3);
        f1979k = Collections.unmodifiableSet(copyOf);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q0(s sVar, androidx.camera.camera2.internal.compat.f0 f0Var, androidx.camera.core.impl.b2 b2Var, Executor executor) {
        boolean z9 = true;
        this.f1980a = sVar;
        Integer num = (Integer) f0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f1985f = (num == null || num.intValue() != 2) ? false : false;
        this.f1984e = executor;
        this.f1983d = b2Var;
        this.f1981b = new u.u(b2Var);
        this.f1982c = u.g.a(new j0(f0Var));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(TotalCaptureResult totalCaptureResult, boolean z9) {
        if (totalCaptureResult == null) {
            return false;
        }
        androidx.camera.camera2.internal.e eVar = new androidx.camera.camera2.internal.e(totalCaptureResult);
        boolean z10 = eVar.i() == androidx.camera.core.impl.o.OFF || eVar.i() == androidx.camera.core.impl.o.UNKNOWN || f1976h.contains(eVar.h());
        boolean z11 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 0;
        boolean z12 = !z9 ? !(z11 || f1978j.contains(eVar.f())) : !(z11 || f1979k.contains(eVar.f()));
        boolean z13 = (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AWB_MODE)).intValue() == 0) || f1977i.contains(eVar.d());
        x.r0.a("Camera2CapturePipeline", "checkCaptureResult, AE=" + eVar.f() + " AF =" + eVar.h() + " AWB=" + eVar.d());
        return z10 && z12 && z13;
    }

    static boolean b(int i10, TotalCaptureResult totalCaptureResult) {
        if (i10 == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            return num != null && num.intValue() == 4;
        } else if (i10 != 1) {
            if (i10 == 2) {
                return false;
            }
            throw new AssertionError(i10);
        } else {
            return true;
        }
    }

    private boolean c(int i10) {
        return this.f1981b.a() || this.f1986g == 3 || i10 == 1;
    }

    static b5.a<TotalCaptureResult> f(long j10, s sVar, e.a aVar) {
        e eVar = new e(j10, aVar);
        sVar.t(eVar);
        return eVar.c();
    }

    public void d(int i10) {
        this.f1986g = i10;
    }

    public b5.a<List<Void>> e(List<androidx.camera.core.impl.q0> list, int i10, int i11, int i12) {
        u.n nVar = new u.n(this.f1983d);
        c cVar = new c(this.f1986g, this.f1984e, this.f1980a, this.f1985f, nVar);
        if (i10 == 0) {
            cVar.f(new b(this.f1980a));
        }
        if (this.f1982c) {
            cVar.f(c(i12) ? new f(this.f1980a, i11, this.f1984e) : new a(this.f1980a, i11, nVar));
        }
        return b0.f.j(cVar.i(list, i11));
    }
}
