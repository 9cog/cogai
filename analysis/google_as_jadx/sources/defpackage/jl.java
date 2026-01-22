package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ListView;
/* compiled from: PG */
/* renamed from: jl  reason: default package */
/* loaded from: classes.dex */
public abstract class jl implements View.OnTouchListener, View.OnAttachStateChangeListener {
    private final float a;
    private final int b;
    final View c;
    public boolean d;
    private final int e;
    private Runnable f;
    private Runnable g;
    private int h;
    private final int[] i = new int[2];

    public jl(View view) {
        this.c = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.b = tapTimeout;
        this.e = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    public abstract fw a();

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean b() {
        throw null;
    }

    protected boolean c() {
        fw a = a();
        if (a != null && a.u()) {
            a.k();
            return true;
        }
        return true;
    }

    public final void d() {
        Runnable runnable = this.g;
        if (runnable != null) {
            this.c.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f;
        if (runnable2 != null) {
            this.c.removeCallbacks(runnable2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
        if (r13 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0082, code lost:
        if (r4 != 3) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0105  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        ListView aL;
        int[] iArr;
        int[] iArr2;
        boolean z2;
        boolean z3 = this.d;
        if (z3) {
            View view2 = this.c;
            fw a = a();
            if (a != null && a.u() && (aL = a.aL()) != null) {
                je jeVar = (je) aL;
                if (jeVar.isShown()) {
                    MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                    view2.getLocationOnScreen(this.i);
                    obtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                    aL.getLocationOnScreen(this.i);
                    obtainNoHistory.offsetLocation(-iArr2[0], -iArr2[1]);
                    boolean a2 = jeVar.a(obtainNoHistory, this.h);
                    obtainNoHistory.recycle();
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked != 1 && actionMasked != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (a2) {
                    }
                }
            }
            if (c()) {
                z = false;
            }
            z = true;
        } else {
            View view3 = this.c;
            if (view3.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 != 0) {
                    if (actionMasked2 != 1) {
                        if (actionMasked2 == 2) {
                            int findPointerIndex = motionEvent.findPointerIndex(this.h);
                            if (findPointerIndex >= 0) {
                                float x = motionEvent.getX(findPointerIndex);
                                float y = motionEvent.getY(findPointerIndex);
                                float f = this.a;
                                float f2 = -f;
                                if (x < f2 || y < f2 || x >= (view3.getRight() - view3.getLeft()) + f || y >= (view3.getBottom() - view3.getTop()) + f) {
                                    d();
                                    view3.getParent().requestDisallowInterceptTouchEvent(true);
                                    if (b()) {
                                        z = true;
                                        if (z) {
                                            long uptimeMillis = SystemClock.uptimeMillis();
                                            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                                            this.c.onTouchEvent(obtain);
                                            obtain.recycle();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    d();
                } else {
                    this.h = motionEvent.getPointerId(0);
                    if (this.f == null) {
                        this.f = new jk(this, 1);
                    }
                    view3.postDelayed(this.f, this.b);
                    if (this.g == null) {
                        this.g = new jk(this, 0);
                    }
                    view3.postDelayed(this.g, this.e);
                }
            }
            z = false;
            if (z) {
            }
        }
        this.d = z;
        if (z || z3) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.d = false;
        this.h = -1;
        Runnable runnable = this.f;
        if (runnable != null) {
            this.c.removeCallbacks(runnable);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
