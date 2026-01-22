package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
/* compiled from: PG */
/* renamed from: khy  reason: default package */
/* loaded from: classes.dex */
public class khy extends kib {
    private Runnable a;
    private boolean b;
    OverScroller c;
    private int d;
    private int e;
    private int f;
    private VelocityTracker g;

    public khy() {
        this.d = -1;
        this.f = -1;
    }

    public int ae(View view) {
        throw null;
    }

    public int af(View view) {
        throw null;
    }

    public int ag() {
        throw null;
    }

    public int ah(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        throw null;
    }

    public void aj(CoordinatorLayout coordinatorLayout, View view) {
        throw null;
    }

    public boolean al(View view) {
        throw null;
    }

    public final int ao(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        return ah(coordinatorLayout, view, ag() - i, i2, i3);
    }

    public final void ap(CoordinatorLayout coordinatorLayout, View view, int i) {
        ah(coordinatorLayout, view, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    @Override // defpackage.ta
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        if (this.f < 0) {
            this.f = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.b) {
            int i = this.d;
            if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                int y = (int) motionEvent.getY(findPointerIndex);
                if (Math.abs(y - this.e) > this.f) {
                    this.e = y;
                    return true;
                }
            }
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.d = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            if (al(view) && coordinatorLayout.k(view, x, y2)) {
                z = true;
            } else {
                z = false;
            }
            this.b = z;
            if (z) {
                this.e = y2;
                this.d = motionEvent.getPointerId(0);
                if (this.g == null) {
                    this.g = VelocityTracker.obtain();
                }
                OverScroller overScroller = this.c;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.c.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.g;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8 A[ADDED_TO_REGION] */
    @Override // defpackage.ta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int i;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        if (motionEvent.getActionIndex() == 0) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        this.d = motionEvent.getPointerId(i);
                        this.e = (int) (motionEvent.getY(i) + 0.5f);
                    }
                }
            } else {
                int findPointerIndex = motionEvent.findPointerIndex(this.d);
                if (findPointerIndex == -1) {
                    return false;
                }
                int y = (int) motionEvent.getY(findPointerIndex);
                this.e = y;
                ao(coordinatorLayout, view, this.e - y, ae(view), 0);
            }
            z = false;
            velocityTracker2 = this.g;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (!this.b || z) {
                return true;
            }
            return false;
        }
        VelocityTracker velocityTracker3 = this.g;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.g.computeCurrentVelocity(1000);
            float yVelocity = this.g.getYVelocity(this.d);
            int i2 = -af(view);
            Runnable runnable = this.a;
            if (runnable != null) {
                view.removeCallbacks(runnable);
                this.a = null;
            }
            if (this.c == null) {
                this.c = new OverScroller(view.getContext());
            }
            this.c.fling(0, aq(), 0, Math.round(yVelocity), 0, 0, i2, 0);
            if (this.c.computeScrollOffset()) {
                khx khxVar = new khx(this, coordinatorLayout, view);
                this.a = khxVar;
                view.postOnAnimation(khxVar);
            } else {
                aj(coordinatorLayout, view);
            }
            z = true;
            this.b = false;
            this.d = -1;
            velocityTracker = this.g;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.g = null;
            }
            velocityTracker2 = this.g;
            if (velocityTracker2 != null) {
            }
            if (!this.b) {
            }
            return true;
        }
        z = false;
        this.b = false;
        this.d = -1;
        velocityTracker = this.g;
        if (velocityTracker != null) {
        }
        velocityTracker2 = this.g;
        if (velocityTracker2 != null) {
        }
        if (!this.b) {
        }
        return true;
    }

    public khy(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = -1;
        this.f = -1;
    }
}
