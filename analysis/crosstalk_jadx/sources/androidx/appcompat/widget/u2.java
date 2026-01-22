package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class u2 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: o  reason: collision with root package name */
    private static u2 f1382o;

    /* renamed from: p  reason: collision with root package name */
    private static u2 f1383p;

    /* renamed from: e  reason: collision with root package name */
    private final View f1384e;

    /* renamed from: f  reason: collision with root package name */
    private final CharSequence f1385f;

    /* renamed from: g  reason: collision with root package name */
    private final int f1386g;

    /* renamed from: h  reason: collision with root package name */
    private final Runnable f1387h = new Runnable() { // from class: androidx.appcompat.widget.s2
        @Override // java.lang.Runnable
        public final void run() {
            u2.this.e();
        }
    };

    /* renamed from: i  reason: collision with root package name */
    private final Runnable f1388i = new Runnable() { // from class: androidx.appcompat.widget.t2
        @Override // java.lang.Runnable
        public final void run() {
            u2.this.d();
        }
    };

    /* renamed from: j  reason: collision with root package name */
    private int f1389j;

    /* renamed from: k  reason: collision with root package name */
    private int f1390k;

    /* renamed from: l  reason: collision with root package name */
    private v2 f1391l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1392m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f1393n;

    private u2(View view, CharSequence charSequence) {
        this.f1384e = view;
        this.f1385f = charSequence;
        this.f1386g = androidx.core.view.s2.g(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f1384e.removeCallbacks(this.f1387h);
    }

    private void c() {
        this.f1393n = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        i(false);
    }

    private void f() {
        this.f1384e.postDelayed(this.f1387h, ViewConfiguration.getLongPressTimeout());
    }

    private static void g(u2 u2Var) {
        u2 u2Var2 = f1382o;
        if (u2Var2 != null) {
            u2Var2.b();
        }
        f1382o = u2Var;
        if (u2Var != null) {
            u2Var.f();
        }
    }

    public static void h(View view, CharSequence charSequence) {
        u2 u2Var = f1382o;
        if (u2Var != null && u2Var.f1384e == view) {
            g(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new u2(view, charSequence);
            return;
        }
        u2 u2Var2 = f1383p;
        if (u2Var2 != null && u2Var2.f1384e == view) {
            u2Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean j(MotionEvent motionEvent) {
        int x9 = (int) motionEvent.getX();
        int y9 = (int) motionEvent.getY();
        if (this.f1393n || Math.abs(x9 - this.f1389j) > this.f1386g || Math.abs(y9 - this.f1390k) > this.f1386g) {
            this.f1389j = x9;
            this.f1390k = y9;
            this.f1393n = false;
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        if (f1383p == this) {
            f1383p = null;
            v2 v2Var = this.f1391l;
            if (v2Var != null) {
                v2Var.c();
                this.f1391l = null;
                c();
                this.f1384e.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1382o == this) {
            g(null);
        }
        this.f1384e.removeCallbacks(this.f1388i);
    }

    void i(boolean z9) {
        long longPressTimeout;
        if (androidx.core.view.v0.U(this.f1384e)) {
            g(null);
            u2 u2Var = f1383p;
            if (u2Var != null) {
                u2Var.d();
            }
            f1383p = this;
            this.f1392m = z9;
            v2 v2Var = new v2(this.f1384e.getContext());
            this.f1391l = v2Var;
            v2Var.e(this.f1384e, this.f1389j, this.f1390k, this.f1392m, this.f1385f);
            this.f1384e.addOnAttachStateChangeListener(this);
            if (this.f1392m) {
                longPressTimeout = 2500;
            } else {
                longPressTimeout = ((androidx.core.view.v0.N(this.f1384e) & 1) == 1 ? 3000L : 15000L) - ViewConfiguration.getLongPressTimeout();
            }
            this.f1384e.removeCallbacks(this.f1388i);
            this.f1384e.postDelayed(this.f1388i, longPressTimeout);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1391l == null || !this.f1392m) {
            AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1384e.getContext().getSystemService("accessibility");
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                return false;
            }
            int action = motionEvent.getAction();
            if (action != 7) {
                if (action == 10) {
                    c();
                    d();
                }
            } else if (this.f1384e.isEnabled() && this.f1391l == null && j(motionEvent)) {
                g(this);
            }
            return false;
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1389j = view.getWidth() / 2;
        this.f1390k = view.getHeight() / 2;
        i(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }
}
