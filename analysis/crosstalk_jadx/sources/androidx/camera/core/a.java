package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.impl.o2;
import androidx.camera.core.o;
import java.nio.ByteBuffer;
import x.k0;
import x.p0;
/* loaded from: classes.dex */
final class a implements o {

    /* renamed from: e  reason: collision with root package name */
    private final Image f2193e;

    /* renamed from: f  reason: collision with root package name */
    private final C0019a[] f2194f;

    /* renamed from: g  reason: collision with root package name */
    private final k0 f2195g;

    /* renamed from: androidx.camera.core.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0019a implements o.a {

        /* renamed from: a  reason: collision with root package name */
        private final Image.Plane f2196a;

        C0019a(Image.Plane plane) {
            this.f2196a = plane;
        }

        @Override // androidx.camera.core.o.a
        public int a() {
            return this.f2196a.getRowStride();
        }

        @Override // androidx.camera.core.o.a
        public ByteBuffer b() {
            return this.f2196a.getBuffer();
        }

        @Override // androidx.camera.core.o.a
        public int c() {
            return this.f2196a.getPixelStride();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Image image) {
        this.f2193e = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f2194f = new C0019a[planes.length];
            for (int i10 = 0; i10 < planes.length; i10++) {
                this.f2194f[i10] = new C0019a(planes[i10]);
            }
        } else {
            this.f2194f = new C0019a[0];
        }
        this.f2195g = p0.e(o2.b(), image.getTimestamp(), 0, new Matrix());
    }

    @Override // androidx.camera.core.o
    public Image E() {
        return this.f2193e;
    }

    @Override // androidx.camera.core.o, java.lang.AutoCloseable
    public void close() {
        this.f2193e.close();
    }

    @Override // androidx.camera.core.o
    public o.a[] e() {
        return this.f2194f;
    }

    @Override // androidx.camera.core.o
    public int getFormat() {
        return this.f2193e.getFormat();
    }

    @Override // androidx.camera.core.o
    public int getHeight() {
        return this.f2193e.getHeight();
    }

    @Override // androidx.camera.core.o
    public int getWidth() {
        return this.f2193e.getWidth();
    }

    @Override // androidx.camera.core.o
    public void w(Rect rect) {
        this.f2193e.setCropRect(rect);
    }

    @Override // androidx.camera.core.o
    public k0 x() {
        return this.f2195g;
    }
}
