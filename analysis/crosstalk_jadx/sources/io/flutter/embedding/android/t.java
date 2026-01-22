package io.flutter.embedding.android;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.WindowInsets;
import android.view.WindowInsets$Type;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textservice.SpellCheckerInfo;
import android.view.textservice.TextServicesManager;
import android.widget.FrameLayout;
import androidx.window.java.layout.WindowInfoTrackerCallbackAdapter;
import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowInfoTracker;
import androidx.window.layout.WindowLayoutInfo;
import e7.p;
import h7.b;
import io.flutter.embedding.android.b0;
import io.flutter.embedding.android.l;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.view.f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
/* loaded from: classes.dex */
public class t extends FrameLayout implements b.c, b0.e {
    private final w0.a<WindowLayoutInfo> A;

    /* renamed from: e  reason: collision with root package name */
    private m f9914e;

    /* renamed from: f  reason: collision with root package name */
    private n f9915f;

    /* renamed from: g  reason: collision with root package name */
    private l f9916g;

    /* renamed from: h  reason: collision with root package name */
    io.flutter.embedding.engine.renderer.e f9917h;

    /* renamed from: i  reason: collision with root package name */
    private io.flutter.embedding.engine.renderer.e f9918i;

    /* renamed from: j  reason: collision with root package name */
    private final Set<io.flutter.embedding.engine.renderer.d> f9919j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f9920k;

    /* renamed from: l  reason: collision with root package name */
    private io.flutter.embedding.engine.a f9921l;

    /* renamed from: m  reason: collision with root package name */
    private final Set<f> f9922m;

    /* renamed from: n  reason: collision with root package name */
    private h7.b f9923n;

    /* renamed from: o  reason: collision with root package name */
    private io.flutter.plugin.editing.k f9924o;

    /* renamed from: p  reason: collision with root package name */
    private io.flutter.plugin.editing.d f9925p;

    /* renamed from: q  reason: collision with root package name */
    private g7.b f9926q;

    /* renamed from: r  reason: collision with root package name */
    private b0 f9927r;

    /* renamed from: s  reason: collision with root package name */
    private io.flutter.embedding.android.a f9928s;

    /* renamed from: t  reason: collision with root package name */
    private io.flutter.view.f f9929t;

    /* renamed from: u  reason: collision with root package name */
    private TextServicesManager f9930u;

    /* renamed from: v  reason: collision with root package name */
    private g0 f9931v;

    /* renamed from: w  reason: collision with root package name */
    private final FlutterRenderer.g f9932w;

    /* renamed from: x  reason: collision with root package name */
    private final f.k f9933x;

    /* renamed from: y  reason: collision with root package name */
    private final ContentObserver f9934y;

    /* renamed from: z  reason: collision with root package name */
    private final io.flutter.embedding.engine.renderer.d f9935z;

    /* loaded from: classes.dex */
    class a implements f.k {
        a() {
        }

        @Override // io.flutter.view.f.k
        public void a(boolean z9, boolean z10) {
            t.this.z(z9, z10);
        }
    }

    /* loaded from: classes.dex */
    class b extends ContentObserver {
        b(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z9) {
            super.onChange(z9);
            if (t.this.f9921l == null) {
                return;
            }
            r6.b.f("FlutterView", "System settings changed. Sending user settings to Flutter.");
            t.this.B();
        }
    }

    /* loaded from: classes.dex */
    class c implements io.flutter.embedding.engine.renderer.d {
        c() {
        }

        @Override // io.flutter.embedding.engine.renderer.d
        public void b() {
            t.this.f9920k = false;
            for (io.flutter.embedding.engine.renderer.d dVar : t.this.f9919j) {
                dVar.b();
            }
        }

        @Override // io.flutter.embedding.engine.renderer.d
        public void e() {
            t.this.f9920k = true;
            for (io.flutter.embedding.engine.renderer.d dVar : t.this.f9919j) {
                dVar.e();
            }
        }
    }

    /* loaded from: classes.dex */
    class d implements w0.a<WindowLayoutInfo> {
        d() {
        }

