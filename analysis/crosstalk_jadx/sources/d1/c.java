package d1;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.v0;
import java.util.Arrays;
/* loaded from: classes.dex */
public class c {

    /* renamed from: x  reason: collision with root package name */
    private static final Interpolator f8309x = new a();

    /* renamed from: a  reason: collision with root package name */
    private int f8310a;

    /* renamed from: b  reason: collision with root package name */
    private int f8311b;

    /* renamed from: d  reason: collision with root package name */
    private float[] f8313d;

    /* renamed from: e  reason: collision with root package name */
    private float[] f8314e;

    /* renamed from: f  reason: collision with root package name */
    private float[] f8315f;

    /* renamed from: g  reason: collision with root package name */
    private float[] f8316g;

    /* renamed from: h  reason: collision with root package name */
    private int[] f8317h;

    /* renamed from: i  reason: collision with root package name */
    private int[] f8318i;

    /* renamed from: j  reason: collision with root package name */
    private int[] f8319j;

    /* renamed from: k  reason: collision with root package name */
    private int f8320k;

    /* renamed from: l  reason: collision with root package name */
    private VelocityTracker f8321l;

    /* renamed from: m  reason: collision with root package name */
    private float f8322m;

    /* renamed from: n  reason: collision with root package name */
    private float f8323n;

    /* renamed from: o  reason: collision with root package name */
    private int f8324o;

    /* renamed from: p  reason: collision with root package name */
    private final int f8325p;

    /* renamed from: q  reason: collision with root package name */
    private int f8326q;

    /* renamed from: r  reason: collision with root package name */
    private OverScroller f8327r;

    /* renamed from: s  reason: collision with root package name */
    private final AbstractC0108c f8328s;

    /* renamed from: t  reason: collision with root package name */
    private View f8329t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f8330u;

    /* renamed from: v  reason: collision with root package name */
    private final ViewGroup f8331v;

    /* renamed from: c  reason: collision with root package name */
    private int f8312c = -1;

    /* renamed from: w  reason: collision with root package name */
    private final Runnable f8332w = new b();

