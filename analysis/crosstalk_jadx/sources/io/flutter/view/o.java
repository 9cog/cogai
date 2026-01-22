package io.flutter.view;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.text.format.DateFormat;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewStructure;
import android.view.WindowInsets;
import android.view.WindowInsets$Type;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import e7.p;
import f7.c;
import h7.b;
import io.flutter.embedding.android.b0;
import io.flutter.embedding.engine.renderer.SurfaceTextureWrapper;
import io.flutter.view.TextureRegistry;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicLong;
@Deprecated
/* loaded from: classes.dex */
public class o extends SurfaceView implements f7.c, TextureRegistry, b.c, b0.e {

    /* renamed from: e  reason: collision with root package name */
    private final t6.a f10697e;

    /* renamed from: f  reason: collision with root package name */
    private final e7.j f10698f;

    /* renamed from: g  reason: collision with root package name */
    private final e7.p f10699g;

    /* renamed from: h  reason: collision with root package name */
    private final io.flutter.plugin.editing.k f10700h;

    /* renamed from: i  reason: collision with root package name */
    private final g7.b f10701i;

    /* renamed from: j  reason: collision with root package name */
    private final b0 f10702j;

    /* renamed from: k  reason: collision with root package name */
    private final io.flutter.embedding.android.a f10703k;

    /* renamed from: l  reason: collision with root package name */
    private f f10704l;

