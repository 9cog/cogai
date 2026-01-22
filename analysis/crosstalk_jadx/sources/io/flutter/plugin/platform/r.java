package io.flutter.plugin.platform;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
@TargetApi(23)
/* loaded from: classes.dex */
public class r extends FrameLayout {

    /* renamed from: e  reason: collision with root package name */
    private int f10207e;

    /* renamed from: f  reason: collision with root package name */
    private int f10208f;

    /* renamed from: g  reason: collision with root package name */
    private int f10209g;

    /* renamed from: h  reason: collision with root package name */
    private int f10210h;

    /* renamed from: i  reason: collision with root package name */
    private io.flutter.embedding.android.a f10211i;

    /* renamed from: j  reason: collision with root package name */
    private p f10212j;

    /* renamed from: k  reason: collision with root package name */
    private ViewTreeObserver.OnGlobalFocusChangeListener f10213k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements ViewTreeObserver.OnGlobalFocusChangeListener {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View.OnFocusChangeListener f10214e;

        a(View.OnFocusChangeListener onFocusChangeListener) {
            this.f10214e = onFocusChangeListener;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
        public void onGlobalFocusChanged(View view, View view2) {
            View.OnFocusChangeListener onFocusChangeListener = this.f10214e;
            r rVar = r.this;
            onFocusChangeListener.onFocusChange(rVar, m7.h.d(rVar));
        }
    }

    public r(Context context) {
        super(context);
        setWillNotDraw(false);
    }

    public r(Context context, p pVar) {
        this(context);
        this.f10212j = pVar;
    }

    public void a() {
        p pVar = this.f10212j;
        if (pVar != null) {
            pVar.release();
            this.f10212j = null;
        }
    }

    public void b(int i10, int i11) {
        p pVar = this.f10212j;
        if (pVar != null) {
            pVar.a(i10, i11);
        }
    }

    public void c() {
        ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive() || (onGlobalFocusChangeListener = this.f10213k) == null) {
            return;
        }
        this.f10213k = null;
        viewTreeObserver.removeOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void draw(Canvas canvas) {
        Canvas lockHardwareCanvas;
        p pVar = this.f10212j;
        if (pVar == null) {
            super.draw(canvas);
            r6.b.b("PlatformViewWrapper", "Platform view cannot be composed without a RenderTarget.");
            return;
        }
        Surface surface = pVar.getSurface();
        lockHardwareCanvas = surface.lockHardwareCanvas();
        if (lockHardwareCanvas == null) {
            invalidate();
            return;
        }
        try {
            lockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            super.draw(lockHardwareCanvas);
        } finally {
            this.f10212j.scheduleFrame();
            surface.unlockCanvasAndPost(lockHardwareCanvas);
        }
    }

    public ViewTreeObserver.OnGlobalFocusChangeListener getActiveFocusListener() {
        return this.f10213k;
    }

    public int getRenderTargetHeight() {
        p pVar = this.f10212j;
        if (pVar != null) {
            return pVar.getHeight();
        }
        return 0;
    }

    public int getRenderTargetWidth() {
        p pVar = this.f10212j;
        if (pVar != null) {
            return pVar.getWidth();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        invalidate();
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    @SuppressLint({"NewApi"})
    public void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i10;
        float f10;
        if (this.f10211i == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action == 0) {
            int i11 = this.f10209g;
            this.f10207e = i11;
            i10 = this.f10210h;
            this.f10208f = i10;
            f10 = i11;
        } else if (action == 2) {
            matrix.postTranslate(this.f10207e, this.f10208f);
            this.f10207e = this.f10209g;
            this.f10208f = this.f10210h;
            return this.f10211i.l(motionEvent, matrix);
        } else {
            f10 = this.f10209g;
            i10 = this.f10210h;
        }
        matrix.postTranslate(f10, i10);
        return this.f10211i.l(motionEvent, matrix);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getImportantForAccessibility() != 4) {
            return super.requestSendAccessibilityEvent(view, accessibilityEvent);
        }
        return false;
    }

    public void setLayoutParams(FrameLayout.LayoutParams layoutParams) {
        super.setLayoutParams((ViewGroup.LayoutParams) layoutParams);
        this.f10209g = layoutParams.leftMargin;
        this.f10210h = layoutParams.topMargin;
    }

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        c();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && this.f10213k == null) {
            a aVar = new a(onFocusChangeListener);
            this.f10213k = aVar;
            viewTreeObserver.addOnGlobalFocusChangeListener(aVar);
        }
    }

    public void setTouchProcessor(io.flutter.embedding.android.a aVar) {
        this.f10211i = aVar;
    }
}
