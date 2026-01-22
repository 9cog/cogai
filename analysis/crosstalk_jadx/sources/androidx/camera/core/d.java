package androidx.camera.core;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import androidx.camera.core.impl.o1;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class d implements o1 {

    /* renamed from: a  reason: collision with root package name */
    private final ImageReader f2202a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f2203b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private boolean f2204c = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(ImageReader imageReader) {
        this.f2202a = imageReader;
    }

    private boolean h(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(o1.a aVar) {
        aVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(Executor executor, final o1.a aVar, ImageReader imageReader) {
        synchronized (this.f2203b) {
            if (!this.f2204c) {
                executor.execute(new Runnable() { // from class: androidx.camera.core.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        d.this.i(aVar);
                    }
                });
            }
        }
    }

    @Override // androidx.camera.core.impl.o1
    public o acquireLatestImage() {
        Image image;
        synchronized (this.f2203b) {
            try {
                image = this.f2202a.acquireLatestImage();
            } catch (RuntimeException e10) {
                if (!h(e10)) {
                    throw e10;
                }
                image = null;
            }
            if (image == null) {
                return null;
            }
            return new a(image);
        }
    }

    @Override // androidx.camera.core.impl.o1
    public int b() {
        int imageFormat;
        synchronized (this.f2203b) {
            imageFormat = this.f2202a.getImageFormat();
        }
        return imageFormat;
    }

    @Override // androidx.camera.core.impl.o1
    public void c() {
        synchronized (this.f2203b) {
            this.f2204c = true;
            this.f2202a.setOnImageAvailableListener(null, null);
        }
    }

    @Override // androidx.camera.core.impl.o1
    public void close() {
        synchronized (this.f2203b) {
            this.f2202a.close();
        }
    }

    @Override // androidx.camera.core.impl.o1
    public int d() {
        int maxImages;
        synchronized (this.f2203b) {
            maxImages = this.f2202a.getMaxImages();
        }
        return maxImages;
    }

    @Override // androidx.camera.core.impl.o1
    public o e() {
        Image image;
        synchronized (this.f2203b) {
            try {
                image = this.f2202a.acquireNextImage();
            } catch (RuntimeException e10) {
                if (!h(e10)) {
                    throw e10;
                }
                image = null;
            }
            if (image == null) {
                return null;
            }
            return new a(image);
        }
    }

    @Override // androidx.camera.core.impl.o1
    public void f(final o1.a aVar, final Executor executor) {
        synchronized (this.f2203b) {
            this.f2204c = false;
            this.f2202a.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.camera.core.b
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    d.this.j(executor, aVar, imageReader);
                }
            }, androidx.camera.core.impl.utils.n.a());
        }
    }

    @Override // androidx.camera.core.impl.o1
    public int getHeight() {
        int height;
        synchronized (this.f2203b) {
            height = this.f2202a.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.o1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f2203b) {
            surface = this.f2202a.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.o1
    public int getWidth() {
        int width;
        synchronized (this.f2203b) {
            width = this.f2202a.getWidth();
        }
        return width;
    }
}
