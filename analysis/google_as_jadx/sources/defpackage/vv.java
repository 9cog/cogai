package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import java.util.Map;
/* compiled from: PG */
/* renamed from: vv  reason: default package */
/* loaded from: classes.dex */
public final class vv {
    private final Context a;
    private final vw b;
    private VelocityTracker c;
    private float d;
    private int e = -1;
    private int f = -1;
    private int g = -1;
    private final int[] h = {Integer.MAX_VALUE, 0};

    public vv(Context context, vw vwVar) {
        this.a = context;
        this.b = vwVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x015a, code lost:
        if (r3 != 0.0f) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(MotionEvent motionEvent, int i) {
        boolean z;
        float f;
        float abs;
        int[] iArr;
        int i2;
        float f2;
        int i3;
        long[] jArr;
        long j;
        float a;
        float f3;
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f == source && this.g == deviceId && this.e == i) {
            z = false;
        } else {
            Context context = this.a;
            int[] iArr2 = this.h;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            iArr2[0] = viewConfiguration.getScaledMinimumFlingVelocity(motionEvent.getDeviceId(), i, motionEvent.getSource());
            iArr2[1] = viewConfiguration.getScaledMaximumFlingVelocity(motionEvent.getDeviceId(), i, motionEvent.getSource());
            this.f = source;
            this.g = deviceId;
            this.e = i;
            z = true;
        }
        if (this.h[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.c;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.c = null;
                return;
            }
            return;
        }
        if (this.c == null) {
            this.c = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.c;
        Map map = wj.a;
        velocityTracker2.addMovement(motionEvent);
        velocityTracker2.computeCurrentVelocity(1000, Float.MAX_VALUE);
        fcc fccVar = (fcc) wj.a.get(velocityTracker2);
        if (fccVar != null) {
            int i4 = fccVar.b;
            if (i4 >= 2) {
                long j2 = ((long[]) fccVar.d)[0];
                int i5 = 20 - (i4 - 1);
                while (true) {
                    i3 = i5 % 20;
                    jArr = (long[]) fccVar.d;
                    j = jArr[i3];
                    if (j2 - j <= 100) {
                        break;
                    }
                    i5 = i3 + 1;
                    fccVar.b--;
                }
                int i6 = fccVar.b;
                if (i6 >= 2) {
                    if (i6 == 2) {
                        int i7 = (i3 + 1) % 20;
                        long j3 = jArr[i7];
                        if (j != j3) {
                            a = ((float[]) fccVar.c)[i7] / ((float) (j3 - j));
                        }
                    } else {
                        int i8 = 0;
                        float f4 = 0.0f;
                        for (int i9 = 0; i9 < fccVar.b - 1; i9++) {
                            int i10 = i9 + i3;
                            int i11 = i10 % 20;
                            int i12 = (i10 + 1) % 20;
                            long[] jArr2 = (long[]) fccVar.d;
                            long j4 = jArr2[i11];
                            if (jArr2[i12] != j4) {
                                i8++;
                                float a2 = fcc.a(f4);
                                float f5 = ((float[]) fccVar.c)[i12] / ((float) (((long[]) fccVar.d)[i12] - j4));
                                f4 += (f5 - a2) * Math.abs(f5);
                                if (i8 == 1) {
                                    f4 *= 0.5f;
                                }
                            }
                        }
                        a = fcc.a(f4);
                    }
                    f3 = a * 1000.0f;
                    fccVar.a = f3;
                    if (f3 >= (-Math.abs(Float.MAX_VALUE))) {
                        fccVar.a = -Math.abs(Float.MAX_VALUE);
                    } else if (fccVar.a > Math.abs(Float.MAX_VALUE)) {
                        fccVar.a = Math.abs(Float.MAX_VALUE);
                    }
                }
            }
            a = 0.0f;
            f3 = a * 1000.0f;
            fccVar.a = f3;
            if (f3 >= (-Math.abs(Float.MAX_VALUE))) {
            }
        }
        float axisVelocity = velocityTracker2.getAxisVelocity(i) * this.b.a();
        float signum = Math.signum(axisVelocity);
        if (!z) {
            if (signum != Math.signum(this.d)) {
                f = 0.0f;
            } else {
                f = 0.0f;
            }
            abs = Math.abs(axisVelocity);
            iArr = this.h;
            if (abs < iArr[0]) {
                float max = Math.max(-i2, Math.min(axisVelocity, iArr[1]));
                if (true != this.b.c(max)) {
                    f2 = f;
                } else {
                    f2 = max;
                }
                this.d = f2;
                return;
            }
            return;
        }
        f = 0.0f;
        this.b.b();
        abs = Math.abs(axisVelocity);
        iArr = this.h;
        if (abs < iArr[0]) {
        }
    }
}
