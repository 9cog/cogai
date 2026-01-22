package f6;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.provider.MediaStore;
import b3.j;
import b3.r;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final j f8836a = new j("MLKitImageUtils", "");

    /* renamed from: b  reason: collision with root package name */
    private static final d f8837b = new d();

    private d() {
    }

    public static d b() {
        return f8837b;
    }

    public k3.a a(e6.a aVar) {
        Object obj;
        int f10 = aVar.f();
        if (f10 != -1) {
            if (f10 != 17) {
                if (f10 == 35) {
                    obj = aVar.h();
                } else if (f10 != 842094169) {
                    int f11 = aVar.f();
                    throw new t5.a("Unsupported image format: " + f11, 3);
                }
            }
            obj = (ByteBuffer) r.k(aVar.d());
        } else {
            obj = (Bitmap) r.k(aVar.c());
        }
        return k3.b.G1(obj);
    }

    public int c(e6.a aVar) {
        if (aVar.f() == -1) {
            return ((Bitmap) r.k(aVar.c())).getAllocationByteCount();
        }
        if (aVar.f() == 17 || aVar.f() == 842094169) {
            return ((ByteBuffer) r.k(aVar.d())).limit();
        }
        if (aVar.f() != 35) {
            return 0;
        }
        return (((Image.Plane[]) r.k(aVar.i()))[0].getBuffer().limit() * 3) / 2;
    }

    public Matrix d(int i10, int i11, int i12) {
        if (i12 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((-i10) / 2.0f, (-i11) / 2.0f);
        matrix.postRotate(i12 * 90);
        int i13 = i12 % 2;
        int i14 = i13 != 0 ? i11 : i10;
        if (i13 == 0) {
            i10 = i11;
        }
        matrix.postTranslate(i14 / 2.0f, i10 / 2.0f);
        return matrix;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069 A[Catch: FileNotFoundException -> 0x00c6, TryCatch #5 {FileNotFoundException -> 0x00c6, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:33:0x006f, B:34:0x0084, B:46:0x00af, B:48:0x00b9, B:36:0x0089, B:37:0x008d, B:38:0x0090, B:39:0x0094, B:40:0x0098, B:41:0x009c, B:42:0x00a0, B:44:0x00a7, B:32:0x0069, B:29:0x0057, B:50:0x00be, B:51:0x00c5), top: B:60:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089 A[Catch: FileNotFoundException -> 0x00c6, TryCatch #5 {FileNotFoundException -> 0x00c6, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:33:0x006f, B:34:0x0084, B:46:0x00af, B:48:0x00b9, B:36:0x0089, B:37:0x008d, B:38:0x0090, B:39:0x0094, B:40:0x0098, B:41:0x009c, B:42:0x00a0, B:44:0x00a7, B:32:0x0069, B:29:0x0057, B:50:0x00be, B:51:0x00c5), top: B:60:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d A[Catch: FileNotFoundException -> 0x00c6, TryCatch #5 {FileNotFoundException -> 0x00c6, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:33:0x006f, B:34:0x0084, B:46:0x00af, B:48:0x00b9, B:36:0x0089, B:37:0x008d, B:38:0x0090, B:39:0x0094, B:40:0x0098, B:41:0x009c, B:42:0x00a0, B:44:0x00a7, B:32:0x0069, B:29:0x0057, B:50:0x00be, B:51:0x00c5), top: B:60:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094 A[Catch: FileNotFoundException -> 0x00c6, TryCatch #5 {FileNotFoundException -> 0x00c6, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:33:0x006f, B:34:0x0084, B:46:0x00af, B:48:0x00b9, B:36:0x0089, B:37:0x008d, B:38:0x0090, B:39:0x0094, B:40:0x0098, B:41:0x009c, B:42:0x00a0, B:44:0x00a7, B:32:0x0069, B:29:0x0057, B:50:0x00be, B:51:0x00c5), top: B:60:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098 A[Catch: FileNotFoundException -> 0x00c6, TryCatch #5 {FileNotFoundException -> 0x00c6, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:33:0x006f, B:34:0x0084, B:46:0x00af, B:48:0x00b9, B:36:0x0089, B:37:0x008d, B:38:0x0090, B:39:0x0094, B:40:0x0098, B:41:0x009c, B:42:0x00a0, B:44:0x00a7, B:32:0x0069, B:29:0x0057, B:50:0x00be, B:51:0x00c5), top: B:60:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c A[Catch: FileNotFoundException -> 0x00c6, TryCatch #5 {FileNotFoundException -> 0x00c6, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:33:0x006f, B:34:0x0084, B:46:0x00af, B:48:0x00b9, B:36:0x0089, B:37:0x008d, B:38:0x0090, B:39:0x0094, B:40:0x0098, B:41:0x009c, B:42:0x00a0, B:44:0x00a7, B:32:0x0069, B:29:0x0057, B:50:0x00be, B:51:0x00c5), top: B:60:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0 A[Catch: FileNotFoundException -> 0x00c6, TryCatch #5 {FileNotFoundException -> 0x00c6, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:33:0x006f, B:34:0x0084, B:46:0x00af, B:48:0x00b9, B:36:0x0089, B:37:0x008d, B:38:0x0090, B:39:0x0094, B:40:0x0098, B:41:0x009c, B:42:0x00a0, B:44:0x00a7, B:32:0x0069, B:29:0x0057, B:50:0x00be, B:51:0x00c5), top: B:60:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a7 A[Catch: FileNotFoundException -> 0x00c6, TryCatch #5 {FileNotFoundException -> 0x00c6, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0016, B:33:0x006f, B:34:0x0084, B:46:0x00af, B:48:0x00b9, B:36:0x0089, B:37:0x008d, B:38:0x0090, B:39:0x0094, B:40:0x0098, B:41:0x009c, B:42:0x00a0, B:44:0x00a7, B:32:0x0069, B:29:0x0057, B:50:0x00be, B:51:0x00c5), top: B:60:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap e(ContentResolver contentResolver, Uri uri) {
        androidx.exifinterface.media.a aVar;
        Matrix matrix;
        Bitmap createBitmap;
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri);
            if (bitmap == null) {
                throw new IOException("The image Uri could not be resolved.");
            }
            int i10 = 0;
            if ("content".equals(uri.getScheme()) || "file".equals(uri.getScheme())) {
                try {
                    InputStream openInputStream = contentResolver.openInputStream(uri);
                    aVar = openInputStream != null ? new androidx.exifinterface.media.a(openInputStream) : null;
                    if (openInputStream != null) {
                        try {
                            openInputStream.close();
                        } catch (IOException e10) {
                            e = e10;
                            f8836a.d("MLKitImageUtils", "failed to open file to read rotation meta data: ".concat(String.valueOf(uri)), e);
                            if (aVar == null) {
                            }
                            Matrix matrix2 = new Matrix();
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            switch (i10) {
                            }
                            return matrix == null ? bitmap : bitmap;
                        }
                    }
                } catch (IOException e11) {
                    e = e11;
                    aVar = null;
                }
                if (aVar == null) {
                    i10 = aVar.h("Orientation", 1);
                }
            }
            Matrix matrix22 = new Matrix();
            int width2 = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            switch (i10) {
                case 2:
                    matrix22 = new Matrix();
                    matrix22.postScale(-1.0f, 1.0f);
                    matrix = matrix22;
                    break;
                case 3:
                    matrix22.postRotate(180.0f);
                    matrix = matrix22;
                    break;
                case 4:
                    matrix22.postScale(1.0f, -1.0f);
                    matrix = matrix22;
                    break;
                case 5:
                    matrix22.postRotate(90.0f);
                    matrix22.postScale(-1.0f, 1.0f);
                    matrix = matrix22;
                    break;
                case 6:
                    matrix22.postRotate(90.0f);
                    matrix = matrix22;
                    break;
                case 7:
                    matrix22.postRotate(-90.0f);
                    matrix22.postScale(-1.0f, 1.0f);
                    matrix = matrix22;
                    break;
                case 8:
                    matrix22.postRotate(-90.0f);
                    matrix = matrix22;
                    break;
                default:
                    matrix = null;
                    break;
            }
            if (matrix == null && bitmap != (createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width2, height2, matrix, true))) {
                bitmap.recycle();
                return createBitmap;
            }
        } catch (FileNotFoundException e12) {
            f8836a.d("MLKitImageUtils", "Could not open file: ".concat(String.valueOf(uri)), e12);
            throw e12;
        }
    }
}
