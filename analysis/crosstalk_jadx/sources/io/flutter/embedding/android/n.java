package io.flutter.embedding.android;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
/* loaded from: classes.dex */
public class n extends TextureView implements io.flutter.embedding.engine.renderer.e {

    /* renamed from: e  reason: collision with root package name */
    private boolean f9908e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f9909f;

    /* renamed from: g  reason: collision with root package name */
    private FlutterRenderer f9910g;

    /* renamed from: h  reason: collision with root package name */
    private Surface f9911h;

    /* renamed from: i  reason: collision with root package name */
    private final TextureView.SurfaceTextureListener f9912i;

    /* loaded from: classes.dex */
    class a implements TextureView.SurfaceTextureListener {
        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            r6.b.f("FlutterTextureView", "SurfaceTextureListener.onSurfaceTextureAvailable()");
            n.this.f9908e = true;
            if (n.this.q()) {
                n.this.m();
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            r6.b.f("FlutterTextureView", "SurfaceTextureListener.onSurfaceTextureDestroyed()");
            n.this.f9908e = false;
            if (n.this.q()) {
                n.this.n();
            }
            if (n.this.f9911h != null) {
                n.this.f9911h.release();
                n.this.f9911h = null;
                return true;
            }
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            r6.b.f("FlutterTextureView", "SurfaceTextureListener.onSurfaceTextureSizeChanged()");
            if (n.this.q()) {
                n.this.l(i10, i11);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    public n(Context context) {
        this(context, null);
    }

    public n(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9908e = false;
        this.f9909f = false;
        this.f9912i = new a();
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(int i10, int i11) {
        if (this.f9910g == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        r6.b.f("FlutterTextureView", "Notifying FlutterRenderer that Android surface size has changed to " + i10 + " x " + i11);
        this.f9910g.A(i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (this.f9910g == null || getSurfaceTexture() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
        }
        Surface surface = this.f9911h;
        if (surface != null) {
            surface.release();
            this.f9911h = null;
        }
        Surface surface2 = new Surface(getSurfaceTexture());
        this.f9911h = surface2;
        this.f9910g.y(surface2, this.f9909f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        FlutterRenderer flutterRenderer = this.f9910g;
        if (flutterRenderer == null) {
            throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
        }
        flutterRenderer.z();
        Surface surface = this.f9911h;
        if (surface != null) {
            surface.release();
            this.f9911h = null;
        }
    }

    private void o() {
        setSurfaceTextureListener(this.f9912i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q() {
        return (this.f9910g == null || this.f9909f) ? false : true;
    }

    @Override // io.flutter.embedding.engine.renderer.e
    public void a() {
        if (this.f9910g == null) {
            r6.b.g("FlutterTextureView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (p()) {
            r6.b.f("FlutterTextureView", "Surface is available for rendering. Connecting FlutterRenderer to Android surface.");
            m();
        }
        this.f9909f = false;
    }

    @Override // io.flutter.embedding.engine.renderer.e
    public void b(FlutterRenderer flutterRenderer) {
        r6.b.f("FlutterTextureView", "Attaching to FlutterRenderer.");
        if (this.f9910g != null) {
            r6.b.f("FlutterTextureView", "Already connected to a FlutterRenderer. Detaching from old one and attaching to new one.");
            this.f9910g.z();
        }
        this.f9910g = flutterRenderer;
        a();
    }

    @Override // io.flutter.embedding.engine.renderer.e
    public void c() {
        if (this.f9910g == null) {
            r6.b.g("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            r6.b.f("FlutterTextureView", "Disconnecting FlutterRenderer from Android surface.");
            n();
        }
        this.f9910g = null;
    }

    @Override // io.flutter.embedding.engine.renderer.e
    public void f() {
        if (this.f9910g == null) {
            r6.b.g("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f9909f = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.e
    public FlutterRenderer getAttachedRenderer() {
        return this.f9910g;
    }

    boolean p() {
        return this.f9908e;
    }

    public void setRenderSurface(Surface surface) {
        this.f9911h = surface;
    }
}
