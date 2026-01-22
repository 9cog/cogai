package io.flutter.plugin.platform;

import android.annotation.TargetApi;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.view.TextureRegistry;
@TargetApi(29)
/* loaded from: classes.dex */
public class b implements p {

    /* renamed from: a  reason: collision with root package name */
    private TextureRegistry.ImageTextureEntry f10157a;

    /* renamed from: b  reason: collision with root package name */
    private ImageReader f10158b;

    /* renamed from: c  reason: collision with root package name */
    private int f10159c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f10160d = 0;

    /* renamed from: e  reason: collision with root package name */
    private final Handler f10161e = new Handler();

    /* renamed from: f  reason: collision with root package name */
    private final ImageReader.OnImageAvailableListener f10162f = new a();

    /* loaded from: classes.dex */
    class a implements ImageReader.OnImageAvailableListener {
        a() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            Image image;
            try {
                image = imageReader.acquireLatestImage();
            } catch (IllegalStateException e10) {
                r6.b.b("ImageReaderPlatformViewRenderTarget", "onImageAvailable acquireLatestImage failed: " + e10.toString());
                image = null;
            }
            if (image == null) {
                return;
            }
            b.this.f10157a.pushImage(image);
        }
    }

    public b(TextureRegistry.ImageTextureEntry imageTextureEntry) {
        if (Build.VERSION.SDK_INT < 29) {
            throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
        }
        this.f10157a = imageTextureEntry;
    }

    private void c() {
        if (this.f10158b != null) {
            this.f10157a.pushImage(null);
            this.f10158b.close();
            this.f10158b = null;
        }
    }

    @Override // io.flutter.plugin.platform.p
    public void a(int i10, int i11) {
        if (this.f10158b != null && this.f10159c == i10 && this.f10160d == i11) {
            return;
        }
        c();
        this.f10159c = i10;
        this.f10160d = i11;
        this.f10158b = d();
    }

    protected ImageReader d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            return f();
        }
        if (i10 >= 29) {
            return e();
        }
        throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
    }

    @TargetApi(29)
    protected ImageReader e() {
        ImageReader newInstance;
        newInstance = ImageReader.newInstance(this.f10159c, this.f10160d, 34, 4, 256L);
        newInstance.setOnImageAvailableListener(this.f10162f, this.f10161e);
        return newInstance;
    }

    @TargetApi(33)
    protected ImageReader f() {
        ImageReader.Builder builder = new ImageReader.Builder(this.f10159c, this.f10160d);
        builder.setMaxImages(4);
        builder.setImageFormat(34);
        builder.setUsage(256L);
        ImageReader build = builder.build();
        build.setOnImageAvailableListener(this.f10162f, this.f10161e);
        return build;
    }

    @Override // io.flutter.plugin.platform.p
    public int getHeight() {
        return this.f10160d;
    }

    @Override // io.flutter.plugin.platform.p
    public long getId() {
        return this.f10157a.id();
    }

    @Override // io.flutter.plugin.platform.p
    public Surface getSurface() {
        return this.f10158b.getSurface();
    }

    @Override // io.flutter.plugin.platform.p
    public int getWidth() {
        return this.f10159c;
    }

    @Override // io.flutter.plugin.platform.p
    public void release() {
        c();
        this.f10157a = null;
    }

    @Override // io.flutter.plugin.platform.p
    public /* synthetic */ void scheduleFrame() {
        o.a(this);
    }
}
