package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
/* loaded from: classes.dex */
public abstract class p1 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: e  reason: collision with root package name */
    private final float f1258e;

    /* renamed from: f  reason: collision with root package name */
    private final int f1259f;

    /* renamed from: g  reason: collision with root package name */
    private final int f1260g;

    /* renamed from: h  reason: collision with root package name */
    final View f1261h;

    /* renamed from: i  reason: collision with root package name */
    private Runnable f1262i;

    /* renamed from: j  reason: collision with root package name */
    private Runnable f1263j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f1264k;

    /* renamed from: l  reason: collision with root package name */
    private int f1265l;

    /* renamed from: m  reason: collision with root package name */
    private final int[] f1266m = new int[2];

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = p1.this.f1261h.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p1.this.e();
        }
    }

    public p1(View view) {
        this.f1261h = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1258e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1259f = tapTimeout;
        this.f1260g = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f1263j;
        if (runnable != null) {
            this.f1261h.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1262i;
        if (runnable2 != null) {
            this.f1261h.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        n1 n1Var;
        View view = this.f1261h;
        androidx.appcompat.view.menu.p b10 = b();
        if (b10 == null || !b10.c() || (n1Var = (n1) b10.j()) == null || !n1Var.isShown()) {
            return false;
        }
        MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        i(view, obtainNoHistory);
        j(n1Var, obtainNoHistory);
        boolean e10 = n1Var.e(obtainNoHistory, this.f1265l);
        obtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return e10 && (actionMasked != 1 && actionMasked != 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
        if (r1 != 3) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean g(MotionEvent motionEvent) {
        View view = this.f1261h;
        if (view.isEnabled()) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.f1265l);
                        if (findPointerIndex >= 0 && !h(view, motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex), this.f1258e)) {
                            a();
                            view.getParent().requestDisallowInterceptTouchEvent(true);
                            return true;
                        }
                    }
                }
                a();
            } else {
                this.f1265l = motionEvent.getPointerId(0);
                if (this.f1262i == null) {
                    this.f1262i = new a();
                }
                view.postDelayed(this.f1262i, this.f1259f);
                if (this.f1263j == null) {
                    this.f1263j = new b();
                }
                view.postDelayed(this.f1263j, this.f1260g);
            }
            return false;
        }
        return false;
    }

    private static boolean h(View view, float f10, float f11, float f12) {
        float f13 = -f12;
        return f10 >= f13 && f11 >= f13 && f10 < ((float) (view.getRight() - view.getLeft())) + f12 && f11 < ((float) (view.getBottom() - view.getTop())) + f12;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1266m;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1266m;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    public abstract androidx.appcompat.view.menu.p b();

    protected abstract boolean c();

    protected boolean d() {
        androidx.appcompat.view.menu.p b10 = b();
        if (b10 == null || !b10.c()) {
            return true;
        }
        b10.dismiss();
        return true;
    }

    void e() {
        a();
        View view = this.f1261h;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            this.f1264k = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z9;
        boolean z10 = this.f1264k;
        if (z10) {
            z9 = f(motionEvent) || !d();
        } else {
            z9 = g(motionEvent) && c();
            if (z9) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1261h.onTouchEvent(obtain);
                obtain.recycle();
            }
        }
        this.f1264k = z9;
        return z9 || z10;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1264k = false;
        this.f1265l = -1;
        Runnable runnable = this.f1262i;
        if (runnable != null) {
            this.f1261h.removeCallbacks(runnable);
        }
    }
}
