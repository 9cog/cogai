package io.flutter.plugin.platform;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import io.flutter.plugin.platform.SingleViewPresentation;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i0 {

    /* renamed from: i  reason: collision with root package name */
    private static VirtualDisplay.Callback f10190i = new a();

    /* renamed from: a  reason: collision with root package name */
    SingleViewPresentation f10191a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f10192b;

    /* renamed from: c  reason: collision with root package name */
    private final io.flutter.plugin.platform.a f10193c;

    /* renamed from: d  reason: collision with root package name */
    private final int f10194d;

    /* renamed from: e  reason: collision with root package name */
    private final int f10195e;

    /* renamed from: f  reason: collision with root package name */
    private final p f10196f;

    /* renamed from: g  reason: collision with root package name */
    private final View.OnFocusChangeListener f10197g;

    /* renamed from: h  reason: collision with root package name */
    private VirtualDisplay f10198h;

    /* loaded from: classes.dex */
    class a extends VirtualDisplay.Callback {
        a() {
        }

        @Override // android.hardware.display.VirtualDisplay.Callback
        public void onPaused() {
        }

        @Override // android.hardware.display.VirtualDisplay.Callback
        public void onResumed() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements View.OnAttachStateChangeListener {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View f10199e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Runnable f10200f;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                bVar.f10199e.postDelayed(bVar.f10200f, 128L);
            }
        }

        b(View view, Runnable runnable) {
            this.f10199e = view;
            this.f10200f = runnable;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c.a(this.f10199e, new a());
            this.f10199e.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* loaded from: classes.dex */
    static class c implements ViewTreeObserver.OnDrawListener {

        /* renamed from: e  reason: collision with root package name */
        final View f10203e;

        /* renamed from: f  reason: collision with root package name */
        Runnable f10204f;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f10203e.getViewTreeObserver().removeOnDrawListener(c.this);
            }
        }

        c(View view, Runnable runnable) {
            this.f10203e = view;
            this.f10204f = runnable;
        }

        static void a(View view, Runnable runnable) {
            view.getViewTreeObserver().addOnDrawListener(new c(view, runnable));
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.f10204f;
            if (runnable == null) {
                return;
            }
            runnable.run();
            this.f10204f = null;
            this.f10203e.post(new a());
        }
    }

    private i0(Context context, io.flutter.plugin.platform.a aVar, VirtualDisplay virtualDisplay, k kVar, p pVar, View.OnFocusChangeListener onFocusChangeListener, int i10, Object obj) {
        this.f10192b = context;
        this.f10193c = aVar;
        this.f10196f = pVar;
        this.f10197g = onFocusChangeListener;
        this.f10195e = i10;
        this.f10198h = virtualDisplay;
        this.f10194d = context.getResources().getDisplayMetrics().densityDpi;
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(context, this.f10198h.getDisplay(), kVar, aVar, i10, onFocusChangeListener);
        this.f10191a = singleViewPresentation;
        singleViewPresentation.show();
    }

    public static i0 b(Context context, io.flutter.plugin.platform.a aVar, k kVar, p pVar, int i10, int i11, int i12, Object obj, View.OnFocusChangeListener onFocusChangeListener) {
        if (i10 == 0 || i11 == 0) {
            return null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        pVar.a(i10, i11);
        VirtualDisplay createVirtualDisplay = ((DisplayManager) context.getSystemService("display")).createVirtualDisplay("flutter-vd#" + i12, i10, i11, displayMetrics.densityDpi, pVar.getSurface(), 0, f10190i, null);
        if (createVirtualDisplay == null) {
            return null;
        }
        return new i0(context, aVar, createVirtualDisplay, kVar, pVar, onFocusChangeListener, i12, obj);
    }

    @TargetApi(31)
    private void l(View view, int i10, int i11, Runnable runnable) {
        this.f10196f.a(i10, i11);
        this.f10198h.resize(i10, i11, this.f10194d);
        this.f10198h.setSurface(this.f10196f.getSurface());
        view.postDelayed(runnable, 0L);
    }

    public void a() {
        this.f10198h.setSurface(null);
    }

    public void c(MotionEvent motionEvent) {
        SingleViewPresentation singleViewPresentation = this.f10191a;
        if (singleViewPresentation == null) {
            return;
        }
        singleViewPresentation.dispatchTouchEvent(motionEvent);
    }

    public void d() {
        this.f10191a.cancel();
        this.f10191a.detachState();
        this.f10198h.release();
        this.f10196f.release();
    }

    public int e() {
        p pVar = this.f10196f;
        if (pVar != null) {
            return pVar.getHeight();
        }
        return 0;
    }

    public int f() {
        p pVar = this.f10196f;
        if (pVar != null) {
            return pVar.getWidth();
        }
        return 0;
    }

    public View g() {
        SingleViewPresentation singleViewPresentation = this.f10191a;
        if (singleViewPresentation == null) {
            return null;
        }
        return singleViewPresentation.getView().getView();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        SingleViewPresentation singleViewPresentation = this.f10191a;
        if (singleViewPresentation == null || singleViewPresentation.getView() == null) {
            return;
        }
        this.f10191a.getView().onInputConnectionLocked();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        SingleViewPresentation singleViewPresentation = this.f10191a;
        if (singleViewPresentation == null || singleViewPresentation.getView() == null) {
            return;
        }
        this.f10191a.getView().onInputConnectionUnlocked();
    }

    public void j() {
        int f10 = f();
        int e10 = e();
        boolean isFocused = g().isFocused();
        SingleViewPresentation.d detachState = this.f10191a.detachState();
        this.f10198h.setSurface(null);
        this.f10198h.release();
        this.f10198h = ((DisplayManager) this.f10192b.getSystemService("display")).createVirtualDisplay("flutter-vd#" + this.f10195e, f10, e10, this.f10194d, this.f10196f.getSurface(), 0, f10190i, null);
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(this.f10192b, this.f10198h.getDisplay(), this.f10193c, detachState, this.f10197g, isFocused);
        singleViewPresentation.show();
        this.f10191a.cancel();
        this.f10191a = singleViewPresentation;
    }

    public void k(int i10, int i11, Runnable runnable) {
        if (i10 == f() && i11 == e()) {
            g().postDelayed(runnable, 0L);
        } else if (Build.VERSION.SDK_INT >= 31) {
            l(g(), i10, i11, runnable);
        } else {
            boolean isFocused = g().isFocused();
            SingleViewPresentation.d detachState = this.f10191a.detachState();
            this.f10198h.setSurface(null);
            this.f10198h.release();
            this.f10196f.a(i10, i11);
            this.f10198h = ((DisplayManager) this.f10192b.getSystemService("display")).createVirtualDisplay("flutter-vd#" + this.f10195e, i10, i11, this.f10194d, this.f10196f.getSurface(), 0, f10190i, null);
            View g10 = g();
            g10.addOnAttachStateChangeListener(new b(g10, runnable));
            SingleViewPresentation singleViewPresentation = new SingleViewPresentation(this.f10192b, this.f10198h.getDisplay(), this.f10193c, detachState, this.f10197g, isFocused);
            singleViewPresentation.show();
            this.f10191a.cancel();
            this.f10191a = singleViewPresentation;
        }
    }
}
