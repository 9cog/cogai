package android.support.v7.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.support.v7.view.menu.ActionMenuItemView;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
/* compiled from: PG */
/* loaded from: classes.dex */
public class ActionMenuView extends jt implements ff, fu {
    public fg a;
    public boolean b;
    public gq c;
    public fe d;
    public pac e;
    private Context i;
    private int j;
    private boolean k;
    private int l;
    private int m;
    private int n;

    public ActionMenuView(Context context) {
        this(context, null);
    }

    public static final gt m() {
        gt gtVar = new gt();
        gtVar.gravity = 16;
        return gtVar;
    }

    public static final gt n(ViewGroup.LayoutParams layoutParams) {
        gt gtVar;
        if (layoutParams != null) {
            if (layoutParams instanceof gt) {
                gtVar = new gt((gt) layoutParams);
            } else {
                gtVar = new gt(layoutParams);
            }
            if (gtVar.gravity <= 0) {
                gtVar.gravity = 16;
            }
            return gtVar;
        }
        return m();
    }

    @Override // defpackage.fu
    public final void a(fg fgVar) {
        this.a = fgVar;
    }

    @Override // defpackage.ff
    public final boolean b(fi fiVar) {
        return this.a.z(fiVar, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.jt
    public final /* bridge */ /* synthetic */ js bo(ViewGroup.LayoutParams layoutParams) {
        return n(layoutParams);
    }

    @Override // defpackage.jt, android.view.ViewGroup
    /* renamed from: c */
    public final gt generateLayoutParams(AttributeSet attributeSet) {
        return new gt(getContext(), attributeSet);
    }

    @Override // defpackage.jt, android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof gt;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.jt
    public final /* bridge */ /* synthetic */ js d() {
        return m();
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public final Menu g() {
        if (this.a == null) {
            Context context = getContext();
            fg fgVar = new fg(context);
            this.a = fgVar;
            fgVar.p(new gu(this));
            gq gqVar = new gq(context);
            this.c = gqVar;
            gqVar.p();
            gq gqVar2 = this.c;
            gqVar2.e = new gs();
            this.a.h(gqVar2, this.i);
            this.c.j(this);
        }
        return this.a;
    }

    @Override // defpackage.jt, android.view.ViewGroup
    protected final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m();
    }

    public final void h() {
        gq gqVar = this.c;
        if (gqVar != null) {
            gqVar.n();
        }
    }

    public final void i(int i) {
        if (this.j != i) {
            this.j = i;
            if (i == 0) {
                this.i = getContext();
            } else {
                this.i = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public final void j(gq gqVar) {
        this.c = gqVar;
        gqVar.j(this);
    }

    protected final boolean k(int i) {
        boolean z = false;
        if (i == 0) {
            return false;
        }
        View childAt = getChildAt(i - 1);
        View childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof gr)) {
            z = ((gr) childAt).c();
        }
        if (i > 0 && (childAt2 instanceof gr)) {
            return ((gr) childAt2).d() | z;
        }
        return z;
    }

    public final boolean l() {
        gq gqVar = this.c;
        if (gqVar != null && gqVar.l()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        gq gqVar = this.c;
        if (gqVar != null) {
            gqVar.i();
            if (this.c.l()) {
                this.c.k();
                this.c.m();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.jt, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int width;
        int i7;
        if (!this.k) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i8 = i4 - i2;
        int i9 = this.h;
        int i10 = i3 - i;
        int paddingRight = (i10 - getPaddingRight()) - getPaddingLeft();
        boolean ai = a.ai(this);
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i5 = i8 / 2;
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                gt gtVar = (gt) childAt.getLayoutParams();
                if (gtVar.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (k(i11)) {
                        measuredWidth += i9;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (ai) {
                        i7 = getPaddingLeft() + gtVar.leftMargin;
                        width = i7 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - gtVar.rightMargin;
                        i7 = width - measuredWidth;
                    }
                    int i14 = i5 - (measuredHeight / 2);
                    childAt.layout(i7, i14, width, measuredHeight + i14);
                    paddingRight -= measuredWidth;
                    i12 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + gtVar.leftMargin) + gtVar.rightMargin;
                    k(i11);
                    i13++;
                }
            }
            i11++;
        }
        if (childCount == 1) {
            if (i12 != 0) {
                childCount = 1;
            } else {
                View childAt2 = getChildAt(0);
                int measuredWidth2 = childAt2.getMeasuredWidth();
                int measuredHeight2 = childAt2.getMeasuredHeight();
                int i15 = i5 - (measuredHeight2 / 2);
                int i16 = (i10 / 2) - (measuredWidth2 / 2);
                childAt2.layout(i16, i15, measuredWidth2 + i16, measuredHeight2 + i15);
                return;
            }
        }
        int i17 = i13 - (i12 ^ 1);
        if (i17 > 0) {
            i6 = paddingRight / i17;
        } else {
            i6 = 0;
        }
        int max = Math.max(0, i6);
        if (ai) {
            int width2 = getWidth() - getPaddingRight();
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt3 = getChildAt(i18);
                gt gtVar2 = (gt) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !gtVar2.a) {
                    int i19 = width2 - gtVar2.rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i20 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i19 - measuredWidth3, i20, i19, measuredHeight3 + i20);
                    width2 = i19 - ((measuredWidth3 + gtVar2.leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt4 = getChildAt(i21);
            gt gtVar3 = (gt) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !gtVar3.a) {
                int i22 = paddingLeft + gtVar3.leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i23 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i22, i23, i22 + measuredWidth4, measuredHeight4 + i23);
                paddingLeft = i22 + measuredWidth4 + gtVar3.rightMargin + max;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r6v23 */
    @Override // defpackage.jt, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        ?? r6;
        boolean z5;
        boolean z6;
        int i10;
        int i11;
        int i12;
        ActionMenuItemView actionMenuItemView;
        boolean z7;
        int i13;
        boolean z8;
        fg fgVar;
        boolean z9 = this.k;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
        if (z9 != z) {
            this.l = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.k && (fgVar = this.a) != null && size != this.l) {
            this.l = size;
            fgVar.l(true);
        }
        int childCount = getChildCount();
        if (this.k && childCount > 0) {
            int mode = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i);
            int size3 = View.MeasureSpec.getSize(i2);
            int paddingLeft = getPaddingLeft() + getPaddingRight();
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int childMeasureSpec = getChildMeasureSpec(i2, paddingTop, -2);
            int i14 = size2 - paddingLeft;
            int i15 = this.m;
            int i16 = i14 / i15;
            int i17 = i14 % i15;
            if (i16 == 0) {
                setMeasuredDimension(i14, 0);
                return;
            }
            int i18 = i15 + (i17 / i16);
            int childCount2 = getChildCount();
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            boolean z10 = false;
            int i22 = 0;
            int i23 = 0;
            long j = 0;
            while (i21 < childCount2) {
                View childAt = getChildAt(i21);
                if (childAt.getVisibility() == 8) {
                    i11 = i14;
                    i9 = size3;
                    i12 = paddingTop;
                } else {
                    boolean z11 = childAt instanceof ActionMenuItemView;
                    int i24 = i19 + 1;
                    if (z11) {
                        int i25 = this.n;
                        i9 = size3;
                        r6 = 0;
                        childAt.setPadding(i25, 0, i25, 0);
                        z5 = true;
                    } else {
                        i9 = size3;
                        r6 = 0;
                        z5 = false;
                    }
                    gt gtVar = (gt) childAt.getLayoutParams();
                    gtVar.f = r6;
                    gtVar.c = r6;
                    gtVar.b = r6;
                    gtVar.d = r6;
                    gtVar.leftMargin = r6;
                    gtVar.rightMargin = r6;
                    if (z5 && ((ActionMenuItemView) childAt).b()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    gtVar.e = z6;
                    if (true != gtVar.a) {
                        i10 = i16;
                    } else {
                        i10 = 1;
                    }
                    gt gtVar2 = (gt) childAt.getLayoutParams();
                    i11 = i14;
                    i12 = paddingTop;
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingTop, View.MeasureSpec.getMode(childMeasureSpec));
                    if (z11) {
                        actionMenuItemView = (ActionMenuItemView) childAt;
                    } else {
                        actionMenuItemView = null;
                    }
                    if (actionMenuItemView != null && actionMenuItemView.b()) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (i10 > 0 && (!z7 || i10 >= 2)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i10 * i18, Integer.MIN_VALUE), makeMeasureSpec);
                        int measuredWidth = childAt.getMeasuredWidth();
                        i13 = measuredWidth / i18;
                        if (measuredWidth % i18 != 0) {
                            i13++;
                        }
                        if (z7 && i13 < 2) {
                            i13 = 2;
                        }
                    } else {
                        i13 = 0;
                    }
                    if (!gtVar2.a && z7) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    gtVar2.d = z8;
                    gtVar2.b = i13;
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i13 * i18, 1073741824), makeMeasureSpec);
                    i22 = Math.max(i22, i13);
                    if (gtVar.d) {
                        i20++;
                    }
                    z10 |= gtVar.a;
                    i16 -= i13;
                    i23 = Math.max(i23, childAt.getMeasuredHeight());
                    if (i13 == 1) {
                        j |= 1 << i21;
                    }
                    i19 = i24;
                }
                i21++;
                size3 = i9;
                paddingTop = i12;
                i14 = i11;
            }
            int i26 = i14;
            int i27 = size3;
            int i28 = i22;
            int i29 = i23;
            if (z10 && i19 == 2) {
                z2 = true;
                i19 = 2;
            } else {
                z2 = false;
            }
            boolean z12 = false;
            while (i20 > 0 && i16 > 0) {
                int i30 = Integer.MAX_VALUE;
                int i31 = 0;
                int i32 = 0;
                long j2 = 0;
                while (i32 < childCount2) {
                    int i33 = i29;
                    gt gtVar3 = (gt) getChildAt(i32).getLayoutParams();
                    boolean z13 = z12;
                    if (gtVar3.d) {
                        int i34 = gtVar3.b;
                        if (i34 < i30) {
                            j2 = 1 << i32;
                            i31 = 1;
                            i30 = i34;
                        } else if (i34 == i30) {
                            j2 |= 1 << i32;
                            i31++;
                        }
                    }
                    i32++;
                    z12 = z13;
                    i29 = i33;
                }
                i3 = i29;
                z3 = z12;
                j |= j2;
                if (i31 > i16) {
                    break;
                }
                int i35 = i30 + 1;
                int i36 = 0;
                while (i36 < childCount2) {
                    View childAt2 = getChildAt(i36);
                    gt gtVar4 = (gt) childAt2.getLayoutParams();
                    int i37 = i20;
                    long j3 = 1 << i36;
                    if ((j2 & j3) == 0) {
                        if (gtVar4.b == i35) {
                            j |= j3;
                        }
                    } else {
                        if (z2 && gtVar4.e && i16 == 1) {
                            int i38 = this.n;
                            childAt2.setPadding(i38 + i18, 0, i38, 0);
                            i16 = 1;
                        }
                        gtVar4.b++;
                        gtVar4.f = true;
                        i16--;
                    }
                    i36++;
                    i20 = i37;
                }
                z12 = true;
                i29 = i3;
                i20 = i20;
            }
            i3 = i29;
            z3 = z12;
            if (!z10 && i19 == 1) {
                z4 = true;
                i4 = 1;
            } else {
                i4 = i19;
                z4 = false;
            }
            if (i16 > 0 && j != 0 && (i16 < i4 - 1 || z4 || i28 > 1)) {
                float bitCount = Long.bitCount(j);
                if (!z4) {
                    int i39 = childCount2 - 1;
                    if ((j & 1) != 0 && !((gt) getChildAt(0).getLayoutParams()).e) {
                        bitCount -= 0.5f;
                    }
                    if ((j & (1 << i39)) != 0 && !((gt) getChildAt(i39).getLayoutParams()).e) {
                        bitCount -= 0.5f;
                    }
                }
                if (bitCount > 0.0f) {
                    i7 = (int) ((i16 * i18) / bitCount);
                } else {
                    i7 = 0;
                }
                int i40 = 0;
                while (i40 < childCount2) {
                    if ((j & (1 << i40)) != 0) {
                        View childAt3 = getChildAt(i40);
                        gt gtVar5 = (gt) childAt3.getLayoutParams();
                        if (childAt3 instanceof ActionMenuItemView) {
                            gtVar5.c = i7;
                            gtVar5.f = true;
                            if (i40 == 0) {
                                if (!gtVar5.e) {
                                    gtVar5.leftMargin = (-i7) / 2;
                                }
                                i40 = 0;
                            }
                        } else if (gtVar5.a) {
                            gtVar5.c = i7;
                            gtVar5.f = true;
                            gtVar5.rightMargin = (-i7) / 2;
                        } else {
                            int i41 = childCount2 - 1;
                            if (i40 != 0) {
                                gtVar5.leftMargin = i7 / 2;
                            }
                            if (i40 != i41) {
                                gtVar5.rightMargin = i7 / 2;
                            }
                        }
                        i8 = 1;
                        z3 = true;
                        i40 += i8;
                    }
                    i8 = 1;
                    i40 += i8;
                }
            }
            if (z3) {
                for (int i42 = 0; i42 < childCount2; i42++) {
                    View childAt4 = getChildAt(i42);
                    gt gtVar6 = (gt) childAt4.getLayoutParams();
                    if (gtVar6.f) {
                        childAt4.measure(View.MeasureSpec.makeMeasureSpec((gtVar6.b * i18) + gtVar6.c, 1073741824), childMeasureSpec);
                    }
                }
            }
            if (mode == 1073741824) {
                i6 = i27;
                i5 = i26;
            } else {
                i5 = i26;
                i6 = i3;
            }
            setMeasuredDimension(i5, i6);
            return;
        }
        for (int i43 = 0; i43 < childCount; i43++) {
            gt gtVar7 = (gt) getChildAt(i43).getLayoutParams();
            gtVar7.rightMargin = 0;
            gtVar7.leftMargin = 0;
        }
        super.onMeasure(i, i2);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        s();
        float f = context.getResources().getDisplayMetrics().density;
        this.m = (int) (56.0f * f);
        this.n = (int) (f * 4.0f);
        this.i = context;
        this.j = 0;
    }

    @Override // defpackage.jt, android.view.ViewGroup
    protected final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return n(layoutParams);
    }
}
