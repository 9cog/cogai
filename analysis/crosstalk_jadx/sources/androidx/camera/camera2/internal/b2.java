package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
/* loaded from: classes.dex */
public class b2 {

    /* renamed from: e  reason: collision with root package name */
    private static final Size f1629e = new Size(1920, 1080);

    /* renamed from: f  reason: collision with root package name */
    private static final Size f1630f = new Size(320, 240);

    /* renamed from: g  reason: collision with root package name */
    private static final Size f1631g = new Size(640, 480);

    /* renamed from: h  reason: collision with root package name */
    private static final Object f1632h = new Object();

    /* renamed from: i  reason: collision with root package name */
    private static volatile b2 f1633i;

    /* renamed from: a  reason: collision with root package name */
    private final DisplayManager f1634a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Size f1635b = null;

    /* renamed from: c  reason: collision with root package name */
    private final u.k f1636c = new u.k();

    /* renamed from: d  reason: collision with root package name */
    private final u.d f1637d = new u.d();

    private b2(Context context) {
        this.f1634a = (DisplayManager) context.getSystemService("display");
    }

    private Size a() {
        Size b10 = b();
        int width = b10.getWidth() * b10.getHeight();
        Size size = f1629e;
        if (width > size.getWidth() * size.getHeight()) {
            b10 = size;
        }
        return this.f1636c.a(b10);
    }

    private Size b() {
        Point point = new Point();
        d(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        if (g0.d.b(size, f1630f) && (size = this.f1637d.a()) == null) {
            size = f1631g;
        }
        return size.getHeight() > size.getWidth() ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    public static b2 c(Context context) {
        if (f1633i == null) {
            synchronized (f1632h) {
                if (f1633i == null) {
                    f1633i = new b2(context);
                }
            }
        }
        return f1633i;
    }

    private Display e(Display[] displayArr, boolean z9) {
        Display display = null;
        int i10 = -1;
        for (Display display2 : displayArr) {
            if (!z9 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i11 = point.x;
                int i12 = point.y;
                if (i11 * i12 > i10) {
                    display = display2;
                    i10 = i11 * i12;
                }
            }
        }
        return display;
    }

    public Display d(boolean z9) {
        Display[] displays = this.f1634a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display e10 = e(displays, z9);
        if (e10 == null && z9) {
            e10 = e(displays, false);
        }
        if (e10 != null) {
            return e10;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Size f() {
        if (this.f1635b != null) {
            return this.f1635b;
        }
        this.f1635b = a();
        return this.f1635b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        this.f1635b = a();
    }
}
