package io.flutter.plugin.platform;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import io.flutter.view.TextureRegistry;
@TargetApi(26)
/* loaded from: classes.dex */
public class h0 implements p {

    /* renamed from: a  reason: collision with root package name */
    private final TextureRegistry.SurfaceTextureEntry f10182a;

    /* renamed from: b  reason: collision with root package name */
    private SurfaceTexture f10183b;

    /* renamed from: c  reason: collision with root package name */
    private Surface f10184c;

    /* renamed from: d  reason: collision with root package name */
    private int f10185d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f10186e = 0;

    /* renamed from: f  reason: collision with root package name */
    private boolean f10187f = false;

    /* renamed from: g  reason: collision with root package name */
    private final TextureRegistry.b f10188g;

    /* loaded from: classes.dex */
    class a implements TextureRegistry.b {
        a() {
        }

        @Override // io.flutter.view.TextureRegistry.b
        public void onTrimMemory(int i10) {
            if (i10 != 80 || Build.VERSION.SDK_INT < 29) {
                return;
            }
            h0.this.f10187f = true;
        }
    }

    public h0(TextureRegistry.SurfaceTextureEntry surfaceTextureEntry) {
        a aVar = new a();
        this.f10188g = aVar;
        if (Build.VERSION.SDK_INT < 23) {
            throw new UnsupportedOperationException("Platform views cannot be displayed below API level 23You can prevent this issue by setting `minSdkVersion: 23` in build.gradle.");
        }
        this.f10182a = surfaceTextureEntry;
        this.f10183b = surfaceTextureEntry.surfaceTexture();
        surfaceTextureEntry.setOnTrimMemoryListener(aVar);
    }

    private void d() {
        Surface surface = this.f10184c;
        if (surface == null || this.f10187f) {
            if (surface != null) {
                surface.release();
                this.f10184c = null;
            }
            this.f10184c = c();
            this.f10187f = false;
        }
    }

    @Override // io.flutter.plugin.platform.p
    public void a(int i10, int i11) {
        this.f10185d = i10;
        this.f10186e = i11;
        SurfaceTexture surfaceTexture = this.f10183b;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i10, i11);
        }
    }

    protected Surface c() {
        return new Surface(this.f10183b);
    }

    @Override // io.flutter.plugin.platform.p
    public int getHeight() {
        return this.f10186e;
    }

    @Override // io.flutter.plugin.platform.p
    public long getId() {
        return this.f10182a.id();
    }

    @Override // io.flutter.plugin.platform.p
    public Surface getSurface() {
        boolean isReleased;
        d();
        SurfaceTexture surfaceTexture = this.f10183b;
        if (surfaceTexture != null) {
            isReleased = surfaceTexture.isReleased();
            if (isReleased) {
                return null;
            }
            return this.f10184c;
        }
        return null;
    }

    @Override // io.flutter.plugin.platform.p
    public int getWidth() {
        return this.f10185d;
    }

    @Override // io.flutter.plugin.platform.p
    public void release() {
        this.f10183b = null;
        Surface surface = this.f10184c;
        if (surface != null) {
            surface.release();
            this.f10184c = null;
        }
    }

    @Override // io.flutter.plugin.platform.p
    public /* synthetic */ void scheduleFrame() {
        o.a(this);
    }
}
