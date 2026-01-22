package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.j3;
import androidx.camera.camera2.internal.k1;
import androidx.camera.camera2.internal.w2;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.t0;
import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class w1 implements x1 {

    /* renamed from: e  reason: collision with root package name */
    i3 f2149e;

    /* renamed from: f  reason: collision with root package name */
    w2 f2150f;

    /* renamed from: g  reason: collision with root package name */
    androidx.camera.core.impl.h2 f2151g;

    /* renamed from: l  reason: collision with root package name */
    e f2156l;

    /* renamed from: m  reason: collision with root package name */
    b5.a<Void> f2157m;

    /* renamed from: n  reason: collision with root package name */
    c.a<Void> f2158n;

    /* renamed from: r  reason: collision with root package name */
    private final s.b f2162r;

    /* renamed from: a  reason: collision with root package name */
    final Object f2145a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final List<androidx.camera.core.impl.q0> f2146b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f2147c = new a();

    /* renamed from: h  reason: collision with root package name */
    androidx.camera.core.impl.t0 f2152h = androidx.camera.core.impl.x1.S();

    /* renamed from: i  reason: collision with root package name */
    r.c f2153i = r.c.e();

    /* renamed from: j  reason: collision with root package name */
    private final Map<androidx.camera.core.impl.x0, Surface> f2154j = new HashMap();

    /* renamed from: k  reason: collision with root package name */
    List<androidx.camera.core.impl.x0> f2155k = Collections.emptyList();

    /* renamed from: o  reason: collision with root package name */
    Map<androidx.camera.core.impl.x0, Long> f2159o = new HashMap();

    /* renamed from: p  reason: collision with root package name */
    final u.q f2160p = new u.q();

    /* renamed from: q  reason: collision with root package name */
    final u.t f2161q = new u.t();

    /* renamed from: d  reason: collision with root package name */
    private final f f2148d = new f();

    /* loaded from: classes.dex */
    class a extends CameraCaptureSession.CaptureCallback {
        a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        }
    }

    /* loaded from: classes.dex */
    class b implements b0.c<Void> {
        b() {
        }

        @Override // b0.c
        public void b(Throwable th) {
            synchronized (w1.this.f2145a) {
                w1.this.f2149e.e();
                int i10 = d.f2166a[w1.this.f2156l.ordinal()];
                if ((i10 == 4 || i10 == 6 || i10 == 7) && !(th instanceof CancellationException)) {
                    x.r0.l("CaptureSession", "Opening session with fail " + w1.this.f2156l, th);
                    w1.this.m();
                }
            }
        }

        @Override // b0.c
        /* renamed from: c */
        public void a(Void r12) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends CameraCaptureSession.CaptureCallback {
        c() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            synchronized (w1.this.f2145a) {
                androidx.camera.core.impl.h2 h2Var = w1.this.f2151g;
                if (h2Var == null) {
                    return;
                }
                androidx.camera.core.impl.q0 h10 = h2Var.h();
                x.r0.a("CaptureSession", "Submit FLASH_MODE_OFF request");
                w1 w1Var = w1.this;
                w1Var.d(Collections.singletonList(w1Var.f2161q.a(h10)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2166a;

        static {
            int[] iArr = new int[e.values().length];
            f2166a = iArr;
            try {
                iArr[e.UNINITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2166a[e.INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2166a[e.GET_SURFACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2166a[e.OPENING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2166a[e.OPENED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2166a[e.CLOSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2166a[e.RELEASING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2166a[e.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum e {
        UNINITIALIZED,
        INITIALIZED,
        GET_SURFACE,
        OPENING,
        OPENED,
        CLOSED,
        RELEASING,
        RELEASED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class f extends w2.a {
        f() {
        }

        @Override // androidx.camera.camera2.internal.w2.a
        public void q(w2 w2Var) {
            synchronized (w1.this.f2145a) {
                switch (d.f2166a[w1.this.f2156l.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                        throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + w1.this.f2156l);
                    case 4:
                    case 6:
                    case 7:
                        w1.this.m();
                        break;
                    case 8:
                        x.r0.a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                        break;
                }
                x.r0.c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + w1.this.f2156l);
            }
        }

        @Override // androidx.camera.camera2.internal.w2.a
        public void r(w2 w2Var) {
            synchronized (w1.this.f2145a) {
                switch (d.f2166a[w1.this.f2156l.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                    case 8:
                        throw new IllegalStateException("onConfigured() should not be possible in state: " + w1.this.f2156l);
                    case 4:
                        w1 w1Var = w1.this;
                        w1Var.f2156l = e.OPENED;
                        w1Var.f2150f = w2Var;
                        if (w1Var.f2151g != null) {
                            List<androidx.camera.core.impl.q0> c10 = w1Var.f2153i.d().c();
                            if (!c10.isEmpty()) {
                                w1 w1Var2 = w1.this;
                                w1Var2.p(w1Var2.x(c10));
                            }
                        }
                        x.r0.a("CaptureSession", "Attempting to send capture request onConfigured");
                        w1 w1Var3 = w1.this;
                        w1Var3.r(w1Var3.f2151g);
                        w1.this.q();
                        break;
                    case 6:
                        w1.this.f2150f = w2Var;
                        break;
                    case 7:
                        w2Var.close();
                        break;
                }
                x.r0.a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + w1.this.f2156l);
            }
        }

        @Override // androidx.camera.camera2.internal.w2.a
        public void s(w2 w2Var) {
            synchronized (w1.this.f2145a) {
                if (d.f2166a[w1.this.f2156l.ordinal()] == 1) {
                    throw new IllegalStateException("onReady() should not be possible in state: " + w1.this.f2156l);
                }
                x.r0.a("CaptureSession", "CameraCaptureSession.onReady() " + w1.this.f2156l);
            }
        }

        @Override // androidx.camera.camera2.internal.w2.a
        public void t(w2 w2Var) {
            synchronized (w1.this.f2145a) {
                if (w1.this.f2156l == e.UNINITIALIZED) {
                    throw new IllegalStateException("onSessionFinished() should not be possible in state: " + w1.this.f2156l);
                }
                x.r0.a("CaptureSession", "onSessionFinished()");
                w1.this.m();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w1(s.b bVar) {
        this.f2156l = e.UNINITIALIZED;
        this.f2156l = e.INITIALIZED;
        this.f2162r = bVar;
    }

    private CameraCaptureSession.CaptureCallback l(List<androidx.camera.core.impl.k> list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        for (androidx.camera.core.impl.k kVar : list) {
            arrayList.add(s1.a(kVar));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return m0.a(arrayList);
    }

    private s.f n(h2.e eVar, Map<androidx.camera.core.impl.x0, Surface> map, String str) {
        DynamicRangeProfiles d10;
        Surface surface = map.get(eVar.e());
        w0.h.l(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        s.f fVar = new s.f(eVar.f(), surface);
        if (str == null) {
            str = eVar.c();
        }
        fVar.f(str);
        if (!eVar.d().isEmpty()) {
            fVar.b();
            for (androidx.camera.core.impl.x0 x0Var : eVar.d()) {
                Surface surface2 = map.get(x0Var);
                w0.h.l(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                fVar.a(surface2);
            }
        }
        long j10 = 1;
        if (Build.VERSION.SDK_INT >= 33 && (d10 = this.f2162r.d()) != null) {
            x.z b10 = eVar.b();
            Long a10 = s.a.a(b10, d10);
            if (a10 == null) {
                x.r0.c("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + b10);
            } else {
                j10 = a10.longValue();
            }
        }
        fVar.e(j10);
        return fVar;
    }

    private List<s.f> o(List<s.f> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (s.f fVar : list) {
            if (!arrayList.contains(fVar.d())) {
                arrayList.add(fVar.d());
                arrayList2.add(fVar);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(CameraCaptureSession cameraCaptureSession, int i10, boolean z9) {
        synchronized (this.f2145a) {
            if (this.f2156l == e.OPENED) {
                r(this.f2151g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object u(c.a aVar) {
        String str;
        synchronized (this.f2145a) {
            w0.h.n(this.f2158n == null, "Release completer expected to be null");
            this.f2158n = aVar;
            str = "Release[session=" + this + "]";
        }
        return str;
    }

    private static androidx.camera.core.impl.t0 v(List<androidx.camera.core.impl.q0> list) {
        androidx.camera.core.impl.u1 V = androidx.camera.core.impl.u1.V();
        for (androidx.camera.core.impl.q0 q0Var : list) {
            androidx.camera.core.impl.t0 e10 = q0Var.e();
            for (t0.a<?> aVar : e10.c()) {
                Object d10 = e10.d(aVar, null);
                if (V.b(aVar)) {
                    Object d11 = V.d(aVar, null);
                    if (!Objects.equals(d11, d10)) {
                        x.r0.a("CaptureSession", "Detect conflicting option " + aVar.c() + " : " + d10 + " != " + d11);
                    }
                } else {
                    V.v(aVar, d10);
                }
            }
        }
        return V;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public b5.a<Void> t(List<Surface> list, androidx.camera.core.impl.h2 h2Var, CameraDevice cameraDevice) {
        synchronized (this.f2145a) {
            int i10 = d.f2166a[this.f2156l.ordinal()];
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    this.f2154j.clear();
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        this.f2154j.put(this.f2155k.get(i11), list.get(i11));
                    }
                    this.f2156l = e.OPENING;
                    x.r0.a("CaptureSession", "Opening capture session.");
                    w2.a v9 = j3.v(this.f2148d, new j3.a(h2Var.i()));
                    r.a aVar = new r.a(h2Var.d());
                    r.c S = aVar.S(r.c.e());
                    this.f2153i = S;
                    List<androidx.camera.core.impl.q0> d10 = S.d().d();
                    q0.a k10 = q0.a.k(h2Var.h());
                    for (androidx.camera.core.impl.q0 q0Var : d10) {
                        k10.e(q0Var.e());
                    }
                    ArrayList arrayList = new ArrayList();
                    String X = aVar.X(null);
                    for (h2.e eVar : h2Var.f()) {
                        s.f n10 = n(eVar, this.f2154j, X);
                        if (this.f2159o.containsKey(eVar.e())) {
                            n10.g(this.f2159o.get(eVar.e()).longValue());
                        }
                        arrayList.add(n10);
                    }
                    s.p a10 = this.f2149e.a(0, o(arrayList), v9);
                    if (h2Var.l() == 5 && h2Var.e() != null) {
                        a10.f(s.e.b(h2Var.e()));
                    }
                    try {
                        CaptureRequest d11 = e1.d(k10.h(), cameraDevice);
                        if (d11 != null) {
                            a10.g(d11);
                        }
                        return this.f2149e.c(cameraDevice, a10, this.f2155k);
                    } catch (CameraAccessException e10) {
                        return b0.f.f(e10);
                    }
                } else if (i10 != 5) {
                    return b0.f.f(new CancellationException("openCaptureSession() not execute in state: " + this.f2156l));
                }
            }
            return b0.f.f(new IllegalStateException("openCaptureSession() should not be possible in state: " + this.f2156l));
        }
    }

    @Override // androidx.camera.camera2.internal.x1
    public void a() {
        ArrayList<androidx.camera.core.impl.q0> arrayList;
        synchronized (this.f2145a) {
            if (this.f2146b.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(this.f2146b);
                this.f2146b.clear();
            }
        }
        if (arrayList != null) {
            for (androidx.camera.core.impl.q0 q0Var : arrayList) {
                for (androidx.camera.core.impl.k kVar : q0Var.b()) {
                    kVar.a();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056 A[Catch: all -> 0x00af, TryCatch #1 {, blocks: (B:4:0x0003, B:5:0x000d, B:28:0x00a8, B:7:0x0012, B:10:0x0018, B:14:0x0024, B:13:0x001d, B:15:0x0029, B:17:0x0056, B:18:0x005a, B:20:0x005e, B:21:0x0069, B:22:0x006b, B:24:0x006d, B:25:0x008a, B:26:0x008f, B:27:0x00a7), top: B:36:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e A[Catch: all -> 0x00af, TryCatch #1 {, blocks: (B:4:0x0003, B:5:0x000d, B:28:0x00a8, B:7:0x0012, B:10:0x0018, B:14:0x0024, B:13:0x001d, B:15:0x0029, B:17:0x0056, B:18:0x005a, B:20:0x005e, B:21:0x0069, B:22:0x006b, B:24:0x006d, B:25:0x008a, B:26:0x008f, B:27:0x00a7), top: B:36:0x0003, inners: #0 }] */
    @Override // androidx.camera.camera2.internal.x1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b5.a<Void> b(boolean z9) {
        synchronized (this.f2145a) {
            switch (d.f2166a[this.f2156l.ordinal()]) {
                case 1:
                    throw new IllegalStateException("release() should not be possible in state: " + this.f2156l);
                case 2:
                    this.f2156l = e.RELEASED;
                    return b0.f.h(null);
                case 3:
                    i3 i3Var = this.f2149e;
                    w0.h.l(i3Var, "The Opener shouldn't null in state:" + this.f2156l);
                    this.f2149e.e();
                    this.f2156l = e.RELEASED;
                    return b0.f.h(null);
                case 4:
                    this.f2153i.d().a();
                    this.f2156l = e.RELEASING;
                    i3 i3Var2 = this.f2149e;
                    w0.h.l(i3Var2, "The Opener shouldn't null in state:" + this.f2156l);
                    if (this.f2149e.e()) {
                        m();
                        return b0.f.h(null);
                    }
                    if (this.f2157m == null) {
                        this.f2157m = androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.camera2.internal.v1
                            @Override // androidx.concurrent.futures.c.InterfaceC0024c
                            public final Object a(c.a aVar) {
                                Object u9;
                                u9 = w1.this.u(aVar);
                                return u9;
                            }
                        });
                    }
                    return this.f2157m;
                case 5:
                case 6:
                    w2 w2Var = this.f2150f;
                    if (w2Var != null) {
                        if (z9) {
                            try {
                                w2Var.h();
                            } catch (CameraAccessException e10) {
                                x.r0.d("CaptureSession", "Unable to abort captures.", e10);
                            }
                        }
                        this.f2150f.close();
                    }
                    this.f2153i.d().a();
                    this.f2156l = e.RELEASING;
                    i3 i3Var22 = this.f2149e;
                    w0.h.l(i3Var22, "The Opener shouldn't null in state:" + this.f2156l);
                    if (this.f2149e.e()) {
                    }
                    if (this.f2157m == null) {
                    }
                    return this.f2157m;
                case 7:
                    if (this.f2157m == null) {
                    }
                    return this.f2157m;
                default:
                    return b0.f.h(null);
            }
        }
    }

    @Override // androidx.camera.camera2.internal.x1
    public List<androidx.camera.core.impl.q0> c() {
        List<androidx.camera.core.impl.q0> unmodifiableList;
        synchronized (this.f2145a) {
            unmodifiableList = Collections.unmodifiableList(this.f2146b);
        }
        return unmodifiableList;
    }

    @Override // androidx.camera.camera2.internal.x1
    public void close() {
        synchronized (this.f2145a) {
            int i10 = d.f2166a[this.f2156l.ordinal()];
            if (i10 == 1) {
                throw new IllegalStateException("close() should not be possible in state: " + this.f2156l);
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5) {
                            if (this.f2151g != null) {
                                List<androidx.camera.core.impl.q0> b10 = this.f2153i.d().b();
                                if (!b10.isEmpty()) {
                                    try {
                                        d(x(b10));
                                    } catch (IllegalStateException e10) {
                                        x.r0.d("CaptureSession", "Unable to issue the request before close the capture session", e10);
                                    }
                                }
                            }
                        }
                    }
                    i3 i3Var = this.f2149e;
                    w0.h.l(i3Var, "The Opener shouldn't null in state:" + this.f2156l);
                    this.f2149e.e();
                    this.f2156l = e.CLOSED;
                    this.f2151g = null;
                } else {
                    i3 i3Var2 = this.f2149e;
                    w0.h.l(i3Var2, "The Opener shouldn't null in state:" + this.f2156l);
                    this.f2149e.e();
                }
            }
            this.f2156l = e.RELEASED;
        }
    }

    @Override // androidx.camera.camera2.internal.x1
    public void d(List<androidx.camera.core.impl.q0> list) {
        synchronized (this.f2145a) {
            switch (d.f2166a[this.f2156l.ordinal()]) {
                case 1:
                    throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.f2156l);
                case 2:
                case 3:
                case 4:
                    this.f2146b.addAll(list);
                    break;
                case 5:
                    this.f2146b.addAll(list);
                    q();
                    break;
                case 6:
                case 7:
                case 8:
                    throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
            }
        }
    }

    @Override // androidx.camera.camera2.internal.x1
    public androidx.camera.core.impl.h2 e() {
        androidx.camera.core.impl.h2 h2Var;
        synchronized (this.f2145a) {
            h2Var = this.f2151g;
        }
        return h2Var;
    }

    @Override // androidx.camera.camera2.internal.x1
    public void f(androidx.camera.core.impl.h2 h2Var) {
        synchronized (this.f2145a) {
            switch (d.f2166a[this.f2156l.ordinal()]) {
                case 1:
                    throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.f2156l);
                case 2:
                case 3:
                case 4:
                    this.f2151g = h2Var;
                    break;
                case 5:
                    this.f2151g = h2Var;
                    if (h2Var != null) {
                        if (!this.f2154j.keySet().containsAll(h2Var.k())) {
                            x.r0.c("CaptureSession", "Does not have the proper configured lists");
                            return;
                        }
                        x.r0.a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                        r(this.f2151g);
                        break;
                    } else {
                        return;
                    }
                case 6:
                case 7:
                case 8:
                    throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
            }
        }
    }

    @Override // androidx.camera.camera2.internal.x1
    public b5.a<Void> g(final androidx.camera.core.impl.h2 h2Var, final CameraDevice cameraDevice, i3 i3Var) {
        synchronized (this.f2145a) {
            if (d.f2166a[this.f2156l.ordinal()] == 2) {
                this.f2156l = e.GET_SURFACE;
                ArrayList arrayList = new ArrayList(h2Var.k());
                this.f2155k = arrayList;
                this.f2149e = i3Var;
                b0.d e10 = b0.d.a(i3Var.d(arrayList, 5000L)).e(new b0.a() { // from class: androidx.camera.camera2.internal.u1
                    @Override // b0.a
                    public final b5.a apply(Object obj) {
                        b5.a t9;
                        t9 = w1.this.t(h2Var, cameraDevice, (List) obj);
                        return t9;
                    }
                }, this.f2149e.b());
                b0.f.b(e10, new b(), this.f2149e.b());
                return b0.f.j(e10);
            }
            x.r0.c("CaptureSession", "Open not allowed in state: " + this.f2156l);
            return b0.f.f(new IllegalStateException("open() should not allow the state: " + this.f2156l));
        }
    }

    @Override // androidx.camera.camera2.internal.x1
    public void h(Map<androidx.camera.core.impl.x0, Long> map) {
        synchronized (this.f2145a) {
            this.f2159o = map;
        }
    }

    void m() {
        e eVar = this.f2156l;
        e eVar2 = e.RELEASED;
        if (eVar == eVar2) {
            x.r0.a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.f2156l = eVar2;
        this.f2150f = null;
        c.a<Void> aVar = this.f2158n;
        if (aVar != null) {
            aVar.c(null);
            this.f2158n = null;
        }
    }

    int p(List<androidx.camera.core.impl.q0> list) {
        k1 k1Var;
        ArrayList arrayList;
        boolean z9;
        boolean z10;
        synchronized (this.f2145a) {
            if (this.f2156l != e.OPENED) {
                x.r0.a("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                return -1;
            } else if (list.isEmpty()) {
                return -1;
            } else {
                try {
                    k1Var = new k1();
                    arrayList = new ArrayList();
                    x.r0.a("CaptureSession", "Issuing capture request.");
                    z9 = false;
                    for (androidx.camera.core.impl.q0 q0Var : list) {
                        if (q0Var.f().isEmpty()) {
                            x.r0.a("CaptureSession", "Skipping issuing empty capture request.");
                        } else {
                            Iterator<androidx.camera.core.impl.x0> it = q0Var.f().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z10 = true;
                                    break;
                                }
                                androidx.camera.core.impl.x0 next = it.next();
                                if (!this.f2154j.containsKey(next)) {
                                    x.r0.a("CaptureSession", "Skipping capture request with invalid surface: " + next);
                                    z10 = false;
                                    break;
                                }
                            }
                            if (z10) {
                                if (q0Var.h() == 2) {
                                    z9 = true;
                                }
                                q0.a k10 = q0.a.k(q0Var);
                                if (q0Var.h() == 5 && q0Var.c() != null) {
                                    k10.o(q0Var.c());
                                }
                                androidx.camera.core.impl.h2 h2Var = this.f2151g;
                                if (h2Var != null) {
                                    k10.e(h2Var.h().e());
                                }
                                k10.e(this.f2152h);
                                k10.e(q0Var.e());
                                CaptureRequest c10 = e1.c(k10.h(), this.f2150f.i(), this.f2154j);
                                if (c10 == null) {
                                    x.r0.a("CaptureSession", "Skipping issuing request without surface.");
                                    return -1;
                                }
                                ArrayList arrayList2 = new ArrayList();
                                for (androidx.camera.core.impl.k kVar : q0Var.b()) {
                                    s1.b(kVar, arrayList2);
                                }
                                k1Var.a(c10, arrayList2);
                                arrayList.add(c10);
                            }
                        }
                    }
                } catch (CameraAccessException e10) {
                    x.r0.c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                    Thread.dumpStack();
                }
                if (arrayList.isEmpty()) {
                    x.r0.a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                    return -1;
                }
                if (this.f2160p.a(arrayList, z9)) {
                    this.f2150f.d();
                    k1Var.c(new k1.a() { // from class: androidx.camera.camera2.internal.t1
                        @Override // androidx.camera.camera2.internal.k1.a
                        public final void a(CameraCaptureSession cameraCaptureSession, int i10, boolean z11) {
                            w1.this.s(cameraCaptureSession, i10, z11);
                        }
                    });
                }
                if (this.f2161q.b(arrayList, z9)) {
                    k1Var.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new c()));
                }
                return this.f2150f.f(arrayList, k1Var);
            }
        }
    }

    void q() {
        if (this.f2146b.isEmpty()) {
            return;
        }
        try {
            p(this.f2146b);
        } finally {
            this.f2146b.clear();
        }
    }

    int r(androidx.camera.core.impl.h2 h2Var) {
        synchronized (this.f2145a) {
            if (h2Var == null) {
                x.r0.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                return -1;
            } else if (this.f2156l != e.OPENED) {
                x.r0.a("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                return -1;
            } else {
                androidx.camera.core.impl.q0 h10 = h2Var.h();
                if (h10.f().isEmpty()) {
                    x.r0.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                    try {
                        this.f2150f.d();
                    } catch (CameraAccessException e10) {
                        x.r0.c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                        Thread.dumpStack();
                    }
                    return -1;
                }
                try {
                    x.r0.a("CaptureSession", "Issuing request for session.");
                    q0.a k10 = q0.a.k(h10);
                    androidx.camera.core.impl.t0 v9 = v(this.f2153i.d().e());
                    this.f2152h = v9;
                    k10.e(v9);
                    CaptureRequest c10 = e1.c(k10.h(), this.f2150f.i(), this.f2154j);
                    if (c10 == null) {
                        x.r0.a("CaptureSession", "Skipping issuing empty request for session.");
                        return -1;
                    }
                    return this.f2150f.j(c10, l(h10.b(), this.f2147c));
                } catch (CameraAccessException e11) {
                    x.r0.c("CaptureSession", "Unable to access camera: " + e11.getMessage());
                    Thread.dumpStack();
                    return -1;
                }
            }
        }
    }

    List<androidx.camera.core.impl.q0> x(List<androidx.camera.core.impl.q0> list) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.q0 q0Var : list) {
            q0.a k10 = q0.a.k(q0Var);
            k10.r(1);
            for (androidx.camera.core.impl.x0 x0Var : this.f2151g.h().f()) {
                k10.f(x0Var);
            }
            arrayList.add(k10.h());
        }
        return arrayList;
    }
}
