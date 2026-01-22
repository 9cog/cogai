package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: e  reason: collision with root package name */
    private boolean f864e;

    /* renamed from: f  reason: collision with root package name */
    private View f865f;

    /* renamed from: g  reason: collision with root package name */
    private View f866g;

    /* renamed from: h  reason: collision with root package name */
    private View f867h;

    /* renamed from: i  reason: collision with root package name */
    Drawable f868i;

    /* renamed from: j  reason: collision with root package name */
    Drawable f869j;

    /* renamed from: k  reason: collision with root package name */
    Drawable f870k;

    /* renamed from: l  reason: collision with root package name */
    boolean f871l;

    /* renamed from: m  reason: collision with root package name */
    boolean f872m;

    /* renamed from: n  reason: collision with root package name */
    private int f873n;

    /* loaded from: classes.dex */
    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        androidx.core.view.v0.v0(this, new b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.j.f9254a);
        this.f868i = obtainStyledAttributes.getDrawable(h.j.f9259b);
        this.f869j = obtainStyledAttributes.getDrawable(h.j.f9269d);
        this.f873n = obtainStyledAttributes.getDimensionPixelSize(h.j.f9299j, -1);
        boolean z9 = true;
        if (getId() == h.f.H) {
            this.f871l = true;
            this.f870k = obtainStyledAttributes.getDrawable(h.j.f9264c);
        }
        obtainStyledAttributes.recycle();
        if (!this.f871l ? this.f868i != null || this.f869j != null : this.f870k != null) {
            z9 = false;
        }
        setWillNotDraw(z9);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f868i;
        if (drawable != null && drawable.isStateful()) {
            this.f868i.setState(getDrawableState());
        }
        Drawable drawable2 = this.f869j;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f869j.setState(getDrawableState());
        }
        Drawable drawable3 = this.f870k;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f870k.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f865f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f868i;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f869j;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f870k;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f866g = findViewById(h.f.f9191a);
        this.f867h = findViewById(h.f.f9196f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f864e || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        Drawable drawable2;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z9, i10, i11, i12, i13);
        View view2 = this.f865f;
        boolean z10 = true;
        boolean z11 = false;
        boolean z12 = (view2 == null || view2.getVisibility() == 8) ? false : true;
        if (view2 != null && view2.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            int i14 = ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin;
            view2.layout(i10, (measuredHeight - view2.getMeasuredHeight()) - i14, i12, measuredHeight - i14);
        }
        if (this.f871l) {
            Drawable drawable3 = this.f870k;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z10 = false;
            }
        } else {
            if (this.f868i != null) {
                if (this.f866g.getVisibility() == 0) {
                    drawable2 = this.f868i;
                    left = this.f866g.getLeft();
                    top = this.f866g.getTop();
                    right = this.f866g.getRight();
                    view = this.f866g;
                } else {
                    View view3 = this.f867h;
                    if (view3 == null || view3.getVisibility() != 0) {
                        this.f868i.setBounds(0, 0, 0, 0);
                        z11 = true;
                    } else {
                        drawable2 = this.f868i;
                        left = this.f867h.getLeft();
                        top = this.f867h.getTop();
                        right = this.f867h.getRight();
                        view = this.f867h;
                    }
                }
                drawable2.setBounds(left, top, right, view.getBottom());
                z11 = true;
            }
            this.f872m = z12;
            if (!z12 || (drawable = this.f869j) == null) {
                z10 = z11;
            } else {
                drawable.setBounds(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            }
        }
        if (z10) {
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i10, int i11) {
        int i12;
        View view;
        int i13;
        if (this.f866g == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i13 = this.f873n) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i13, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f866g == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View view2 = this.f865f;
        if (view2 == null || view2.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (!b(this.f866g)) {
            view = this.f866g;
        } else if (b(this.f867h)) {
            i12 = 0;
            setMeasuredDimension(getMeasuredWidth(), Math.min(i12 + a(this.f865f), mode != Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Integer.MAX_VALUE));
        } else {
            view = this.f867h;
        }
        i12 = a(view);
        setMeasuredDimension(getMeasuredWidth(), Math.min(i12 + a(this.f865f), mode != Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f868i;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f868i);
        }
        this.f868i = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f866g;
            if (view != null) {
                this.f868i.setBounds(view.getLeft(), this.f866g.getTop(), this.f866g.getRight(), this.f866g.getBottom());
            }
        }
        boolean z9 = true;
        if (!this.f871l ? this.f868i != null || this.f869j != null : this.f870k != null) {
            z9 = false;
        }
        setWillNotDraw(z9);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f870k;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f870k);
        }
        this.f870k = drawable;
        boolean z9 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f871l && (drawable2 = this.f870k) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f871l ? !(this.f868i != null || this.f869j != null) : this.f870k == null) {
            z9 = true;
        }
        setWillNotDraw(z9);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f869j;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f869j);
        }
        this.f869j = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f872m && (drawable2 = this.f869j) != null) {
                drawable2.setBounds(this.f865f.getLeft(), this.f865f.getTop(), this.f865f.getRight(), this.f865f.getBottom());
            }
        }
        boolean z9 = true;
        if (!this.f871l ? this.f868i != null || this.f869j != null : this.f870k != null) {
            z9 = false;
        }
        setWillNotDraw(z9);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(d2 d2Var) {
        View view = this.f865f;
        if (view != null) {
            removeView(view);
        }
        this.f865f = d2Var;
        if (d2Var != null) {
            addView(d2Var);
            ViewGroup.LayoutParams layoutParams = d2Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            d2Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z9) {
        this.f864e = z9;
        setDescendantFocusability(z9 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z9 = i10 == 0;
        Drawable drawable = this.f868i;
        if (drawable != null) {
            drawable.setVisible(z9, false);
        }
        Drawable drawable2 = this.f869j;
        if (drawable2 != null) {
            drawable2.setVisible(z9, false);
        }
        Drawable drawable3 = this.f870k;
        if (drawable3 != null) {
            drawable3.setVisible(z9, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f868i && !this.f871l) || (drawable == this.f869j && this.f872m) || ((drawable == this.f870k && this.f871l) || super.verifyDrawable(drawable));
    }
}
