package io.flutter.embedding.android;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class a {

    /* renamed from: f  reason: collision with root package name */
    private static final Matrix f9799f = new Matrix();

    /* renamed from: a  reason: collision with root package name */
    private final FlutterRenderer f9800a;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f9802c;

    /* renamed from: e  reason: collision with root package name */
    private int f9804e;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Integer, float[]> f9803d = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final d0 f9801b = d0.a();

    public a(FlutterRenderer flutterRenderer, boolean z9) {
        this.f9800a = flutterRenderer;
        this.f9802c = z9;
    }

    private void a(MotionEvent motionEvent, int i10, int i11, int i12, Matrix matrix, ByteBuffer byteBuffer) {
        b(motionEvent, i10, i11, i12, matrix, byteBuffer, null);
    }

    private void b(MotionEvent motionEvent, int i10, int i11, int i12, Matrix matrix, ByteBuffer byteBuffer, Context context) {
        long j10;
        long j11;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        InputDevice.MotionRange motionRange;
        int i13 = -1;
        if (i11 == -1) {
            return;
        }
        int pointerId = motionEvent.getPointerId(i10);
        int f10 = f(motionEvent.getToolType(i10));
        float[] fArr = {motionEvent.getX(i10), motionEvent.getY(i10)};
        matrix.mapPoints(fArr);
        if (f10 == 1) {
            j10 = motionEvent.getButtonState() & 31;
            if (j10 == 0 && motionEvent.getSource() == 8194 && i11 == 4) {
                this.f9803d.put(Integer.valueOf(pointerId), fArr);
            }
        } else {
            j10 = f10 == 2 ? (motionEvent.getButtonState() >> 4) & 15 : 0L;
        }
        boolean containsKey = this.f9803d.containsKey(Integer.valueOf(pointerId));
        if (containsKey) {
            int e10 = e(i11);
            if (e10 == -1) {
                return;
            }
            i13 = e10;
        }
        long d16 = this.f9802c ? this.f9801b.c(motionEvent).d() : 0L;
        int i14 = motionEvent.getActionMasked() == 8 ? 1 : 0;
        int i15 = i13;
        byteBuffer.putLong(d16);
        byteBuffer.putLong(motionEvent.getEventTime() * 1000);
        if (containsKey) {
            byteBuffer.putLong(i15);
            j11 = 4;
        } else {
            byteBuffer.putLong(i11);
            j11 = f10;
        }
        byteBuffer.putLong(j11);
        byteBuffer.putLong(i14);
        byteBuffer.putLong(pointerId);
        byteBuffer.putLong(0L);
        if (containsKey) {
            float[] fArr2 = this.f9803d.get(Integer.valueOf(pointerId));
            byteBuffer.putDouble(fArr2[0]);
            d10 = fArr2[1];
        } else {
            byteBuffer.putDouble(fArr[0]);
            d10 = fArr[1];
        }
        byteBuffer.putDouble(d10);
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(0.0d);
        byteBuffer.putLong(j10);
        byteBuffer.putLong(0L);
        byteBuffer.putLong(0L);
        byteBuffer.putDouble(motionEvent.getPressure(i10));
        if (motionEvent.getDevice() == null || (motionRange = motionEvent.getDevice().getMotionRange(2)) == null) {
            d11 = 1.0d;
            d12 = 0.0d;
        } else {
            d12 = motionRange.getMin();
            d11 = motionRange.getMax();
        }
        byteBuffer.putDouble(d12);
        byteBuffer.putDouble(d11);
        if (f10 == 2) {
            byteBuffer.putDouble(motionEvent.getAxisValue(24, i10));
            d13 = 0.0d;
        } else {
            d13 = 0.0d;
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(d13);
        byteBuffer.putDouble(motionEvent.getSize(i10));
        byteBuffer.putDouble(motionEvent.getToolMajor(i10));
        byteBuffer.putDouble(motionEvent.getToolMinor(i10));
        byteBuffer.putDouble(d13);
        byteBuffer.putDouble(d13);
        byteBuffer.putDouble(motionEvent.getAxisValue(8, i10));
        if (f10 == 2) {
            byteBuffer.putDouble(motionEvent.getAxisValue(25, i10));
        } else {
            byteBuffer.putDouble(d13);
        }
        byteBuffer.putLong(i12);
        if (i14 == 1) {
            double d17 = 48.0d;
            if (context != null) {
                d17 = c(context);
                d15 = g(context);
            } else {
                d15 = 48.0d;
            }
            byteBuffer.putDouble(d17 * (-motionEvent.getAxisValue(10, i10)));
            byteBuffer.putDouble(d15 * (-motionEvent.getAxisValue(9, i10)));
        } else {
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        if (containsKey) {
            float[] fArr3 = this.f9803d.get(Integer.valueOf(pointerId));
            byteBuffer.putDouble(fArr[0] - fArr3[0]);
            byteBuffer.putDouble(fArr[1] - fArr3[1]);
            d14 = 0.0d;
        } else {
            d14 = 0.0d;
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(d14);
        byteBuffer.putDouble(d14);
        byteBuffer.putDouble(1.0d);
        byteBuffer.putDouble(d14);
        byteBuffer.putLong(0L);
        if (containsKey && i15 == 9) {
            this.f9803d.remove(Integer.valueOf(pointerId));
        }
    }

    private float c(Context context) {
        float scaledHorizontalScrollFactor;
        if (Build.VERSION.SDK_INT >= 26) {
            scaledHorizontalScrollFactor = ViewConfiguration.get(context).getScaledHorizontalScrollFactor();
            return scaledHorizontalScrollFactor;
        }
        return i(context);
    }

    private int d(int i10) {
        if (i10 == 0) {
            return 4;
        }
        if (i10 == 1) {
            return 6;
        }
        if (i10 == 5) {
            return 4;
        }
        if (i10 == 6) {
            return 6;
        }
        if (i10 == 2) {
            return 5;
        }
        if (i10 == 7) {
            return 3;
        }
        if (i10 == 3) {
            return 0;
        }
        return i10 == 8 ? 3 : -1;
    }

    private int e(int i10) {
        if (i10 == 4) {
            return 7;
        }
        if (i10 == 5) {
            return 8;
        }
        return (i10 == 6 || i10 == 0) ? 9 : -1;
    }

    private int f(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    return i10 != 4 ? 5 : 3;
                }
                return 1;
            }
            return 2;
        }
        return 0;
    }

    private float g(Context context) {
        return Build.VERSION.SDK_INT >= 26 ? h(context) : i(context);
    }

    @TargetApi(26)
    private float h(Context context) {
        float scaledVerticalScrollFactor;
        scaledVerticalScrollFactor = ViewConfiguration.get(context).getScaledVerticalScrollFactor();
        return scaledVerticalScrollFactor;
    }

    private int i(Context context) {
        if (this.f9804e == 0) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                return 48;
            }
            this.f9804e = (int) typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f9804e;
    }

    public boolean j(MotionEvent motionEvent, Context context) {
        boolean isFromSource = motionEvent.isFromSource(2);
        boolean z9 = motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 8;
        if (isFromSource && z9) {
            int d10 = d(motionEvent.getActionMasked());
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 36 * 8);
            allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            b(motionEvent, motionEvent.getActionIndex(), d10, 0, f9799f, allocateDirect, context);
            if (allocateDirect.position() % 288 == 0) {
                this.f9800a.l(allocateDirect, allocateDirect.position());
                return true;
            }
            throw new AssertionError("Packet position is not on field boundary.");
        }
        return false;
    }

    public boolean k(MotionEvent motionEvent) {
        return l(motionEvent, f9799f);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean l(MotionEvent motionEvent, Matrix matrix) {
        int pointerCount = motionEvent.getPointerCount();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(pointerCount * 36 * 8);
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        int actionMasked = motionEvent.getActionMasked();
        int d10 = d(motionEvent.getActionMasked());
        boolean z9 = actionMasked == 0 || actionMasked == 5;
        boolean z10 = !z9 && (actionMasked == 1 || actionMasked == 6);
        if (!z9) {
            int i10 = 0;
            if (!z10) {
                while (i10 < pointerCount) {
                    a(motionEvent, i10, d10, 0, matrix, allocateDirect);
                    i10++;
                }
                if (allocateDirect.position() % 288 != 0) {
                    this.f9800a.l(allocateDirect, allocateDirect.position());
                    return true;
                }
                throw new AssertionError("Packet position is not on field boundary");
            }
            while (i10 < pointerCount) {
                if (i10 != motionEvent.getActionIndex() && motionEvent.getToolType(i10) == 1) {
                    a(motionEvent, i10, 5, 1, matrix, allocateDirect);
                }
                i10++;
            }
        }
        a(motionEvent, motionEvent.getActionIndex(), d10, 0, matrix, allocateDirect);
        if (allocateDirect.position() % 288 != 0) {
        }
    }
}
