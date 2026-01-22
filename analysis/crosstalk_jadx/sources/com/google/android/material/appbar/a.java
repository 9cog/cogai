package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.v0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class a<V extends View> extends c<V> {

    /* renamed from: d  reason: collision with root package name */
    private Runnable f7079d;

    /* renamed from: e  reason: collision with root package name */
    OverScroller f7080e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f7081f;

    /* renamed from: g  reason: collision with root package name */
    private int f7082g;

    /* renamed from: h  reason: collision with root package name */
    private int f7083h;

    /* renamed from: i  reason: collision with root package name */
    private int f7084i;

    /* renamed from: j  reason: collision with root package name */
    private VelocityTracker f7085j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.appbar.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0087a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        private final CoordinatorLayout f7086e;

        /* renamed from: f  reason: collision with root package name */
        private final V f7087f;

        RunnableC0087a(CoordinatorLayout coordinatorLayout, V v9) {
            this.f7086e = coordinatorLayout;
            this.f7087f = v9;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f7087f == null || (overScroller = a.this.f7080e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                a.this.N(this.f7086e, this.f7087f);
                return;
            }
            a aVar = a.this;
            aVar.P(this.f7086e, this.f7087f, aVar.f7080e.getCurrY());
            v0.j0(this.f7087f, this);
        }
    }

    public a() {
        this.f7082g = -1;
        this.f7084i = -1;
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7082g = -1;
        this.f7084i = -1;
    }

    private void I() {
        if (this.f7085j == null) {
            this.f7085j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        boolean z9;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f7082g);
                if (findPointerIndex == -1) {
                    return false;
                }
                int y9 = (int) motionEvent.getY(findPointerIndex);
                this.f7083h = y9;
                O(coordinatorLayout, v9, this.f7083h - y9, K(v9), 0);
            } else if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i10 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f7082g = motionEvent.getPointerId(i10);
                    this.f7083h = (int) (motionEvent.getY(i10) + 0.5f);
                }
            }
            z9 = false;
            velocityTracker2 = this.f7085j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.f7081f || z9;
        }
        VelocityTracker velocityTracker3 = this.f7085j;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f7085j.computeCurrentVelocity(1000);
            J(coordinatorLayout, v9, -L(v9), 0, this.f7085j.getYVelocity(this.f7082g));
            z9 = true;
            this.f7081f = false;
            this.f7082g = -1;
            velocityTracker = this.f7085j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f7085j = null;
            }
            velocityTracker2 = this.f7085j;
            if (velocityTracker2 != null) {
            }
            if (this.f7081f) {
                return true;
            }
        }
        z9 = false;
        this.f7081f = false;
        this.f7082g = -1;
        velocityTracker = this.f7085j;
        if (velocityTracker != null) {
        }
        velocityTracker2 = this.f7085j;
        if (velocityTracker2 != null) {
        }
        if (this.f7081f) {
        }
    }

    boolean H(V v9) {
        return false;
    }

    final boolean J(CoordinatorLayout coordinatorLayout, V v9, int i10, int i11, float f10) {
        Runnable runnable = this.f7079d;
        if (runnable != null) {
            v9.removeCallbacks(runnable);
            this.f7079d = null;
        }
        if (this.f7080e == null) {
            this.f7080e = new OverScroller(v9.getContext());
        }
        this.f7080e.fling(0, E(), 0, Math.round(f10), 0, 0, i10, i11);
        if (!this.f7080e.computeScrollOffset()) {
            N(coordinatorLayout, v9);
            return false;
        }
        RunnableC0087a runnableC0087a = new RunnableC0087a(coordinatorLayout, v9);
        this.f7079d = runnableC0087a;
        v0.j0(v9, runnableC0087a);
        return true;
    }

    int K(V v9) {
        return -v9.getHeight();
    }

    int L(V v9) {
        return v9.getHeight();
    }

    int M() {
        return E();
    }

    void N(CoordinatorLayout coordinatorLayout, V v9) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int O(CoordinatorLayout coordinatorLayout, V v9, int i10, int i11, int i12) {
        return Q(coordinatorLayout, v9, M() - i10, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int P(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        return Q(coordinatorLayout, v9, i10, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    int Q(CoordinatorLayout coordinatorLayout, V v9, int i10, int i11, int i12) {
        int c10;
        int E = E();
        if (i11 == 0 || E < i11 || E > i12 || E == (c10 = u0.a.c(i10, i11, i12))) {
            return 0;
        }
        G(c10);
        return E - c10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f7084i < 0) {
            this.f7084i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f7081f) {
            int i10 = this.f7082g;
            if (i10 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y9 = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y9 - this.f7083h) > this.f7084i) {
                this.f7083h = y9;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f7082g = -1;
            int x9 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            boolean z9 = H(v9) && coordinatorLayout.v(v9, x9, y10);
            this.f7081f = z9;
            if (z9) {
                this.f7083h = y10;
                this.f7082g = motionEvent.getPointerId(0);
                I();
                OverScroller overScroller = this.f7080e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f7080e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f7085j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }
}
