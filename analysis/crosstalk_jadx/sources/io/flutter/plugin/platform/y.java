package io.flutter.plugin.platform;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import e7.m;
import io.flutter.embedding.android.d0;
import io.flutter.embedding.engine.FlutterOverlaySurface;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.plugin.platform.y;
import io.flutter.view.TextureRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
/* loaded from: classes.dex */
public class y implements s {

    /* renamed from: w  reason: collision with root package name */
    private static Class[] f10227w = {SurfaceView.class};

    /* renamed from: x  reason: collision with root package name */
    private static boolean f10228x = true;

    /* renamed from: y  reason: collision with root package name */
    private static boolean f10229y = true;

    /* renamed from: b  reason: collision with root package name */
    private io.flutter.embedding.android.a f10231b;

    /* renamed from: c  reason: collision with root package name */
    private Context f10232c;

    /* renamed from: d  reason: collision with root package name */
    private io.flutter.embedding.android.t f10233d;

    /* renamed from: e  reason: collision with root package name */
    private TextureRegistry f10234e;

    /* renamed from: f  reason: collision with root package name */
    private io.flutter.plugin.editing.k f10235f;

    /* renamed from: g  reason: collision with root package name */
    private e7.m f10236g;

    /* renamed from: o  reason: collision with root package name */
    private int f10244o = 0;

    /* renamed from: p  reason: collision with root package name */
    private boolean f10245p = false;

    /* renamed from: q  reason: collision with root package name */
    private boolean f10246q = true;

    /* renamed from: u  reason: collision with root package name */
    private boolean f10250u = false;

    /* renamed from: v  reason: collision with root package name */
    private final m.g f10251v = new a();

    /* renamed from: a  reason: collision with root package name */
    private final n f10230a = new n();

    /* renamed from: i  reason: collision with root package name */
    final HashMap<Integer, i0> f10238i = new HashMap<>();

    /* renamed from: h  reason: collision with root package name */
    private final io.flutter.plugin.platform.a f10237h = new io.flutter.plugin.platform.a();

    /* renamed from: j  reason: collision with root package name */
    final HashMap<Context, View> f10239j = new HashMap<>();

    /* renamed from: m  reason: collision with root package name */
    private final SparseArray<c> f10242m = new SparseArray<>();

    /* renamed from: r  reason: collision with root package name */
    private final HashSet<Integer> f10247r = new HashSet<>();

    /* renamed from: s  reason: collision with root package name */
    private final HashSet<Integer> f10248s = new HashSet<>();

    /* renamed from: n  reason: collision with root package name */
    private final SparseArray<r> f10243n = new SparseArray<>();

    /* renamed from: k  reason: collision with root package name */
    private final SparseArray<k> f10240k = new SparseArray<>();

    /* renamed from: l  reason: collision with root package name */
    private final SparseArray<w6.a> f10241l = new SparseArray<>();

