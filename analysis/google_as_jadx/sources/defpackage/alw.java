package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/* compiled from: PG */
/* renamed from: alw  reason: default package */
/* loaded from: classes.dex */
public class alw extends ViewGroup {
    static final int[] a = {16842931};
    private static final Comparator g = new all();
    private static final Interpolator h = new alm();
    private int A;
    private final boolean B;
    private float C;
    private float D;
    private float E;
    private float F;
    private int G;
    private VelocityTracker H;
    private int I;
    private int J;
    private int K;
    private int L;
    private boolean M;
    private boolean N;
    private int O;
    private final Runnable P;
    private int Q;
    public alk b;
    public int c;
    public EdgeEffect d;
    public EdgeEffect e;
    public List f;
    private int i;
    private final ArrayList j;
    private final alq k;
    private final Rect l;
    private int m;
    private Scroller n;
    private boolean o;
    private alt p;
    private float q;
    private float r;
    private boolean s;
    private boolean t;
    private boolean u;
    private final int v;
    private boolean w;
    private boolean x;
    private int y;
    private int z;

    public alw(Context context) {
        super(context);
        this.j = new ArrayList();
        this.k = new alq();
        this.l = new Rect();
        this.m = -1;
        this.q = -3.4028235E38f;
        this.r = Float.MAX_VALUE;
        this.v = 1;
        this.B = true;
        this.G = -1;
        this.M = true;
        this.P = new aln(this);
        this.Q = 0;
        p(context);
    }

