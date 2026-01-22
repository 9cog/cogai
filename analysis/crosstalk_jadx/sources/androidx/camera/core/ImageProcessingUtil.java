package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.e;
import androidx.camera.core.impl.o1;
import java.nio.ByteBuffer;
import java.util.Locale;
import x.r0;
/* loaded from: classes.dex */
public final class ImageProcessingUtil {

    /* renamed from: a  reason: collision with root package name */
    private static int f2192a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum a {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static boolean c(o oVar) {
        String str;
        if (!k(oVar)) {
            str = "Unsupported format for YUV to RGB";
        } else if (d(oVar) != a.ERROR_CONVERSION) {
            return true;
        } else {
            str = "One pixel shift for YUV failure";
        }
        r0.c("ImageProcessingUtil", str);
        return false;
    }

    private static a d(o oVar) {
        int width = oVar.getWidth();
        int height = oVar.getHeight();
        int a10 = oVar.e()[0].a();
        int a11 = oVar.e()[1].a();
        int a12 = oVar.e()[2].a();
        int c10 = oVar.e()[0].c();
        int c11 = oVar.e()[1].c();
        return nativeShiftPixel(oVar.e()[0].b(), a10, oVar.e()[1].b(), a11, oVar.e()[2].b(), a12, c10, c11, width, height, c10, c11, c11) != 0 ? a.ERROR_CONVERSION : a.SUCCESS;
    }

    public static o e(o1 o1Var, byte[] bArr) {
        w0.h.a(o1Var.b() == 256);
        w0.h.k(bArr);
        Surface surface = o1Var.getSurface();
        w0.h.k(surface);
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            r0.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        o acquireLatestImage = o1Var.acquireLatestImage();
        if (acquireLatestImage == null) {
            r0.c("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return acquireLatestImage;
    }

    public static o f(final o oVar, o1 o1Var, ByteBuffer byteBuffer, int i10, boolean z9) {
        String str;
        if (k(oVar)) {
            long currentTimeMillis = System.currentTimeMillis();
            if (!j(i10)) {
                str = "Unsupported rotation degrees for rotate RGB";
            } else if (g(oVar, o1Var.getSurface(), byteBuffer, i10, z9) == a.ERROR_CONVERSION) {
                str = "YUV to RGB conversion failure";
            } else {
                if (Log.isLoggable("MH", 3)) {
                    r0.a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Integer.valueOf(f2192a)));
                    f2192a++;
                }
                final o acquireLatestImage = o1Var.acquireLatestImage();
                if (acquireLatestImage != null) {
                    v vVar = new v(acquireLatestImage);
                    vVar.a(new e.a() { // from class: x.l0
                        @Override // androidx.camera.core.e.a
                        public final void a(androidx.camera.core.o oVar2) {
                            ImageProcessingUtil.l(androidx.camera.core.o.this, oVar, oVar2);
                        }
                    });
                    return vVar;
                }
                str = "YUV to RGB acquireLatestImage failure";
            }
        } else {
            str = "Unsupported format for YUV to RGB";
        }
        r0.c("ImageProcessingUtil", str);
        return null;
    }

    private static a g(o oVar, Surface surface, ByteBuffer byteBuffer, int i10, boolean z9) {
        int width = oVar.getWidth();
        int height = oVar.getHeight();
        int a10 = oVar.e()[0].a();
        int a11 = oVar.e()[1].a();
        int a12 = oVar.e()[2].a();
        int c10 = oVar.e()[0].c();
        int c11 = oVar.e()[1].c();
        return nativeConvertAndroid420ToABGR(oVar.e()[0].b(), a10, oVar.e()[1].b(), a11, oVar.e()[2].b(), a12, c10, c11, surface, byteBuffer, width, height, z9 ? c10 : 0, z9 ? c11 : 0, z9 ? c11 : 0, i10) != 0 ? a.ERROR_CONVERSION : a.SUCCESS;
    }

    public static void h(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i10, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void i(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i10, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    private static boolean j(int i10) {
        return i10 == 0 || i10 == 90 || i10 == 180 || i10 == 270;
    }

    private static boolean k(o oVar) {
        return oVar.getFormat() == 35 && oVar.e().length == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(o oVar, o oVar2, o oVar3) {
        if (oVar == null || oVar2 == null) {
            return;
        }
        oVar2.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(o oVar, o oVar2, o oVar3) {
        if (oVar == null || oVar2 == null) {
            return;
        }
        oVar2.close();
    }

    public static o n(final o oVar, o1 o1Var, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        String str;
        if (!k(oVar)) {
            str = "Unsupported format for rotate YUV";
        } else if (j(i10)) {
            a aVar = a.ERROR_CONVERSION;
            if (((Build.VERSION.SDK_INT < 23 || i10 <= 0) ? aVar : o(oVar, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i10)) == aVar) {
                str = "rotate YUV failure";
            } else {
                final o acquireLatestImage = o1Var.acquireLatestImage();
                if (acquireLatestImage != null) {
                    v vVar = new v(acquireLatestImage);
                    vVar.a(new e.a() { // from class: x.m0
                        @Override // androidx.camera.core.e.a
                        public final void a(androidx.camera.core.o oVar2) {
                            ImageProcessingUtil.m(androidx.camera.core.o.this, oVar, oVar2);
                        }
                    });
                    return vVar;
                }
                str = "YUV rotation acquireLatestImage failure";
            }
        } else {
            str = "Unsupported rotation degrees for rotate YUV";
        }
        r0.c("ImageProcessingUtil", str);
        return null;
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Surface surface, ByteBuffer byteBuffer4, int i15, int i16, int i17, int i18, int i19, int i20);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, boolean z9);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, ByteBuffer byteBuffer4, int i14, int i15, ByteBuffer byteBuffer5, int i16, int i17, ByteBuffer byteBuffer6, int i18, int i19, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i20, int i21, int i22);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);

    private static a o(o oVar, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        int width = oVar.getWidth();
        int height = oVar.getHeight();
        int a10 = oVar.e()[0].a();
        int a11 = oVar.e()[1].a();
        int a12 = oVar.e()[2].a();
        int c10 = oVar.e()[1].c();
        Image b10 = d0.a.b(imageWriter);
        if (b10 != null && nativeRotateYUV(oVar.e()[0].b(), a10, oVar.e()[1].b(), a11, oVar.e()[2].b(), a12, c10, b10.getPlanes()[0].getBuffer(), b10.getPlanes()[0].getRowStride(), b10.getPlanes()[0].getPixelStride(), b10.getPlanes()[1].getBuffer(), b10.getPlanes()[1].getRowStride(), b10.getPlanes()[1].getPixelStride(), b10.getPlanes()[2].getBuffer(), b10.getPlanes()[2].getRowStride(), b10.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i10) == 0) {
            d0.a.d(imageWriter, b10);
            return a.SUCCESS;
        }
        return a.ERROR_CONVERSION;
    }

    public static boolean p(Surface surface, byte[] bArr) {
        w0.h.k(bArr);
        w0.h.k(surface);
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            r0.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return false;
        }
        return true;
    }
}