    /* renamed from: t  reason: collision with root package name */
    private final io.flutter.embedding.android.d0 f10249t = io.flutter.embedding.android.d0.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements m.g {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(i0 i0Var, float f10, m.b bVar) {
            y.this.A0(i0Var);
            if (y.this.f10232c != null) {
                f10 = y.this.V();
            }
            bVar.a(new m.c(y.this.w0(i0Var.f(), f10), y.this.w0(i0Var.e(), f10)));
        }

        @Override // e7.m.g
        public void a(boolean z9) {
            y.this.f10246q = z9;
        }

        @Override // e7.m.g
        public void b(int i10, int i11) {
            View view;
            StringBuilder sb;
            String str;
            if (!y.B0(i11)) {
                throw new IllegalStateException("Trying to set unknown direction value: " + i11 + "(view id: " + i10 + ")");
            }
            if (y.this.c(i10)) {
                view = y.this.f10238i.get(Integer.valueOf(i10)).g();
            } else {
                k kVar = (k) y.this.f10240k.get(i10);
                if (kVar == null) {
                    sb = new StringBuilder();
                    str = "Setting direction to an unknown view with id: ";
                    sb.append(str);
                    sb.append(i10);
                    r6.b.b("PlatformViewsController", sb.toString());
                }
                view = kVar.getView();
            }
            if (view != null) {
                view.setLayoutDirection(i11);
                return;
            }
            sb = new StringBuilder();
            str = "Setting direction to a null view with id: ";
            sb.append(str);
            sb.append(i10);
            r6.b.b("PlatformViewsController", sb.toString());
        }

        @Override // e7.m.g
        public void c(m.f fVar) {
            int i10 = fVar.f8473a;
            float f10 = y.this.f10232c.getResources().getDisplayMetrics().density;
            if (y.this.c(i10)) {
                y.this.f10238i.get(Integer.valueOf(i10)).c(y.this.x0(f10, fVar, true));
                return;
            }
            k kVar = (k) y.this.f10240k.get(i10);
            if (kVar == null) {
                r6.b.b("PlatformViewsController", "Sending touch to an unknown view with id: " + i10);
                return;
            }
            View view = kVar.getView();
            if (view != null) {
                view.dispatchTouchEvent(y.this.x0(f10, fVar, false));
                return;
            }
            r6.b.b("PlatformViewsController", "Sending touch to a null view with id: " + i10);
        }

        @Override // e7.m.g
        public void d(m.e eVar, final m.b bVar) {
            int y02 = y.this.y0(eVar.f8471b);
            int y03 = y.this.y0(eVar.f8472c);
            int i10 = eVar.f8470a;
            if (y.this.c(i10)) {
                final float V = y.this.V();
                final i0 i0Var = y.this.f10238i.get(Integer.valueOf(i10));
                y.this.d0(i0Var);
                i0Var.k(y02, y03, new Runnable() { // from class: io.flutter.plugin.platform.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        y.a.this.k(i0Var, V, bVar);
                    }
                });
                return;
            }
            k kVar = (k) y.this.f10240k.get(i10);
            r rVar = (r) y.this.f10243n.get(i10);
            if (kVar == null || rVar == null) {
                r6.b.b("PlatformViewsController", "Resizing unknown platform view with id: " + i10);
                return;
            }
            if (y02 > rVar.getRenderTargetWidth() || y03 > rVar.getRenderTargetHeight()) {
                rVar.b(y02, y03);
            }
            ViewGroup.LayoutParams layoutParams = rVar.getLayoutParams();
            layoutParams.width = y02;
            layoutParams.height = y03;
            rVar.setLayoutParams(layoutParams);
            View view = kVar.getView();
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                layoutParams2.width = y02;
                layoutParams2.height = y03;
                view.setLayoutParams(layoutParams2);
            }
            bVar.a(new m.c(y.this.v0(rVar.getRenderTargetWidth()), y.this.v0(rVar.getRenderTargetHeight())));
        }

        @Override // e7.m.g
        public void e(int i10, double d10, double d11) {
            if (y.this.c(i10)) {
                return;
            }
            r rVar = (r) y.this.f10243n.get(i10);
            if (rVar == null) {
                r6.b.b("PlatformViewsController", "Setting offset for unknown platform view with id: " + i10);
                return;
            }
            int y02 = y.this.y0(d10);
            int y03 = y.this.y0(d11);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rVar.getLayoutParams();
            layoutParams.topMargin = y02;
            layoutParams.leftMargin = y03;
            rVar.setLayoutParams(layoutParams);
        }

        @Override // e7.m.g
        public long f(m.d dVar) {
            y.this.T(dVar);
            int i10 = dVar.f8461a;
            if (y.this.f10243n.get(i10) != null) {
                throw new IllegalStateException("Trying to create an already created platform view, view id: " + i10);
            } else if (y.this.f10234e == null) {
                throw new IllegalStateException("Texture registry is null. This means that platform views controller was detached, view id: " + i10);
            } else if (y.this.f10233d == null) {
                throw new IllegalStateException("Flutter view is null. This means the platform views controller doesn't have an attached view, view id: " + i10);
            } else {
                boolean z9 = true;
                k M = y.this.M(dVar, true);
                View view = M.getView();
                if (view.getParent() == null) {
                    if (!((Build.VERSION.SDK_INT < 23 || m7.h.f(view, y.f10227w)) ? false : false)) {
                        if (dVar.f8468h == m.d.a.TEXTURE_WITH_HYBRID_FALLBACK) {
                            y.this.H(M, dVar);
                            return -2L;
                        } else if (!y.this.f10250u) {
                            return y.this.J(M, dVar);
                        }
                    }
                    return y.this.I(M, dVar);
                }
                throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
            }
        }

        @Override // e7.m.g
        public void g(m.d dVar) {
            y.this.S(19);
            y.this.T(dVar);
            y.this.H(y.this.M(dVar, false), dVar);
        }

        @Override // e7.m.g
        public void h(int i10) {
            View view;
            StringBuilder sb;
            String str;
            if (y.this.c(i10)) {
                view = y.this.f10238i.get(Integer.valueOf(i10)).g();
            } else {
                k kVar = (k) y.this.f10240k.get(i10);
                if (kVar == null) {
                    sb = new StringBuilder();
                    str = "Clearing focus on an unknown view with id: ";
                    sb.append(str);
                    sb.append(i10);
                    r6.b.b("PlatformViewsController", sb.toString());
                }
                view = kVar.getView();
            }
            if (view != null) {
                view.clearFocus();
                return;
            }
            sb = new StringBuilder();
            str = "Clearing focus on a null view with id: ";
            sb.append(str);
            sb.append(i10);
            r6.b.b("PlatformViewsController", sb.toString());
        }

        @Override // e7.m.g
        public void i(int i10) {
            k kVar = (k) y.this.f10240k.get(i10);
            if (kVar == null) {
                r6.b.b("PlatformViewsController", "Disposing unknown platform view with id: " + i10);
                return;
            }
            if (kVar.getView() != null) {
                View view = kVar.getView();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            }
            y.this.f10240k.remove(i10);
            try {
                kVar.dispose();
            } catch (RuntimeException e10) {
                r6.b.c("PlatformViewsController", "Disposing platform view threw an exception", e10);
            }
            if (y.this.c(i10)) {
                i0 i0Var = y.this.f10238i.get(Integer.valueOf(i10));
                View g10 = i0Var.g();
                if (g10 != null) {
                    y.this.f10239j.remove(g10.getContext());
                }
                i0Var.d();
                y.this.f10238i.remove(Integer.valueOf(i10));
                return;
            }
            r rVar = (r) y.this.f10243n.get(i10);
            if (rVar != null) {
                rVar.removeAllViews();
                rVar.a();
                rVar.c();
                ViewGroup viewGroup2 = (ViewGroup) rVar.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(rVar);
                }
                y.this.f10243n.remove(i10);
                return;
            }
            w6.a aVar = (w6.a) y.this.f10241l.get(i10);
            if (aVar != null) {
                aVar.removeAllViews();
                aVar.b();
                ViewGroup viewGroup3 = (ViewGroup) aVar.getParent();
                if (viewGroup3 != null) {
                    viewGroup3.removeView(aVar);
                }
                y.this.f10241l.remove(i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(i0 i0Var) {
        io.flutter.plugin.editing.k kVar = this.f10235f;
        if (kVar == null) {
            return;
        }
        kVar.F();
        i0Var.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean B0(int i10) {
        return i10 == 0 || i10 == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(k kVar, m.d dVar) {
        S(19);
        r6.b.e("PlatformViewsController", "Using hybrid composition for platform view: " + dVar.f8461a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long J(k kVar, final m.d dVar) {
        S(20);
        r6.b.e("PlatformViewsController", "Hosting view in a virtual display for platform view: " + dVar.f8461a);
        p e02 = e0(this.f10234e);
        i0 b10 = i0.b(this.f10232c, this.f10237h, kVar, e02, y0(dVar.f8463c), y0(dVar.f8464d), dVar.f8461a, null, new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.w
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z9) {
                y.this.a0(dVar, view, z9);
            }
        });
        if (b10 != null) {
            this.f10238i.put(Integer.valueOf(dVar.f8461a), b10);
            View view = kVar.getView();
            this.f10239j.put(view.getContext(), view);
            return e02.getId();
        }
        throw new IllegalStateException("Failed creating virtual display for a " + dVar.f8462b + " with id: " + dVar.f8461a);
    }

    private void R() {
        while (this.f10240k.size() > 0) {
            this.f10251v.i(this.f10240k.keyAt(0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(int i10) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= i10) {
            return;
        }
        throw new IllegalStateException("Trying to use platform views with API " + i11 + ", required API level is: " + i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(m.d dVar) {
        if (B0(dVar.f8467g)) {
            return;
        }
        throw new IllegalStateException("Trying to create a view with unknown direction value: " + dVar.f8467g + "(view id: " + dVar.f8461a + ")");
    }

    private void U(boolean z9) {
        for (int i10 = 0; i10 < this.f10242m.size(); i10++) {
            int keyAt = this.f10242m.keyAt(i10);
            c valueAt = this.f10242m.valueAt(i10);
            if (this.f10247r.contains(Integer.valueOf(keyAt))) {
                this.f10233d.m(valueAt);
                z9 &= valueAt.d();
            } else {
                if (!this.f10245p) {
                    valueAt.c();
                }
                valueAt.setVisibility(8);
                this.f10233d.removeView(valueAt);
            }
        }
        for (int i11 = 0; i11 < this.f10241l.size(); i11++) {
            int keyAt2 = this.f10241l.keyAt(i11);
            w6.a aVar = this.f10241l.get(keyAt2);
            if (!this.f10248s.contains(Integer.valueOf(keyAt2)) || (!z9 && this.f10246q)) {
                aVar.setVisibility(8);
            } else {
                aVar.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float V() {
        return this.f10232c.getResources().getDisplayMetrics().density;
    }

    private void Y() {
        if (!this.f10246q || this.f10245p) {
            return;
        }
        this.f10233d.p();
        this.f10245p = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(m.d dVar, View view, boolean z9) {
        if (z9) {
            this.f10236g.d(dVar.f8461a);
            return;
        }
        io.flutter.plugin.editing.k kVar = this.f10235f;
        if (kVar != null) {
            kVar.k(dVar.f8461a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(m.d dVar, View view, boolean z9) {
        if (z9) {
            this.f10236g.d(dVar.f8461a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(int i10, View view, boolean z9) {
        if (z9) {
            this.f10236g.d(i10);
            return;
        }
        io.flutter.plugin.editing.k kVar = this.f10235f;
        if (kVar != null) {
            kVar.k(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0() {
        U(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(i0 i0Var) {
        io.flutter.plugin.editing.k kVar = this.f10235f;
        if (kVar == null) {
            return;
        }
        kVar.t();
        i0Var.h();
    }

    private static p e0(TextureRegistry textureRegistry) {
        if (f10229y && Build.VERSION.SDK_INT >= 29) {
            TextureRegistry.SurfaceProducer j10 = textureRegistry.j();
            r6.b.e("PlatformViewsController", "PlatformView is using SurfaceProducer backend");
            return new f0(j10);
        } else if (!f10228x || Build.VERSION.SDK_INT < 29) {
            TextureRegistry.SurfaceTextureEntry k10 = textureRegistry.k();
            r6.b.e("PlatformViewsController", "PlatformView is using SurfaceTexture backend");
            return new h0(k10);
        } else {
            TextureRegistry.ImageTextureEntry g10 = textureRegistry.g();
            r6.b.e("PlatformViewsController", "PlatformView is using ImageReader backend");
            return new b(g10);
        }
    }

    private void f0(k kVar) {
        io.flutter.embedding.android.t tVar = this.f10233d;
        if (tVar == null) {
            r6.b.e("PlatformViewsController", "null flutterView");
        } else {
            kVar.onFlutterViewAttached(tVar);
        }
    }

    private static MotionEvent.PointerCoords p0(Object obj, float f10) {
        List list = (List) obj;
        MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
        pointerCoords.orientation = (float) ((Double) list.get(0)).doubleValue();
        pointerCoords.pressure = (float) ((Double) list.get(1)).doubleValue();
        pointerCoords.size = (float) ((Double) list.get(2)).doubleValue();
        double d10 = f10;
        pointerCoords.toolMajor = (float) (((Double) list.get(3)).doubleValue() * d10);
        pointerCoords.toolMinor = (float) (((Double) list.get(4)).doubleValue() * d10);
        pointerCoords.touchMajor = (float) (((Double) list.get(5)).doubleValue() * d10);
        pointerCoords.touchMinor = (float) (((Double) list.get(6)).doubleValue() * d10);
        pointerCoords.x = (float) (((Double) list.get(7)).doubleValue() * d10);
        pointerCoords.y = (float) (((Double) list.get(8)).doubleValue() * d10);
        return pointerCoords;
    }

    private static List<MotionEvent.PointerCoords> q0(Object obj, float f10) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (List) obj) {
            arrayList.add(p0(obj2, f10));
        }
        return arrayList;
    }

    private static MotionEvent.PointerProperties r0(Object obj) {
        List list = (List) obj;
        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
        pointerProperties.id = ((Integer) list.get(0)).intValue();
        pointerProperties.toolType = ((Integer) list.get(1)).intValue();
        return pointerProperties;
    }

    private static List<MotionEvent.PointerProperties> s0(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (List) obj) {
            arrayList.add(r0(obj2));
        }
        return arrayList;
    }

    private void t0() {
        if (this.f10233d == null) {
            r6.b.b("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            return;
        }
        for (int i10 = 0; i10 < this.f10242m.size(); i10++) {
            this.f10233d.removeView(this.f10242m.valueAt(i10));
        }
        this.f10242m.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int v0(double d10) {
        return w0(d10, V());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int w0(double d10, float f10) {
        return (int) Math.round(d10 / f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int y0(double d10) {
        return (int) Math.round(d10 * V());
    }

    private static void z0(MotionEvent motionEvent, MotionEvent.PointerCoords[] pointerCoordsArr) {
        if (pointerCoordsArr.length < 1) {
            return;
        }
        motionEvent.offsetLocation(pointerCoordsArr[0].x - motionEvent.getX(), pointerCoordsArr[0].y - motionEvent.getY());
    }

    public void C(Context context, TextureRegistry textureRegistry, t6.a aVar) {
        if (this.f10232c != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        this.f10232c = context;
        this.f10234e = textureRegistry;
        e7.m mVar = new e7.m(aVar);
        this.f10236g = mVar;
        mVar.e(this.f10251v);
    }

    public void D(io.flutter.plugin.editing.k kVar) {
        this.f10235f = kVar;
    }

    public void E(FlutterRenderer flutterRenderer) {
        this.f10231b = new io.flutter.embedding.android.a(flutterRenderer, true);
    }

    public void F(io.flutter.embedding.android.t tVar) {
        this.f10233d = tVar;
        for (int i10 = 0; i10 < this.f10243n.size(); i10++) {
            this.f10233d.addView(this.f10243n.valueAt(i10));
        }
        for (int i11 = 0; i11 < this.f10241l.size(); i11++) {
            this.f10233d.addView(this.f10241l.valueAt(i11));
        }
        for (int i12 = 0; i12 < this.f10240k.size(); i12++) {
            this.f10240k.valueAt(i12).onFlutterViewAttached(this.f10233d);
        }
    }

    public boolean G(View view) {
        if (view != null && this.f10239j.containsKey(view.getContext())) {
            View view2 = this.f10239j.get(view.getContext());
            if (view2 == view) {
                return true;
            }
            return view2.checkInputConnectionProxy(view);
        }
        return false;
    }

    @TargetApi(23)
    public long I(k kVar, final m.d dVar) {
        r rVar;
        long j10;
        S(23);
        r6.b.e("PlatformViewsController", "Hosting view in view hierarchy for platform view: " + dVar.f8461a);
        int y02 = y0(dVar.f8463c);
        int y03 = y0(dVar.f8464d);
        if (this.f10250u) {
            rVar = new r(this.f10232c);
            j10 = -1;
        } else {
            p e02 = e0(this.f10234e);
            r rVar2 = new r(this.f10232c, e02);
            long id = e02.getId();
            rVar = rVar2;
            j10 = id;
        }
        rVar.setTouchProcessor(this.f10231b);
        rVar.b(y02, y03);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(y02, y03);
        int y04 = y0(dVar.f8465e);
        int y05 = y0(dVar.f8466f);
        layoutParams.topMargin = y04;
        layoutParams.leftMargin = y05;
        rVar.setLayoutParams(layoutParams);
        View view = kVar.getView();
        view.setLayoutParams(new FrameLayout.LayoutParams(y02, y03));
        view.setImportantForAccessibility(4);
        rVar.addView(view);
        rVar.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.v
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z9) {
                y.this.Z(dVar, view2, z9);
            }
        });
        this.f10233d.addView(rVar);
        this.f10243n.append(dVar.f8461a, rVar);
        f0(kVar);
        return j10;
    }

    public FlutterOverlaySurface K() {
        return L(new c(this.f10233d.getContext(), this.f10233d.getWidth(), this.f10233d.getHeight(), this.f10237h));
    }

    public FlutterOverlaySurface L(c cVar) {
        int i10 = this.f10244o;
        this.f10244o = i10 + 1;
        this.f10242m.put(i10, cVar);
        return new FlutterOverlaySurface(i10, cVar.getSurface());
    }

    public k M(m.d dVar, boolean z9) {
        l b10 = this.f10230a.b(dVar.f8462b);
        if (b10 == null) {
            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + dVar.f8462b);
        }
        k create = b10.create(z9 ? new MutableContextWrapper(this.f10232c) : this.f10232c, dVar.f8461a, dVar.f8469i != null ? b10.getCreateArgsCodec().b(dVar.f8469i) : null);
        View view = create.getView();
        if (view != null) {
            view.setLayoutDirection(dVar.f8467g);
            this.f10240k.put(dVar.f8461a, create);
            f0(create);
            return create;
        }
        throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
    }

    public void N() {
        for (int i10 = 0; i10 < this.f10242m.size(); i10++) {
            c valueAt = this.f10242m.valueAt(i10);
            valueAt.c();
            valueAt.g();
        }
    }

    public void O() {
        e7.m mVar = this.f10236g;
        if (mVar != null) {
            mVar.e(null);
        }
        N();
        this.f10236g = null;
        this.f10232c = null;
        this.f10234e = null;
    }

    public void P() {
        for (int i10 = 0; i10 < this.f10243n.size(); i10++) {
            this.f10233d.removeView(this.f10243n.valueAt(i10));
        }
        for (int i11 = 0; i11 < this.f10241l.size(); i11++) {
            this.f10233d.removeView(this.f10241l.valueAt(i11));
        }
        N();
        t0();
        this.f10233d = null;
        this.f10245p = false;
        for (int i12 = 0; i12 < this.f10240k.size(); i12++) {
            this.f10240k.valueAt(i12).onFlutterViewDetached();
        }
    }

    public void Q() {
        this.f10235f = null;
    }

    public m W() {
        return this.f10230a;
    }

    void X(final int i10) {
        k kVar = this.f10240k.get(i10);
        if (kVar == null) {
            throw new IllegalStateException("Platform view hasn't been initialized from the platform view channel.");
        }
        if (this.f10241l.get(i10) != null) {
            return;
        }
        View view = kVar.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        if (view.getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        Context context = this.f10232c;
        w6.a aVar = new w6.a(context, context.getResources().getDisplayMetrics().density, this.f10231b);
        aVar.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.t
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z9) {
                y.this.b0(i10, view2, z9);
            }
        });
        this.f10241l.put(i10, aVar);
        view.setImportantForAccessibility(4);
        aVar.addView(view);
        this.f10233d.addView(aVar);
    }

    @Override // io.flutter.plugin.platform.s
    public void a(io.flutter.view.f fVar) {
        this.f10237h.c(fVar);
    }

    @Override // io.flutter.plugin.platform.s
    public View b(int i10) {
        if (c(i10)) {
            return this.f10238i.get(Integer.valueOf(i10)).g();
        }
        k kVar = this.f10240k.get(i10);
        if (kVar == null) {
            return null;
        }
        return kVar.getView();
    }

    @Override // io.flutter.plugin.platform.s
    public boolean c(int i10) {
        return this.f10238i.containsKey(Integer.valueOf(i10));
    }

    @Override // io.flutter.plugin.platform.s
    public void d() {
        this.f10237h.c(null);
    }

    public void g0() {
    }

    public void h0() {
        this.f10247r.clear();
        this.f10248s.clear();
    }

    public void i0() {
        R();
    }

    public void j0(int i10, int i11, int i12, int i13, int i14) {
        if (this.f10242m.get(i10) == null) {
            throw new IllegalStateException("The overlay surface (id:" + i10 + ") doesn't exist");
        }
        Y();
        c cVar = this.f10242m.get(i10);
        if (cVar.getParent() == null) {
            this.f10233d.addView(cVar);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i13, i14);
        layoutParams.leftMargin = i11;
        layoutParams.topMargin = i12;
        cVar.setLayoutParams(layoutParams);
        cVar.setVisibility(0);
        cVar.bringToFront();
        this.f10247r.add(Integer.valueOf(i10));
    }

    public void k0(int i10, int i11, int i12, int i13, int i14, int i15, int i16, FlutterMutatorsStack flutterMutatorsStack) {
        Y();
        X(i10);
        w6.a aVar = this.f10241l.get(i10);
        aVar.a(flutterMutatorsStack, i11, i12, i13, i14);
        aVar.setVisibility(0);
        aVar.bringToFront();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i15, i16);
        View view = this.f10240k.get(i10).getView();
        if (view != null) {
            view.setLayoutParams(layoutParams);
            view.bringToFront();
        }
        this.f10248s.add(Integer.valueOf(i10));
    }

    public void l0() {
        boolean z9 = false;
        if (this.f10245p && this.f10248s.isEmpty()) {
            this.f10245p = false;
            this.f10233d.A(new Runnable() { // from class: io.flutter.plugin.platform.u
                @Override // java.lang.Runnable
                public final void run() {
                    y.this.c0();
                }
            });
            return;
        }
        if (this.f10245p && this.f10233d.j()) {
            z9 = true;
        }
        U(z9);
    }

    public void m0() {
        R();
    }

    public void n0() {
        for (i0 i0Var : this.f10238i.values()) {
            i0Var.j();
        }
    }

    public void o0(int i10) {
        if (i10 < 40) {
            return;
        }
        for (i0 i0Var : this.f10238i.values()) {
            i0Var.a();
        }
    }

    public void u0(boolean z9) {
        this.f10250u = z9;
    }

    public MotionEvent x0(float f10, m.f fVar, boolean z9) {
        MotionEvent b10 = this.f10249t.b(d0.a.c(fVar.f8488p));
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) q0(fVar.f8479g, f10).toArray(new MotionEvent.PointerCoords[fVar.f8477e]);
        if (z9 || b10 == null) {
            return MotionEvent.obtain(fVar.f8474b.longValue(), fVar.f8475c.longValue(), fVar.f8476d, fVar.f8477e, (MotionEvent.PointerProperties[]) s0(fVar.f8478f).toArray(new MotionEvent.PointerProperties[fVar.f8477e]), pointerCoordsArr, fVar.f8480h, fVar.f8481i, fVar.f8482j, fVar.f8483k, fVar.f8484l, fVar.f8485m, fVar.f8486n, fVar.f8487o);
        }
        z0(b10, pointerCoordsArr);
        return b10;
    }
}
