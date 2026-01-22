package io.flutter.embedding.android;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.view.Surface;
import android.view.View;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import java.nio.ByteBuffer;
import java.util.Locale;
/* loaded from: classes.dex */
public class l extends View implements io.flutter.embedding.engine.renderer.e {

    /* renamed from: e  reason: collision with root package name */
    private ImageReader f9893e;

    /* renamed from: f  reason: collision with root package name */
    private Image f9894f;

    /* renamed from: g  reason: collision with root package name */
    private Bitmap f9895g;

    /* renamed from: h  reason: collision with root package name */
    private FlutterRenderer f9896h;

    /* renamed from: i  reason: collision with root package name */
    private b f9897i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f9898j;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9899a;

        static {
            int[] iArr = new int[b.values().length];
            f9899a = iArr;
            try {
                iArr[b.background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9899a[b.overlay.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum b {
        background,
        overlay
    }

    public l(Context context, int i10, int i11, b bVar) {
        this(context, h(i10, i11), bVar);
    }

    l(Context context, ImageReader imageReader, b bVar) {
        super(context, null);
        this.f9898j = false;
        this.f9893e = imageReader;
        this.f9897i = bVar;
        i();
    }

    private void e() {
        Image image = this.f9894f;
        if (image != null) {
            image.close();
            this.f9894f = null;
        }
    }

    @SuppressLint({"WrongConstant"})
    private static ImageReader h(int i10, int i11) {
        int i12;
        int i13;
        ImageReader newInstance;
        if (i10 <= 0) {
            j("ImageReader width must be greater than 0, but given width=%d, set width=1", Integer.valueOf(i10));
            i12 = 1;
        } else {
            i12 = i10;
        }
        if (i11 <= 0) {
            j("ImageReader height must be greater than 0, but given height=%d, set height=1", Integer.valueOf(i11));
            i13 = 1;
        } else {
            i13 = i11;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            newInstance = ImageReader.newInstance(i12, i13, 1, 3, 768L);
            return newInstance;
        }
        return ImageReader.newInstance(i12, i13, 1, 3);
    }

    private void i() {
        setAlpha(0.0f);
    }

    private static void j(String str, Object... objArr) {
        r6.b.g("FlutterImageView", String.format(Locale.US, str, objArr));
    }

    @TargetApi(29)
    private void l() {
        HardwareBuffer hardwareBuffer;
        Bitmap wrapHardwareBuffer;
        if (Build.VERSION.SDK_INT >= 29) {
            hardwareBuffer = this.f9894f.getHardwareBuffer();
            wrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, ColorSpace.get(ColorSpace.Named.SRGB));
            this.f9895g = wrapHardwareBuffer;
            hardwareBuffer.close();
            return;
        }
        Image.Plane[] planes = this.f9894f.getPlanes();
        if (planes.length != 1) {
            return;
        }
        Image.Plane plane = planes[0];
        int rowStride = plane.getRowStride() / plane.getPixelStride();
        int height = this.f9894f.getHeight();
        Bitmap bitmap = this.f9895g;
        if (bitmap == null || bitmap.getWidth() != rowStride || this.f9895g.getHeight() != height) {
            this.f9895g = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
        }
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        this.f9895g.copyPixelsFromBuffer(buffer);
    }

    @Override // io.flutter.embedding.engine.renderer.e
    public void a() {
    }

    @Override // io.flutter.embedding.engine.renderer.e
    public void b(FlutterRenderer flutterRenderer) {
        if (a.f9899a[this.f9897i.ordinal()] == 1) {
            flutterRenderer.B(this.f9893e.getSurface());
        }
        setAlpha(1.0f);
        this.f9896h = flutterRenderer;
        this.f9898j = true;
    }

    @Override // io.flutter.embedding.engine.renderer.e
    public void c() {
        if (this.f9898j) {
            setAlpha(0.0f);
            d();
            this.f9895g = null;
            e();
            invalidate();
            this.f9898j = false;
        }
    }

    public boolean d() {
        if (this.f9898j) {
            Image acquireLatestImage = this.f9893e.acquireLatestImage();
            if (acquireLatestImage != null) {
                e();
                this.f9894f = acquireLatestImage;
                invalidate();
            }
            return acquireLatestImage != null;
        }
        return false;
    }

    @Override // io.flutter.embedding.engine.renderer.e
    public void f() {
    }

    public void g() {
        this.f9893e.close();
    }

    @Override // io.flutter.embedding.engine.renderer.e
    public FlutterRenderer getAttachedRenderer() {
        return this.f9896h;
    }

    public ImageReader getImageReader() {
        return this.f9893e;
    }

    public Surface getSurface() {
        return this.f9893e.getSurface();
    }

    public void k(int i10, int i11) {
        if (this.f9896h == null) {
            return;
        }
        if (i10 == this.f9893e.getWidth() && i11 == this.f9893e.getHeight()) {
            return;
        }
        e();
        g();
        this.f9893e = h(i10, i11);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f9894f != null) {
            l();
        }
        Bitmap bitmap = this.f9895g;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        if (!(i10 == this.f9893e.getWidth() && i11 == this.f9893e.getHeight()) && this.f9897i == b.background && this.f9898j) {
            k(i10, i11);
            this.f9896h.B(this.f9893e.getSurface());
        }
    }
}