    /* renamed from: m  reason: collision with root package name */
    private final AtomicLong f10705m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class a implements TextureRegistry.SurfaceTextureEntry {

        /* renamed from: a  reason: collision with root package name */
        private final long f10706a;

        /* renamed from: b  reason: collision with root package name */
        private final SurfaceTextureWrapper f10707b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10708c;

        /* renamed from: d  reason: collision with root package name */
        private SurfaceTexture.OnFrameAvailableListener f10709d = new C0149a();

        /* renamed from: io.flutter.view.o$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0149a implements SurfaceTexture.OnFrameAvailableListener {
            C0149a() {
            }

            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                if (a.this.f10708c) {
                    return;
                }
                o.m(o.this);
            }
        }

        a(long j10, SurfaceTexture surfaceTexture) {
            this.f10706a = j10;
            this.f10707b = new SurfaceTextureWrapper(surfaceTexture);
            surfaceTexture().setOnFrameAvailableListener(this.f10709d, new Handler());
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceTextureEntry
        public long id() {
            return this.f10706a;
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceTextureEntry
        public void release() {
            if (this.f10708c) {
                return;
            }
            this.f10708c = true;
            surfaceTexture().setOnFrameAvailableListener(null);
            this.f10707b.release();
            o.m(o.this);
            throw null;
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceTextureEntry
        public /* synthetic */ void setOnFrameConsumedListener(TextureRegistry.a aVar) {
            p.a(this, aVar);
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceTextureEntry
        public /* synthetic */ void setOnTrimMemoryListener(TextureRegistry.b bVar) {
            p.b(this, bVar);
        }

        @Override // io.flutter.view.TextureRegistry.SurfaceTextureEntry
        public SurfaceTexture surfaceTexture() {
            return this.f10707b.surfaceTexture();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum b {
        NONE,
        LEFT,
        RIGHT,
        BOTH
    }

    static /* synthetic */ n m(o oVar) {
        oVar.getClass();
        return null;
    }

    private b o() {
        Context context = getContext();
        int i10 = context.getResources().getConfiguration().orientation;
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i10 == 2) {
            if (rotation == 1) {
                return b.RIGHT;
            }
            if (rotation == 3) {
                return Build.VERSION.SDK_INT >= 23 ? b.LEFT : b.RIGHT;
            } else if (rotation == 0 || rotation == 2) {
                return b.BOTH;
            }
        }
        return b.NONE;
    }

    private boolean p() {
        return false;
    }

    private void r() {
        f fVar = this.f10704l;
        if (fVar != null) {
            fVar.S();
            this.f10704l = null;
        }
    }

    private void s() {
        this.f10699g.d().f(getResources().getConfiguration().fontScale).g(DateFormat.is24HourFormat(getContext())).e((getResources().getConfiguration().uiMode & 48) == 32 ? p.c.dark : p.c.light).a();
    }

    @Override // f7.c
    public c.InterfaceC0125c a(c.d dVar) {
        return null;
    }

    @Override // android.view.View
    public void autofill(SparseArray<AutofillValue> sparseArray) {
        this.f10700h.j(sparseArray);
    }

    @Override // f7.c
    public /* synthetic */ c.InterfaceC0125c b() {
        return f7.b.a(this);
    }

    @Override // h7.b.c
    @TargetApi(24)
    public PointerIcon c(int i10) {
        return PointerIcon.getSystemIcon(getContext(), i10);
    }

    @Override // android.view.View
    public boolean checkInputConnectionProxy(View view) {
        throw null;
    }

    @Override // f7.c
    public void d(String str, ByteBuffer byteBuffer, c.b bVar) {
        if (p()) {
            throw null;
        }
        r6.b.a("FlutterView", "FlutterView.send called on a detached view, channel=" + str);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        r6.b.b("FlutterView", "dispatchKeyEvent: " + keyEvent.toString());
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        return (p() && this.f10702j.a(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // f7.c
    public void e(String str, ByteBuffer byteBuffer) {
        d(str, byteBuffer, null);
    }

    @Override // io.flutter.embedding.android.b0.e
    public void f(KeyEvent keyEvent) {
        getRootView().dispatchKeyEvent(keyEvent);
    }

    @Override // io.flutter.view.TextureRegistry
    public TextureRegistry.ImageTextureEntry g() {
        throw new UnsupportedOperationException("Image textures are not supported in this mode.");
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        f fVar = this.f10704l;
        if (fVar == null || !fVar.C()) {
            return null;
        }
        return this.f10704l;
    }

    @Override // io.flutter.embedding.android.b0.e
    public f7.c getBinaryMessenger() {
        return this;
    }

    public Bitmap getBitmap() {
        n();
        throw null;
    }

    public t6.a getDartExecutor() {
        return this.f10697e;
    }

    float getDevicePixelRatio() {
        throw null;
    }

    public n getFlutterNativeView() {
        return null;
    }

    public s6.a getPluginRegistry() {
        throw null;
    }

    @Override // f7.c
    public void h(String str, c.a aVar, c.InterfaceC0125c interfaceC0125c) {
        throw null;
    }

    @Override // f7.c
    public void i(String str, c.a aVar) {
        throw null;
    }

    @Override // io.flutter.view.TextureRegistry
    public TextureRegistry.SurfaceProducer j() {
        throw new UnsupportedOperationException("SurfaceProducer textures are not supported in this mode.");
    }

    @Override // io.flutter.view.TextureRegistry
    public TextureRegistry.SurfaceTextureEntry k() {
        return q(new SurfaceTexture(0));
    }

    @Override // io.flutter.embedding.android.b0.e
    public boolean l(KeyEvent keyEvent) {
        return this.f10700h.q(keyEvent);
    }

    void n() {
        if (!p()) {
            throw new AssertionError("Platform view is not attached");
        }
    }

    @Override // android.view.View
    @SuppressLint({"InlinedApi", "NewApi"})
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        Insets systemGestureInsets;
        Insets insets;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 == 29) {
            systemGestureInsets = windowInsets.getSystemGestureInsets();
            int i11 = systemGestureInsets.top;
            throw null;
        }
        boolean z9 = (getWindowSystemUiVisibility() & 4) == 0;
        boolean z10 = (getWindowSystemUiVisibility() & 2) == 0;
        if (i10 >= 30) {
            int navigationBars = z10 ? 0 | WindowInsets$Type.navigationBars() : 0;
            if (z9) {
                navigationBars |= WindowInsets$Type.statusBars();
            }
            insets = windowInsets.getInsets(navigationBars);
            int i12 = insets.top;
            throw null;
        }
        b bVar = b.NONE;
        if (!z10) {
            o();
        }
        if (z9) {
            windowInsets.getSystemWindowInsetTop();
        }
        throw null;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getPluginRegistry();
        throw null;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f10701i.d(configuration);
        s();
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.f10700h.n(this, this.f10702j, editorInfo);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r();
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (p() && this.f10703k.j(motionEvent, getContext())) {
            return true;
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        return !p() ? super.onHoverEvent(motionEvent) : this.f10704l.L(motionEvent);
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i10) {
        super.onProvideAutofillVirtualStructure(viewStructure, i10);
        this.f10700h.y(viewStructure, i10);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        throw null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (p()) {
            requestUnbufferedDispatch(motionEvent);
            return this.f10703k.k(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public TextureRegistry.SurfaceTextureEntry q(SurfaceTexture surfaceTexture) {
        surfaceTexture.detachFromGLContext();
        new a(this.f10705m.getAndIncrement(), surfaceTexture);
        throw null;
    }

    public void setInitialRoute(String str) {
        this.f10698f.c(str);
    }
}
