package d1;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.v0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import d1.b;
import java.util.ArrayList;
import java.util.List;
import l0.h;
import x0.n;
import x0.r;
import x0.s;
/* loaded from: classes.dex */
public abstract class a extends androidx.core.view.a {

    /* renamed from: n  reason: collision with root package name */
    private static final Rect f8291n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o  reason: collision with root package name */
    private static final b.a<n> f8292o = new C0106a();

    /* renamed from: p  reason: collision with root package name */
    private static final b.InterfaceC0107b<h<n>, n> f8293p = new b();

    /* renamed from: h  reason: collision with root package name */
    private final AccessibilityManager f8298h;

    /* renamed from: i  reason: collision with root package name */
    private final View f8299i;

    /* renamed from: j  reason: collision with root package name */
    private c f8300j;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f8294d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    private final Rect f8295e = new Rect();

    /* renamed from: f  reason: collision with root package name */
    private final Rect f8296f = new Rect();

    /* renamed from: g  reason: collision with root package name */
    private final int[] f8297g = new int[2];

    /* renamed from: k  reason: collision with root package name */
    int f8301k = Integer.MIN_VALUE;

    /* renamed from: l  reason: collision with root package name */
    int f8302l = Integer.MIN_VALUE;

    /* renamed from: m  reason: collision with root package name */
    private int f8303m = Integer.MIN_VALUE;

