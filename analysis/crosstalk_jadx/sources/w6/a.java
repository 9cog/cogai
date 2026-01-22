package w6;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import m7.h;
/* loaded from: classes.dex */
public class a extends FrameLayout {

    /* renamed from: e  reason: collision with root package name */
    private FlutterMutatorsStack f15894e;

    /* renamed from: f  reason: collision with root package name */
    private float f15895f;

    /* renamed from: g  reason: collision with root package name */
    private int f15896g;

    /* renamed from: h  reason: collision with root package name */
    private int f15897h;

    /* renamed from: i  reason: collision with root package name */
    private int f15898i;

    /* renamed from: j  reason: collision with root package name */
    private int f15899j;

    /* renamed from: k  reason: collision with root package name */
    private final io.flutter.embedding.android.a f15900k;

    /* renamed from: l  reason: collision with root package name */
    ViewTreeObserver.OnGlobalFocusChangeListener f15901l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w6.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalFocusChangeListenerC0224a implements ViewTreeObserver.OnGlobalFocusChangeListener {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View.OnFocusChangeListener f15902e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ View f15903f;

        ViewTreeObserver$OnGlobalFocusChangeListenerC0224a(View.OnFocusChangeListener onFocusChangeListener, View view) {
            this.f15902e = onFocusChangeListener;
            this.f15903f = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
        public void onGlobalFocusChanged(View view, View view2) {
            View.OnFocusChangeListener onFocusChangeListener = this.f15902e;
            View view3 = this.f15903f;
            onFocusChangeListener.onFocusChange(view3, h.d(view3));
        }
    }

    public a(Context context, float f10, io.flutter.embedding.android.a aVar) {
        super(context, null);
        this.f15895f = f10;
        this.f15900k = aVar;
    }

    private Matrix getPlatformViewMatrix() {
        Matrix matrix = new Matrix(this.f15894e.getFinalMatrix());
        float f10 = this.f15895f;
        matrix.preScale(1.0f / f10, 1.0f / f10);
        matrix.postTranslate(-this.f15896g, -this.f15897h);
        return matrix;
    }

    public void a(FlutterMutatorsStack flutterMutatorsStack, int i10, int i11, int i12, int i13) {
        this.f15894e = flutterMutatorsStack;
        this.f15896g = i10;
        this.f15897h = i11;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i12, i13);
        layoutParams.leftMargin = i10;
        layoutParams.topMargin = i11;
        setLayoutParams(layoutParams);
        setWillNotDraw(false);
    }

    public void b() {
        ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive() || (onGlobalFocusChangeListener = this.f15901l) == null) {
            return;
        }
        this.f15901l = null;
        viewTreeObserver.removeOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.concat(getPlatformViewMatrix());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.save();
        for (Path path : this.f15894e.getFinalClippingPaths()) {
            Path path2 = new Path(path);
            path2.offset(-this.f15896g, -this.f15897h);
            canvas.clipPath(path2);
        }
        super.draw(canvas);
        canvas.restore();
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
        if (this.f15900k == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action == 0) {
            int i11 = this.f15896g;
            this.f15898i = i11;
            i10 = this.f15897h;
            this.f15899j = i10;
            f10 = i11;
        } else if (action == 2) {
            matrix.postTranslate(this.f15898i, this.f15899j);
            this.f15898i = this.f15896g;
            this.f15899j = this.f15897h;
            return this.f15900k.l(motionEvent, matrix);
        } else {
            f10 = this.f15896g;
            i10 = this.f15897h;
        }
        matrix.postTranslate(f10, i10);
        return this.f15900k.l(motionEvent, matrix);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getImportantForAccessibility() != 4) {
            return super.requestSendAccessibilityEvent(view, accessibilityEvent);
        }
        return false;
    }

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        b();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && this.f15901l == null) {
            ViewTreeObserver$OnGlobalFocusChangeListenerC0224a viewTreeObserver$OnGlobalFocusChangeListenerC0224a = new ViewTreeObserver$OnGlobalFocusChangeListenerC0224a(onFocusChangeListener, this);
            this.f15901l = viewTreeObserver$OnGlobalFocusChangeListenerC0224a;
            viewTreeObserver.addOnGlobalFocusChangeListener(viewTreeObserver$OnGlobalFocusChangeListenerC0224a);
        }
    }
}
