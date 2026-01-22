package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.z2;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* renamed from: e  reason: collision with root package name */
    protected final C0011a f1032e;

    /* renamed from: f  reason: collision with root package name */
    protected final Context f1033f;

    /* renamed from: g  reason: collision with root package name */
    protected ActionMenuView f1034g;

    /* renamed from: h  reason: collision with root package name */
    protected c f1035h;

    /* renamed from: i  reason: collision with root package name */
    protected int f1036i;

    /* renamed from: j  reason: collision with root package name */
    protected androidx.core.view.y2 f1037j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f1038k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f1039l;

    /* renamed from: androidx.appcompat.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    protected class C0011a implements z2 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f1040a = false;

        /* renamed from: b  reason: collision with root package name */
        int f1041b;

        protected C0011a() {
        }

        @Override // androidx.core.view.z2
        public void a(View view) {
            this.f1040a = true;
        }

        @Override // androidx.core.view.z2
        public void b(View view) {
            if (this.f1040a) {
                return;
            }
            a aVar = a.this;
            aVar.f1037j = null;
            a.super.setVisibility(this.f1041b);
        }

        @Override // androidx.core.view.z2
        public void c(View view) {
            a.super.setVisibility(0);
            this.f1040a = false;
        }

        public C0011a d(androidx.core.view.y2 y2Var, int i10) {
            a.this.f1037j = y2Var;
            this.f1041b = i10;
            return this;
        }
    }

    a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1032e = new C0011a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(h.a.f9115a, typedValue, true) || typedValue.resourceId == 0) {
            this.f1033f = context;
        } else {
            this.f1033f = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int d(int i10, int i11, boolean z9) {
        return z9 ? i10 - i11 : i10 + i11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int c(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int e(View view, int i10, int i11, int i12, boolean z9) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z9) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z9 ? -measuredWidth : measuredWidth;
    }

    public androidx.core.view.y2 f(int i10, long j10) {
        androidx.core.view.y2 b10;
        androidx.core.view.y2 y2Var = this.f1037j;
        if (y2Var != null) {
            y2Var.c();
        }
        if (i10 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            b10 = androidx.core.view.v0.e(this).b(1.0f);
        } else {
            b10 = androidx.core.view.v0.e(this).b(0.0f);
        }
        b10.f(j10);
        b10.h(this.f1032e.d(b10, i10));
        return b10;
    }

    public int getAnimatedVisibility() {
        return this.f1037j != null ? this.f1032e.f1041b : getVisibility();
    }

    public int getContentHeight() {
        return this.f1036i;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, h.j.f9254a, h.a.f9117c, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(h.j.f9299j, 0));
        obtainStyledAttributes.recycle();
        c cVar = this.f1035h;
        if (cVar != null) {
            cVar.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1039l = false;
        }
        if (!this.f1039l) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1039l = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1039l = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1038k = false;
        }
        if (!this.f1038k) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1038k = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1038k = false;
        }
        return true;
    }

    public void setContentHeight(int i10) {
        this.f1036i = i10;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            androidx.core.view.y2 y2Var = this.f1037j;
            if (y2Var != null) {
                y2Var.c();
            }
            super.setVisibility(i10);
        }
    }
}
