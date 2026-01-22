package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements wb, wc {
    public static final String a;
    public static final Class[] b;
    public static final ThreadLocal c;
    static final Comparator d;
    public static final /* synthetic */ int i = 0;
    private static final vr x;
    public xn e;
    public boolean f;
    public ViewGroup.OnHierarchyChangeListener g;
    public final anm h;
    private final List j;
    private final List k;
    private final int[] l;
    private final int[] m;
    private final int[] n;
    private boolean o;
    private boolean p;
    private int[] q;
    private View r;
    private View s;
    private te t;
    private boolean u;
    private Drawable v;
    private wd w;
    private final amq y;

    static {
        String str;
        Package r0 = CoordinatorLayout.class.getPackage();
        if (r0 != null) {
            str = r0.getName();
        } else {
            str = null;
        }
        a = str;
        d = new th();
        b = new Class[]{Context.class, AttributeSet.class};
        c = new ThreadLocal();
        x = new vs();
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    private final boolean A(int i2) {
        ViewGroup viewGroup = this;
        while (true) {
            if (viewGroup != null) {
                if (viewGroup.isFocused()) {
                    break;
                } else if (viewGroup instanceof ViewGroup) {
                    viewGroup = viewGroup.getFocusedChild();
                } else {
                    viewGroup = null;
                }
            } else {
                viewGroup = null;
                break;
            }
        }
        t(this, viewGroup, 2, 1);
        int[] iArr = this.n;
        iArr[0] = 0;
        iArr[1] = 0;
        f(viewGroup, 0, 0, 0, i2, 1, iArr);
        h(viewGroup, 1);
        if (this.n[1] > 0) {
            return true;
        }
        return false;
    }

    private final boolean B(ta taVar, View view, MotionEvent motionEvent, int i2) {
        if (i2 != 0) {
            return taVar.g(this, view, motionEvent);
        }
        return taVar.d(this, view, motionEvent);
    }

    private final boolean C(MotionEvent motionEvent, int i2) {
        int i3;
        int actionMasked = motionEvent.getActionMasked();
        List list = this.k;
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            if (isChildrenDrawingOrderEnabled) {
                i3 = getChildDrawingOrder(childCount, i4);
            } else {
                i3 = i4;
            }
            list.add(getChildAt(i3));
        }
        Comparator comparator = d;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z = false;
        for (int i5 = 0; i5 < size; i5++) {
            View view = (View) list.get(i5);
            td tdVar = (td) view.getLayoutParams();
            ta taVar = tdVar.a;
            if (z && actionMasked != 0) {
                if (taVar != null) {
                    if (motionEvent2 == null) {
                        motionEvent2 = E(motionEvent);
                    }
                    B(taVar, view, motionEvent2, i2);
                }
            } else {
                if (!z && taVar != null && (z = B(taVar, view, motionEvent, i2))) {
                    this.r = view;
                    if (actionMasked != 3 && actionMasked != 1) {
                        for (int i6 = 0; i6 < i5; i6++) {
                            View view2 = (View) list.get(i6);
                            ta taVar2 = ((td) view2.getLayoutParams()).a;
                            if (taVar2 != null) {
                                if (motionEvent2 == null) {
                                    motionEvent2 = E(motionEvent);
                                }
                                B(taVar2, view2, motionEvent2, i2);
                            }
                        }
                    }
                }
                if (tdVar.a == null) {
                    tdVar.m = false;
                }
                boolean z2 = tdVar.m;
            }
        }
        list.clear();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return z;
    }

    private static final void D(int i2, Rect rect, Rect rect2, td tdVar, int i3, int i4) {
        int width;
        int height;
        int i5 = tdVar.c;
        if (i5 == 0) {
            i5 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i5, i2);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & 112;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(s(tdVar.d), i2);
        int i8 = absoluteGravity2 & 7;
        int i9 = absoluteGravity2 & 112;
        if (i8 != 1) {
            if (i8 != 5) {
                width = rect.left;
            } else {
                width = rect.right;
            }
        } else {
            width = rect.left + (rect.width() / 2);
        }
        if (i9 != 16) {
            if (i9 != 80) {
                height = rect.top;
            } else {
                height = rect.bottom;
            }
        } else {
            height = rect.top + (rect.height() / 2);
        }
        if (i6 != 1) {
            if (i6 != 5) {
                width -= i3;
            }
        } else {
            width -= i3 / 2;
        }
        if (i7 != 16) {
            if (i7 != 80) {
                height -= i4;
            }
        } else {
            height -= i4 / 2;
        }
        rect2.set(width, height, i3 + width, i4 + height);
    }

    private static final MotionEvent E(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        return obtain;
    }

    private static final void F(View view, int i2) {
        td tdVar = (td) view.getLayoutParams();
        int i3 = tdVar.i;
        if (i3 != i2) {
            int i4 = wt.a;
            view.offsetLeftAndRight(i2 - i3);
            tdVar.i = i2;
        }
    }

    private static final void G(View view, int i2) {
        td tdVar = (td) view.getLayoutParams();
        int i3 = tdVar.j;
        if (i3 != i2) {
            int i4 = wt.a;
            view.offsetTopAndBottom(i2 - i3);
            tdVar.j = i2;
        }
    }

    static final td l(View view) {
        td tdVar = (td) view.getLayoutParams();
        if (!tdVar.b) {
            if (view instanceof sz) {
                ta a2 = ((sz) view).a();
                if (a2 == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                tdVar.b(a2);
                tdVar.b = true;
            } else {
                tb tbVar = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    tbVar = (tb) cls.getAnnotation(tb.class);
                    if (tbVar != null) {
                        break;
                    }
                }
                if (tbVar != null) {
                    try {
                        tdVar.b((ta) tbVar.a().getDeclaredConstructor(null).newInstance(null));
                    } catch (Exception e) {
                        Log.e("CoordinatorLayout", "Default behavior class " + tbVar.a().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                    }
                }
                tdVar.b = true;
            }
        }
        return tdVar;
    }

    private final int n() {
        return p() - getHeight();
    }

    private final int o() {
        return -p();
    }

    private final int p() {
        int i2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            td tdVar = (td) childAt.getLayoutParams();
            i2 += childAt.getHeight() + tdVar.topMargin + tdVar.bottomMargin;
        }
        return i2;
    }

    private final int q(int i2) {
        int[] iArr = this.q;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i2);
            return 0;
        } else if (i2 >= 0 && i2 < iArr.length) {
            return iArr[i2];
        } else {
            Log.e("CoordinatorLayout", "Keyline index " + i2 + " out of range for " + this);
            return 0;
        }
    }

    private final int r() {
        return (int) (getHeight() * 0.1f);
    }

    private static int s(int i2) {
        if ((i2 & 7) == 0) {
            i2 |= 8388611;
        }
        if ((i2 & 112) == 0) {
            return i2 | 48;
        }
        return i2;
    }

    private static int u(int i2) {
        if (i2 == 0) {
            return 8388661;
        }
        return i2;
    }

    private static Rect v() {
        Rect rect = (Rect) x.a();
        if (rect == null) {
            return new Rect();
        }
        return rect;
    }

    private final void w(td tdVar, Rect rect, int i2, int i3) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + tdVar.leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i2) - tdVar.rightMargin));
        int max2 = Math.max(getPaddingTop() + tdVar.topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i3) - tdVar.bottomMargin));
        rect.set(max, max2, i2 + max, i3 + max2);
    }

    private static void x(Rect rect) {
        rect.setEmpty();
        x.b(rect);
    }

    private final void y() {
        View view = this.r;
        if (view != null) {
            ta taVar = ((td) view.getLayoutParams()).a;
            if (taVar != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                taVar.g(this, this.r, obtain);
                obtain.recycle();
            }
            this.r = null;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ((td) getChildAt(i2).getLayoutParams()).m = false;
        }
        this.o = false;
    }

    private final void z() {
        int i2 = wt.a;
        if (getFitsSystemWindows()) {
            if (this.w == null) {
                this.w = new sy(this);
            }
            wn.i(this, this.w);
            setSystemUiVisibility(1280);
            return;
        }
        wn.i(this, null);
    }

    public final List a(View view) {
        anm anmVar = this.h;
        int i2 = ((qa) anmVar.b).f;
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < i2; i3++) {
            ArrayList arrayList2 = (ArrayList) ((qa) anmVar.b).f(i3);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(((qa) anmVar.b).c(i3));
            }
        }
        if (arrayList == null) {
            return Collections.emptyList();
        }
        return arrayList;
    }

    public final void b(View view) {
        ArrayList k = this.h.k(view);
        if (k != null && !k.isEmpty()) {
            for (int i2 = 0; i2 < k.size(); i2++) {
                View view2 = (View) k.get(i2);
                ta taVar = ((td) view2.getLayoutParams()).a;
                if (taVar != null) {
                    taVar.i(this, view2, view);
                }
            }
        }
    }

    final void c(View view, boolean z, Rect rect) {
        if (!view.isLayoutRequested() && view.getVisibility() != 8) {
            if (z) {
                ti.a(this, view, rect);
                return;
            } else {
                rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                return;
            }
        }
        rect.setEmpty();
    }

    @Override // android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof td) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // defpackage.wb
    public final void d(View view, int i2, int i3, int[] iArr, int i4) {
        ta taVar;
        int min;
        int min2;
        int childCount = getChildCount();
        boolean z = false;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                td tdVar = (td) childAt.getLayoutParams();
                if (tdVar.d(i4) && (taVar = tdVar.a) != null) {
                    int[] iArr2 = this.l;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    taVar.m(this, childAt, view, i3, iArr2, i4);
                    if (i2 > 0) {
                        min = Math.max(i5, this.l[0]);
                    } else {
                        min = Math.min(i5, this.l[0]);
                    }
                    i5 = min;
                    if (i3 > 0) {
                        min2 = Math.max(i6, this.l[1]);
                    } else {
                        min2 = Math.min(i6, this.l[1]);
                    }
                    i6 = min2;
                    z = true;
                }
            }
        }
        iArr[0] = i5;
        iArr[1] = i6;
        if (z) {
            i(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean dispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        if (!dispatchKeyEvent && keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 19) {
                if (keyCode != 20) {
                    if (keyCode != 62) {
                        if (keyCode != 92) {
                            if (keyCode != 93) {
                                if (keyCode != 122) {
                                    if (keyCode == 123) {
                                        return A(n());
                                    }
                                    return dispatchKeyEvent;
                                }
                                return A(o());
                            }
                            return A(getHeight());
                        }
                        return A(-getHeight());
                    } else if (keyEvent.isShiftPressed()) {
                        return A(o());
                    } else {
                        return A(n());
                    }
                } else if (keyEvent.isAltPressed()) {
                    return A(getHeight());
                } else {
                    return A(r());
                }
            } else if (keyEvent.isAltPressed()) {
                return A(-getHeight());
            } else {
                return A(-r());
            }
        }
        return dispatchKeyEvent;
    }

    @Override // android.view.ViewGroup
    protected final boolean drawChild(Canvas canvas, View view, long j) {
        ta taVar = ((td) view.getLayoutParams()).a;
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.v;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // defpackage.wb
    public final void e(View view, int i2, int i3, int i4, int i5, int i6) {
        f(view, i2, i3, i4, i5, 0, this.m);
    }

    @Override // defpackage.wc
    public final void f(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        ta taVar;
        int min;
        int min2;
        int childCount = getChildCount();
        boolean z = false;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                td tdVar = (td) childAt.getLayoutParams();
                if (tdVar.d(i6) && (taVar = tdVar.a) != null) {
                    int[] iArr2 = this.l;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    taVar.n(this, childAt, i3, i4, i5, iArr2);
                    if (i4 > 0) {
                        min = Math.max(i7, this.l[0]);
                    } else {
                        min = Math.min(i7, this.l[0]);
                    }
                    i7 = min;
                    if (i5 > 0) {
                        min2 = Math.max(i8, this.l[1]);
                    } else {
                        min2 = Math.min(i8, this.l[1]);
                    }
                    i8 = min2;
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + i7;
        iArr[1] = iArr[1] + i8;
        if (z) {
            i(1);
        }
    }

    @Override // defpackage.wb
    public final void g(View view, View view2, int i2, int i3) {
        this.y.e(i2, i3);
        this.s = view2;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            td tdVar = (td) getChildAt(i4).getLayoutParams();
            if (tdVar.d(i3)) {
                ta taVar = tdVar.a;
            }
        }
    }

    @Override // android.view.ViewGroup
    protected final /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new td();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new td(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.y.d();
    }

    @Override // android.view.View
    protected final int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected final int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // defpackage.wb
    public final void h(View view, int i2) {
        this.y.f(i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            td tdVar = (td) childAt.getLayoutParams();
            if (tdVar.d(i2)) {
                ta taVar = tdVar.a;
                if (taVar != null) {
                    taVar.c(this, childAt, view, i2);
                }
                tdVar.c(i2, false);
                tdVar.a();
            }
        }
        this.s = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0286  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(int i2) {
        int i3;
        int i4;
        Rect rect;
        int i5;
        boolean z;
        boolean z2;
        boolean z3;
        int width;
        int i6;
        int height;
        int i7;
        int i8;
        td tdVar;
        int i9;
        Rect rect2;
        boolean z4;
        int i10;
        td tdVar2;
        ta taVar;
        int i11 = i2;
        int layoutDirection = getLayoutDirection();
        int size = this.j.size();
        Rect v = v();
        Rect v2 = v();
        Rect v3 = v();
        int i12 = 0;
        while (i12 < size) {
            View view = (View) this.j.get(i12);
            td tdVar3 = (td) view.getLayoutParams();
            if (i11 == 0 && view.getVisibility() == 8) {
                i4 = i11;
                i5 = size;
                rect = v3;
            } else {
                int i13 = 0;
                while (i13 < i12) {
                    if (tdVar3.l == ((View) this.j.get(i13))) {
                        td tdVar4 = (td) view.getLayoutParams();
                        if (tdVar4.k != null) {
                            Rect v4 = v();
                            Rect v5 = v();
                            Rect v6 = v();
                            ti.a(this, tdVar4.k, v4);
                            c(view, false, v5);
                            int measuredWidth = view.getMeasuredWidth();
                            i9 = size;
                            int measuredHeight = view.getMeasuredHeight();
                            rect2 = v3;
                            i8 = i13;
                            tdVar = tdVar3;
                            D(layoutDirection, v4, v6, tdVar4, measuredWidth, measuredHeight);
                            if (v6.left == v5.left && v6.top == v5.top) {
                                i10 = measuredWidth;
                                tdVar2 = tdVar4;
                                z4 = false;
                            } else {
                                z4 = true;
                                i10 = measuredWidth;
                                tdVar2 = tdVar4;
                            }
                            w(tdVar2, v6, i10, measuredHeight);
                            int i14 = v6.left - v5.left;
                            int i15 = v6.top - v5.top;
                            if (i14 != 0) {
                                int i16 = wt.a;
                                view.offsetLeftAndRight(i14);
                            }
                            if (i15 != 0) {
                                int i17 = wt.a;
                                view.offsetTopAndBottom(i15);
                            }
                            if (z4 && (taVar = tdVar2.a) != null) {
                                taVar.i(this, view, tdVar2.k);
                            }
                            x(v4);
                            x(v5);
                            x(v6);
                            i13 = i8 + 1;
                            size = i9;
                            v3 = rect2;
                            tdVar3 = tdVar;
                        }
                    }
                    i8 = i13;
                    tdVar = tdVar3;
                    i9 = size;
                    rect2 = v3;
                    i13 = i8 + 1;
                    size = i9;
                    v3 = rect2;
                    tdVar3 = tdVar;
                }
                td tdVar5 = tdVar3;
                int i18 = size;
                Rect rect3 = v3;
                c(view, true, v2);
                if (tdVar5.g != 0 && !v2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(tdVar5.g, layoutDirection);
                    int i19 = absoluteGravity & 112;
                    if (i19 != 48) {
                        if (i19 == 80) {
                            v.bottom = Math.max(v.bottom, getHeight() - v2.top);
                        }
                    } else {
                        v.top = Math.max(v.top, v2.bottom);
                    }
                    int i20 = absoluteGravity & 7;
                    if (i20 != 3) {
                        if (i20 == 5) {
                            v.right = Math.max(v.right, getWidth() - v2.left);
                        }
                    } else {
                        v.left = Math.max(v.left, v2.right);
                    }
                }
                if (tdVar5.h != 0 && view.getVisibility() == 0 && view.isLaidOut() && view.getWidth() > 0 && view.getHeight() > 0) {
                    td tdVar6 = (td) view.getLayoutParams();
                    ta taVar2 = tdVar6.a;
                    Rect v7 = v();
                    Rect v8 = v();
                    v8.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    if (taVar2 != null && taVar2.r(view, v7)) {
                        if (!v8.contains(v7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + v7.toShortString() + " | Bounds:" + v8.toShortString());
                        }
                    } else {
                        v7.set(v8);
                    }
                    x(v8);
                    if (v7.isEmpty()) {
                        x(v7);
                    } else {
                        int absoluteGravity2 = Gravity.getAbsoluteGravity(tdVar6.h, layoutDirection);
                        if ((absoluteGravity2 & 48) == 48 && (i7 = (v7.top - tdVar6.topMargin) - tdVar6.j) < v.top) {
                            G(view, v.top - i7);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - v7.bottom) - tdVar6.bottomMargin) + tdVar6.j) < v.bottom) {
                            G(view, height - v.bottom);
                        } else if (!z2) {
                            G(view, 0);
                        }
                        if ((absoluteGravity2 & 3) == 3 && (i6 = (v7.left - tdVar6.leftMargin) - tdVar6.i) < v.left) {
                            F(view, v.left - i6);
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - v7.right) - tdVar6.rightMargin) + tdVar6.i) < v.right) {
                            F(view, width - v.right);
                        } else if (!z3) {
                            F(view, 0);
                        }
                        x(v7);
                        i4 = i2;
                        if (i4 == 2) {
                            rect = rect3;
                            rect.set(((td) view.getLayoutParams()).p);
                            if (!rect.equals(v2)) {
                                ((td) view.getLayoutParams()).p.set(v2);
                            } else {
                                i5 = i18;
                            }
                        } else {
                            rect = rect3;
                        }
                        i5 = i18;
                        for (i3 = i12 + 1; i3 < i5; i3++) {
                            View view2 = (View) this.j.get(i3);
                            td tdVar7 = (td) view2.getLayoutParams();
                            ta taVar3 = tdVar7.a;
                            if (taVar3 != null && taVar3.h(view)) {
                                if (i4 == 0 && tdVar7.o) {
                                    tdVar7.a();
                                } else {
                                    if (i4 != 2) {
                                        taVar3.i(this, view2, view);
                                        z = false;
                                    } else {
                                        taVar3.j(this, view);
                                        z = true;
                                    }
                                    if (i4 == 1) {
                                        tdVar7.o = z;
                                    }
                                }
                            }
                        }
                    }
                }
                i4 = i2;
                if (i4 == 2) {
                }
                i5 = i18;
                while (i3 < i5) {
                }
            }
            i12++;
            i11 = i4;
            size = i5;
            v3 = rect;
        }
        x(v);
        x(v2);
        x(v3);
    }

    public final void j(View view, int i2) {
        Rect v;
        Rect v2;
        int i3;
        td tdVar = (td) view.getLayoutParams();
        View view2 = tdVar.k;
        if (view2 == null && tdVar.f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        if (view2 != null) {
            v = v();
            v2 = v();
            try {
                ti.a(this, view2, v);
                td tdVar2 = (td) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                D(i2, v, v2, tdVar2, measuredWidth, measuredHeight);
                w(tdVar2, v2, measuredWidth, measuredHeight);
                view.layout(v2.left, v2.top, v2.right, v2.bottom);
                return;
            } finally {
                x(v);
                x(v2);
            }
        }
        int i4 = tdVar.e;
        if (i4 >= 0) {
            td tdVar3 = (td) view.getLayoutParams();
            int absoluteGravity = Gravity.getAbsoluteGravity(u(tdVar3.c), i2);
            int i5 = absoluteGravity & 7;
            int i6 = absoluteGravity & 112;
            int width = getWidth();
            int height = getHeight();
            int measuredWidth2 = view.getMeasuredWidth();
            int measuredHeight2 = view.getMeasuredHeight();
            if (i2 == 1) {
                i4 = width - i4;
            }
            int q = q(i4) - measuredWidth2;
            if (i5 != 1) {
                if (i5 == 5) {
                    q += measuredWidth2;
                }
            } else {
                q += measuredWidth2 / 2;
            }
            if (i6 != 16) {
                if (i6 != 80) {
                    i3 = 0;
                } else {
                    i3 = measuredHeight2;
                }
            } else {
                i3 = measuredHeight2 / 2;
            }
            int max = Math.max(getPaddingLeft() + tdVar3.leftMargin, Math.min(q, ((width - getPaddingRight()) - measuredWidth2) - tdVar3.rightMargin));
            int max2 = Math.max(getPaddingTop() + tdVar3.topMargin, Math.min(i3, ((height - getPaddingBottom()) - measuredHeight2) - tdVar3.bottomMargin));
            view.layout(max, max2, measuredWidth2 + max, measuredHeight2 + max2);
            return;
        }
        td tdVar4 = (td) view.getLayoutParams();
        v = v();
        v.set(getPaddingLeft() + tdVar4.leftMargin, getPaddingTop() + tdVar4.topMargin, (getWidth() - getPaddingRight()) - tdVar4.rightMargin, (getHeight() - getPaddingBottom()) - tdVar4.bottomMargin);
        if (this.e != null) {
            int i7 = wt.a;
            if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                v.left += this.e.b();
                v.top += this.e.d();
                v.right -= this.e.c();
                v.bottom -= this.e.a();
            }
        }
        v2 = v();
        Gravity.apply(s(tdVar4.c), view.getMeasuredWidth(), view.getMeasuredHeight(), v, v2, i2);
        view.layout(v2.left, v2.top, v2.right, v2.bottom);
    }

    public final boolean k(View view, int i2, int i3) {
        Rect v = v();
        ti.a(this, view, v);
        try {
            return v.contains(i2, i3);
        } finally {
            x(v);
        }
    }

    public final void m(View view, int i2, int i3, int i4) {
        measureChildWithMargins(view, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y();
        if (this.u) {
            if (this.t == null) {
                this.t = new te(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.t);
        }
        if (this.e == null) {
            int i2 = wt.a;
            if (getFitsSystemWindows()) {
                wl.i(this);
            }
        }
        this.p = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        y();
        if (this.u && this.t != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.t);
        }
        View view = this.s;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.p = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i2;
        super.onDraw(canvas);
        if (this.f && this.v != null) {
            xn xnVar = this.e;
            if (xnVar != null) {
                i2 = xnVar.d();
            } else {
                i2 = 0;
            }
            if (i2 > 0) {
                this.v.setBounds(0, 0, getWidth(), i2);
                this.v.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            y();
            actionMasked = 0;
        }
        boolean C = C(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            this.r = null;
            y();
        }
        return C;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        ta taVar;
        int layoutDirection = getLayoutDirection();
        int size = this.j.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) this.j.get(i6);
            if (view.getVisibility() != 8 && ((taVar = ((td) view.getLayoutParams()).a) == null || !taVar.e(this, view, layoutDirection))) {
                j(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0356  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onMeasure(int i2, int i3) {
        boolean z;
        boolean z2;
        boolean z3;
        int size;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z4;
        int i10;
        int i11;
        int i12;
        View view;
        int i13;
        int i14;
        ta taVar;
        int i15;
        int i16;
        int i17;
        View view2;
        int i18;
        int i19;
        boolean z5;
        int max;
        View childAt;
        int layoutDirection;
        int absoluteGravity;
        ta taVar2;
        this.j.clear();
        anm anmVar = this.h;
        int i20 = ((qa) anmVar.b).f;
        for (int i21 = 0; i21 < i20; i21++) {
            ArrayList arrayList = (ArrayList) ((qa) anmVar.b).f(i21);
            if (arrayList != null) {
                arrayList.clear();
                ((vr) anmVar.c).b(arrayList);
            }
        }
        ((qa) anmVar.b).clear();
        int childCount = getChildCount();
        for (int i22 = 0; i22 < childCount; i22++) {
            View childAt2 = getChildAt(i22);
            td l = l(childAt2);
            if (l.f == -1) {
                l.l = null;
                l.k = null;
            } else {
                View view3 = l.k;
                if (view3 != null && view3.getId() == l.f) {
                    View view4 = l.k;
                    for (ViewParent parent = view4.getParent(); parent != this; parent = parent.getParent()) {
                        if (parent != null && parent != childAt2) {
                            if (parent instanceof View) {
                                view4 = (View) parent;
                            }
                        } else {
                            l.l = null;
                            l.k = null;
                        }
                    }
                    l.l = view4;
                    View view5 = l.k;
                }
                l.k = findViewById(l.f);
                View view6 = l.k;
                if (view6 != null) {
                    if (view6 == this) {
                        if (isInEditMode()) {
                            l.l = null;
                            l.k = null;
                        } else {
                            throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                        }
                    } else {
                        for (ViewParent parent2 = view6.getParent(); parent2 != this && parent2 != null; parent2 = parent2.getParent()) {
                            if (parent2 == childAt2) {
                                if (isInEditMode()) {
                                    l.l = null;
                                    l.k = null;
                                } else {
                                    throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                                }
                            } else {
                                if (parent2 instanceof View) {
                                    view6 = (View) parent2;
                                }
                            }
                        }
                        l.l = view6;
                    }
                } else if (isInEditMode()) {
                    l.l = null;
                    l.k = null;
                } else {
                    throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + getResources().getResourceName(l.f) + " to anchor view " + childAt2);
                }
                View view52 = l.k;
            }
            this.h.l(childAt2);
            for (int i23 = 0; i23 < childCount; i23++) {
                if (i23 != i22 && ((childAt = getChildAt(i23)) == l.l || (((absoluteGravity = Gravity.getAbsoluteGravity(((td) childAt.getLayoutParams()).g, (layoutDirection = getLayoutDirection()))) != 0 && (Gravity.getAbsoluteGravity(l.h, layoutDirection) & absoluteGravity) == absoluteGravity) || ((taVar2 = l.a) != null && taVar2.h(childAt))))) {
                    if (!((qa) this.h.b).containsKey(childAt)) {
                        this.h.l(childAt);
                    }
                    anm anmVar2 = this.h;
                    if (((qa) anmVar2.b).containsKey(childAt) && ((qa) anmVar2.b).containsKey(childAt2)) {
                        ArrayList arrayList2 = (ArrayList) ((qa) anmVar2.b).get(childAt);
                        if (arrayList2 == null) {
                            arrayList2 = (ArrayList) ((vr) anmVar2.c).a();
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            ((qa) anmVar2.b).put(childAt, arrayList2);
                        }
                        arrayList2.add(childAt2);
                    } else {
                        throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
                    }
                }
            }
        }
        List list = this.j;
        anm anmVar3 = this.h;
        ((ArrayList) anmVar3.d).clear();
        ((HashSet) anmVar3.a).clear();
        int i24 = ((qa) anmVar3.b).f;
        for (int i25 = 0; i25 < i24; i25++) {
            anmVar3.m(((qa) anmVar3.b).c(i25), (ArrayList) anmVar3.d, (HashSet) anmVar3.a);
        }
        list.addAll(anmVar3.d);
        Collections.reverse(this.j);
        int childCount2 = getChildCount();
        int i26 = 0;
        loop6: while (true) {
            if (i26 < childCount2) {
                View childAt3 = getChildAt(i26);
                anm anmVar4 = this.h;
                int i27 = ((qa) anmVar4.b).f;
                for (int i28 = 0; i28 < i27; i28++) {
                    ArrayList arrayList3 = (ArrayList) ((qa) anmVar4.b).f(i28);
                    if (arrayList3 != null && arrayList3.contains(childAt3)) {
                        z = true;
                        break loop6;
                    }
                }
                i26++;
            } else {
                z = false;
                break;
            }
        }
        if (z != this.u) {
            if (z) {
                if (this.p) {
                    if (this.t == null) {
                        this.t = new te(this);
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.t);
                }
                this.u = true;
            } else {
                if (this.p && this.t != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.t);
                }
                this.u = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int layoutDirection2 = getLayoutDirection();
        if (layoutDirection2 == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size3 = View.MeasureSpec.getSize(i3);
        int i29 = paddingLeft + paddingRight;
        int i30 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (this.e != null) {
            int i31 = wt.a;
            if (getFitsSystemWindows()) {
                z3 = true;
                size = this.j.size();
                int i32 = suggestedMinimumWidth;
                int i33 = suggestedMinimumHeight;
                int i34 = 0;
                i4 = 0;
                while (i4 < size) {
                    View view7 = (View) this.j.get(i4);
                    if (view7.getVisibility() != 8) {
                        td tdVar = (td) view7.getLayoutParams();
                        int i35 = tdVar.e;
                        if (i35 >= 0 && mode != 0) {
                            int q = q(i35);
                            i10 = i34;
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(u(tdVar.c), layoutDirection2) & 7;
                            i11 = i4;
                            if (absoluteGravity2 == 3) {
                                if (z2) {
                                    absoluteGravity2 = 3;
                                    z5 = true;
                                }
                                max = Math.max(0, (size2 - paddingRight) - q);
                                i12 = max;
                                if (z3) {
                                    int i36 = wt.a;
                                    if (!view7.getFitsSystemWindows()) {
                                        int b2 = this.e.b() + this.e.c();
                                        view = view7;
                                        int d2 = this.e.d() + this.e.a();
                                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size2 - b2, mode);
                                        i14 = View.MeasureSpec.makeMeasureSpec(size3 - d2, mode2);
                                        i13 = makeMeasureSpec;
                                        taVar = tdVar.a;
                                        if (taVar != null) {
                                            View view8 = view;
                                            i7 = paddingLeft;
                                            i17 = i10;
                                            int i37 = i14;
                                            i5 = i11;
                                            z4 = false;
                                            int i38 = i13;
                                            i8 = paddingRight;
                                            i15 = i33;
                                            i9 = layoutDirection2;
                                            i16 = i32;
                                            i6 = size;
                                            if (!taVar.k(this, view8, i38, i12, i37)) {
                                                i18 = i37;
                                                i19 = i38;
                                                view2 = view8;
                                            } else {
                                                view2 = view8;
                                                i32 = Math.max(i16, i29 + view2.getMeasuredWidth() + tdVar.leftMargin + tdVar.rightMargin);
                                                i33 = Math.max(i15, i30 + view2.getMeasuredHeight() + tdVar.topMargin + tdVar.bottomMargin);
                                                i34 = View.combineMeasuredStates(i17, view2.getMeasuredState());
                                            }
                                        } else {
                                            i6 = size;
                                            i8 = paddingRight;
                                            i9 = layoutDirection2;
                                            i5 = i11;
                                            View view9 = view;
                                            z4 = false;
                                            i15 = i33;
                                            i16 = i32;
                                            i7 = paddingLeft;
                                            i17 = i10;
                                            view2 = view9;
                                            int i39 = i13;
                                            i18 = i14;
                                            i19 = i39;
                                        }
                                        m(view2, i19, i12, i18);
                                        i32 = Math.max(i16, i29 + view2.getMeasuredWidth() + tdVar.leftMargin + tdVar.rightMargin);
                                        i33 = Math.max(i15, i30 + view2.getMeasuredHeight() + tdVar.topMargin + tdVar.bottomMargin);
                                        i34 = View.combineMeasuredStates(i17, view2.getMeasuredState());
                                    }
                                }
                                view = view7;
                                i13 = i2;
                                i14 = i3;
                                taVar = tdVar.a;
                                if (taVar != null) {
                                }
                                m(view2, i19, i12, i18);
                                i32 = Math.max(i16, i29 + view2.getMeasuredWidth() + tdVar.leftMargin + tdVar.rightMargin);
                                i33 = Math.max(i15, i30 + view2.getMeasuredHeight() + tdVar.topMargin + tdVar.bottomMargin);
                                i34 = View.combineMeasuredStates(i17, view2.getMeasuredState());
                            } else {
                                z5 = z2;
                            }
                            if (absoluteGravity2 == 5) {
                                if (!z5) {
                                    absoluteGravity2 = 5;
                                    z5 = false;
                                }
                                max = Math.max(0, (size2 - paddingRight) - q);
                                i12 = max;
                                if (z3) {
                                }
                                view = view7;
                                i13 = i2;
                                i14 = i3;
                                taVar = tdVar.a;
                                if (taVar != null) {
                                }
                                m(view2, i19, i12, i18);
                                i32 = Math.max(i16, i29 + view2.getMeasuredWidth() + tdVar.leftMargin + tdVar.rightMargin);
                                i33 = Math.max(i15, i30 + view2.getMeasuredHeight() + tdVar.topMargin + tdVar.bottomMargin);
                                i34 = View.combineMeasuredStates(i17, view2.getMeasuredState());
                            }
                            if ((absoluteGravity2 == 5 && !z5) || (absoluteGravity2 == 3 && z5)) {
                                max = Math.max(0, q - paddingLeft);
                                i12 = max;
                                if (z3) {
                                }
                                view = view7;
                                i13 = i2;
                                i14 = i3;
                                taVar = tdVar.a;
                                if (taVar != null) {
                                }
                                m(view2, i19, i12, i18);
                                i32 = Math.max(i16, i29 + view2.getMeasuredWidth() + tdVar.leftMargin + tdVar.rightMargin);
                                i33 = Math.max(i15, i30 + view2.getMeasuredHeight() + tdVar.topMargin + tdVar.bottomMargin);
                                i34 = View.combineMeasuredStates(i17, view2.getMeasuredState());
                            }
                        } else {
                            i10 = i34;
                            i11 = i4;
                        }
                        i12 = 0;
                        if (z3) {
                        }
                        view = view7;
                        i13 = i2;
                        i14 = i3;
                        taVar = tdVar.a;
                        if (taVar != null) {
                        }
                        m(view2, i19, i12, i18);
                        i32 = Math.max(i16, i29 + view2.getMeasuredWidth() + tdVar.leftMargin + tdVar.rightMargin);
                        i33 = Math.max(i15, i30 + view2.getMeasuredHeight() + tdVar.topMargin + tdVar.bottomMargin);
                        i34 = View.combineMeasuredStates(i17, view2.getMeasuredState());
                    } else {
                        i5 = i4;
                        i6 = size;
                        i7 = paddingLeft;
                        i8 = paddingRight;
                        i9 = layoutDirection2;
                        z4 = false;
                    }
                    i4 = i5 + 1;
                    paddingLeft = i7;
                    paddingRight = i8;
                    layoutDirection2 = i9;
                    size = i6;
                }
                int i40 = i34;
                setMeasuredDimension(View.resolveSizeAndState(i32, i2, (-16777216) & i40), View.resolveSizeAndState(i33, i3, i40 << 16));
            }
        }
        z3 = false;
        size = this.j.size();
        int i322 = suggestedMinimumWidth;
        int i332 = suggestedMinimumHeight;
        int i342 = 0;
        i4 = 0;
        while (i4 < size) {
        }
        int i402 = i342;
        setMeasuredDimension(View.resolveSizeAndState(i322, i2, (-16777216) & i402), View.resolveSizeAndState(i332, i3, i402 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                td tdVar = (td) childAt.getLayoutParams();
                if (tdVar.n) {
                    ta taVar = tdVar.a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        ta taVar;
        int childCount = getChildCount();
        boolean z = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                td tdVar = (td) childAt.getLayoutParams();
                if (tdVar.n && (taVar = tdVar.a) != null) {
                    z |= taVar.l(view);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        d(view, i2, i3, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        e(view, i2, i3, i4, i5, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        g(view, view2, i2, 0);
    }

    @Override // android.view.View
    protected final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof tg)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        tg tgVar = (tg) parcelable;
        super.onRestoreInstanceState(tgVar.d);
        SparseArray sparseArray = tgVar.a;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            ta taVar = l(childAt).a;
            if (id != -1 && taVar != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                taVar.o(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected final Parcelable onSaveInstanceState() {
        Parcelable p;
        tg tgVar = new tg(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            ta taVar = ((td) childAt.getLayoutParams()).a;
            if (id != -1 && taVar != null && (p = taVar.p(childAt)) != null) {
                sparseArray.append(id, p);
            }
        }
        tgVar.a = sparseArray;
        return tgVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        return t(view, view2, i2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        h(view, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean C;
        int actionMasked = motionEvent.getActionMasked();
        View view = this.r;
        boolean z = false;
        if (view != null) {
            ta taVar = ((td) view.getLayoutParams()).a;
            C = taVar != null ? taVar.g(this, this.r, motionEvent) : false;
        } else {
            C = C(motionEvent, 1);
            if (actionMasked != 0 && C) {
                z = true;
            }
        }
        if (this.r != null && actionMasked != 3) {
            if (z) {
                MotionEvent E = E(motionEvent);
                super.onTouchEvent(E);
                E.recycle();
            }
        } else {
            C |= super.onTouchEvent(motionEvent);
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.r = null;
            y();
        }
        return C;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        ta taVar = ((td) view.getLayoutParams()).a;
        if (taVar != null && taVar.f(this, view, rect, z)) {
            return true;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z && !this.o) {
            if (this.r == null) {
                int childCount = getChildCount();
                MotionEvent motionEvent = null;
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    ta taVar = ((td) childAt.getLayoutParams()).a;
                    if (taVar != null) {
                        if (motionEvent == null) {
                            long uptimeMillis = SystemClock.uptimeMillis();
                            motionEvent = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        }
                        taVar.d(this, childAt, motionEvent);
                    }
                }
                if (motionEvent != null) {
                    motionEvent.recycle();
                }
            }
            y();
            this.o = true;
        }
    }

    @Override // android.view.View
    public final void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        z();
    }

    @Override // android.view.ViewGroup
    public final void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.g = onHierarchyChangeListener;
    }

    @Override // android.view.View
    public final void setVisibility(int i2) {
        boolean z;
        super.setVisibility(i2);
        Drawable drawable = this.v;
        if (drawable != null) {
            if (i2 == 0) {
                z = true;
            } else {
                z = false;
            }
            if (drawable.isVisible() != z) {
                this.v.setVisible(z, false);
            }
        }
    }

    @Override // defpackage.wb
    public final boolean t(View view, View view2, int i2, int i3) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                td tdVar = (td) childAt.getLayoutParams();
                ta taVar = tdVar.a;
                if (taVar != null) {
                    boolean q = taVar.q(this, childAt, view, i2, i3);
                    z |= q;
                    tdVar.c(i3, q);
                } else {
                    tdVar.c(i3, false);
                }
            }
        }
        return z;
    }

    @Override // android.view.View
    protected final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.v) {
            return false;
        }
        return true;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    @Override // android.view.ViewGroup
    protected final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof td) {
            return new td((td) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new td((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new td(layoutParams);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        TypedArray obtainStyledAttributes;
        this.j = new ArrayList();
        this.h = new anm();
        this.k = new ArrayList();
        this.l = new int[2];
        this.m = new int[2];
        this.n = new int[2];
        this.y = new amq(null);
        if (i2 == 0) {
            obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, sx.a, 0, 2132019655);
        } else {
            obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, sx.a, i2, 0);
        }
        if (i2 == 0) {
            int[] iArr = sx.a;
            int i3 = wt.a;
            wr.b(this, context, iArr, attributeSet, obtainStyledAttributes, 0, 2132019655);
        } else {
            int[] iArr2 = sx.a;
            int i4 = wt.a;
            wr.b(this, context, iArr2, attributeSet, obtainStyledAttributes, i2, 0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.q = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = this.q.length;
            for (int i5 = 0; i5 < length; i5++) {
                int[] iArr3 = this.q;
                iArr3[i5] = (int) (iArr3[i5] * f);
            }
        }
        this.v = obtainStyledAttributes.getDrawable(1);
        obtainStyledAttributes.recycle();
        z();
        super.setOnHierarchyChangeListener(new tc(this));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}
