package io.flutter.plugin.platform;

import android.annotation.TargetApi;
import android.view.Surface;
import io.flutter.view.TextureRegistry;
@TargetApi(29)
/* loaded from: classes.dex */
public class f0 implements p {

    /* renamed from: a  reason: collision with root package name */
    private TextureRegistry.SurfaceProducer f10167a;

    public f0(TextureRegistry.SurfaceProducer surfaceProducer) {
        this.f10167a = surfaceProducer;
    }

    @Override // io.flutter.plugin.platform.p
    public void a(int i10, int i11) {
        this.f10167a.setSize(i10, i11);
    }

    @Override // io.flutter.plugin.platform.p
    public int getHeight() {
        return this.f10167a.getHeight();
    }

    @Override // io.flutter.plugin.platform.p
    public long getId() {
        return this.f10167a.id();
    }

    @Override // io.flutter.plugin.platform.p
    public Surface getSurface() {
        return this.f10167a.getSurface();
    }

    @Override // io.flutter.plugin.platform.p
    public int getWidth() {
        return this.f10167a.getWidth();
    }

    @Override // io.flutter.plugin.platform.p
    public void release() {
        this.f10167a.release();
        this.f10167a = null;
    }

    @Override // io.flutter.plugin.platform.p
    public void scheduleFrame() {
        this.f10167a.scheduleFrame();
    }
}
