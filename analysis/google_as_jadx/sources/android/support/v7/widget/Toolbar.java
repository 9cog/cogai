package android.support.v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements vz {
    private int A;
    private int B;
    private int C;
    private int D;
    private ColorStateList E;
    private ColorStateList F;
    private boolean G;
    private boolean H;
    private final ArrayList I;
    private final int[] J;
    private mm K;
    private final Runnable L;
    private final pac M;
    public ActionMenuView a;
    public TextView b;
    public TextView c;
    public ImageButton d;
    public ImageView e;
    public Drawable f;
    public CharSequence g;
    public ImageButton h;
    public View i;
    public Context j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public lp s;
    public CharSequence t;
    public CharSequence u;
    public final ArrayList v;
    public ArrayList w;
    public gq x;
    public mg y;
    public final nzn z;

    public Toolbar(Context context) {
        this(context, null);
    }

    private final int A(int i) {
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, layoutDirection) & 7;
        if (absoluteGravity != 1 && absoluteGravity != 3 && absoluteGravity != 5) {
            if (layoutDirection != 1) {
                return 3;
            }
            return 5;
        }
        return absoluteGravity;
    }

    private final int B(View view, int i) {
        int i2;
        mh mhVar = (mh) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        if (i > 0) {
            i2 = (measuredHeight - i) / 2;
        } else {
            i2 = 0;
        }
        int i3 = mhVar.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.D & 112;
        }
        if (i3 != 48) {
            if (i3 != 80) {
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int i4 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
                if (i4 < mhVar.topMargin) {
                    i4 = mhVar.topMargin;
                } else {
                    int i5 = (((height - paddingBottom) - measuredHeight) - i4) - paddingTop;
                    if (i5 < mhVar.bottomMargin) {
                        i4 = Math.max(0, i4 - (mhVar.bottomMargin - i5));
                    }
                }
                return paddingTop + i4;
            }
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - mhVar.bottomMargin) - i2;
        }
        return getPaddingTop() - i2;
    }

    private final int C(View view, int i, int[] iArr, int i2) {
        mh mhVar = (mh) view.getLayoutParams();
        int i3 = mhVar.leftMargin - iArr[0];
        int max = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int B = B(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, B, max + measuredWidth, view.getMeasuredHeight() + B);
        return max + measuredWidth + mhVar.rightMargin;
    }

    private final int D(View view, int i, int[] iArr, int i2) {
        mh mhVar = (mh) view.getLayoutParams();
        int i3 = mhVar.rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int B = B(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, B, max, view.getMeasuredHeight() + B);
        return max - (measuredWidth + mhVar.leftMargin);
    }

    private final int E(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + max + i2, marginLayoutParams.width), getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    private final void F(List list, int i) {
        int layoutDirection = getLayoutDirection();
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        list.clear();
        if (layoutDirection != 1) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                mh mhVar = (mh) childAt.getLayoutParams();
                if (mhVar.b == 0 && J(childAt) && A(mhVar.a) == absoluteGravity) {
                    list.add(childAt);
                }
            }
            return;
        }
        while (true) {
            childCount--;
            if (childCount >= 0) {
                View childAt2 = getChildAt(childCount);
                mh mhVar2 = (mh) childAt2.getLayoutParams();
                if (mhVar2.b == 0 && J(childAt2) && A(mhVar2.a) == absoluteGravity) {
                    list.add(childAt2);
                }
            } else {
                return;
            }
        }
    }

    private final void G(View view, boolean z) {
        mh mhVar;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            mhVar = new mh();
        } else if (!checkLayoutParams(layoutParams)) {
            mhVar = z(layoutParams);
        } else {
            mhVar = (mh) layoutParams;
        }
        mhVar.b = 1;
        if (z && this.i != null) {
            view.setLayoutParams(mhVar);
            this.v.add(view);
            return;
        }
        addView(view, mhVar);
    }

    private final void H() {
        if (this.e == null) {
            this.e = new hg(getContext());
        }
    }

    private final boolean I(View view) {
        if (view.getParent() != this && !this.v.contains(view)) {
            return false;
        }
        return true;
    }

    private final boolean J(View view) {
        if (view != null && view.getParent() == this && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    private static final int K(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    private static final int L(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private final void M(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    protected static final mh z(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof mh) {
            return new mh((mh) layoutParams);
        }
        if (layoutParams instanceof ci) {
            return new mh((ci) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new mh((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new mh(layoutParams);
    }

    public final int a() {
        lp lpVar = this.s;
        if (lpVar != null) {
            if (lpVar.g) {
                return lpVar.a;
            }
            return lpVar.b;
        }
        return 0;
    }

    public final int b() {
        lp lpVar = this.s;
        if (lpVar != null) {
            if (lpVar.g) {
                return lpVar.b;
            }
            return lpVar.a;
        }
        return 0;
    }

    public final int c() {
        fg fgVar;
        ActionMenuView actionMenuView = this.a;
        if (actionMenuView != null && (fgVar = actionMenuView.a) != null && fgVar.hasVisibleItems()) {
            return Math.max(a(), Math.max(this.C, 0));
        }
        return a();
    }

    @Override // android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (super.checkLayoutParams(layoutParams) && (layoutParams instanceof mh)) {
            return true;
        }
        return false;
    }

    public final int d() {
        if (e() != null) {
            return Math.max(b(), Math.max(this.B, 0));
        }
        return b();
    }

    public final Drawable e() {
        ImageButton imageButton = this.d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public final Menu f() {
        l();
        ActionMenuView actionMenuView = this.a;
        if (actionMenuView.a == null) {
            Menu g = actionMenuView.g();
            if (this.y == null) {
                this.y = new mg(this);
            }
            this.a.c.o();
            ((fg) g).h(this.y, this.j);
            u();
        }
        return this.a.g();
    }

    public final MenuInflater g() {
        return new eo(getContext());
    }

    @Override // android.view.ViewGroup
    protected final /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new mh();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new mh(getContext(), attributeSet);
    }

    public final CharSequence h() {
        ImageButton imageButton = this.d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public final ArrayList i() {
        ArrayList arrayList = new ArrayList();
        Menu f = f();
        for (int i = 0; i < f.size(); i++) {
            arrayList.add(f.getItem(i));
        }
        return arrayList;
    }

    public final void j() {
        fi fiVar;
        mg mgVar = this.y;
        if (mgVar == null) {
            fiVar = null;
        } else {
            fiVar = mgVar.b;
        }
        if (fiVar != null) {
            fiVar.collapseActionView();
        }
    }

    public final void k() {
        if (this.s == null) {
            this.s = new lp();
        }
    }

    public final void l() {
        if (this.a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.a = actionMenuView;
            actionMenuView.i(this.k);
            ActionMenuView actionMenuView2 = this.a;
            actionMenuView2.e = this.M;
            actionMenuView2.d = new me(this);
            mh mhVar = new mh();
            mhVar.a = (this.n & 112) | 8388613;
            this.a.setLayoutParams(mhVar);
            G(this.a, false);
        }
    }

    public final void m() {
        if (this.d == null) {
            this.d = new hf(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            mh mhVar = new mh();
            mhVar.a = (this.n & 112) | 8388611;
            this.d.setLayoutParams(mhVar);
        }
    }

    public void n(int i) {
        g().inflate(i, f());
    }

    public final void o(Drawable drawable) {
        if (drawable != null) {
            H();
            if (!I(this.e)) {
                G(this.e, true);
            }
        } else {
            ImageView imageView = this.e;
            if (imageView != null && I(imageView)) {
                removeView(this.e);
                this.v.remove(this.e);
            }
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.L);
        u();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int i = 9;
        if (actionMasked == 9) {
            this.H = false;
            actionMasked = 9;
        }
        if (!this.H) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9) {
                if (!onHoverEvent) {
                    this.H = true;
                }
                if (i != 10 || i == 3) {
                    this.H = false;
                }
                return true;
            }
        }
        i = actionMasked;
        if (i != 10) {
        }
        this.H = false;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02ba A[LOOP:0: B:112:0x02b8->B:113:0x02ba, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02dc A[LOOP:1: B:115:0x02da->B:116:0x02dc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0300 A[LOOP:2: B:118:0x02fe->B:119:0x0300, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0350 A[LOOP:3: B:127:0x034e->B:128:0x0350, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int d;
        int c;
        int max;
        boolean J;
        boolean J2;
        int i7;
        int i8;
        TextView textView;
        int i9;
        boolean z2;
        int i10;
        int i11;
        int i12;
        int paddingTop;
        int i13;
        boolean z3;
        int i14;
        int i15;
        int i16;
        boolean z4;
        int i17;
        int i18;
        int size;
        int i19;
        int size2;
        int i20;
        int size3;
        int i21;
        int i22;
        int i23;
        int size4;
        int layoutDirection = getLayoutDirection();
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i24 = width - paddingRight;
        int[] iArr = this.J;
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        iArr[1] = 0;
        iArr[0] = 0;
        int i25 = wt.a;
        int minimumHeight = getMinimumHeight();
        int min = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        boolean z5 = layoutDirection == 1;
        if (!J(this.d)) {
            i5 = paddingLeft;
        } else if (z5) {
            i6 = D(this.d, i24, iArr, min);
            i5 = paddingLeft;
            if (J(this.h)) {
                if (z5) {
                    i6 = D(this.h, i6, iArr, min);
                } else {
                    i5 = C(this.h, i5, iArr, min);
                }
            }
            if (J(this.a)) {
                if (z5) {
                    i5 = C(this.a, i5, iArr, min);
                } else {
                    i6 = D(this.a, i6, iArr, min);
                }
            }
            if (getLayoutDirection() != 1) {
                d = c();
            } else {
                d = d();
            }
            if (getLayoutDirection() != 1) {
                c = d();
            } else {
                c = c();
            }
            iArr[0] = Math.max(0, d - i5);
            iArr[1] = Math.max(0, c - (i24 - i6));
            max = Math.max(i5, d);
            int min2 = Math.min(i6, i24 - c);
            if (J(this.i)) {
                if (z5) {
                    min2 = D(this.i, min2, iArr, min);
                } else {
                    max = C(this.i, max, iArr, min);
                }
            }
            if (J(this.e)) {
                if (z5) {
                    min2 = D(this.e, min2, iArr, min);
                } else {
                    max = C(this.e, max, iArr, min);
                }
            }
            J = J(this.b);
            J2 = J(this.c);
            if (J) {
                i7 = 0;
            } else {
                mh mhVar = (mh) this.b.getLayoutParams();
                i7 = mhVar.bottomMargin + mhVar.topMargin + this.b.getMeasuredHeight();
            }
            if (J2) {
                i8 = width;
            } else {
                mh mhVar2 = (mh) this.c.getLayoutParams();
                i8 = width;
                i7 += mhVar2.topMargin + this.c.getMeasuredHeight() + mhVar2.bottomMargin;
            }
            if (!J || J2) {
                TextView textView2 = !J ? this.b : this.c;
                if (!J2) {
                    textView = this.c;
                } else {
                    textView = this.b;
                }
                mh mhVar3 = (mh) textView2.getLayoutParams();
                mh mhVar4 = (mh) textView.getLayoutParams();
                if ((J || this.b.getMeasuredWidth() <= 0) && (!J2 || this.c.getMeasuredWidth() <= 0)) {
                    i9 = paddingLeft;
                    z2 = false;
                } else {
                    i9 = paddingLeft;
                    z2 = true;
                }
                i10 = this.D & 112;
                i11 = min;
                if (i10 != 48) {
                    i12 = max;
                    paddingTop = getPaddingTop() + mhVar3.topMargin + this.q;
                } else if (i10 != 80) {
                    int i26 = (((height - paddingTop2) - paddingBottom) - i7) / 2;
                    i12 = max;
                    if (i26 < mhVar3.topMargin + this.q) {
                        i26 = mhVar3.topMargin + this.q;
                    } else {
                        int i27 = (((height - paddingBottom) - i7) - i26) - paddingTop2;
                        if (i27 < mhVar3.bottomMargin + this.r) {
                            i26 = Math.max(0, i26 - ((mhVar4.bottomMargin + this.r) - i27));
                        }
                    }
                    paddingTop = paddingTop2 + i26;
                } else {
                    i12 = max;
                    paddingTop = (((height - paddingBottom) - mhVar4.bottomMargin) - this.r) - i7;
                }
                if (!z5) {
                    if (z2) {
                        i16 = this.o;
                        z4 = true;
                    } else {
                        i16 = 0;
                        z4 = false;
                    }
                    int i28 = i16 - iArr[1];
                    min2 -= Math.max(0, i28);
                    iArr[1] = Math.max(0, -i28);
                    if (J) {
                        int measuredWidth = min2 - this.b.getMeasuredWidth();
                        int measuredHeight = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(measuredWidth, paddingTop, min2, measuredHeight);
                        i17 = measuredWidth - this.p;
                        paddingTop = measuredHeight + ((mh) this.b.getLayoutParams()).bottomMargin;
                    } else {
                        i17 = min2;
                    }
                    if (J2) {
                        mh mhVar5 = (mh) this.c.getLayoutParams();
                        int i29 = paddingTop + mhVar5.topMargin;
                        this.c.layout(min2 - this.c.getMeasuredWidth(), i29, min2, this.c.getMeasuredHeight() + i29);
                        i18 = min2 - this.p;
                        int i30 = mhVar5.bottomMargin;
                    } else {
                        i18 = min2;
                    }
                    if (z4) {
                        min2 = Math.min(i17, i18);
                    }
                    max = i12;
                } else {
                    if (z2) {
                        i13 = this.o;
                        z3 = true;
                    } else {
                        i13 = 0;
                        z3 = false;
                    }
                    int i31 = i13 - iArr[0];
                    max = i12 + Math.max(0, i31);
                    iArr[0] = Math.max(0, -i31);
                    if (J) {
                        int measuredWidth2 = this.b.getMeasuredWidth() + max;
                        int measuredHeight2 = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(max, paddingTop, measuredWidth2, measuredHeight2);
                        i14 = measuredWidth2 + this.p;
                        paddingTop = measuredHeight2 + ((mh) this.b.getLayoutParams()).bottomMargin;
                    } else {
                        i14 = max;
                    }
                    if (J2) {
                        mh mhVar6 = (mh) this.c.getLayoutParams();
                        int i32 = paddingTop + mhVar6.topMargin;
                        int measuredWidth3 = this.c.getMeasuredWidth() + max;
                        this.c.layout(max, i32, measuredWidth3, this.c.getMeasuredHeight() + i32);
                        i15 = measuredWidth3 + this.p;
                        int i33 = mhVar6.bottomMargin;
                    } else {
                        i15 = max;
                    }
                    if (z3) {
                        max = Math.max(i14, i15);
                    }
                }
            } else {
                i9 = paddingLeft;
                i11 = min;
            }
            F(this.I, 3);
            size = this.I.size();
            for (i19 = 0; i19 < size; i19++) {
                max = C((View) this.I.get(i19), max, iArr, i11);
            }
            int i34 = i11;
            F(this.I, 5);
            size2 = this.I.size();
            for (i20 = 0; i20 < size2; i20++) {
                min2 = D((View) this.I.get(i20), min2, iArr, i34);
            }
            F(this.I, 1);
            ArrayList arrayList = this.I;
            int i35 = iArr[0];
            int i36 = iArr[1];
            size3 = arrayList.size();
            i21 = 0;
            int i37 = 0;
            while (i21 < size3) {
                View view = (View) arrayList.get(i21);
                mh mhVar7 = (mh) view.getLayoutParams();
                int i38 = mhVar7.leftMargin - i35;
                int i39 = mhVar7.rightMargin - i36;
                int max2 = Math.max(0, i38);
                int max3 = Math.max(0, i39);
                int max4 = Math.max(0, -i38);
                int max5 = Math.max(0, -i39);
                i37 += max2 + view.getMeasuredWidth() + max3;
                i21++;
                i36 = max5;
                i35 = max4;
            }
            i23 = (i9 + (((i8 - i9) - paddingRight) / 2)) - (i37 / 2);
            int i40 = i37 + i23;
            if (i23 >= max) {
                max = i40 > min2 ? i23 - (i40 - min2) : i23;
            }
            size4 = this.I.size();
            for (i22 = 0; i22 < size4; i22++) {
                max = C((View) this.I.get(i22), max, iArr, i34);
            }
            this.I.clear();
        } else {
            i5 = C(this.d, paddingLeft, iArr, min);
        }
        i6 = i24;
        if (J(this.h)) {
        }
        if (J(this.a)) {
        }
        if (getLayoutDirection() != 1) {
        }
        if (getLayoutDirection() != 1) {
        }
        iArr[0] = Math.max(0, d - i5);
        iArr[1] = Math.max(0, c - (i24 - i6));
        max = Math.max(i5, d);
        int min22 = Math.min(i6, i24 - c);
        if (J(this.i)) {
        }
        if (J(this.e)) {
        }
        J = J(this.b);
        J2 = J(this.c);
        if (J) {
        }
        if (J2) {
        }
        if (J) {
        }
        if (!J) {
        }
        if (!J2) {
        }
        mh mhVar32 = (mh) textView2.getLayoutParams();
        mh mhVar42 = (mh) textView.getLayoutParams();
        if (J) {
        }
        i9 = paddingLeft;
        z2 = false;
        i10 = this.D & 112;
        i11 = min;
        if (i10 != 48) {
        }
        if (!z5) {
        }
        F(this.I, 3);
        size = this.I.size();
        while (i19 < size) {
        }
        int i342 = i11;
        F(this.I, 5);
        size2 = this.I.size();
        while (i20 < size2) {
        }
        F(this.I, 1);
        ArrayList arrayList2 = this.I;
        int i352 = iArr[0];
        int i362 = iArr[1];
        size3 = arrayList2.size();
        i21 = 0;
        int i372 = 0;
        while (i21 < size3) {
        }
        i23 = (i9 + (((i8 - i9) - paddingRight) / 2)) - (i372 / 2);
        int i402 = i372 + i23;
        if (i23 >= max) {
        }
        size4 = this.I.size();
        while (i22 < size4) {
        }
        this.I.clear();
    }

    @Override // android.view.View
    protected final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean ai = a.ai(this);
        int i9 = !ai ? 1 : 0;
        int i10 = 0;
        if (J(this.d)) {
            M(this.d, i, 0, i2, this.A);
            i3 = this.d.getMeasuredWidth() + K(this.d);
            i4 = Math.max(0, this.d.getMeasuredHeight() + L(this.d));
            i5 = View.combineMeasuredStates(0, this.d.getMeasuredState());
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if (J(this.h)) {
            M(this.h, i, 0, i2, this.A);
            i3 = this.h.getMeasuredWidth() + K(this.h);
            i4 = Math.max(i4, this.h.getMeasuredHeight() + L(this.h));
            i5 = View.combineMeasuredStates(i5, this.h.getMeasuredState());
        }
        int[] iArr = this.J;
        int d = d();
        int max = Math.max(d, i3);
        iArr[ai ? 1 : 0] = Math.max(0, d - i3);
        if (J(this.a)) {
            M(this.a, i, max, i2, this.A);
            i6 = this.a.getMeasuredWidth() + K(this.a);
            i4 = Math.max(i4, this.a.getMeasuredHeight() + L(this.a));
            i5 = View.combineMeasuredStates(i5, this.a.getMeasuredState());
        } else {
            i6 = 0;
        }
        int c = c();
        int max2 = max + Math.max(c, i6);
        iArr[i9] = Math.max(0, c - i6);
        if (J(this.i)) {
            max2 += E(this.i, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.i.getMeasuredHeight() + L(this.i));
            i5 = View.combineMeasuredStates(i5, this.i.getMeasuredState());
        }
        if (J(this.e)) {
            max2 += E(this.e, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.e.getMeasuredHeight() + L(this.e));
            i5 = View.combineMeasuredStates(i5, this.e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (((mh) childAt.getLayoutParams()).b == 0 && J(childAt)) {
                max2 += E(childAt, i, max2, i2, 0, iArr);
                i4 = Math.max(i4, childAt.getMeasuredHeight() + L(childAt));
                i5 = View.combineMeasuredStates(i5, childAt.getMeasuredState());
            }
        }
        int i12 = this.q + this.r;
        int i13 = this.o + this.p;
        if (J(this.b)) {
            E(this.b, i, max2 + i13, i2, i12, iArr);
            i10 = this.b.getMeasuredWidth() + K(this.b);
            int measuredHeight = this.b.getMeasuredHeight() + L(this.b);
            i7 = View.combineMeasuredStates(i5, this.b.getMeasuredState());
            i8 = measuredHeight;
        } else {
            i7 = i5;
            i8 = 0;
        }
        if (J(this.c)) {
            i10 = Math.max(i10, E(this.c, i, max2 + i13, i2, i8 + i12, iArr));
            i8 += this.c.getMeasuredHeight() + L(this.c);
            i7 = View.combineMeasuredStates(i7, this.c.getMeasuredState());
        }
        int max3 = Math.max(i4, i8);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max2 + i10 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, (-16777216) & i7), View.resolveSizeAndState(Math.max(max3 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, i7 << 16));
    }

    @Override // android.view.View
    protected final void onRestoreInstanceState(Parcelable parcelable) {
        fg fgVar;
        MenuItem findItem;
        if (!(parcelable instanceof mj)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        mj mjVar = (mj) parcelable;
        super.onRestoreInstanceState(mjVar.d);
        ActionMenuView actionMenuView = this.a;
        if (actionMenuView != null) {
            fgVar = actionMenuView.a;
        } else {
            fgVar = null;
        }
        int i = mjVar.a;
        if (i != 0 && this.y != null && fgVar != null && (findItem = fgVar.findItem(i)) != null) {
            findItem.expandActionView();
        }
        if (mjVar.b) {
            removeCallbacks(this.L);
            post(this.L);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        k();
        lp lpVar = this.s;
        boolean z = lpVar.g;
        boolean z2 = true;
        if (i != 1) {
            z2 = false;
        }
        if (z2 == z) {
            return;
        }
        lpVar.g = z2;
        if (lpVar.h) {
            if (z2) {
                int i2 = lpVar.d;
                if (i2 == Integer.MIN_VALUE) {
                    i2 = lpVar.e;
                }
                lpVar.a = i2;
                int i3 = lpVar.c;
                if (i3 == Integer.MIN_VALUE) {
                    i3 = lpVar.f;
                }
                lpVar.b = i3;
                return;
            }
            int i4 = lpVar.c;
            if (i4 == Integer.MIN_VALUE) {
                i4 = lpVar.e;
            }
            lpVar.a = i4;
            int i5 = lpVar.d;
            if (i5 == Integer.MIN_VALUE) {
                i5 = lpVar.f;
            }
            lpVar.b = i5;
            return;
        }
        lpVar.a = lpVar.e;
        lpVar.b = lpVar.f;
    }

    @Override // android.view.View
    protected final Parcelable onSaveInstanceState() {
        fi fiVar;
        mj mjVar = new mj(super.onSaveInstanceState());
        mg mgVar = this.y;
        if (mgVar != null && (fiVar = mgVar.b) != null) {
            mjVar.a = fiVar.a;
        }
        mjVar.b = w();
        return mjVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.G = false;
            actionMasked = 0;
        }
        if (!this.G) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0) {
                if (!onTouchEvent) {
                    this.G = true;
                }
                actionMasked = 0;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.G = false;
        }
        return true;
    }

    public final void p(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m();
        }
        ImageButton imageButton = this.d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            this.d.setTooltipText(charSequence);
        }
    }

    public void q(Drawable drawable) {
        if (drawable != null) {
            m();
            if (!I(this.d)) {
                G(this.d, true);
            }
        } else {
            ImageButton imageButton = this.d;
            if (imageButton != null && I(imageButton)) {
                removeView(this.d);
                this.v.remove(this.d);
            }
        }
        ImageButton imageButton2 = this.d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public final void r(int i) {
        if (this.k != i) {
            this.k = i;
            if (i == 0) {
                this.j = getContext();
            } else {
                this.j = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public final void s(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.c == null) {
                Context context = getContext();
                ig igVar = new ig(context);
                this.c = igVar;
                igVar.setSingleLine();
                this.c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.m;
                if (i != 0) {
                    this.c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.F;
                if (colorStateList != null) {
                    this.c.setTextColor(colorStateList);
                }
            }
            if (!I(this.c)) {
                G(this.c, true);
            }
        } else {
            TextView textView = this.c;
            if (textView != null && I(textView)) {
                removeView(this.c);
                this.v.remove(this.c);
            }
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.u = charSequence;
    }

    public final void t(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.b == null) {
                Context context = getContext();
                ig igVar = new ig(context);
                this.b = igVar;
                igVar.setSingleLine();
                this.b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.l;
                if (i != 0) {
                    this.b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.E;
                if (colorStateList != null) {
                    this.b.setTextColor(colorStateList);
                }
            }
            if (!I(this.b)) {
                G(this.b, true);
            }
        } else {
            TextView textView = this.b;
            if (textView != null && I(textView)) {
                removeView(this.b);
                this.v.remove(this.b);
            }
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.t = charSequence;
    }

    public final void u() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = findOnBackInvokedDispatcher();
        if (v() && findOnBackInvokedDispatcher != null) {
            isAttachedToWindow();
        }
    }

    public final boolean v() {
        mg mgVar = this.y;
        if (mgVar != null && mgVar.b != null) {
            return true;
        }
        return false;
    }

    public final boolean w() {
        ActionMenuView actionMenuView = this.a;
        if (actionMenuView != null && actionMenuView.l()) {
            return true;
        }
        return false;
    }

    public final boolean x() {
        gq gqVar;
        ActionMenuView actionMenuView = this.a;
        if (actionMenuView != null && (gqVar = actionMenuView.c) != null && gqVar.m()) {
            return true;
        }
        return false;
    }

    public final mm y() {
        if (this.K == null) {
            this.K = new mm(this);
        }
        return this.K;
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    @Override // android.view.ViewGroup
    protected final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return z(layoutParams);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.D = 8388627;
        this.I = new ArrayList();
        this.v = new ArrayList();
        this.J = new int[2];
        this.z = new nzn(new md(this, 1, null));
        this.w = new ArrayList();
        this.M = new pac(this, null);
        this.L = new md(this, 0);
        iru t = iru.t(getContext(), attributeSet, ed.x, i, 0);
        int[] iArr = ed.x;
        Object obj = t.a;
        int i2 = wt.a;
        wr.b(this, context, iArr, attributeSet, (TypedArray) obj, i, 0);
        this.l = t.i(28, 0);
        this.m = t.i(19, 0);
        this.D = t.g(0, this.D);
        this.n = t.g(2, 48);
        int d = t.d(22, 0);
        d = t.q(27) ? t.d(27, d) : d;
        this.r = d;
        this.q = d;
        this.p = d;
        this.o = d;
        int d2 = t.d(25, -1);
        if (d2 >= 0) {
            this.o = d2;
        }
        int d3 = t.d(24, -1);
        if (d3 >= 0) {
            this.p = d3;
        }
        int d4 = t.d(26, -1);
        if (d4 >= 0) {
            this.q = d4;
        }
        int d5 = t.d(23, -1);
        if (d5 >= 0) {
            this.r = d5;
        }
        this.A = t.e(13, -1);
        int d6 = t.d(9, Integer.MIN_VALUE);
        int d7 = t.d(5, Integer.MIN_VALUE);
        int e = t.e(7, 0);
        int e2 = t.e(8, 0);
        k();
        lp lpVar = this.s;
        lpVar.h = false;
        if (e != Integer.MIN_VALUE) {
            lpVar.e = e;
            lpVar.a = e;
        }
        if (e2 != Integer.MIN_VALUE) {
            lpVar.f = e2;
            lpVar.b = e2;
        }
        if (d6 != Integer.MIN_VALUE || d7 != Integer.MIN_VALUE) {
            lpVar.a(d6, d7);
        }
        this.B = t.d(10, Integer.MIN_VALUE);
        this.C = t.d(6, Integer.MIN_VALUE);
        this.f = t.k(4);
        this.g = t.m(3);
        CharSequence m = t.m(21);
        if (!TextUtils.isEmpty(m)) {
            t(m);
        }
        CharSequence m2 = t.m(18);
        if (!TextUtils.isEmpty(m2)) {
            s(m2);
        }
        this.j = getContext();
        r(t.i(17, 0));
        Drawable k = t.k(16);
        if (k != null) {
            q(k);
        }
        CharSequence m3 = t.m(15);
        if (!TextUtils.isEmpty(m3)) {
            p(m3);
        }
        Drawable k2 = t.k(11);
        if (k2 != null) {
            o(k2);
        }
        CharSequence m4 = t.m(12);
        if (!TextUtils.isEmpty(m4)) {
            if (!TextUtils.isEmpty(m4)) {
                H();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setContentDescription(m4);
            }
        }
        if (t.q(29)) {
            ColorStateList j = t.j(29);
            this.E = j;
            TextView textView = this.b;
            if (textView != null) {
                textView.setTextColor(j);
            }
        }
        if (t.q(20)) {
            ColorStateList j2 = t.j(20);
            this.F = j2;
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setTextColor(j2);
            }
        }
        if (t.q(14)) {
            n(t.i(14, 0));
        }
        t.o();
    }
}