        @Override // w0.a
        /* renamed from: a */
        public void accept(WindowLayoutInfo windowLayoutInfo) {
            t.this.setWindowInfoListenerDisplayFeatures(windowLayoutInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements io.flutter.embedding.engine.renderer.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FlutterRenderer f9940a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f9941b;

        e(FlutterRenderer flutterRenderer, Runnable runnable) {
            this.f9940a = flutterRenderer;
            this.f9941b = runnable;
        }

        @Override // io.flutter.embedding.engine.renderer.d
        public void b() {
        }

        @Override // io.flutter.embedding.engine.renderer.d
        public void e() {
            this.f9940a.t(this);
            this.f9941b.run();
            t tVar = t.this;
            if ((tVar.f9917h instanceof l) || tVar.f9916g == null) {
                return;
            }
            t.this.f9916g.c();
            t.this.x();
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        void a();

        void b(io.flutter.embedding.engine.a aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum g {
        NONE,
        LEFT,
        RIGHT,
        BOTH
    }

    private t(Context context, AttributeSet attributeSet, m mVar) {
        super(context, attributeSet);
        this.f9919j = new HashSet();
        this.f9922m = new HashSet();
        this.f9932w = new FlutterRenderer.g();
        this.f9933x = new a();
        this.f9934y = new b(new Handler(Looper.getMainLooper()));
        this.f9935z = new c();
        this.A = new d();
        this.f9914e = mVar;
        this.f9917h = mVar;
        u();
    }

    private t(Context context, AttributeSet attributeSet, n nVar) {
        super(context, attributeSet);
        this.f9919j = new HashSet();
        this.f9922m = new HashSet();
        this.f9932w = new FlutterRenderer.g();
        this.f9933x = new a();
        this.f9934y = new b(new Handler(Looper.getMainLooper()));
        this.f9935z = new c();
        this.A = new d();
        this.f9915f = nVar;
        this.f9917h = nVar;
        u();
    }

    public t(Context context, m mVar) {
        this(context, (AttributeSet) null, mVar);
    }

    public t(Context context, n nVar) {
        this(context, (AttributeSet) null, nVar);
    }

    private void C() {
        if (!v()) {
            r6.b.g("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        this.f9932w.f10055a = getResources().getDisplayMetrics().density;
        this.f9932w.f10070p = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f9921l.s().x(this.f9932w);
    }

    private g o() {
        Context context = getContext();
        int i10 = context.getResources().getConfiguration().orientation;
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i10 == 2) {
            if (rotation == 1) {
                return g.RIGHT;
            }
            if (rotation == 3) {
                return Build.VERSION.SDK_INT >= 23 ? g.LEFT : g.RIGHT;
            } else if (rotation == 0 || rotation == 2) {
                return g.BOTH;
            }
        }
        return g.NONE;
    }

    private int t(WindowInsets windowInsets) {
        if (windowInsets.getSystemWindowInsetBottom() < getRootView().getHeight() * 0.18d) {
            return 0;
        }
        return windowInsets.getSystemWindowInsetBottom();
    }

    private void u() {
        View view;
        r6.b.f("FlutterView", "Initializing FlutterView");
        if (this.f9914e != null) {
            r6.b.f("FlutterView", "Internally using a FlutterSurfaceView.");
            view = this.f9914e;
        } else if (this.f9915f != null) {
            r6.b.f("FlutterView", "Internally using a FlutterTextureView.");
            view = this.f9915f;
        } else {
            r6.b.f("FlutterView", "Internally using a FlutterImageView.");
            view = this.f9916g;
        }
        addView(view);
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean w(SpellCheckerInfo spellCheckerInfo) {
        return spellCheckerInfo.getPackageName().equals("com.google.android.inputmethod.latin");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        l lVar = this.f9916g;
        if (lVar != null) {
            lVar.g();
            removeView(this.f9916g);
            this.f9916g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(boolean z9, boolean z10) {
        boolean z11 = false;
        if (!this.f9921l.s().n() && !z9 && !z10) {
            z11 = true;
        }
        setWillNotDraw(z11);
    }

    public void A(Runnable runnable) {
        if (this.f9916g == null) {
            r6.b.f("FlutterView", "Tried to revert the image view, but no image view is used.");
            return;
        }
        io.flutter.embedding.engine.renderer.e eVar = this.f9918i;
        if (eVar == null) {
            r6.b.f("FlutterView", "Tried to revert the image view, but no previous surface was used.");
            return;
        }
        this.f9917h = eVar;
        this.f9918i = null;
        FlutterRenderer s9 = this.f9921l.s();
        if (this.f9921l != null && s9 != null) {
            this.f9917h.a();
            s9.f(new e(s9, runnable));
            return;
        }
        this.f9916g.c();
        x();
        runnable.run();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
        if (r3 != false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void B() {
        boolean z9;
        List enabledSpellCheckerInfos;
        Stream stream;
        boolean isSpellCheckerEnabled;
        p.c cVar = (getResources().getConfiguration().uiMode & 48) == 32 ? p.c.dark : p.c.light;
        TextServicesManager textServicesManager = this.f9930u;
        if (textServicesManager != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                enabledSpellCheckerInfos = textServicesManager.getEnabledSpellCheckerInfos();
                stream = enabledSpellCheckerInfos.stream();
                boolean anyMatch = stream.anyMatch(new Predicate() { // from class: io.flutter.embedding.android.s
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        boolean w9;
                        w9 = t.w((SpellCheckerInfo) obj);
                        return w9;
                    }
                });
                isSpellCheckerEnabled = this.f9930u.isSpellCheckerEnabled();
                if (isSpellCheckerEnabled) {
                }
            }
            z9 = true;
            this.f9921l.u().d().f(getResources().getConfiguration().fontScale).c(getResources().getDisplayMetrics()).d(z9).b(Settings.System.getInt(getContext().getContentResolver(), "show_password", 1) == 1).g(DateFormat.is24HourFormat(getContext())).e(cVar).a();
        }
        z9 = false;
        this.f9921l.u().d().f(getResources().getConfiguration().fontScale).c(getResources().getDisplayMetrics()).d(z9).b(Settings.System.getInt(getContext().getContentResolver(), "show_password", 1) == 1).g(DateFormat.is24HourFormat(getContext())).e(cVar).a();
    }

    @Override // android.view.View
    public void autofill(SparseArray<AutofillValue> sparseArray) {
        this.f9924o.j(sparseArray);
    }

    @Override // h7.b.c
    @TargetApi(24)
    public PointerIcon c(int i10) {
        return PointerIcon.getSystemIcon(getContext(), i10);
    }

    @Override // android.view.View
    public boolean checkInputConnectionProxy(View view) {
        io.flutter.embedding.engine.a aVar = this.f9921l;
        return aVar != null ? aVar.p().G(view) : super.checkInputConnectionProxy(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        return (v() && this.f9927r.a(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // io.flutter.embedding.android.b0.e
    public void f(KeyEvent keyEvent) {
        getRootView().dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        io.flutter.view.f fVar = this.f9929t;
        if (fVar == null || !fVar.C()) {
            return null;
        }
        return this.f9929t;
    }

    public io.flutter.embedding.engine.a getAttachedFlutterEngine() {
        return this.f9921l;
    }

    @Override // io.flutter.embedding.android.b0.e
    public f7.c getBinaryMessenger() {
        return this.f9921l.j();
    }

    public l getCurrentImageSurface() {
        return this.f9916g;
    }

    public boolean j() {
        l lVar = this.f9916g;
        if (lVar != null) {
            return lVar.d();
        }
        return false;
    }

    public void k(io.flutter.embedding.engine.renderer.d dVar) {
        this.f9919j.add(dVar);
    }

    @Override // io.flutter.embedding.android.b0.e
    public boolean l(KeyEvent keyEvent) {
        return this.f9924o.q(keyEvent);
    }

    public void m(l lVar) {
        io.flutter.embedding.engine.a aVar = this.f9921l;
        if (aVar != null) {
            lVar.b(aVar.s());
        }
    }

    public void n(io.flutter.embedding.engine.a aVar) {
        r6.b.f("FlutterView", "Attaching to a FlutterEngine: " + aVar);
        if (v()) {
            if (aVar == this.f9921l) {
                r6.b.f("FlutterView", "Already attached to this engine. Doing nothing.");
                return;
            } else {
                r6.b.f("FlutterView", "Currently attached to a different engine. Detaching and then attaching to new engine.");
                s();
            }
        }
        this.f9921l = aVar;
        FlutterRenderer s9 = aVar.s();
        this.f9920k = s9.m();
        this.f9917h.b(s9);
        s9.f(this.f9935z);
        if (Build.VERSION.SDK_INT >= 24) {
            this.f9923n = new h7.b(this, this.f9921l.m());
        }
        this.f9924o = new io.flutter.plugin.editing.k(this, this.f9921l.x(), this.f9921l.p());
        try {
            TextServicesManager textServicesManager = (TextServicesManager) getContext().getSystemService("textservices");
            this.f9930u = textServicesManager;
            this.f9925p = new io.flutter.plugin.editing.d(textServicesManager, this.f9921l.v());
        } catch (Exception unused) {
            r6.b.b("FlutterView", "TextServicesManager not supported by device, spell check disabled.");
        }
        this.f9926q = this.f9921l.l();
        this.f9927r = new b0(this);
        this.f9928s = new io.flutter.embedding.android.a(this.f9921l.s(), false);
        io.flutter.view.f fVar = new io.flutter.view.f(this, aVar.h(), (AccessibilityManager) getContext().getSystemService("accessibility"), getContext().getContentResolver(), this.f9921l.p());
        this.f9929t = fVar;
        fVar.a0(this.f9933x);
        z(this.f9929t.C(), this.f9929t.E());
        this.f9921l.p().a(this.f9929t);
        this.f9921l.p().E(this.f9921l.s());
        this.f9924o.p().restartInput(this);
        B();
        getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("show_password"), false, this.f9934y);
        C();
        aVar.p().F(this);
        for (f fVar2 : this.f9922m) {
            fVar2.b(aVar);
        }
        if (this.f9920k) {
            this.f9935z.e();
        }
    }

    @Override // android.view.View
    @SuppressLint({"InlinedApi", "NewApi"})
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        Insets insets;
        Insets insets2;
        Insets insets3;
        DisplayCutout displayCutout;
        Insets waterfallInsets;
        Insets systemGestureInsets;
        WindowInsets onApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 == 29) {
            systemGestureInsets = windowInsets.getSystemGestureInsets();
            FlutterRenderer.g gVar = this.f9932w;
            gVar.f10066l = systemGestureInsets.top;
            gVar.f10067m = systemGestureInsets.right;
            gVar.f10068n = systemGestureInsets.bottom;
            gVar.f10069o = systemGestureInsets.left;
        }
        boolean z9 = (getWindowSystemUiVisibility() & 4) == 0;
        boolean z10 = (getWindowSystemUiVisibility() & 2) == 0;
        if (i10 >= 30) {
            int navigationBars = z10 ? 0 | WindowInsets$Type.navigationBars() : 0;
            if (z9) {
                navigationBars |= WindowInsets$Type.statusBars();
            }
            insets = windowInsets.getInsets(navigationBars);
            FlutterRenderer.g gVar2 = this.f9932w;
            gVar2.f10058d = insets.top;
            gVar2.f10059e = insets.right;
            gVar2.f10060f = insets.bottom;
            gVar2.f10061g = insets.left;
            insets2 = windowInsets.getInsets(WindowInsets$Type.ime());
            FlutterRenderer.g gVar3 = this.f9932w;
            gVar3.f10062h = insets2.top;
            gVar3.f10063i = insets2.right;
            gVar3.f10064j = insets2.bottom;
            gVar3.f10065k = insets2.left;
            insets3 = windowInsets.getInsets(WindowInsets$Type.systemGestures());
            FlutterRenderer.g gVar4 = this.f9932w;
            gVar4.f10066l = insets3.top;
            gVar4.f10067m = insets3.right;
            gVar4.f10068n = insets3.bottom;
            gVar4.f10069o = insets3.left;
            displayCutout = windowInsets.getDisplayCutout();
            if (displayCutout != null) {
                waterfallInsets = displayCutout.getWaterfallInsets();
                FlutterRenderer.g gVar5 = this.f9932w;
                gVar5.f10058d = Math.max(Math.max(gVar5.f10058d, waterfallInsets.top), displayCutout.getSafeInsetTop());
                FlutterRenderer.g gVar6 = this.f9932w;
                gVar6.f10059e = Math.max(Math.max(gVar6.f10059e, waterfallInsets.right), displayCutout.getSafeInsetRight());
                FlutterRenderer.g gVar7 = this.f9932w;
                gVar7.f10060f = Math.max(Math.max(gVar7.f10060f, waterfallInsets.bottom), displayCutout.getSafeInsetBottom());
                FlutterRenderer.g gVar8 = this.f9932w;
                gVar8.f10061g = Math.max(Math.max(gVar8.f10061g, waterfallInsets.left), displayCutout.getSafeInsetLeft());
            }
        } else {
            g gVar9 = g.NONE;
            if (!z10) {
                gVar9 = o();
            }
            this.f9932w.f10058d = z9 ? windowInsets.getSystemWindowInsetTop() : 0;
            this.f9932w.f10059e = (gVar9 == g.RIGHT || gVar9 == g.BOTH) ? 0 : windowInsets.getSystemWindowInsetRight();
            this.f9932w.f10060f = (z10 && t(windowInsets) == 0) ? windowInsets.getSystemWindowInsetBottom() : 0;
            this.f9932w.f10061g = (gVar9 == g.LEFT || gVar9 == g.BOTH) ? 0 : windowInsets.getSystemWindowInsetLeft();
            FlutterRenderer.g gVar10 = this.f9932w;
            gVar10.f10062h = 0;
            gVar10.f10063i = 0;
            gVar10.f10064j = t(windowInsets);
            this.f9932w.f10065k = 0;
        }
        r6.b.f("FlutterView", "Updating window insets (onApplyWindowInsets()):\nStatus bar insets: Top: " + this.f9932w.f10058d + ", Left: " + this.f9932w.f10061g + ", Right: " + this.f9932w.f10059e + "\nKeyboard insets: Bottom: " + this.f9932w.f10064j + ", Left: " + this.f9932w.f10065k + ", Right: " + this.f9932w.f10063i + "System Gesture Insets - Left: " + this.f9932w.f10069o + ", Top: " + this.f9932w.f10066l + ", Right: " + this.f9932w.f10067m + ", Bottom: " + this.f9932w.f10064j);
        C();
        return onApplyWindowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9931v = r();
        Activity e10 = m7.h.e(getContext());
        g0 g0Var = this.f9931v;
        if (g0Var == null || e10 == null) {
            return;
        }
        g0Var.a(e10, androidx.core.content.a.g(getContext()), this.A);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f9921l != null) {
            r6.b.f("FlutterView", "Configuration changed. Sending locales and user settings to Flutter.");
            this.f9926q.d(configuration);
            B();
            m7.h.c(getContext(), this.f9921l);
        }
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return !v() ? super.onCreateInputConnection(editorInfo) : this.f9924o.n(this, this.f9927r, editorInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        g0 g0Var = this.f9931v;
        if (g0Var != null) {
            g0Var.b(this.A);
        }
        this.f9931v = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (v() && this.f9928s.j(motionEvent, getContext())) {
            return true;
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        return !v() ? super.onHoverEvent(motionEvent) : this.f9929t.L(motionEvent);
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i10) {
        super.onProvideAutofillVirtualStructure(viewStructure, i10);
        this.f9924o.y(viewStructure, i10);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        r6.b.f("FlutterView", "Size changed. Sending Flutter new viewport metrics. FlutterView was " + i12 + " x " + i13 + ", it is now " + i10 + " x " + i11);
        FlutterRenderer.g gVar = this.f9932w;
        gVar.f10056b = i10;
        gVar.f10057c = i11;
        C();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (v()) {
            requestUnbufferedDispatch(motionEvent);
            return this.f9928s.k(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void p() {
        this.f9917h.f();
        l lVar = this.f9916g;
        if (lVar == null) {
            l q10 = q();
            this.f9916g = q10;
            addView(q10);
        } else {
            lVar.k(getWidth(), getHeight());
        }
        this.f9918i = this.f9917h;
        l lVar2 = this.f9916g;
        this.f9917h = lVar2;
        io.flutter.embedding.engine.a aVar = this.f9921l;
        if (aVar != null) {
            lVar2.b(aVar.s());
        }
    }

    public l q() {
        return new l(getContext(), getWidth(), getHeight(), l.b.background);
    }

    protected g0 r() {
        try {
            return new g0(new WindowInfoTrackerCallbackAdapter(WindowInfoTracker.Companion.getOrCreate(getContext())));
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }

    public void s() {
        r6.b.f("FlutterView", "Detaching from a FlutterEngine: " + this.f9921l);
        if (!v()) {
            r6.b.f("FlutterView", "FlutterView not attached to an engine. Not detaching.");
            return;
        }
        for (f fVar : this.f9922m) {
            fVar.a();
        }
        getContext().getContentResolver().unregisterContentObserver(this.f9934y);
        this.f9921l.p().P();
        this.f9921l.p().d();
        this.f9929t.S();
        this.f9929t = null;
        this.f9924o.p().restartInput(this);
        this.f9924o.o();
        this.f9927r.d();
        io.flutter.plugin.editing.d dVar = this.f9925p;
        if (dVar != null) {
            dVar.b();
        }
        h7.b bVar = this.f9923n;
        if (bVar != null) {
            bVar.c();
        }
        FlutterRenderer s9 = this.f9921l.s();
        this.f9920k = false;
        s9.t(this.f9935z);
        s9.z();
        s9.w(false);
        io.flutter.embedding.engine.renderer.e eVar = this.f9918i;
        if (eVar != null && this.f9917h == this.f9916g) {
            this.f9917h = eVar;
        }
        this.f9917h.c();
        x();
        this.f9918i = null;
        this.f9921l = null;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        io.flutter.embedding.engine.renderer.e eVar = this.f9917h;
        if (eVar instanceof m) {
            ((m) eVar).setVisibility(i10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
        r7 = r7.getDisplayCutout();
     */
    @TargetApi(28)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void setWindowInfoListenerDisplayFeatures(WindowLayoutInfo windowLayoutInfo) {
        DisplayCutout displayCutout;
        List<DisplayFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        ArrayList arrayList = new ArrayList();
        for (DisplayFeature displayFeature : displayFeatures) {
            r6.b.f("FlutterView", "WindowInfoTracker Display Feature reported with bounds = " + displayFeature.getBounds().toString() + " and type = " + displayFeature.getClass().getSimpleName());
            if (displayFeature instanceof FoldingFeature) {
                FoldingFeature foldingFeature = (FoldingFeature) displayFeature;
                arrayList.add(new FlutterRenderer.b(displayFeature.getBounds(), foldingFeature.getOcclusionType() == FoldingFeature.OcclusionType.FULL ? FlutterRenderer.d.HINGE : FlutterRenderer.d.FOLD, foldingFeature.getState() == FoldingFeature.State.FLAT ? FlutterRenderer.c.POSTURE_FLAT : foldingFeature.getState() == FoldingFeature.State.HALF_OPENED ? FlutterRenderer.c.POSTURE_HALF_OPENED : FlutterRenderer.c.UNKNOWN));
            } else {
                arrayList.add(new FlutterRenderer.b(displayFeature.getBounds(), FlutterRenderer.d.UNKNOWN, FlutterRenderer.c.UNKNOWN));
            }
        }
        if (Build.VERSION.SDK_INT >= 28 && (r7 = getRootWindowInsets()) != null && displayCutout != null) {
            for (Rect rect : displayCutout.getBoundingRects()) {
                r6.b.f("FlutterView", "DisplayCutout area reported with bounds = " + rect.toString());
                arrayList.add(new FlutterRenderer.b(rect, FlutterRenderer.d.CUTOUT));
            }
        }
        this.f9932w.f10071q = arrayList;
        C();
    }

    public boolean v() {
        io.flutter.embedding.engine.a aVar = this.f9921l;
        return aVar != null && aVar.s() == this.f9917h.getAttachedRenderer();
    }

    public void y(io.flutter.embedding.engine.renderer.d dVar) {
        this.f9919j.remove(dVar);
    }
}