    /* loaded from: classes.dex */
    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.E(0);
        }
    }

    /* renamed from: d1.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0108c {
        public abstract int a(View view, int i10, int i11);

        public abstract int b(View view, int i10, int i11);

        public int c(int i10) {
            return i10;
        }

        public int d(View view) {
            return 0;
        }

        public int e(View view) {
            return 0;
        }

        public void f(int i10, int i11) {
        }

        public boolean g(int i10) {
            return false;
        }

        public void h(int i10, int i11) {
        }

        public void i(View view, int i10) {
        }

        public abstract void j(int i10);

        public abstract void k(View view, int i10, int i11, int i12, int i13);

        public abstract void l(View view, float f10, float f11);

        public abstract boolean m(View view, int i10);
    }

    private c(Context context, ViewGroup viewGroup, AbstractC0108c abstractC0108c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0108c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f8331v = viewGroup;
        this.f8328s = abstractC0108c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f8325p = i10;
        this.f8324o = i10;
        this.f8311b = viewConfiguration.getScaledTouchSlop();
        this.f8322m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f8323n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f8327r = new OverScroller(context, f8309x);
    }

    private void A() {
        this.f8321l.computeCurrentVelocity(1000, this.f8322m);
        n(e(this.f8321l.getXVelocity(this.f8312c), this.f8323n, this.f8322m), e(this.f8321l.getYVelocity(this.f8312c), this.f8323n, this.f8322m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [d1.c$c] */
    private void B(float f10, float f11, int i10) {
        boolean c10 = c(f10, f11, i10, 1);
        boolean z9 = c10;
        if (c(f11, f10, i10, 4)) {
            z9 = c10 | true;
        }
        boolean z10 = z9;
        if (c(f10, f11, i10, 2)) {
            z10 = (z9 ? 1 : 0) | true;
        }
        ?? r02 = z10;
        if (c(f11, f10, i10, 8)) {
            r02 = (z10 ? 1 : 0) | true;
        }
        if (r02 != 0) {
            int[] iArr = this.f8318i;
            iArr[i10] = iArr[i10] | r02;
            this.f8328s.f(r02, i10);
        }
    }

    private void C(float f10, float f11, int i10) {
        q(i10);
        float[] fArr = this.f8313d;
        this.f8315f[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.f8314e;
        this.f8316g[i10] = f11;
        fArr2[i10] = f11;
        this.f8317h[i10] = t((int) f10, (int) f11);
        this.f8320k |= 1 << i10;
    }

    private void D(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (x(pointerId)) {
                float x9 = motionEvent.getX(i10);
                float y9 = motionEvent.getY(i10);
                this.f8315f[pointerId] = x9;
                this.f8316g[pointerId] = y9;
            }
        }
    }

    private boolean c(float f10, float f11, int i10, int i11) {
        float abs = Math.abs(f10);
        float abs2 = Math.abs(f11);
        if ((this.f8317h[i10] & i11) != i11 || (this.f8326q & i11) == 0 || (this.f8319j[i10] & i11) == i11 || (this.f8318i[i10] & i11) == i11) {
            return false;
        }
        int i12 = this.f8311b;
        if (abs > i12 || abs2 > i12) {
            if (abs >= abs2 * 0.5f || !this.f8328s.g(i11)) {
                return (this.f8318i[i10] & i11) == 0 && abs > ((float) this.f8311b);
            }
            int[] iArr = this.f8319j;
            iArr[i10] = iArr[i10] | i11;
            return false;
        }
        return false;
    }

    private boolean d(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        boolean z9 = this.f8328s.d(view) > 0;
        boolean z10 = this.f8328s.e(view) > 0;
        if (!z9 || !z10) {
            return z9 ? Math.abs(f10) > ((float) this.f8311b) : z10 && Math.abs(f11) > ((float) this.f8311b);
        }
        int i10 = this.f8311b;
        return (f10 * f10) + (f11 * f11) > ((float) (i10 * i10));
    }

    private float e(float f10, float f11, float f12) {
        float abs = Math.abs(f10);
        if (abs < f11) {
            return 0.0f;
        }
        return abs > f12 ? f10 > 0.0f ? f12 : -f12 : f10;
    }

    private int f(int i10, int i11, int i12) {
        int abs = Math.abs(i10);
        if (abs < i11) {
            return 0;
        }
        return abs > i12 ? i10 > 0 ? i12 : -i12 : i10;
    }

    private void g() {
        float[] fArr = this.f8313d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f8314e, 0.0f);
        Arrays.fill(this.f8315f, 0.0f);
        Arrays.fill(this.f8316g, 0.0f);
        Arrays.fill(this.f8317h, 0);
        Arrays.fill(this.f8318i, 0);
        Arrays.fill(this.f8319j, 0);
        this.f8320k = 0;
    }

    private void h(int i10) {
        if (this.f8313d == null || !w(i10)) {
            return;
        }
        this.f8313d[i10] = 0.0f;
        this.f8314e[i10] = 0.0f;
        this.f8315f[i10] = 0.0f;
        this.f8316g[i10] = 0.0f;
        this.f8317h[i10] = 0;
        this.f8318i[i10] = 0;
        this.f8319j[i10] = 0;
        this.f8320k = (~(1 << i10)) & this.f8320k;
    }

    private int i(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f8331v.getWidth();
        float f10 = width / 2;
        float o10 = f10 + (o(Math.min(1.0f, Math.abs(i10) / width)) * f10);
        int abs = Math.abs(i11);
        return Math.min(abs > 0 ? Math.round(Math.abs(o10 / abs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), 600);
    }

    private int j(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int f14 = f(i12, (int) this.f8323n, (int) this.f8322m);
        int f15 = f(i13, (int) this.f8323n, (int) this.f8322m);
        int abs = Math.abs(i10);
        int abs2 = Math.abs(i11);
        int abs3 = Math.abs(f14);
        int abs4 = Math.abs(f15);
        int i14 = abs3 + abs4;
        int i15 = abs + abs2;
        if (f14 != 0) {
            f10 = abs3;
            f11 = i14;
        } else {
            f10 = abs;
            f11 = i15;
        }
        float f16 = f10 / f11;
        if (f15 != 0) {
            f12 = abs4;
            f13 = i14;
        } else {
            f12 = abs2;
            f13 = i15;
        }
        return (int) ((i(i10, f14, this.f8328s.d(view)) * f16) + (i(i11, f15, this.f8328s.e(view)) * (f12 / f13)));
    }

    public static c l(ViewGroup viewGroup, float f10, AbstractC0108c abstractC0108c) {
        c m10 = m(viewGroup, abstractC0108c);
        m10.f8311b = (int) (m10.f8311b * (1.0f / f10));
        return m10;
    }

    public static c m(ViewGroup viewGroup, AbstractC0108c abstractC0108c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0108c);
    }

    private void n(float f10, float f11) {
        this.f8330u = true;
        this.f8328s.l(this.f8329t, f10, f11);
        this.f8330u = false;
        if (this.f8310a == 1) {
            E(0);
        }
    }

    private float o(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    private void p(int i10, int i11, int i12, int i13) {
        int left = this.f8329t.getLeft();
        int top = this.f8329t.getTop();
        if (i12 != 0) {
            i10 = this.f8328s.a(this.f8329t, i10, i12);
            v0.b0(this.f8329t, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.f8328s.b(this.f8329t, i11, i13);
            v0.c0(this.f8329t, i11 - top);
        }
        int i15 = i11;
        if (i12 == 0 && i13 == 0) {
            return;
        }
        this.f8328s.k(this.f8329t, i14, i15, i14 - left, i15 - top);
    }

    private void q(int i10) {
        float[] fArr = this.f8313d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f8314e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f8315f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f8316g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f8317h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f8318i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f8319j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f8313d = fArr2;
            this.f8314e = fArr3;
            this.f8315f = fArr4;
            this.f8316g = fArr5;
            this.f8317h = iArr;
            this.f8318i = iArr2;
            this.f8319j = iArr3;
        }
    }

    private boolean s(int i10, int i11, int i12, int i13) {
        int left = this.f8329t.getLeft();
        int top = this.f8329t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.f8327r.abortAnimation();
            E(0);
            return false;
        }
        this.f8327r.startScroll(left, top, i14, i15, j(this.f8329t, i14, i15, i12, i13));
        E(2);
        return true;
    }

    private int t(int i10, int i11) {
        int i12 = i10 < this.f8331v.getLeft() + this.f8324o ? 1 : 0;
        if (i11 < this.f8331v.getTop() + this.f8324o) {
            i12 |= 4;
        }
        if (i10 > this.f8331v.getRight() - this.f8324o) {
            i12 |= 2;
        }
        return i11 > this.f8331v.getBottom() - this.f8324o ? i12 | 8 : i12;
    }

    private boolean x(int i10) {
        if (w(i10)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    void E(int i10) {
        this.f8331v.removeCallbacks(this.f8332w);
        if (this.f8310a != i10) {
            this.f8310a = i10;
            this.f8328s.j(i10);
            if (this.f8310a == 0) {
                this.f8329t = null;
            }
        }
    }

    public boolean F(int i10, int i11) {
        if (this.f8330u) {
            return s(i10, i11, (int) this.f8321l.getXVelocity(this.f8312c), (int) this.f8321l.getYVelocity(this.f8312c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00dd, code lost:
        if (r12 != r11) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean G(MotionEvent motionEvent) {
        boolean z9;
        View r9;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f8321l == null) {
            this.f8321l = VelocityTracker.obtain();
        }
        this.f8321l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 5) {
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            float x9 = motionEvent.getX(actionIndex);
                            float y9 = motionEvent.getY(actionIndex);
                            C(x9, y9, pointerId);
                            int i10 = this.f8310a;
                            if (i10 == 0) {
                                int i11 = this.f8317h[pointerId];
                                int i12 = this.f8326q;
                                if ((i11 & i12) != 0) {
                                    this.f8328s.h(i11 & i12, pointerId);
                                }
                            } else if (i10 == 2 && (r9 = r((int) x9, (int) y9)) == this.f8329t) {
                                I(r9, pointerId);
                            }
                        } else if (actionMasked == 6) {
                            h(motionEvent.getPointerId(actionIndex));
                        }
                    }
                } else if (this.f8313d != null && this.f8314e != null) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i13 = 0; i13 < pointerCount; i13++) {
                        int pointerId2 = motionEvent.getPointerId(i13);
                        if (x(pointerId2)) {
                            float x10 = motionEvent.getX(i13);
                            float y10 = motionEvent.getY(i13);
                            float f10 = x10 - this.f8313d[pointerId2];
                            float f11 = y10 - this.f8314e[pointerId2];
                            View r10 = r((int) x10, (int) y10);
                            boolean z10 = r10 != null && d(r10, f10, f11);
                            if (z10) {
                                int left = r10.getLeft();
                                int i14 = (int) f10;
                                int a10 = this.f8328s.a(r10, left + i14, i14);
                                int top = r10.getTop();
                                int i15 = (int) f11;
                                int b10 = this.f8328s.b(r10, top + i15, i15);
                                int d10 = this.f8328s.d(r10);
                                int e10 = this.f8328s.e(r10);
                                if (d10 != 0) {
                                    if (d10 > 0) {
                                    }
                                }
                                if (e10 == 0) {
                                    break;
                                } else if (e10 > 0 && b10 == top) {
                                    break;
                                }
                            }
                            B(f10, f11, pointerId2);
                            if (this.f8310a != 1) {
                                if (z10 && I(r10, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    D(motionEvent);
                }
                z9 = false;
            }
            a();
            z9 = false;
        } else {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            z9 = false;
            int pointerId3 = motionEvent.getPointerId(0);
            C(x11, y11, pointerId3);
            View r11 = r((int) x11, (int) y11);
            if (r11 == this.f8329t && this.f8310a == 2) {
                I(r11, pointerId3);
            }
            int i16 = this.f8317h[pointerId3];
            int i17 = this.f8326q;
            if ((i16 & i17) != 0) {
                this.f8328s.h(i16 & i17, pointerId3);
            }
        }
        if (this.f8310a == 1) {
            return true;
        }
        return z9;
    }

    public boolean H(View view, int i10, int i11) {
        this.f8329t = view;
        this.f8312c = -1;
        boolean s9 = s(i10, i11, 0, 0);
        if (!s9 && this.f8310a == 0 && this.f8329t != null) {
            this.f8329t = null;
        }
        return s9;
    }

    boolean I(View view, int i10) {
        if (view == this.f8329t && this.f8312c == i10) {
            return true;
        }
        if (view == null || !this.f8328s.m(view, i10)) {
            return false;
        }
        this.f8312c = i10;
        b(view, i10);
        return true;
    }

    public void a() {
        this.f8312c = -1;
        g();
        VelocityTracker velocityTracker = this.f8321l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f8321l = null;
        }
    }

    public void b(View view, int i10) {
        if (view.getParent() == this.f8331v) {
            this.f8329t = view;
            this.f8312c = i10;
            this.f8328s.i(view, i10);
            E(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f8331v + ")");
    }

    public boolean k(boolean z9) {
        if (this.f8310a == 2) {
            boolean computeScrollOffset = this.f8327r.computeScrollOffset();
            int currX = this.f8327r.getCurrX();
            int currY = this.f8327r.getCurrY();
            int left = currX - this.f8329t.getLeft();
            int top = currY - this.f8329t.getTop();
            if (left != 0) {
                v0.b0(this.f8329t, left);
            }
            if (top != 0) {
                v0.c0(this.f8329t, top);
            }
            if (left != 0 || top != 0) {
                this.f8328s.k(this.f8329t, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f8327r.getFinalX() && currY == this.f8327r.getFinalY()) {
                this.f8327r.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z9) {
                    this.f8331v.post(this.f8332w);
                } else {
                    E(0);
                }
            }
        }
        return this.f8310a == 2;
    }

    public View r(int i10, int i11) {
        for (int childCount = this.f8331v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f8331v.getChildAt(this.f8328s.c(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public int u() {
        return this.f8311b;
    }

    public boolean v(int i10, int i11) {
        return y(this.f8329t, i10, i11);
    }

    public boolean w(int i10) {
        return ((1 << i10) & this.f8320k) != 0;
    }

    public boolean y(View view, int i10, int i11) {
        return view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom();
    }

    public void z(MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f8321l == null) {
            this.f8321l = VelocityTracker.obtain();
        }
        this.f8321l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked == 0) {
            float x9 = motionEvent.getX();
            float y9 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View r9 = r((int) x9, (int) y9);
            C(x9, y9, pointerId);
            I(r9, pointerId);
            int i12 = this.f8317h[pointerId];
            int i13 = this.f8326q;
            if ((i12 & i13) != 0) {
                this.f8328s.h(i12 & i13, pointerId);
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.f8310a != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i11 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i11);
                        if (x(pointerId2)) {
                            float x10 = motionEvent.getX(i11);
                            float y10 = motionEvent.getY(i11);
                            float f10 = x10 - this.f8313d[pointerId2];
                            float f11 = y10 - this.f8314e[pointerId2];
                            B(f10, f11, pointerId2);
                            if (this.f8310a != 1) {
                                View r10 = r((int) x10, (int) y10);
                                if (d(r10, f10, f11) && I(r10, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i11++;
                    }
                } else if (!x(this.f8312c)) {
                    return;
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f8312c);
                    float x11 = motionEvent.getX(findPointerIndex);
                    float y11 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f8315f;
                    int i14 = this.f8312c;
                    int i15 = (int) (x11 - fArr[i14]);
                    int i16 = (int) (y11 - this.f8316g[i14]);
                    p(this.f8329t.getLeft() + i15, this.f8329t.getTop() + i16, i15, i16);
                }
                D(motionEvent);
                return;
            } else if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId3 = motionEvent.getPointerId(actionIndex);
                    float x12 = motionEvent.getX(actionIndex);
                    float y12 = motionEvent.getY(actionIndex);
                    C(x12, y12, pointerId3);
                    if (this.f8310a != 0) {
                        if (v((int) x12, (int) y12)) {
                            I(this.f8329t, pointerId3);
                            return;
                        }
                        return;
                    }
                    I(r((int) x12, (int) y12), pointerId3);
                    int i17 = this.f8317h[pointerId3];
                    int i18 = this.f8326q;
                    if ((i17 & i18) != 0) {
                        this.f8328s.h(i17 & i18, pointerId3);
                        return;
                    }
                    return;
                } else if (actionMasked != 6) {
                    return;
                } else {
                    int pointerId4 = motionEvent.getPointerId(actionIndex);
                    if (this.f8310a == 1 && pointerId4 == this.f8312c) {
                        int pointerCount2 = motionEvent.getPointerCount();
                        while (true) {
                            if (i11 >= pointerCount2) {
                                i10 = -1;
                                break;
                            }
                            int pointerId5 = motionEvent.getPointerId(i11);
                            if (pointerId5 != this.f8312c) {
                                View r11 = r((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                                View view = this.f8329t;
                                if (r11 == view && I(view, pointerId5)) {
                                    i10 = this.f8312c;
                                    break;
                                }
                            }
                            i11++;
                        }
                        if (i10 == -1) {
                            A();
                        }
                    }
                    h(pointerId4);
                    return;
                }
            } else if (this.f8310a == 1) {
                n(0.0f, 0.0f);
            }
        } else if (this.f8310a == 1) {
            A();
        }
        a();
    }
}