    private final boolean A() {
        this.G = -1;
        this.w = false;
        this.x = false;
        VelocityTracker velocityTracker = this.H;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.H = null;
        }
        this.d.onRelease();
        this.e.onRelease();
        if (this.d.isFinished() && this.e.isFinished()) {
            return false;
        }
        return true;
    }

    private final void B() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    private final void C() {
        List list = this.f;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ws wsVar = (ws) this.f.get(i);
                if (wsVar != null) {
                    wsVar.j();
                }
            }
        }
    }

    private final boolean D() {
        if (this.j.size() == 0) {
            if (this.M) {
                return false;
            }
            this.N = false;
            q();
            if (this.N) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        alq u = u();
        s();
        int i = u.b;
        float f = u.e;
        float f2 = u.d;
        this.N = false;
        q();
        if (this.N) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private final int s() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private final Rect t(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private final alq u() {
        float f;
        float f2;
        int i;
        int s = s();
        float f3 = 0.0f;
        if (s > 0) {
            f = getScrollX() / s;
        } else {
            f = 0.0f;
        }
        if (s > 0) {
            f2 = 0.0f / s;
        } else {
            f2 = 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        boolean z = true;
        alq alqVar = null;
        float f4 = 0.0f;
        while (i2 < this.j.size()) {
            alq alqVar2 = (alq) this.j.get(i2);
            if (!z && alqVar2.b != (i = i3 + 1)) {
                alqVar2 = this.k;
                alqVar2.e = f3 + f4 + f2;
                alqVar2.b = i;
                alqVar2.d = 1.0f;
                i2--;
            }
            alq alqVar3 = alqVar2;
            f3 = alqVar3.e;
            float f5 = alqVar3.d + f3 + f2;
            if (!z && f < f3) {
                return alqVar;
            }
            if (f >= f5 && i2 != this.j.size() - 1) {
                i3 = alqVar3.b;
                i2++;
                z = false;
                alqVar = alqVar3;
                f4 = alqVar3.d;
            } else {
                return alqVar3;
            }
        }
        return alqVar;
    }

    private final void v(boolean z) {
        boolean z2;
        if (this.Q == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            y(false);
            if (!this.n.isFinished()) {
                this.n.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.n.getCurrX();
                int currY = this.n.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        D();
                    }
                }
            }
        }
        this.u = false;
        for (int i = 0; i < this.j.size(); i++) {
            alq alqVar = (alq) this.j.get(i);
            if (alqVar.c) {
                alqVar.c = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                Runnable runnable = this.P;
                int i2 = wt.a;
                postOnAnimation(runnable);
                return;
            }
            this.P.run();
        }
    }

    private final void w(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.G) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.C = motionEvent.getX(i);
            this.G = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.H;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private final void x(int i, boolean z, int i2, boolean z2) {
        int i3;
        int scrollX;
        int i4;
        int abs;
        alq c = c(i);
        if (c != null) {
            i3 = (int) (s() * Math.max(this.q, Math.min(c.e, this.r)));
        } else {
            i3 = 0;
        }
        if (z) {
            if (getChildCount() == 0) {
                y(false);
            } else {
                Scroller scroller = this.n;
                if (scroller != null && !scroller.isFinished()) {
                    if (this.o) {
                        scrollX = this.n.getCurrX();
                    } else {
                        scrollX = this.n.getStartX();
                    }
                    this.n.abortAnimation();
                    y(false);
                } else {
                    scrollX = getScrollX();
                }
                int i5 = scrollX;
                int scrollY = getScrollY();
                int i6 = i3 - i5;
                int i7 = -scrollY;
                if (i6 == 0) {
                    if (i7 == 0) {
                        v(false);
                        e();
                        k(0);
                    } else {
                        i4 = 0;
                    }
                } else {
                    i4 = i6;
                }
                y(true);
                k(2);
                int s = s();
                int i8 = s / 2;
                float f = s;
                float sin = (float) Math.sin((Math.min(1.0f, Math.abs(i4) / f) - 0.5f) * 0.47123894f);
                int abs2 = Math.abs(i2);
                if (abs2 > 0) {
                    float f2 = i8;
                    abs = Math.round(Math.abs((f2 + (sin * f2)) / abs2) * 1000.0f) * 4;
                } else {
                    abs = (int) (((Math.abs(i4) / (f + 0.0f)) + 1.0f) * 100.0f);
                }
                int min = Math.min(abs, 600);
                this.o = false;
                this.n.startScroll(i5, scrollY, i4, i7, min);
                postInvalidateOnAnimation();
            }
            if (z2) {
                C();
                return;
            }
            return;
        }
        if (z2) {
            C();
        }
        v(false);
        scrollTo(i3, 0);
        D();
    }

    private final void y(boolean z) {
        if (this.t != z) {
            this.t = z;
        }
    }

    private final boolean z(float f, float f2) {
        float f3;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        float f4 = this.C - f;
        this.C = f;
        float width = f4 / getWidth();
        float height = f2 / getHeight();
        if ((yf.a(this.d) > 0.0f ? 1 : (yf.a(this.d) == 0.0f ? 0 : -1)) != 0) {
            f3 = -yf.b(this.d, -width, 1.0f - height);
        } else if (yf.a(this.e) != 0.0f) {
            f3 = yf.b(this.e, width, height);
        } else {
            f3 = 0.0f;
        }
        float width2 = f3 * getWidth();
        float f5 = f4 - width2;
        boolean z3 = false;
        boolean z4 = true;
        if (width2 != 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (Math.abs(f5) < 1.0E-4f) {
            return z;
        }
        float scrollX = getScrollX() + f5;
        float s = s();
        float f6 = this.q * s;
        float f7 = this.r * s;
        alq alqVar = (alq) this.j.get(0);
        alq alqVar2 = (alq) this.j.get(arrayList.size() - 1);
        if (alqVar.b != 0) {
            f6 = alqVar.e * s;
            z2 = false;
        } else {
            z2 = true;
        }
        if (alqVar2.b != this.b.e() - 1) {
            f7 = alqVar2.e * s;
        } else {
            z3 = true;
        }
        if (scrollX < f6) {
            if (z2) {
                yf.b(this.d, (f6 - scrollX) / s, 1.0f - (f2 / getHeight()));
            } else {
                z4 = z;
            }
            scrollX = f6;
        } else if (scrollX > f7) {
            if (z3) {
                yf.b(this.e, (scrollX - f7) / s, f2 / getHeight());
            } else {
                z4 = z;
            }
            scrollX = f7;
        } else {
            z4 = z;
        }
        int i = (int) scrollX;
        this.C += scrollX - i;
        scrollTo(i, getScrollY());
        D();
        return z4;
    }

    final alq a(int i, int i2) {
        alq alqVar = new alq();
        alqVar.b = i;
        alk alkVar = this.b;
        bj bjVar = (bj) alkVar;
        if (bjVar.b == null) {
            bjVar.b = new d(bjVar.a);
        }
        long j = i;
        ac e = bjVar.a.e(bj.a(getId(), j));
        if (e != null) {
            bjVar.b.m(new bo(7, e));
        } else {
            kfv kfvVar = (kfv) alkVar;
            e = ((kfn) kfvVar.d.get(i)).a(kfvVar.e, i);
            e.l.putInt("QuestionIndex", i);
            bjVar.b.o(getId(), e, bj.a(getId(), j));
        }
        if (e != bjVar.c) {
            e.ac(false);
            e.ag(false);
        }
        alqVar.a = e;
        alqVar.d = 1.0f;
        if (i2 >= 0 && i2 < this.j.size()) {
            this.j.add(i2, alqVar);
        } else {
            this.j.add(alqVar);
        }
        return alqVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        alq b;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (b = b(childAt)) != null && b.b == this.c) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
            if (descendantFocusability == 262144 && size != arrayList.size()) {
                return;
            }
        }
        if (isFocusable()) {
            if (((i2 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) && arrayList != null) {
                arrayList.add(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList arrayList) {
        alq b;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (b = b(childAt)) != null && b.b == this.c) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        boolean z;
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = new alr();
        }
        alr alrVar = (alr) layoutParams;
        boolean z2 = alrVar.a;
        if (view.getClass().getAnnotation(alp.class) != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = z2 | z;
        alrVar.a = z3;
        if (this.s) {
            if (alrVar != null && z3) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            alrVar.d = true;
            addViewInLayout(view, i, layoutParams);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    final alq b(View view) {
        for (int i = 0; i < this.j.size(); i++) {
            alq alqVar = (alq) this.j.get(i);
            if (((ac) alqVar.a).P == view) {
                return alqVar;
            }
        }
        return null;
    }

    final alq c(int i) {
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            alq alqVar = (alq) this.j.get(i2);
            if (alqVar.b == i) {
                return alqVar;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.b == null) {
            return false;
        }
        int s = s();
        int scrollX = getScrollX();
        if (i < 0) {
            if (scrollX <= ((int) (s * this.q))) {
                return false;
            }
            return true;
        } else if (i <= 0 || scrollX >= ((int) (s * this.r))) {
            return false;
        } else {
            return true;
        }
    }

    @Override // android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof alr) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.o = true;
        if (!this.n.isFinished() && this.n.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.n.getCurrX();
            int currY = this.n.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!D()) {
                    this.n.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            postInvalidateOnAnimation();
            return;
        }
        v(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d() {
        boolean z;
        int e = this.b.e();
        this.i = e;
        int i = this.v;
        if (this.j.size() < i + i + 1 && this.j.size() < e) {
            z = true;
        } else {
            z = false;
        }
        int i2 = this.c;
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            Object obj = ((alq) this.j.get(i3)).a;
        }
        Collections.sort(this.j, g);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                alr alrVar = (alr) getChildAt(i4).getLayoutParams();
                if (!alrVar.a) {
                    alrVar.c = 0.0f;
                }
            }
            i(i2, false, true);
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005e A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode != 22) {
                        if (keyCode == 61) {
                            if (keyEvent.hasNoModifiers()) {
                                z = l(2);
                            } else if (keyEvent.hasModifiers(1)) {
                                z = l(1);
                            }
                        }
                    } else if (keyEvent.hasModifiers(2)) {
                        z = o();
                    } else {
                        z = l(66);
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    z = n();
                } else {
                    z = l(17);
                }
                if (z) {
                    return false;
                }
            }
            z = false;
            if (z) {
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        alq b;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (b = b(childAt)) != null && b.b == this.c && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        alk alkVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        if (overScrollMode != 0 && (overScrollMode != 1 || (alkVar = this.b) == null || alkVar.e() <= 1)) {
            this.d.finish();
            this.e.finish();
            return;
        }
        if (!this.d.isFinished()) {
            int save = canvas.save();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int width = getWidth();
            canvas.rotate(270.0f);
            canvas.translate((-height) + getPaddingTop(), this.q * width);
            this.d.setSize(height, width);
            z = this.d.draw(canvas);
            canvas.restoreToCount(save);
        } else {
            z = false;
        }
        if (!this.e.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            canvas.rotate(90.0f);
            canvas.translate(-getPaddingTop(), (-(this.r + 1.0f)) * width2);
            this.e.setSize(height2, width2);
            z |= this.e.draw(canvas);
            canvas.restoreToCount(save2);
        }
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e() {
        f(this.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
        if (r9 != r10) goto L250;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void f(int i) {
        alq alqVar;
        String hexString;
        alq alqVar2;
        alq alqVar3;
        alq b;
        alq alqVar4;
        float paddingLeft;
        float f;
        float f2;
        int i2;
        int i3;
        alq alqVar5;
        alq alqVar6;
        alq alqVar7;
        float paddingRight;
        alq alqVar8;
        alq alqVar9;
        int i4 = this.c;
        if (i4 != i) {
            alqVar = c(i4);
            this.c = i;
        } else {
            alqVar = null;
        }
        if (this.b != null && !this.u && getWindowToken() != null) {
            this.b.b(this);
            int i5 = this.v;
            int i6 = 0;
            int max = Math.max(0, this.c - i5);
            int e = this.b.e();
            int min = Math.min(e - 1, this.c + i5);
            if (e == this.i) {
                int i7 = 0;
                while (true) {
                    if (i7 >= this.j.size()) {
                        break;
                    }
                    alqVar2 = (alq) this.j.get(i7);
                    int i8 = alqVar2.b;
                    int i9 = this.c;
                    if (i8 < i9) {
                        i7++;
                    }
                }
                alqVar2 = null;
                if (alqVar2 == null && e > 0) {
                    alqVar2 = a(this.c, i7);
                }
                if (alqVar2 != null) {
                    int i10 = i7 - 1;
                    if (i10 >= 0) {
                        alqVar4 = (alq) this.j.get(i10);
                    } else {
                        alqVar4 = null;
                    }
                    int s = s();
                    if (s <= 0) {
                        paddingLeft = 0.0f;
                    } else {
                        paddingLeft = (2.0f - alqVar2.d) + (getPaddingLeft() / s);
                    }
                    float f3 = 0.0f;
                    for (int i11 = this.c - 1; i11 >= 0; i11--) {
                        if (f3 >= paddingLeft && i11 < max) {
                            if (alqVar4 == null) {
                                break;
                            } else if (i11 == alqVar4.b && !alqVar4.c) {
                                i7--;
                                int i12 = i10 - 1;
                                this.j.remove(i10);
                                this.b.c(alqVar4.a);
                                if (i12 >= 0) {
                                    alqVar9 = (alq) this.j.get(i12);
                                } else {
                                    alqVar9 = null;
                                }
                                i10 = i12;
                                alqVar4 = alqVar9;
                            }
                        } else if (alqVar4 != null && i11 == alqVar4.b) {
                            i10--;
                            f3 += alqVar4.d;
                            if (i10 >= 0) {
                                alqVar8 = (alq) this.j.get(i10);
                                alqVar4 = alqVar8;
                            }
                            alqVar4 = null;
                        } else {
                            i7++;
                            f3 += a(i11, i10 + 1).d;
                            if (i10 >= 0) {
                                alqVar8 = (alq) this.j.get(i10);
                                alqVar4 = alqVar8;
                            }
                            alqVar4 = null;
                        }
                    }
                    int i13 = i7 + 1;
                    float f4 = alqVar2.d;
                    if (f4 < 2.0f) {
                        if (i13 < this.j.size()) {
                            alqVar7 = (alq) this.j.get(i13);
                        } else {
                            alqVar7 = null;
                        }
                        if (s <= 0) {
                            paddingRight = 0.0f;
                        } else {
                            paddingRight = (getPaddingRight() / s) + 2.0f;
                        }
                        int i14 = i13;
                        for (int i15 = this.c + 1; i15 < e; i15++) {
                            if (f4 >= paddingRight && i15 > min) {
                                if (alqVar7 == null) {
                                    break;
                                } else if (i15 == alqVar7.b && !alqVar7.c) {
                                    this.j.remove(i14);
                                    this.b.c(alqVar7.a);
                                    if (i14 < this.j.size()) {
                                        alqVar7 = (alq) this.j.get(i14);
                                    } else {
                                        alqVar7 = null;
                                    }
                                }
                            } else {
                                int i16 = i14 + 1;
                                if (alqVar7 != null && i15 == alqVar7.b) {
                                    f4 += alqVar7.d;
                                    if (i16 < this.j.size()) {
                                        alqVar7 = (alq) this.j.get(i16);
                                        i14 = i16;
                                    }
                                    alqVar7 = null;
                                    i14 = i16;
                                } else {
                                    f4 += a(i15, i14).d;
                                    if (i16 < this.j.size()) {
                                        alqVar7 = (alq) this.j.get(i16);
                                        i14 = i16;
                                    }
                                    alqVar7 = null;
                                    i14 = i16;
                                }
                            }
                        }
                    }
                    int e2 = this.b.e();
                    int s2 = s();
                    if (s2 > 0) {
                        f = 0.0f / s2;
                    } else {
                        f = 0.0f;
                    }
                    if (alqVar != null) {
                        int i17 = alqVar.b;
                        int i18 = alqVar2.b;
                        if (i17 < i18) {
                            float f5 = alqVar.e + alqVar.d + f;
                            int i19 = i17 + 1;
                            int i20 = 0;
                            while (i19 <= alqVar2.b && i20 < this.j.size()) {
                                Object obj = this.j.get(i20);
                                while (true) {
                                    alqVar6 = (alq) obj;
                                    if (i19 <= alqVar6.b || i20 >= this.j.size() - 1) {
                                        break;
                                    }
                                    i20++;
                                    obj = this.j.get(i20);
                                }
                                while (i19 < alqVar6.b) {
                                    f5 += f + 1.0f;
                                    i19++;
                                }
                                alqVar6.e = f5;
                                f5 += alqVar6.d + f;
                                i19++;
                            }
                        } else if (i17 > i18) {
                            int size = this.j.size() - 1;
                            float f6 = alqVar.e;
                            while (true) {
                                i17--;
                                if (i17 < alqVar2.b || size < 0) {
                                    break;
                                }
                                Object obj2 = this.j.get(size);
                                while (true) {
                                    alqVar5 = (alq) obj2;
                                    if (i17 >= alqVar5.b || size <= 0) {
                                        break;
                                    }
                                    size--;
                                    obj2 = this.j.get(size);
                                }
                                while (i17 > alqVar5.b) {
                                    f6 -= f + 1.0f;
                                    i17--;
                                }
                                f6 -= alqVar5.d + f;
                                alqVar5.e = f6;
                            }
                        }
                    }
                    int size2 = this.j.size();
                    float f7 = alqVar2.e;
                    int i21 = alqVar2.b;
                    int i22 = i21 - 1;
                    if (i21 == 0) {
                        f2 = f7;
                    } else {
                        f2 = -3.4028235E38f;
                    }
                    this.q = f2;
                    int i23 = e2 - 1;
                    this.r = i21 == i23 ? (alqVar2.d + f7) - 1.0f : Float.MAX_VALUE;
                    for (int i24 = i7 - 1; i24 >= 0; i24--) {
                        alq alqVar10 = (alq) this.j.get(i24);
                        while (true) {
                            i3 = alqVar10.b;
                            if (i22 <= i3) {
                                break;
                            }
                            f7 -= f + 1.0f;
                            i22--;
                        }
                        f7 -= alqVar10.d + f;
                        alqVar10.e = f7;
                        if (i3 == 0) {
                            this.q = f7;
                        }
                        i22--;
                    }
                    float f8 = alqVar2.e + alqVar2.d + f;
                    int i25 = alqVar2.b + 1;
                    while (i13 < size2) {
                        alq alqVar11 = (alq) this.j.get(i13);
                        while (true) {
                            i2 = alqVar11.b;
                            if (i25 >= i2) {
                                break;
                            }
                            f8 += f + 1.0f;
                            i25++;
                        }
                        if (i2 == i23) {
                            this.r = (alqVar11.d + f8) - 1.0f;
                        }
                        alqVar11.e = f8;
                        f8 += alqVar11.d + f;
                        i25++;
                        i13++;
                    }
                    alk alkVar = this.b;
                    Object obj3 = alqVar2.a;
                    bj bjVar = (bj) alkVar;
                    ac acVar = bjVar.c;
                    i6 = 0;
                    if (obj3 != acVar) {
                        if (acVar != null) {
                            acVar.ac(false);
                            bjVar.c.ag(false);
                        }
                        ac acVar2 = (ac) obj3;
                        acVar2.ac(true);
                        acVar2.ag(true);
                        bjVar.c = acVar2;
                    }
                }
                this.b.d();
                int childCount = getChildCount();
                for (int i26 = i6; i26 < childCount; i26++) {
                    View childAt = getChildAt(i26);
                    alr alrVar = (alr) childAt.getLayoutParams();
                    alrVar.f = i26;
                    if (!alrVar.a && alrVar.c == 0.0f && (b = b(childAt)) != null) {
                        alrVar.c = b.d;
                        alrVar.e = b.b;
                    }
                }
                if (hasFocus()) {
                    View findFocus = findFocus();
                    if (findFocus != null) {
                        while (true) {
                            ViewParent parent = findFocus.getParent();
                            if (parent != this) {
                                if (!(parent instanceof View)) {
                                    break;
                                }
                                findFocus = (View) parent;
                            } else {
                                alqVar3 = b(findFocus);
                                break;
                            }
                        }
                    }
                    alqVar3 = null;
                    if (alqVar3 == null || alqVar3.b != this.c) {
                        while (i6 < getChildCount()) {
                            View childAt2 = getChildAt(i6);
                            alq b2 = b(childAt2);
                            if (b2 == null || b2.b != this.c || !childAt2.requestFocus(2)) {
                                i6++;
                            } else {
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.i + ", found: " + e + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.b.getClass());
        }
    }

    public final void g(alk alkVar) {
        alk alkVar2 = this.b;
        if (alkVar2 != null) {
            alkVar2.f();
            this.b.b(this);
            for (int i = 0; i < this.j.size(); i++) {
                alq alqVar = (alq) this.j.get(i);
                alk alkVar3 = this.b;
                int i2 = alqVar.b;
                alkVar3.c(alqVar.a);
            }
            this.b.d();
            this.j.clear();
            int i3 = 0;
            while (i3 < getChildCount()) {
                if (!((alr) getChildAt(i3).getLayoutParams()).a) {
                    removeViewAt(i3);
                    i3--;
                }
                i3++;
            }
            this.c = 0;
            scrollTo(0, 0);
        }
        this.b = alkVar;
        this.i = 0;
        if (alkVar != null) {
            if (this.p == null) {
                this.p = new alt(this);
            }
            this.b.f();
            this.u = false;
            boolean z = this.M;
            this.M = true;
            this.i = this.b.e();
            int i4 = this.m;
            if (i4 >= 0) {
                i(i4, false, true);
                this.m = -1;
            } else if (!z) {
                e();
            } else {
                requestLayout();
            }
        }
    }

    @Override // android.view.ViewGroup
    protected final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new alr();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new alr(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected final int getChildDrawingOrder(int i, int i2) {
        throw null;
    }

    public final void h(int i) {
        this.u = false;
        i(i, !this.M, false);
    }

    final void i(int i, boolean z, boolean z2) {
        j(i, z, z2, 0);
    }

    final void j(int i, boolean z, boolean z2, int i2) {
        alk alkVar = this.b;
        boolean z3 = false;
        if (alkVar != null && alkVar.e() > 0) {
            if (!z2 && this.c == i && this.j.size() != 0) {
                y(false);
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.b.e()) {
                i = this.b.e() - 1;
            }
            int i3 = this.v;
            int i4 = this.c;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.j.size(); i5++) {
                    ((alq) this.j.get(i5)).c = true;
                }
            }
            if (this.c != i) {
                z3 = true;
            }
            if (this.M) {
                this.c = i;
                if (z3) {
                    C();
                }
                requestLayout();
                return;
            }
            f(i);
            x(i, z, i2, z3);
            return;
        }
        y(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void k(int i) {
        if (this.Q != i) {
            this.Q = i;
            List list = this.f;
            if (list != null) {
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ws wsVar = (ws) this.f.get(i2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(int i) {
        View findNextFocus;
        boolean z;
        View findFocus = findFocus();
        if (findFocus != this) {
            if (findFocus != null) {
                for (ViewParent parent = findFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                    if (parent == this) {
                        break;
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(findFocus.getClass().getSimpleName());
                for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb.append(" => ");
                    sb.append(parent2.getClass().getSimpleName());
                }
                Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view ".concat(sb.toString()));
            }
            findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
            z = false;
            if (findNextFocus == null && findNextFocus != findFocus) {
                if (i == 17) {
                    z = (findFocus == null || t(this.l, findNextFocus).left < t(this.l, findFocus).left) ? findNextFocus.requestFocus() : n();
                } else if (i == 66) {
                    z = (findFocus == null || t(this.l, findNextFocus).left > t(this.l, findFocus).left) ? findNextFocus.requestFocus() : o();
                }
            } else if (i == 17 && i != 1) {
                if (i == 66 || i == 2) {
                    z = o();
                }
            } else {
                z = n();
            }
            if (z) {
                playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
            }
            return z;
        }
        findFocus = null;
        findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        z = false;
        if (findNextFocus == null) {
        }
        if (i == 17) {
        }
        z = n();
        if (z) {
        }
        return z;
    }

    protected final boolean m(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            int childCount = viewGroup.getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    break;
                }
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z && view.canScrollHorizontally(-i)) {
            return true;
        }
        return false;
    }

    final boolean n() {
        int i = this.c;
        if (i > 0) {
            r(i - 1);
            return true;
        }
        return false;
    }

    final boolean o() {
        alk alkVar = this.b;
        if (alkVar != null && this.c < alkVar.e() - 1) {
            r(this.c + 1);
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        removeCallbacks(this.P);
        Scroller scroller = this.n;
        if (scroller != null && !scroller.isFinished()) {
            this.n.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        int action = motionEvent.getAction() & 255;
        if (action != 3 && action != 1) {
            if (action != 0) {
                if (this.w) {
                    return true;
                }
                if (this.x) {
                    return false;
                }
                if (action != 2) {
                    if (action == 6) {
                        w(motionEvent);
                    }
                } else {
                    int i = this.G;
                    if (i != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float f2 = x - this.C;
                        float abs = Math.abs(f2);
                        float y = motionEvent.getY(findPointerIndex);
                        int i2 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
                        float abs2 = Math.abs(y - this.F);
                        if (i2 != 0) {
                            float f3 = this.C;
                            if ((this.B || ((f3 >= this.z || i2 <= 0) && (f3 <= getWidth() - this.z || f2 >= 0.0f))) && m(this, false, (int) f2, (int) x, (int) y)) {
                                this.C = x;
                                this.D = y;
                                this.x = true;
                                return false;
                            }
                        }
                        float f4 = this.A;
                        if (abs > f4 && abs * 0.5f > abs2) {
                            this.w = true;
                            B();
                            k(1);
                            if (i2 > 0) {
                                f = this.E + this.A;
                            } else {
                                f = this.E - this.A;
                            }
                            this.C = f;
                            this.D = y;
                            y(true);
                        } else if (abs2 > f4) {
                            this.x = true;
                        }
                        if (this.w && z(x, y)) {
                            postInvalidateOnAnimation();
                        }
                    }
                }
            } else {
                float x2 = motionEvent.getX();
                this.E = x2;
                this.C = x2;
                float y2 = motionEvent.getY();
                this.F = y2;
                this.D = y2;
                this.G = motionEvent.getPointerId(0);
                this.x = false;
                this.o = true;
                this.n.computeScrollOffset();
                if (this.Q == 2 && Math.abs(this.n.getFinalX() - this.n.getCurrX()) > this.L) {
                    this.n.abortAnimation();
                    this.u = false;
                    e();
                    this.w = true;
                    B();
                    k(1);
                } else if (yf.a(this.d) == 0.0f && yf.a(this.e) == 0.0f) {
                    v(false);
                    this.w = false;
                } else {
                    this.w = true;
                    k(1);
                    if (yf.a(this.d) != 0.0f) {
                        yf.b(this.d, 0.0f, 1.0f - (this.D / getHeight()));
                    }
                    if (yf.a(this.e) != 0.0f) {
                        yf.b(this.e, 0.0f, this.D / getHeight());
                    }
                }
            }
            if (this.H == null) {
                this.H = VelocityTracker.obtain();
            }
            this.H.addMovement(motionEvent);
            return this.w;
        }
        A();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        alq b;
        int max;
        int i7;
        int max2;
        int i8;
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i5 = i4 - i2;
            i6 = i3 - i;
            if (i9 >= childCount) {
                break;
            }
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                alr alrVar = (alr) childAt.getLayoutParams();
                if (alrVar.a) {
                    int i11 = alrVar.b;
                    int i12 = i11 & 7;
                    int i13 = i11 & 112;
                    if (i12 != 1) {
                        if (i12 != 3) {
                            if (i12 != 5) {
                                i7 = paddingLeft;
                            } else {
                                max = (i6 - paddingRight) - childAt.getMeasuredWidth();
                                paddingRight += childAt.getMeasuredWidth();
                            }
                        } else {
                            i7 = childAt.getMeasuredWidth() + paddingLeft;
                        }
                        if (i13 == 16) {
                            if (i13 != 48) {
                                if (i13 != 80) {
                                    i8 = paddingTop;
                                } else {
                                    max2 = (i5 - paddingBottom) - childAt.getMeasuredHeight();
                                    paddingBottom += childAt.getMeasuredHeight();
                                }
                            } else {
                                i8 = childAt.getMeasuredHeight() + paddingTop;
                            }
                            int i14 = paddingLeft + scrollX;
                            childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, childAt.getMeasuredHeight() + paddingTop);
                            i10++;
                            paddingTop = i8;
                            paddingLeft = i7;
                        } else {
                            max2 = Math.max((i5 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i15 = max2;
                        i8 = paddingTop;
                        paddingTop = i15;
                        int i142 = paddingLeft + scrollX;
                        childAt.layout(i142, paddingTop, childAt.getMeasuredWidth() + i142, childAt.getMeasuredHeight() + paddingTop);
                        i10++;
                        paddingTop = i8;
                        paddingLeft = i7;
                    } else {
                        max = Math.max((i6 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i16 = max;
                    i7 = paddingLeft;
                    paddingLeft = i16;
                    if (i13 == 16) {
                    }
                    int i152 = max2;
                    i8 = paddingTop;
                    paddingTop = i152;
                    int i1422 = paddingLeft + scrollX;
                    childAt.layout(i1422, paddingTop, childAt.getMeasuredWidth() + i1422, childAt.getMeasuredHeight() + paddingTop);
                    i10++;
                    paddingTop = i8;
                    paddingLeft = i7;
                }
            }
            i9++;
        }
        int i17 = (i6 - paddingLeft) - paddingRight;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8) {
                alr alrVar2 = (alr) childAt2.getLayoutParams();
                if (!alrVar2.a && (b = b(childAt2)) != null) {
                    float f = i17;
                    int i19 = ((int) (b.e * f)) + paddingLeft;
                    if (alrVar2.d) {
                        alrVar2.d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * alrVar2.c), 1073741824), View.MeasureSpec.makeMeasureSpec((i5 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i19, paddingTop, childAt2.getMeasuredWidth() + i19, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.O = i10;
        if (this.M) {
            x(this.c, false, 0, false);
        }
        this.M = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        alr alrVar;
        alr alrVar2;
        boolean z;
        int i3;
        int i4;
        int i5;
        boolean z2 = false;
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.z = Math.min(measuredWidth / 10, this.y);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i6 = 0;
        while (true) {
            boolean z3 = true;
            int i7 = 1073741824;
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && (alrVar2 = (alr) childAt.getLayoutParams()) != null && alrVar2.a) {
                int i8 = alrVar2.b;
                int i9 = i8 & 7;
                int i10 = i8 & 112;
                if (i10 != 48 && i10 != 80) {
                    z = z2;
                } else {
                    z = true;
                }
                if (i9 != 3 && i9 != 5) {
                    z3 = z2;
                }
                int i11 = Integer.MIN_VALUE;
                if (z) {
                    i3 = Integer.MIN_VALUE;
                    i11 = 1073741824;
                } else if (z3) {
                    i3 = 1073741824;
                } else {
                    i3 = Integer.MIN_VALUE;
                }
                if (alrVar2.width != -2) {
                    if (alrVar2.width != -1) {
                        i4 = alrVar2.width;
                    } else {
                        i4 = paddingLeft;
                    }
                    i11 = 1073741824;
                } else {
                    i4 = paddingLeft;
                }
                if (alrVar2.height != -2) {
                    if (alrVar2.height != -1) {
                        i5 = alrVar2.height;
                    } else {
                        i5 = measuredHeight;
                    }
                } else {
                    i5 = measuredHeight;
                    i7 = i3;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i11), View.MeasureSpec.makeMeasureSpec(i5, i7));
                if (z) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z3) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i6++;
            z2 = false;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.s = true;
        e();
        this.s = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((alrVar = (alr) childAt2.getLayoutParams()) == null || !alrVar.a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * alrVar.c), 1073741824), makeMeasureSpec);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        alq b;
        int i5 = i & 2;
        int childCount = getChildCount();
        if (i5 != 0) {
            i4 = childCount;
            i2 = 0;
            i3 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i4) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (b = b(childAt)) != null && b.b == this.c && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof alv)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        alv alvVar = (alv) parcelable;
        super.onRestoreInstanceState(alvVar.d);
        if (this.b != null) {
            Parcelable parcelable2 = alvVar.b;
            ClassLoader classLoader = alvVar.e;
            i(alvVar.a, false, true);
            return;
        }
        this.m = alvVar.a;
        Parcelable parcelable3 = alvVar.b;
        ClassLoader classLoader2 = alvVar.e;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        alv alvVar = new alv(super.onSaveInstanceState());
        alvVar.a = this.c;
        if (this.b != null) {
            alvVar.b = null;
        }
        return alvVar;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int i, int i2, int i3, int i4) {
        float f;
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            if (i3 > 0 && !this.j.isEmpty()) {
                if (!this.n.isFinished()) {
                    this.n.setFinalX(this.c * s());
                    return;
                }
                int paddingLeft = (i - getPaddingLeft()) - getPaddingRight();
                scrollTo((int) ((getScrollX() / ((i3 - getPaddingLeft()) - getPaddingRight())) * paddingLeft), getScrollY());
                return;
            }
            alq c = c(this.c);
            if (c != null) {
                f = Math.min(c.e, this.r);
            } else {
                f = 0.0f;
            }
            int paddingLeft2 = (int) (f * ((i - getPaddingLeft()) - getPaddingRight()));
            if (paddingLeft2 != getScrollX()) {
                v(false);
                scrollTo(paddingLeft2, getScrollY());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x01bb  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        alk alkVar;
        float f;
        int i;
        boolean z;
        ArrayList arrayList;
        float f2;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (alkVar = this.b) == null || alkVar.e() == 0) {
            return false;
        }
        if (this.H == null) {
            this.H = VelocityTracker.obtain();
        }
        this.H.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                w(motionEvent);
                                this.C = motionEvent.getX(motionEvent.findPointerIndex(this.G));
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.C = motionEvent.getX(actionIndex);
                            this.G = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (this.w) {
                        x(this.c, true, 0, false);
                        z = A();
                        if (z) {
                            postInvalidateOnAnimation();
                        }
                    }
                } else {
                    if (!this.w) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.G);
                        if (findPointerIndex == -1) {
                            z = A();
                            if (z) {
                            }
                        } else {
                            float x = motionEvent.getX(findPointerIndex);
                            float abs = Math.abs(x - this.C);
                            float y = motionEvent.getY(findPointerIndex);
                            float abs2 = Math.abs(y - this.D);
                            if (abs > this.A && abs > abs2) {
                                this.w = true;
                                B();
                                float f3 = this.E;
                                if (x - f3 > 0.0f) {
                                    f2 = f3 + this.A;
                                } else {
                                    f2 = f3 - this.A;
                                }
                                this.C = f2;
                                this.D = y;
                                k(1);
                                y(true);
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                    if (this.w) {
                        int findPointerIndex2 = motionEvent.findPointerIndex(this.G);
                        z = z(motionEvent.getX(findPointerIndex2), motionEvent.getY(findPointerIndex2));
                        if (z) {
                        }
                    }
                }
            } else if (this.w) {
                VelocityTracker velocityTracker = this.H;
                velocityTracker.computeCurrentVelocity(1000, this.J);
                int xVelocity = (int) velocityTracker.getXVelocity(this.G);
                this.u = true;
                int s = s();
                int scrollX = getScrollX();
                alq u = u();
                float f4 = s;
                int i2 = u.b;
                float f5 = (scrollX / f4) - u.e;
                float f6 = u.d + (0.0f / f4);
                if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.G)) - this.E)) > this.K && Math.abs(xVelocity) > this.I && yf.a(this.d) == 0.0f && yf.a(this.e) == 0.0f) {
                    if (xVelocity > 0) {
                        i = i2;
                    } else {
                        i = i2 + 1;
                    }
                } else {
                    float f7 = f5 / f6;
                    if (i2 >= this.c) {
                        f = 0.4f;
                    } else {
                        f = 0.6f;
                    }
                    i = ((int) (f7 + f)) + i2;
                }
                if (this.j.size() > 0) {
                    i = Math.max(((alq) this.j.get(0)).b, Math.min(i, ((alq) this.j.get(arrayList.size() - 1)).b));
                }
                j(i, true, true, xVelocity);
                boolean A = A();
                if (i == i2 && A) {
                    if (yf.a(this.e) != 0.0f) {
                        this.e.onAbsorb(-xVelocity);
                    } else if (yf.a(this.d) != 0.0f) {
                        this.d.onAbsorb(xVelocity);
                    }
                }
                z = A;
                if (z) {
                }
            }
        } else {
            this.n.abortAnimation();
            this.u = false;
            e();
            float x2 = motionEvent.getX();
            this.E = x2;
            this.C = x2;
            float y2 = motionEvent.getY();
            this.F = y2;
            this.D = y2;
            this.G = motionEvent.getPointerId(0);
        }
        return true;
    }

    final void p(Context context) {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        this.n = new Scroller(context, h);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.A = viewConfiguration.getScaledPagingTouchSlop();
        this.I = (int) (400.0f * f);
        this.J = viewConfiguration.getScaledMaximumFlingVelocity();
        this.d = new EdgeEffect(context);
        this.e = new EdgeEffect(context);
        this.K = (int) (25.0f * f);
        this.L = (int) (f + f);
        this.y = (int) (f * 16.0f);
        wt.g(this, new als(this));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        wn.i(this, new alo(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void q() {
        int max;
        int i;
        int left;
        if (this.O > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                alr alrVar = (alr) childAt.getLayoutParams();
                if (alrVar.a) {
                    int i3 = alrVar.b & 7;
                    if (i3 != 1) {
                        if (i3 != 3) {
                            if (i3 != 5) {
                                i = paddingLeft;
                            } else {
                                max = (width - paddingRight) - childAt.getMeasuredWidth();
                                paddingRight += childAt.getMeasuredWidth();
                            }
                        } else {
                            i = childAt.getWidth() + paddingLeft;
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = i;
                    } else {
                        max = Math.max((width - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i4 = max;
                    i = paddingLeft;
                    paddingLeft = i4;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = i;
                }
            }
        }
        List list = this.f;
        if (list != null) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                ws wsVar = (ws) this.f.get(i5);
            }
        }
        this.N = true;
    }

    public final void r(int i) {
        this.u = false;
        i(i, true, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.s) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    @Override // android.view.View
    protected final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != null) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    protected final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new alr();
    }

    public alw(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = new ArrayList();
        this.k = new alq();
        this.l = new Rect();
        this.m = -1;
        this.q = -3.4028235E38f;
        this.r = Float.MAX_VALUE;
        this.v = 1;
        this.B = true;
        this.G = -1;
        this.M = true;
        this.P = new aln(this);
        this.Q = 0;
        p(context);
    }
}