    /* renamed from: d1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0106a implements b.a<n> {
        C0106a() {
        }

        @Override // d1.b.a
        /* renamed from: b */
        public void a(n nVar, Rect rect) {
            nVar.l(rect);
        }
    }

    /* loaded from: classes.dex */
    class b implements b.InterfaceC0107b<h<n>, n> {
        b() {
        }

        @Override // d1.b.InterfaceC0107b
        /* renamed from: c */
        public n a(h<n> hVar, int i10) {
            return hVar.p(i10);
        }

        @Override // d1.b.InterfaceC0107b
        /* renamed from: d */
        public int b(h<n> hVar) {
            return hVar.n();
        }
    }

    /* loaded from: classes.dex */
    private class c extends r {
        c() {
        }

        @Override // x0.r
        public n b(int i10) {
            return n.Z(a.this.H(i10));
        }

        @Override // x0.r
        public n d(int i10) {
            int i11 = i10 == 2 ? a.this.f8301k : a.this.f8302l;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i11);
        }

        @Override // x0.r
        public boolean f(int i10, int i11, Bundle bundle) {
            return a.this.P(i10, i11, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f8299i = view;
        this.f8298h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (v0.B(view) == 0) {
            v0.B0(view, 1);
        }
    }

    private static Rect D(View view, int i10, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i10 == 17) {
            rect.set(width, 0, width, height);
        } else if (i10 == 33) {
            rect.set(0, height, width, height);
        } else if (i10 == 66) {
            rect.set(-1, 0, -1, height);
        } else if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        } else {
            rect.set(0, -1, width, -1);
        }
        return rect;
    }

    private boolean E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f8299i.getWindowVisibility() != 0) {
            return false;
        }
        View view = this.f8299i;
        do {
            ViewParent parent = view.getParent();
            if (!(parent instanceof View)) {
                return parent != null;
            }
            view = (View) parent;
            if (view.getAlpha() <= 0.0f) {
                break;
            }
        } while (view.getVisibility() == 0);
        return false;
    }

    private static int F(int i10) {
        if (i10 != 19) {
            if (i10 != 21) {
                return i10 != 22 ? 130 : 66;
            }
            return 17;
        }
        return 33;
    }

    private boolean G(int i10, Rect rect) {
        Object d10;
        h<n> y9 = y();
        int i11 = this.f8302l;
        n h10 = i11 == Integer.MIN_VALUE ? null : y9.h(i11);
        if (i10 == 1 || i10 == 2) {
            d10 = d1.b.d(y9, f8293p, f8292o, h10, i10, v0.D(this.f8299i) == 1, false);
        } else if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        } else {
            Rect rect2 = new Rect();
            int i12 = this.f8302l;
            if (i12 != Integer.MIN_VALUE) {
                z(i12, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.f8299i, i10, rect2);
            }
            d10 = d1.b.c(y9, f8293p, f8292o, h10, rect2, i10);
        }
        n nVar = (n) d10;
        return T(nVar != null ? y9.k(y9.j(nVar)) : Integer.MIN_VALUE);
    }

    private boolean Q(int i10, int i11, Bundle bundle) {
        return i11 != 1 ? i11 != 2 ? i11 != 64 ? i11 != 128 ? J(i10, i11, bundle) : n(i10) : S(i10) : o(i10) : T(i10);
    }

    private boolean R(int i10, Bundle bundle) {
        return v0.g0(this.f8299i, i10, bundle);
    }

    private boolean S(int i10) {
        int i11;
        if (this.f8298h.isEnabled() && this.f8298h.isTouchExplorationEnabled() && (i11 = this.f8301k) != i10) {
            if (i11 != Integer.MIN_VALUE) {
                n(i11);
            }
            this.f8301k = i10;
            this.f8299i.invalidate();
            U(i10, RecognitionOptions.TEZ_CODE);
            return true;
        }
        return false;
    }

    private void V(int i10) {
        int i11 = this.f8303m;
        if (i11 == i10) {
            return;
        }
        this.f8303m = i10;
        U(i10, RecognitionOptions.ITF);
        U(i11, RecognitionOptions.QR_CODE);
    }

    private boolean n(int i10) {
        if (this.f8301k == i10) {
            this.f8301k = Integer.MIN_VALUE;
            this.f8299i.invalidate();
            U(i10, 65536);
            return true;
        }
        return false;
    }

    private boolean p() {
        int i10 = this.f8302l;
        return i10 != Integer.MIN_VALUE && J(i10, 16, null);
    }

    private AccessibilityEvent q(int i10, int i11) {
        return i10 != -1 ? r(i10, i11) : s(i11);
    }

    private AccessibilityEvent r(int i10, int i11) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i11);
        n H = H(i10);
        obtain.getText().add(H.A());
        obtain.setContentDescription(H.s());
        obtain.setScrollable(H.S());
        obtain.setPassword(H.R());
        obtain.setEnabled(H.L());
        obtain.setChecked(H.I());
        L(i10, obtain);
        if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        obtain.setClassName(H.p());
        s.c(obtain, this.f8299i, i10);
        obtain.setPackageName(this.f8299i.getContext().getPackageName());
        return obtain;
    }

    private AccessibilityEvent s(int i10) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i10);
        this.f8299i.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    private n t(int i10) {
        n X = n.X();
        X.o0(true);
        X.q0(true);
        X.j0("android.view.View");
        Rect rect = f8291n;
        X.f0(rect);
        X.g0(rect);
        X.y0(this.f8299i);
        N(i10, X);
        if (X.A() == null && X.s() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        X.l(this.f8295e);
        if (this.f8295e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int j10 = X.j();
        if ((j10 & 64) == 0) {
            if ((j10 & RecognitionOptions.ITF) == 0) {
                X.w0(this.f8299i.getContext().getPackageName());
                X.D0(this.f8299i, i10);
                if (this.f8301k == i10) {
                    X.d0(true);
                    X.a(RecognitionOptions.ITF);
                } else {
                    X.d0(false);
                    X.a(64);
                }
                boolean z9 = this.f8302l == i10;
                if (z9) {
                    X.a(2);
                } else if (X.M()) {
                    X.a(1);
                }
                X.r0(z9);
                this.f8299i.getLocationOnScreen(this.f8297g);
                X.m(this.f8294d);
                if (this.f8294d.equals(rect)) {
                    X.l(this.f8294d);
                    if (X.f16073b != -1) {
                        n X2 = n.X();
                        for (int i11 = X.f16073b; i11 != -1; i11 = X2.f16073b) {
                            X2.z0(this.f8299i, -1);
                            X2.f0(f8291n);
                            N(i11, X2);
                            X2.l(this.f8295e);
                            Rect rect2 = this.f8294d;
                            Rect rect3 = this.f8295e;
                            rect2.offset(rect3.left, rect3.top);
                        }
                        X2.b0();
                    }
                    this.f8294d.offset(this.f8297g[0] - this.f8299i.getScrollX(), this.f8297g[1] - this.f8299i.getScrollY());
                }
                if (this.f8299i.getLocalVisibleRect(this.f8296f)) {
                    this.f8296f.offset(this.f8297g[0] - this.f8299i.getScrollX(), this.f8297g[1] - this.f8299i.getScrollY());
                    if (this.f8294d.intersect(this.f8296f)) {
                        X.g0(this.f8294d);
                        if (E(this.f8294d)) {
                            X.H0(true);
                        }
                    }
                }
                return X;
            }
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
    }

    private n u() {
        n Y = n.Y(this.f8299i);
        v0.e0(this.f8299i, Y);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (Y.o() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Y.c(this.f8299i, ((Integer) arrayList.get(i10)).intValue());
            }
            return Y;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    private h<n> y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        h<n> hVar = new h<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            hVar.l(arrayList.get(i10).intValue(), t(arrayList.get(i10).intValue()));
        }
        return hVar;
    }

    private void z(int i10, Rect rect) {
        H(i10).l(rect);
    }

    public final int A() {
        return this.f8302l;
    }

    protected abstract int B(float f10, float f11);

    protected abstract void C(List<Integer> list);

    n H(int i10) {
        return i10 == -1 ? u() : t(i10);
    }

    public final void I(boolean z9, int i10, Rect rect) {
        int i11 = this.f8302l;
        if (i11 != Integer.MIN_VALUE) {
            o(i11);
        }
        if (z9) {
            G(i10, rect);
        }
    }

    protected abstract boolean J(int i10, int i11, Bundle bundle);

    protected void K(AccessibilityEvent accessibilityEvent) {
    }

    protected void L(int i10, AccessibilityEvent accessibilityEvent) {
    }

    protected abstract void M(n nVar);

    protected abstract void N(int i10, n nVar);

    protected abstract void O(int i10, boolean z9);

    boolean P(int i10, int i11, Bundle bundle) {
        return i10 != -1 ? Q(i10, i11, bundle) : R(i11, bundle);
    }

    public final boolean T(int i10) {
        int i11;
        if ((this.f8299i.isFocused() || this.f8299i.requestFocus()) && (i11 = this.f8302l) != i10) {
            if (i11 != Integer.MIN_VALUE) {
                o(i11);
            }
            if (i10 == Integer.MIN_VALUE) {
                return false;
            }
            this.f8302l = i10;
            O(i10, true);
            U(i10, 8);
            return true;
        }
        return false;
    }

    public final boolean U(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f8298h.isEnabled() || (parent = this.f8299i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f8299i, q(i10, i11));
    }

    @Override // androidx.core.view.a
    public r b(View view) {
        if (this.f8300j == null) {
            this.f8300j = new c();
        }
        return this.f8300j;
    }

    @Override // androidx.core.view.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        K(accessibilityEvent);
    }

    @Override // androidx.core.view.a
    public void g(View view, n nVar) {
        super.g(view, nVar);
        M(nVar);
    }

    public final boolean o(int i10) {
        if (this.f8302l != i10) {
            return false;
        }
        this.f8302l = Integer.MIN_VALUE;
        O(i10, false);
        U(i10, 8);
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (this.f8298h.isEnabled() && this.f8298h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                int B = B(motionEvent.getX(), motionEvent.getY());
                V(B);
                return B != Integer.MIN_VALUE;
            } else if (action == 10 && this.f8303m != Integer.MIN_VALUE) {
                V(Integer.MIN_VALUE);
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final boolean w(KeyEvent keyEvent) {
        int i10 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return G(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return G(1, null);
                }
                return false;
            }
            if (keyCode != 66) {
                switch (keyCode) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                        if (keyEvent.hasNoModifiers()) {
                            int F = F(keyCode);
                            int repeatCount = keyEvent.getRepeatCount() + 1;
                            boolean z9 = false;
                            while (i10 < repeatCount && G(F, null)) {
                                i10++;
                                z9 = true;
                            }
                            return z9;
                        }
                        return false;
                    case 23:
                        break;
                    default:
                        return false;
                }
            }
            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                p();
                return true;
            }
            return false;
        }
        return false;
    }

    public final int x() {
        return this.f8301k;
    }
}
