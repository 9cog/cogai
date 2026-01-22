package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final Context f3592a;

    /* renamed from: b  reason: collision with root package name */
    private final g f3593b;

    /* renamed from: c  reason: collision with root package name */
    private final b f3594c;

    /* renamed from: d  reason: collision with root package name */
    private final a f3595d;

    /* renamed from: e  reason: collision with root package name */
    private VelocityTracker f3596e;

    /* renamed from: f  reason: collision with root package name */
    private float f3597f;

    /* renamed from: g  reason: collision with root package name */
    private int f3598g;

    /* renamed from: h  reason: collision with root package name */
    private int f3599h;

    /* renamed from: i  reason: collision with root package name */
    private int f3600i;

    /* renamed from: j  reason: collision with root package name */
    private final int[] f3601j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    public f(Context context, g gVar) {
        this(context, gVar, new b() { // from class: androidx.core.view.d
            @Override // androidx.core.view.f.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i10) {
                f.c(context2, iArr, motionEvent, i10);
            }
        }, new a() { // from class: androidx.core.view.e
            @Override // androidx.core.view.f.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
                float f10;
                f10 = f.f(velocityTracker, motionEvent, i10);
                return f10;
            }
        });
    }

    f(Context context, g gVar, b bVar, a aVar) {
        this.f3598g = -1;
        this.f3599h = -1;
        this.f3600i = -1;
        this.f3601j = new int[]{Integer.MAX_VALUE, 0};
        this.f3592a = context;
        this.f3593b = gVar;
        this.f3594c = bVar;
        this.f3595d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = s2.i(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = s2.h(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f3599h == source && this.f3600i == deviceId && this.f3598g == i10) {
            return false;
        }
        this.f3594c.a(this.f3592a, this.f3601j, motionEvent, i10);
        this.f3599h = source;
        this.f3600i = deviceId;
        this.f3598g = i10;
        return true;
    }

    private float e(MotionEvent motionEvent, int i10) {
        if (this.f3596e == null) {
            this.f3596e = VelocityTracker.obtain();
        }
        return this.f3595d.a(this.f3596e, motionEvent, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        s0.a(velocityTracker, motionEvent);
        s0.b(velocityTracker, 1000);
        return s0.d(velocityTracker, i10);
    }

    public void g(MotionEvent motionEvent, int i10) {
        boolean d10 = d(motionEvent, i10);
        if (this.f3601j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f3596e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f3596e = null;
                return;
            }
            return;
        }
        float e10 = e(motionEvent, i10) * this.f3593b.b();
        float signum = Math.signum(e10);
        if (d10 || (signum != Math.signum(this.f3597f) && signum != 0.0f)) {
            this.f3593b.c();
        }
        float abs = Math.abs(e10);
        int[] iArr = this.f3601j;
        if (abs < iArr[0]) {
            return;
        }
        int i11 = iArr[1];
        float max = Math.max(-i11, Math.min(e10, i11));
        this.f3597f = this.f3593b.a(max) ? max : 0.0f;
    }
}
