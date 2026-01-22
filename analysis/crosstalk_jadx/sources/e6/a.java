package e6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.os.SystemClock;
import b3.r;
import f6.c;
import f6.d;
import java.nio.ByteBuffer;
import r3.fc;
import r3.hc;
import x5.h;
/* loaded from: classes.dex */
public class a implements h {

    /* renamed from: a  reason: collision with root package name */
    private volatile Bitmap f8391a;

    /* renamed from: b  reason: collision with root package name */
    private volatile ByteBuffer f8392b;

    /* renamed from: c  reason: collision with root package name */
    private volatile b f8393c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8394d;

    /* renamed from: e  reason: collision with root package name */
    private final int f8395e;

    /* renamed from: f  reason: collision with root package name */
    private final int f8396f;

    /* renamed from: g  reason: collision with root package name */
    private final int f8397g;

    /* renamed from: h  reason: collision with root package name */
    private final Matrix f8398h;

    private a(Bitmap bitmap, int i10) {
        this.f8391a = (Bitmap) r.k(bitmap);
        this.f8394d = bitmap.getWidth();
        this.f8395e = bitmap.getHeight();
        l(i10);
        this.f8396f = i10;
        this.f8397g = -1;
        this.f8398h = null;
    }

    private a(Image image, int i10, int i11, int i12, Matrix matrix) {
        r.k(image);
        this.f8393c = new b(image);
        this.f8394d = i10;
        this.f8395e = i11;
        l(i12);
        this.f8396f = i12;
        this.f8397g = 35;
        this.f8398h = matrix;
    }

    public static a a(Context context, Uri uri) {
        r.l(context, "Please provide a valid Context");
        r.l(uri, "Please provide a valid imageUri");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap e10 = d.b().e(context.getContentResolver(), uri);
        a aVar = new a(e10, 0);
        n(-1, 4, elapsedRealtime, e10.getHeight(), e10.getWidth(), e10.getAllocationByteCount(), 0);
        return aVar;
    }

    public static a b(Image image, int i10) {
        return m(image, i10, null);
    }

    private static int l(int i10) {
        boolean z9 = true;
        if (i10 != 0 && i10 != 90 && i10 != 180) {
            if (i10 == 270) {
                i10 = 270;
            } else {
                z9 = false;
            }
        }
        r.b(z9, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i10;
    }

    private static a m(Image image, int i10, Matrix matrix) {
        a aVar;
        int limit;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        r.l(image, "Please provide a valid image");
        l(i10);
        boolean z9 = true;
        if (image.getFormat() != 256 && image.getFormat() != 35) {
            z9 = false;
        }
        r.b(z9, "Only JPEG and YUV_420_888 are supported now");
        Image.Plane[] planes = image.getPlanes();
        if (image.getFormat() == 256) {
            limit = image.getPlanes()[0].getBuffer().limit();
            aVar = new a(c.d().b(image, i10), 0);
        } else {
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            aVar = new a(image, image.getWidth(), image.getHeight(), i10, matrix);
            limit = (image.getPlanes()[0].getBuffer().limit() * 3) / 2;
        }
        int i11 = limit;
        a aVar2 = aVar;
        n(image.getFormat(), 5, elapsedRealtime, image.getHeight(), image.getWidth(), i11, i10);
        return aVar2;
    }

    private static void n(int i10, int i11, long j10, int i12, int i13, int i14, int i15) {
        hc.a(fc.b("vision-common"), i10, i11, j10, i12, i13, i14, i15);
    }

    public Bitmap c() {
        return this.f8391a;
    }

    public ByteBuffer d() {
        return this.f8392b;
    }

    public Matrix e() {
        return this.f8398h;
    }

    public int f() {
        return this.f8397g;
    }

    public int g() {
        return this.f8395e;
    }

    public Image h() {
        if (this.f8393c == null) {
            return null;
        }
        return this.f8393c.a();
    }

    public Image.Plane[] i() {
        if (this.f8393c == null) {
            return null;
        }
        return this.f8393c.b();
    }

    public int j() {
        return this.f8396f;
    }

    public int k() {
        return this.f8394d;
    }
}
