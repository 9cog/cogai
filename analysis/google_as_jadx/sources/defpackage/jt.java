package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
/* compiled from: PG */
/* renamed from: jt  reason: default package */
/* loaded from: classes.dex */
public class jt extends ViewGroup {
    private boolean a;
    private int b;
    private int c;
    private int d;
    private int e;
    public int f;
    public Drawable g;
    public int h;
    private float i;
    private boolean j;
    private int[] k;
    private int[] l;
    private int m;
    private int n;
    private int o;

    public jt(Context context) {
        this(context, null);
    }

    private static void a(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: bn */
    public js generateLayoutParams(AttributeSet attributeSet) {
        return new js(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: bo */
    public js generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof js) {
            return new js((ViewGroup.MarginLayoutParams) ((js) layoutParams));
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new js((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new js(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof js;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: d */
    public js generateDefaultLayoutParams() {
        int i = this.d;
        if (i == 0) {
            return new js(-2);
        }
        if (i == 1) {
            return new js(-1);
        }
        return null;
    }

    @Override // android.view.View
    public final int getBaseline() {
        int i;
        if (this.b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.b;
        if (childCount > i2) {
            View childAt = getChildAt(i2);
            int baseline = childAt.getBaseline();
            if (baseline == -1) {
                if (this.b == 0) {
                    return -1;
                }
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
            int i3 = this.c;
            if (this.d == 1 && (i = this.f & 112) != 48) {
                if (i != 16) {
                    if (i == 80) {
                        i3 = ((getBottom() - getTop()) - getPaddingBottom()) - this.e;
                    }
                } else {
                    i3 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.e) / 2;
                }
            }
            return i3 + ((js) childAt.getLayoutParams()).topMargin + baseline;
        }
        throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
    }

    final void o(Canvas canvas, int i) {
        this.g.setBounds(getPaddingLeft() + this.o, i, (getWidth() - getPaddingRight()) - this.o, this.m + i);
        this.g.draw(canvas);
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i;
        int left2;
        int bottom;
        if (this.g != null) {
            int i2 = 0;
            if (this.d == 1) {
                int childCount = getChildCount();
                while (i2 < childCount) {
                    View childAt = getChildAt(i2);
                    if (childAt != null && childAt.getVisibility() != 8 && r(i2)) {
                        o(canvas, (childAt.getTop() - ((js) childAt.getLayoutParams()).topMargin) - this.m);
                    }
                    i2++;
                }
                if (r(childCount)) {
                    View childAt2 = getChildAt(childCount - 1);
                    if (childAt2 == null) {
                        bottom = (getHeight() - getPaddingBottom()) - this.m;
                    } else {
                        bottom = childAt2.getBottom() + ((js) childAt2.getLayoutParams()).bottomMargin;
                    }
                    o(canvas, bottom);
                    return;
                }
                return;
            }
            int childCount2 = getChildCount();
            boolean ai = a.ai(this);
            while (i2 < childCount2) {
                View childAt3 = getChildAt(i2);
                if (childAt3 != null && childAt3.getVisibility() != 8 && r(i2)) {
                    js jsVar = (js) childAt3.getLayoutParams();
                    if (ai) {
                        left2 = childAt3.getRight() + jsVar.rightMargin;
                    } else {
                        left2 = (childAt3.getLeft() - jsVar.leftMargin) - this.h;
                    }
                    p(canvas, left2);
                }
                i2++;
            }
            if (r(childCount2)) {
                View childAt4 = getChildAt(childCount2 - 1);
                if (childAt4 == null) {
                    if (ai) {
                        right = getPaddingLeft();
                    } else {
                        left = getWidth() - getPaddingRight();
                        i = this.h;
                        right = left - i;
                    }
                } else {
                    js jsVar2 = (js) childAt4.getLayoutParams();
                    if (ai) {
                        left = childAt4.getLeft() - jsVar2.leftMargin;
                        i = this.h;
                        right = left - i;
                    } else {
                        right = childAt4.getRight() + jsVar2.rightMargin;
                    }
                }
                p(canvas, right);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.support.v7.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.support.v7.widget.LinearLayoutCompat");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0192  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z2;
        int i11;
        int i12;
        int i13;
        int i14;
        int paddingTop;
        int i15;
        int i16;
        int i17;
        int i18 = 8;
        if (this.d == 1) {
            int i19 = i3 - i;
            int paddingLeft2 = getPaddingLeft();
            int paddingRight = i19 - getPaddingRight();
            int paddingRight2 = (i19 - paddingLeft2) - getPaddingRight();
            int childCount = getChildCount();
            int i20 = this.f;
            int i21 = i20 & 112;
            int i22 = 8388615 & i20;
            if (i21 != 16) {
                if (i21 != 80) {
                    paddingTop = getPaddingTop();
                } else {
                    paddingTop = ((getPaddingTop() + i4) - i2) - this.e;
                }
            } else {
                paddingTop = (((i4 - i2) - this.e) / 2) + getPaddingTop();
            }
            int i23 = 0;
            while (i23 < childCount) {
                View childAt = getChildAt(i23);
                if (childAt != null && childAt.getVisibility() != i18) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    js jsVar = (js) childAt.getLayoutParams();
                    int i24 = jsVar.gravity;
                    if (i24 < 0) {
                        i24 = i22;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i24, getLayoutDirection()) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            i17 = jsVar.leftMargin + paddingLeft2;
                            if (r(i23)) {
                                paddingTop += this.m;
                            }
                            int i25 = paddingTop + jsVar.topMargin;
                            a(childAt, i17, i25, measuredWidth, measuredHeight);
                            paddingTop = i25 + measuredHeight + jsVar.bottomMargin;
                        } else {
                            i15 = paddingRight - measuredWidth;
                            i16 = jsVar.rightMargin;
                        }
                    } else {
                        i15 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + jsVar.leftMargin;
                        i16 = jsVar.rightMargin;
                    }
                    i17 = i15 - i16;
                    if (r(i23)) {
                    }
                    int i252 = paddingTop + jsVar.topMargin;
                    a(childAt, i17, i252, measuredWidth, measuredHeight);
                    paddingTop = i252 + measuredHeight + jsVar.bottomMargin;
                }
                i23++;
                i18 = 8;
            }
            return;
        }
        int i26 = i4 - i2;
        boolean ai = a.ai(this);
        int paddingTop2 = getPaddingTop();
        int paddingBottom = i26 - getPaddingBottom();
        int paddingBottom2 = (i26 - paddingTop2) - getPaddingBottom();
        int childCount2 = getChildCount();
        int i27 = this.f;
        int i28 = 8388615 & i27;
        int i29 = i27 & 112;
        boolean z3 = this.a;
        int[] iArr = this.k;
        int[] iArr2 = this.l;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i28, getLayoutDirection());
        if (absoluteGravity2 != 1) {
            if (absoluteGravity2 != 5) {
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = ((getPaddingLeft() + i3) - i) - this.e;
            }
        } else {
            paddingLeft = (((i3 - i) - this.e) / 2) + getPaddingLeft();
        }
        if (ai) {
            i6 = childCount2 - 1;
            i5 = -1;
        } else {
            i5 = 1;
            i6 = 0;
        }
        int i30 = 0;
        while (i30 < childCount2) {
            int i31 = i6 + (i5 * i30);
            View childAt2 = getChildAt(i31);
            if (childAt2 != null) {
                i7 = i6;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight2 = childAt2.getMeasuredHeight();
                    i8 = i5;
                    js jsVar2 = (js) childAt2.getLayoutParams();
                    if (z3) {
                        i9 = childCount2;
                        i10 = i29;
                        if (jsVar2.height != -1) {
                            i11 = childAt2.getBaseline();
                            i12 = jsVar2.gravity;
                            if (i12 < 0) {
                                i12 = i10;
                            }
                            i13 = i12 & 112;
                            z2 = z3;
                            if (i13 == 16) {
                                if (i13 != 48) {
                                    if (i13 != 80) {
                                        i14 = paddingTop2;
                                    } else {
                                        i14 = (paddingBottom - measuredHeight2) - jsVar2.bottomMargin;
                                        if (i11 != -1) {
                                            i14 -= iArr2[2] - (childAt2.getMeasuredHeight() - i11);
                                        }
                                    }
                                } else {
                                    i14 = jsVar2.topMargin + paddingTop2;
                                    if (i11 != -1) {
                                        i14 += iArr[1] - i11;
                                    }
                                }
                            } else {
                                i14 = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop2) + jsVar2.topMargin) - jsVar2.bottomMargin;
                            }
                            if (r(i31)) {
                                paddingLeft += this.h;
                            }
                            int i32 = paddingLeft + jsVar2.leftMargin;
                            a(childAt2, i32, i14, measuredWidth2, measuredHeight2);
                            paddingLeft = i32 + measuredWidth2 + jsVar2.rightMargin;
                            i30++;
                            i6 = i7;
                            i5 = i8;
                            childCount2 = i9;
                            i29 = i10;
                            z3 = z2;
                        }
                    } else {
                        i9 = childCount2;
                        i10 = i29;
                    }
                    i11 = -1;
                    i12 = jsVar2.gravity;
                    if (i12 < 0) {
                    }
                    i13 = i12 & 112;
                    z2 = z3;
                    if (i13 == 16) {
                    }
                    if (r(i31)) {
                    }
                    int i322 = paddingLeft + jsVar2.leftMargin;
                    a(childAt2, i322, i14, measuredWidth2, measuredHeight2);
                    paddingLeft = i322 + measuredWidth2 + jsVar2.rightMargin;
                    i30++;
                    i6 = i7;
                    i5 = i8;
                    childCount2 = i9;
                    i29 = i10;
                    z3 = z2;
                }
            } else {
                i7 = i6;
            }
            i8 = i5;
            i9 = childCount2;
            i10 = i29;
            z2 = z3;
            i30++;
            i6 = i7;
            i5 = i8;
            childCount2 = i9;
            i29 = i10;
            z3 = z2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02ef, code lost:
        if (r10.width == (-1)) goto L155;
     */
    /* JADX WARN: Removed duplicated region for block: B:205:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x07d7  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:438:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        char c;
        int i3;
        int i4;
        int max;
        int i5;
        boolean z;
        float f;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        char c2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        float f2;
        int i18;
        boolean z2;
        int i19;
        boolean z3;
        int baseline;
        int i20;
        int i21;
        int i22;
        boolean z4;
        boolean z5;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        char c3;
        float f3;
        char c4;
        int i29;
        int i30;
        int i31;
        int i32;
        js jsVar;
        boolean z6;
        boolean z7;
        int i33;
        boolean z8;
        int measuredHeight;
        boolean z9;
        int baseline2;
        int i34;
        int i35;
        boolean z10;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        boolean z11;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        int i48;
        int i49;
        int i50;
        boolean z12;
        boolean z13;
        int i51;
        int i52;
        boolean z14;
        js jsVar2;
        boolean z15;
        boolean z16;
        int i53 = -2;
        int i54 = 8;
        float f4 = 0.0f;
        int i55 = 1073741824;
        boolean z17 = true;
        if (this.d == 1) {
            this.e = 0;
            int childCount = getChildCount();
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int i56 = this.b;
            boolean z18 = this.j;
            boolean z19 = true;
            int i57 = 0;
            int i58 = 0;
            int i59 = 0;
            boolean z20 = false;
            int i60 = 0;
            int i61 = 0;
            int i62 = 0;
            boolean z21 = false;
            float f5 = 0.0f;
            while (i57 < childCount) {
                View childAt = getChildAt(i57);
                if (childAt == null) {
                    i42 = i56;
                    i43 = mode2;
                    i44 = mode;
                    i45 = childCount;
                    z12 = z17;
                    i46 = i58;
                    i47 = i59;
                    i48 = i60;
                    i49 = i61;
                    i50 = i62;
                } else if (childAt.getVisibility() != i54) {
                    if (r(i57)) {
                        this.e += this.m;
                    }
                    js jsVar3 = (js) childAt.getLayoutParams();
                    f5 += jsVar3.weight;
                    if (mode2 == i55 && jsVar3.height == 0 && jsVar3.weight > f4) {
                        int i63 = this.e;
                        this.e = Math.max(i63, jsVar3.topMargin + i63 + jsVar3.bottomMargin);
                        i42 = i56;
                        i43 = mode2;
                        i52 = mode;
                        i45 = childCount;
                        jsVar2 = jsVar3;
                        z14 = false;
                        z20 = true;
                    } else {
                        if (jsVar3.height == 0 && jsVar3.weight > f4) {
                            jsVar3.height = i53;
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        if (f5 == f4) {
                            i51 = this.e;
                        } else {
                            i51 = 0;
                        }
                        i42 = i56;
                        i43 = mode2;
                        i52 = mode;
                        i45 = childCount;
                        z14 = false;
                        measureChildWithMargins(childAt, i, 0, i2, i51);
                        jsVar2 = jsVar3;
                        if (!z13) {
                            jsVar2.height = 0;
                        }
                        int measuredHeight2 = childAt.getMeasuredHeight();
                        int i64 = this.e;
                        this.e = Math.max(i64, i64 + measuredHeight2 + jsVar2.topMargin + jsVar2.bottomMargin);
                        int i65 = i60;
                        if (z18) {
                            i60 = Math.max(measuredHeight2, i65);
                        }
                    }
                    if (i42 >= 0 && i42 == i57 + 1) {
                        this.c = this.e;
                    }
                    if (i57 < i42 && jsVar2.weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    i44 = i52;
                    if (i44 != 1073741824 && jsVar2.width == -1) {
                        z15 = true;
                        z21 = true;
                    } else {
                        z15 = z14;
                    }
                    int i66 = jsVar2.leftMargin + jsVar2.rightMargin;
                    int measuredWidth = childAt.getMeasuredWidth() + i66;
                    int max2 = Math.max(i61, measuredWidth);
                    int combineMeasuredStates = View.combineMeasuredStates(i62, childAt.getMeasuredState());
                    if (z19 && jsVar2.width == -1) {
                        z12 = true;
                        z16 = true;
                    } else {
                        z12 = true;
                        z16 = false;
                    }
                    if (z12 != z15) {
                        i66 = measuredWidth;
                    }
                    if (jsVar2.weight > 0.0f) {
                        i59 = Math.max(i59, i66);
                    } else {
                        i58 = Math.max(i58, i66);
                    }
                    i61 = max2;
                    i62 = combineMeasuredStates;
                    z19 = z16;
                    i57++;
                    mode = i44;
                    i56 = i42;
                    z17 = z12;
                    mode2 = i43;
                    childCount = i45;
                    i53 = -2;
                    i54 = 8;
                    f4 = 0.0f;
                    i55 = 1073741824;
                } else {
                    i42 = i56;
                    i43 = mode2;
                    i44 = mode;
                    i45 = childCount;
                    i46 = i58;
                    i47 = i59;
                    i48 = i60;
                    i49 = i61;
                    i50 = i62;
                    z12 = true;
                }
                i59 = i47;
                i61 = i49;
                i58 = i46;
                i60 = i48;
                i62 = i50;
                i57++;
                mode = i44;
                i56 = i42;
                z17 = z12;
                mode2 = i43;
                childCount = i45;
                i53 = -2;
                i54 = 8;
                f4 = 0.0f;
                i55 = 1073741824;
            }
            int i67 = mode2;
            int i68 = mode;
            int i69 = childCount;
            boolean z22 = z17;
            int i70 = i58;
            int i71 = i59;
            int i72 = i60;
            int i73 = i61;
            int i74 = i62;
            if (this.e > 0 && r(i69)) {
                this.e += this.m;
            }
            if (z18) {
                i35 = i67;
                if (i35 != Integer.MIN_VALUE) {
                    if (i35 == 0) {
                        i35 = 0;
                    }
                    z10 = z22;
                }
                this.e = 0;
                for (int i75 = 0; i75 < i69; i75++) {
                    View childAt2 = getChildAt(i75);
                    if (childAt2 != null && childAt2.getVisibility() != 8) {
                        js jsVar4 = (js) childAt2.getLayoutParams();
                        int i76 = this.e;
                        this.e = Math.max(i76, i76 + i72 + jsVar4.topMargin + jsVar4.bottomMargin);
                    }
                }
                z10 = z22;
            } else {
                i35 = i67;
                z10 = false;
            }
            int paddingTop = this.e + getPaddingTop() + getPaddingBottom();
            this.e = paddingTop;
            int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, 0);
            int i77 = (16777215 & resolveSizeAndState) - this.e;
            if (!z20 && (i77 == 0 || f5 <= 0.0f)) {
                i37 = Math.max(i70, i71);
                if (z10 && i35 != 1073741824) {
                    for (int i78 = 0; i78 < i69; i78++) {
                        View childAt3 = getChildAt(i78);
                        if (childAt3 != null && childAt3.getVisibility() != 8 && ((js) childAt3.getLayoutParams()).weight > 0.0f) {
                            childAt3.measure(View.MeasureSpec.makeMeasureSpec(childAt3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i72, 1073741824));
                        }
                    }
                }
                i36 = i73;
            } else {
                float f6 = this.i;
                if (f6 > 0.0f) {
                    f5 = f6;
                }
                this.e = 0;
                int i79 = 0;
                while (i79 < i69) {
                    View childAt4 = getChildAt(i79);
                    if (childAt4.getVisibility() != 8) {
                        js jsVar5 = (js) childAt4.getLayoutParams();
                        float f7 = jsVar5.weight;
                        if (f7 > 0.0f) {
                            float f8 = (i77 * f7) / f5;
                            f5 -= f7;
                            int i80 = (int) f8;
                            int i81 = i77 - i80;
                            int childMeasureSpec = getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + jsVar5.leftMargin + jsVar5.rightMargin, jsVar5.width);
                            if (jsVar5.height == 0) {
                                i41 = 1073741824;
                                if (i35 == 1073741824) {
                                    if (i80 <= 0) {
                                        i80 = 0;
                                    }
                                    childAt4.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i80, 1073741824));
                                    i74 = View.combineMeasuredStates(i74, childAt4.getMeasuredState() & (-256));
                                    i77 = i81;
                                }
                            } else {
                                i41 = 1073741824;
                            }
                            int measuredHeight3 = childAt4.getMeasuredHeight() + i80;
                            if (measuredHeight3 < 0) {
                                measuredHeight3 = 0;
                            }
                            childAt4.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight3, i41));
                            i74 = View.combineMeasuredStates(i74, childAt4.getMeasuredState() & (-256));
                            i77 = i81;
                        }
                        int i82 = jsVar5.leftMargin + jsVar5.rightMargin;
                        int measuredWidth2 = childAt4.getMeasuredWidth() + i82;
                        int max3 = Math.max(i73, measuredWidth2);
                        i38 = i35;
                        if (i68 != 1073741824) {
                            i39 = max3;
                            i40 = -1;
                        } else {
                            i39 = max3;
                            i40 = -1;
                        }
                        i82 = measuredWidth2;
                        int max4 = Math.max(i70, i82);
                        if (z19 && jsVar5.width == i40) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        int i83 = this.e;
                        this.e = Math.max(i83, childAt4.getMeasuredHeight() + i83 + jsVar5.topMargin + jsVar5.bottomMargin);
                        i70 = max4;
                        z19 = z11;
                        i73 = i39;
                    } else {
                        i38 = i35;
                    }
                    i79++;
                    i35 = i38;
                }
                this.e += getPaddingTop() + getPaddingBottom();
                i36 = i73;
                i37 = i70;
            }
            if (z19 || i68 == 1073741824) {
                i37 = i36;
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(i37 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, i74), resolveSizeAndState);
            if (z21) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                for (int i84 = 0; i84 < i69; i84++) {
                    View childAt5 = getChildAt(i84);
                    if (childAt5.getVisibility() != 8) {
                        js jsVar6 = (js) childAt5.getLayoutParams();
                        if (jsVar6.width == -1) {
                            int i85 = jsVar6.height;
                            jsVar6.height = childAt5.getMeasuredHeight();
                            measureChildWithMargins(childAt5, makeMeasureSpec, 0, i2, 0);
                            jsVar6.height = i85;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.e = 0;
        int childCount2 = getChildCount();
        int mode3 = View.MeasureSpec.getMode(i);
        int mode4 = View.MeasureSpec.getMode(i2);
        if (this.k == null || this.l == null) {
            this.k = new int[4];
            this.l = new int[4];
        }
        int[] iArr = this.k;
        int[] iArr2 = this.l;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z23 = this.a;
        boolean z24 = this.j;
        int i86 = 0;
        float f9 = 0.0f;
        int i87 = 0;
        int i88 = 0;
        int i89 = 0;
        boolean z25 = true;
        boolean z26 = false;
        boolean z27 = false;
        int i90 = 0;
        int i91 = 0;
        while (i88 < childCount2) {
            View childAt6 = getChildAt(i88);
            if (childAt6 == null) {
                i26 = i88;
                z4 = z24;
                z5 = z23;
                i25 = i91;
                i23 = i87;
                i24 = i90;
            } else {
                int i92 = i86;
                int i93 = i87;
                if (childAt6.getVisibility() != 8) {
                    if (r(i88)) {
                        this.e += this.h;
                    }
                    js jsVar7 = (js) childAt6.getLayoutParams();
                    float f10 = f9 + jsVar7.weight;
                    if (mode3 == 1073741824) {
                        if (jsVar7.width == 0 && jsVar7.weight > 0.0f) {
                            int i94 = i88;
                            this.e += jsVar7.leftMargin + jsVar7.rightMargin;
                            if (z23) {
                                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                                childAt6.measure(makeMeasureSpec2, makeMeasureSpec2);
                                jsVar = jsVar7;
                                z5 = z23;
                                i30 = i92;
                                i31 = i93;
                                i26 = i94;
                                i33 = 1073741824;
                                z7 = true;
                                z4 = z24;
                                z6 = z26;
                            } else {
                                jsVar = jsVar7;
                                z5 = z23;
                                i30 = i92;
                                i31 = i93;
                                i26 = i94;
                                i33 = 1073741824;
                                z7 = false;
                                z4 = z24;
                                z6 = true;
                            }
                            if (mode4 == i33 && jsVar.height == -1) {
                                z8 = true;
                                z27 = true;
                            } else {
                                z8 = false;
                            }
                            int i95 = jsVar.topMargin + jsVar.bottomMargin;
                            measuredHeight = childAt6.getMeasuredHeight() + i95;
                            boolean z28 = z6;
                            int combineMeasuredStates2 = View.combineMeasuredStates(i91, childAt6.getMeasuredState());
                            if (z7 && (baseline2 = childAt6.getBaseline()) != -1) {
                                if (jsVar.gravity >= 0) {
                                    i34 = this.f;
                                } else {
                                    i34 = jsVar.gravity;
                                }
                                int i96 = (i34 & 112) >> 5;
                                iArr[i96] = Math.max(iArr[i96], baseline2);
                                iArr2[i96] = Math.max(iArr2[i96], measuredHeight - baseline2);
                            }
                            int max5 = Math.max(i31, measuredHeight);
                            if (!z25 && jsVar.height == -1) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (true == z8) {
                                measuredHeight = i95;
                            }
                            if (jsVar.weight > 0.0f) {
                                i89 = Math.max(i89, measuredHeight);
                                i86 = i30;
                            } else {
                                i86 = Math.max(i30, measuredHeight);
                            }
                            i91 = combineMeasuredStates2;
                            i87 = max5;
                            z25 = z9;
                            f9 = f10;
                            z26 = z28;
                            i88 = i26 + 1;
                            z24 = z4;
                            z23 = z5;
                        } else {
                            i27 = i88;
                            i28 = 1073741824;
                        }
                    } else {
                        i27 = i88;
                        i28 = mode3;
                    }
                    if (jsVar7.width == 0) {
                        f3 = 0.0f;
                        if (jsVar7.weight > 0.0f) {
                            c3 = 65534;
                            jsVar7.width = -2;
                            c4 = 0;
                            if (f10 != f3) {
                                i29 = this.e;
                            } else {
                                i29 = 0;
                            }
                            i30 = i92;
                            i31 = i93;
                            i32 = i28;
                            i26 = i27;
                            int i97 = i29;
                            z4 = z24;
                            z5 = z23;
                            measureChildWithMargins(childAt6, i, i97, i2, 0);
                            if (c4 == 0) {
                                jsVar = jsVar7;
                                jsVar.width = 0;
                            } else {
                                jsVar = jsVar7;
                            }
                            int measuredWidth3 = childAt6.getMeasuredWidth();
                            if (i32 != 1073741824) {
                                this.e += jsVar.leftMargin + measuredWidth3 + jsVar.rightMargin;
                            } else {
                                int i98 = this.e;
                                this.e = Math.max(i98, i98 + measuredWidth3 + jsVar.leftMargin + jsVar.rightMargin);
                            }
                            if (!z4) {
                                i90 = Math.max(measuredWidth3, i90);
                            }
                            z6 = z26;
                            z7 = z5;
                            i33 = 1073741824;
                            if (mode4 == i33) {
                            }
                            z8 = false;
                            int i952 = jsVar.topMargin + jsVar.bottomMargin;
                            measuredHeight = childAt6.getMeasuredHeight() + i952;
                            boolean z282 = z6;
                            int combineMeasuredStates22 = View.combineMeasuredStates(i91, childAt6.getMeasuredState());
                            if (z7) {
                                if (jsVar.gravity >= 0) {
                                }
                                int i962 = (i34 & 112) >> 5;
                                iArr[i962] = Math.max(iArr[i962], baseline2);
                                iArr2[i962] = Math.max(iArr2[i962], measuredHeight - baseline2);
                            }
                            int max52 = Math.max(i31, measuredHeight);
                            if (!z25) {
                            }
                            z9 = false;
                            if (true == z8) {
                            }
                            if (jsVar.weight > 0.0f) {
                            }
                            i91 = combineMeasuredStates22;
                            i87 = max52;
                            z25 = z9;
                            f9 = f10;
                            z26 = z282;
                            i88 = i26 + 1;
                            z24 = z4;
                            z23 = z5;
                        } else {
                            c3 = 65534;
                        }
                    } else {
                        c3 = 65534;
                        f3 = 0.0f;
                    }
                    c4 = 0;
                    if (f10 != f3) {
                    }
                    i30 = i92;
                    i31 = i93;
                    i32 = i28;
                    i26 = i27;
                    int i972 = i29;
                    z4 = z24;
                    z5 = z23;
                    measureChildWithMargins(childAt6, i, i972, i2, 0);
                    if (c4 == 0) {
                    }
                    int measuredWidth32 = childAt6.getMeasuredWidth();
                    if (i32 != 1073741824) {
                    }
                    if (!z4) {
                    }
                    z6 = z26;
                    z7 = z5;
                    i33 = 1073741824;
                    if (mode4 == i33) {
                    }
                    z8 = false;
                    int i9522 = jsVar.topMargin + jsVar.bottomMargin;
                    measuredHeight = childAt6.getMeasuredHeight() + i9522;
                    boolean z2822 = z6;
                    int combineMeasuredStates222 = View.combineMeasuredStates(i91, childAt6.getMeasuredState());
                    if (z7) {
                    }
                    int max522 = Math.max(i31, measuredHeight);
                    if (!z25) {
                    }
                    z9 = false;
                    if (true == z8) {
                    }
                    if (jsVar.weight > 0.0f) {
                    }
                    i91 = combineMeasuredStates222;
                    i87 = max522;
                    z25 = z9;
                    f9 = f10;
                    z26 = z2822;
                    i88 = i26 + 1;
                    z24 = z4;
                    z23 = z5;
                } else {
                    z4 = z24;
                    z5 = z23;
                    i86 = i92;
                    i23 = i93;
                    i24 = i90;
                    i25 = i91;
                    i26 = i88;
                }
            }
            i90 = i24;
            i91 = i25;
            i87 = i23;
            i88 = i26 + 1;
            z24 = z4;
            z23 = z5;
        }
        boolean z29 = z24;
        boolean z30 = z23;
        int i99 = i91;
        int i100 = i87;
        int i101 = i90;
        if (this.e > 0 && r(childCount2)) {
            this.e += this.h;
        }
        int i102 = iArr[1];
        if (i102 == -1) {
            if (iArr[0] == -1 && iArr[2] == -1) {
                c = 3;
                if (iArr[3] == -1) {
                    i3 = i99;
                    max = i100;
                    i4 = mode4;
                    if (!z29) {
                        if (mode3 != Integer.MIN_VALUE) {
                            if (mode3 == 0) {
                                i22 = 0;
                                i21 = 0;
                                mode3 = 0;
                            } else {
                                i5 = mode3;
                                z = true;
                            }
                        } else {
                            i21 = mode3;
                            i22 = 0;
                        }
                        this.e = i22;
                        for (int i103 = 0; i103 < childCount2; i103++) {
                            View childAt7 = getChildAt(i103);
                            if (childAt7 != null && childAt7.getVisibility() != 8) {
                                js jsVar8 = (js) childAt7.getLayoutParams();
                                int i104 = this.e;
                                this.e = Math.max(i104, i104 + i101 + jsVar8.leftMargin + jsVar8.rightMargin);
                            }
                        }
                        i5 = mode3;
                        mode3 = i21;
                        z = true;
                    } else {
                        i5 = mode3;
                        z = false;
                    }
                    int paddingLeft = this.e + getPaddingLeft() + getPaddingRight();
                    this.e = paddingLeft;
                    int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, 0);
                    int i105 = (16777215 & resolveSizeAndState2) - this.e;
                    if (z26 && (i105 == 0 || f9 <= 0.0f)) {
                        i86 = Math.max(i86, i89);
                        if (z && mode3 != 1073741824) {
                            for (int i106 = 0; i106 < childCount2; i106++) {
                                View childAt8 = getChildAt(i106);
                                if (childAt8 != null && childAt8.getVisibility() != 8 && ((js) childAt8.getLayoutParams()).weight > 0.0f) {
                                    childAt8.measure(View.MeasureSpec.makeMeasureSpec(i101, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt8.getMeasuredHeight(), 1073741824));
                                }
                            }
                        }
                        i7 = i2;
                        i8 = childCount2;
                        i12 = i3;
                        i9 = i4;
                        i11 = 0;
                    } else {
                        f = this.i;
                        if (f > 0.0f) {
                            f9 = f;
                        }
                        iArr[3] = -1;
                        iArr[2] = -1;
                        iArr[1] = -1;
                        iArr[0] = -1;
                        iArr2[3] = -1;
                        iArr2[2] = -1;
                        iArr2[1] = -1;
                        iArr2[0] = -1;
                        this.e = 0;
                        int i107 = i3;
                        int i108 = -1;
                        i6 = 0;
                        while (i6 < childCount2) {
                            View childAt9 = getChildAt(i6);
                            if (childAt9 != null && childAt9.getVisibility() != 8) {
                                js jsVar9 = (js) childAt9.getLayoutParams();
                                float f11 = jsVar9.weight;
                                if (f11 > 0.0f) {
                                    i13 = childCount2;
                                    float f12 = (i105 * f11) / f9;
                                    float f13 = f9 - f11;
                                    int i109 = (int) f12;
                                    int i110 = i105 - i109;
                                    int childMeasureSpec2 = getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + jsVar9.topMargin + jsVar9.bottomMargin, jsVar9.height);
                                    if (jsVar9.width == 0) {
                                        i17 = 1073741824;
                                        if (mode3 == 1073741824) {
                                            if (i109 <= 0) {
                                                i109 = 0;
                                            }
                                            childAt9.measure(View.MeasureSpec.makeMeasureSpec(i109, 1073741824), childMeasureSpec2);
                                            i107 = View.combineMeasuredStates(i107, childAt9.getMeasuredState() & (-16777216));
                                            f9 = f13;
                                            i14 = i110;
                                        }
                                    } else {
                                        i17 = 1073741824;
                                    }
                                    int measuredWidth4 = childAt9.getMeasuredWidth() + i109;
                                    if (measuredWidth4 < 0) {
                                        measuredWidth4 = 0;
                                    }
                                    childAt9.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i17), childMeasureSpec2);
                                    i107 = View.combineMeasuredStates(i107, childAt9.getMeasuredState() & (-16777216));
                                    f9 = f13;
                                    i14 = i110;
                                } else {
                                    i13 = childCount2;
                                    i14 = i105;
                                    i17 = 1073741824;
                                }
                                if (i5 == i17) {
                                    f2 = f9;
                                    this.e += childAt9.getMeasuredWidth() + jsVar9.leftMargin + jsVar9.rightMargin;
                                    i18 = i107;
                                } else {
                                    f2 = f9;
                                    int i111 = this.e;
                                    i18 = i107;
                                    this.e = Math.max(i111, childAt9.getMeasuredWidth() + i111 + jsVar9.leftMargin + jsVar9.rightMargin);
                                }
                                i15 = i4;
                                if (i15 != 1073741824 && jsVar9.height == -1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                i16 = i5;
                                int i112 = jsVar9.topMargin + jsVar9.bottomMargin;
                                int measuredHeight4 = childAt9.getMeasuredHeight() + i112;
                                int max6 = Math.max(i108, measuredHeight4);
                                if (true != z2) {
                                    i112 = measuredHeight4;
                                }
                                i86 = Math.max(i86, i112);
                                if (z25) {
                                    i19 = -1;
                                    if (jsVar9.height == -1) {
                                        z3 = true;
                                        if (z30 && (baseline = childAt9.getBaseline()) != i19) {
                                            if (jsVar9.gravity >= 0) {
                                                i20 = this.f;
                                            } else {
                                                i20 = jsVar9.gravity;
                                            }
                                            int i113 = (i20 & 112) >> 5;
                                            iArr[i113] = Math.max(iArr[i113], baseline);
                                            iArr2[i113] = Math.max(iArr2[i113], measuredHeight4 - baseline);
                                        }
                                        z25 = z3;
                                        i107 = i18;
                                        f9 = f2;
                                        i108 = max6;
                                    }
                                } else {
                                    i19 = -1;
                                }
                                z3 = false;
                                if (z30) {
                                    if (jsVar9.gravity >= 0) {
                                    }
                                    int i1132 = (i20 & 112) >> 5;
                                    iArr[i1132] = Math.max(iArr[i1132], baseline);
                                    iArr2[i1132] = Math.max(iArr2[i1132], measuredHeight4 - baseline);
                                }
                                z25 = z3;
                                i107 = i18;
                                f9 = f2;
                                i108 = max6;
                            } else {
                                i13 = childCount2;
                                i14 = i105;
                                i15 = i4;
                                i16 = i5;
                            }
                            i6++;
                            i105 = i14;
                            childCount2 = i13;
                            i5 = i16;
                            i4 = i15;
                        }
                        i7 = i2;
                        i8 = childCount2;
                        i9 = i4;
                        this.e += getPaddingLeft() + getPaddingRight();
                        i10 = iArr[1];
                        if (i10 != -1) {
                            if (iArr[0] == -1 && iArr[2] == -1) {
                                c2 = 3;
                                if (iArr[3] == -1) {
                                    i12 = i107;
                                    i11 = 0;
                                    max = i108;
                                }
                            } else {
                                c2 = 3;
                            }
                            i10 = -1;
                        } else {
                            c2 = 3;
                        }
                        i11 = 0;
                        i12 = i107;
                        max = Math.max(i108, Math.max(iArr[c2], Math.max(iArr[0], Math.max(i10, iArr[2]))) + Math.max(iArr2[c2], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))));
                    }
                    if (!z25 || i9 == 1073741824) {
                        i86 = max;
                    }
                    setMeasuredDimension((i12 & (-16777216)) | resolveSizeAndState2, View.resolveSizeAndState(Math.max(i86 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i7, i12 << 16));
                    if (!z27) {
                        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                        int i114 = i8;
                        while (i11 < i114) {
                            View childAt10 = getChildAt(i11);
                            if (childAt10.getVisibility() != 8) {
                                js jsVar10 = (js) childAt10.getLayoutParams();
                                if (jsVar10.height == -1) {
                                    int i115 = jsVar10.width;
                                    jsVar10.width = childAt10.getMeasuredWidth();
                                    measureChildWithMargins(childAt10, i, 0, makeMeasureSpec3, 0);
                                    jsVar10.width = i115;
                                }
                            }
                            i11++;
                        }
                        return;
                    }
                    return;
                }
            } else {
                c = 3;
            }
            i102 = -1;
        } else {
            c = 3;
        }
        i3 = i99;
        i4 = mode4;
        max = Math.max(i100, Math.max(iArr[c], Math.max(iArr[0], Math.max(i102, iArr[2]))) + Math.max(iArr2[c], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))));
        if (!z29) {
        }
        int paddingLeft2 = this.e + getPaddingLeft() + getPaddingRight();
        this.e = paddingLeft2;
        int resolveSizeAndState22 = View.resolveSizeAndState(Math.max(paddingLeft2, getSuggestedMinimumWidth()), i, 0);
        int i1052 = (16777215 & resolveSizeAndState22) - this.e;
        if (z26) {
        }
        f = this.i;
        if (f > 0.0f) {
        }
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        this.e = 0;
        int i1072 = i3;
        int i1082 = -1;
        i6 = 0;
        while (i6 < childCount2) {
        }
        i7 = i2;
        i8 = childCount2;
        i9 = i4;
        this.e += getPaddingLeft() + getPaddingRight();
        i10 = iArr[1];
        if (i10 != -1) {
        }
        i11 = 0;
        i12 = i1072;
        max = Math.max(i1082, Math.max(iArr[c2], Math.max(iArr[0], Math.max(i10, iArr[2]))) + Math.max(iArr2[c2], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))));
        if (!z25) {
        }
        i86 = max;
        setMeasuredDimension((i12 & (-16777216)) | resolveSizeAndState22, View.resolveSizeAndState(Math.max(i86 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i7, i12 << 16));
        if (!z27) {
        }
    }

    final void p(Canvas canvas, int i) {
        this.g.setBounds(i, getPaddingTop() + this.o, this.h + i, (getHeight() - getPaddingBottom()) - this.o);
        this.g.draw(canvas);
    }

    public final void q(int i) {
        if (this.d != i) {
            this.d = i;
            requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean r(int i) {
        if (i == 0) {
            if ((this.n & 1) == 0) {
                return false;
            }
            return true;
        } else if (i == getChildCount()) {
            if ((this.n & 4) == 0) {
                return false;
            }
            return true;
        } else if ((this.n & 2) == 0) {
            return false;
        } else {
            do {
                i--;
                if (i < 0) {
                    return false;
                }
            } while (getChildAt(i).getVisibility() == 8);
            return true;
        }
    }

    public final void s() {
        this.a = false;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public jt(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public jt(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = true;
        this.b = -1;
        this.c = 0;
        this.f = 8388659;
        iru t = iru.t(context, attributeSet, ed.n, i, 0);
        int[] iArr = ed.n;
        Object obj = t.a;
        int i2 = wt.a;
        wr.b(this, context, iArr, attributeSet, (TypedArray) obj, i, 0);
        int f = t.f(1, -1);
        if (f >= 0) {
            q(f);
        }
        int f2 = t.f(0, -1);
        if (f2 >= 0 && this.f != f2) {
            f2 = (8388615 & f2) == 0 ? f2 | 8388611 : f2;
            this.f = (f2 & 112) == 0 ? f2 | 48 : f2;
            requestLayout();
        }
        if (!t.p(2, true)) {
            s();
        }
        this.i = ((TypedArray) t.a).getFloat(4, -1.0f);
        this.b = t.f(3, -1);
        this.j = t.p(7, false);
        Drawable k = t.k(5);
        if (k != this.g) {
            this.g = k;
            if (k != null) {
                this.h = k.getIntrinsicWidth();
                this.m = k.getIntrinsicHeight();
            } else {
                this.h = 0;
                this.m = 0;
            }
            setWillNotDraw(k == null);
            requestLayout();
        }
        this.n = t.f(8, 0);
        this.o = t.e(6, 0);
        t.o();
    }
}
