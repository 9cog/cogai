package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.view.TextureRegistry;
/* loaded from: classes.dex */
final class f implements TextureRegistry.SurfaceProducer, TextureRegistry.GLTextureConsumer {

    /* renamed from: a  reason: collision with root package name */
    private final long f10075a;

    /* renamed from: b  reason: collision with root package name */
    private int f10076b;

    /* renamed from: c  reason: collision with root package name */
    private int f10077c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f10078d;

    /* renamed from: e  reason: collision with root package name */
    private Surface f10079e;

    /* renamed from: f  reason: collision with root package name */
    private final TextureRegistry.SurfaceTextureEntry f10080f;

    /* renamed from: g  reason: collision with root package name */
    private final Handler f10081g;

    /* renamed from: h  reason: collision with root package name */
    private final FlutterJNI f10082h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(long j10, Handler handler, FlutterJNI flutterJNI, TextureRegistry.SurfaceTextureEntry surfaceTextureEntry) {
        this.f10075a = j10;
        this.f10081g = handler;
        this.f10082h = flutterJNI;
        this.f10080f = surfaceTextureEntry;
    }

    protected void finalize() {
        try {
            if (this.f10078d) {
                return;
            }
            release();
            this.f10081g.post(new FlutterRenderer.f(this.f10075a, this.f10082h));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry.SurfaceProducer
    public int getHeight() {
        return this.f10077c;
    }

    @Override // io.flutter.view.TextureRegistry.SurfaceProducer
    public Surface getSurface() {
        if (this.f10079e == null) {
            this.f10079e = new Surface(this.f10080f.surfaceTexture());
        }
        return this.f10079e;
    }

    @Override // io.flutter.view.TextureRegistry.GLTextureConsumer
    public SurfaceTexture getSurfaceTexture() {
        return this.f10080f.surfaceTexture();
    }

    @Override // io.flutter.view.TextureRegistry.SurfaceProducer
    public int getWidth() {
        return this.f10076b;
    }

    @Override // io.flutter.view.TextureRegistry.SurfaceProducer
    public long id() {
        return this.f10075a;
    }

    @Override // io.flutter.view.TextureRegistry.SurfaceProducer
    public void release() {
        this.f10080f.release();
        this.f10078d = true;
    }

    @Override // io.flutter.view.TextureRegistry.SurfaceProducer
    public void scheduleFrame() {
        this.f10082h.markTextureFrameAvailable(this.f10075a);
    }

    @Override // io.flutter.view.TextureRegistry.SurfaceProducer
    public void setSize(int i10, int i11) {
        this.f10076b = i10;
        this.f10077c = i11;
        getSurfaceTexture().setDefaultBufferSize(i10, i11);
    }
}
