package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.v0;
import d1.c;
import x0.n;
import x0.t;
/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a  reason: collision with root package name */
    d1.c f7117a;

    /* renamed from: b  reason: collision with root package name */
    c f7118b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7119c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f7120d;

    /* renamed from: f  reason: collision with root package name */
    private boolean f7122f;

    /* renamed from: e  reason: collision with root package name */
    private float f7121e = 0.0f;

    /* renamed from: g  reason: collision with root package name */
    int f7123g = 2;

    /* renamed from: h  reason: collision with root package name */
    float f7124h = 0.5f;

    /* renamed from: i  reason: collision with root package name */
    float f7125i = 0.0f;

    /* renamed from: j  reason: collision with root package name */
    float f7126j = 0.5f;

    /* renamed from: k  reason: collision with root package name */
    private final c.AbstractC0108c f7127k = new a();

    /* loaded from: classes.dex */
    class a extends c.AbstractC0108c {

        /* renamed from: a  reason: collision with root package name */
        private int f7128a;

        /* renamed from: b  reason: collision with root package name */
        private int f7129b = -1;

        a() {
        }

        private boolean n(View view, float f10) {
            int i10 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
            if (i10 == 0) {
                return Math.abs(view.getLeft() - this.f7128a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f7124h);
            }
            boolean z9 = v0.D(view) == 1;
            int i11 = SwipeDismissBehavior.this.f7123g;
            if (i11 == 2) {
                return true;
            }
            if (i11 == 0) {
                if (z9) {
                    if (f10 >= 0.0f) {
                        return false;
                    }
                } else if (i10 <= 0) {
                    return false;
                }
                return true;
            } else if (i11 == 1) {
                if (z9) {
                    if (i10 <= 0) {
                        return false;
                    }
                } else if (f10 >= 0.0f) {
                    return false;
                }
                return true;
            } else {
                return false;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
            r5 = r2.f7128a;
            r3 = r3.getWidth() + r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
            if (r5 != false) goto L11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
            if (r5 != false) goto L7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
            r5 = r2.f7128a - r3.getWidth();
            r3 = r2.f7128a;
         */
        @Override // d1.c.AbstractC0108c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int a(View view, int i10, int i11) {
            int width;
            int width2;
            boolean z9 = v0.D(view) == 1;
            int i12 = SwipeDismissBehavior.this.f7123g;
            if (i12 != 0) {
                if (i12 != 1) {
                    width = this.f7128a - view.getWidth();
                    width2 = view.getWidth() + this.f7128a;
                }
            }
            return SwipeDismissBehavior.H(width, i10, width2);
        }

        @Override // d1.c.AbstractC0108c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // d1.c.AbstractC0108c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // d1.c.AbstractC0108c
        public void i(View view, int i10) {
            this.f7129b = i10;
            this.f7128a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f7120d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f7120d = false;
            }
        }

        @Override // d1.c.AbstractC0108c
        public void j(int i10) {
            c cVar = SwipeDismissBehavior.this.f7118b;
            if (cVar != null) {
                cVar.b(i10);
            }
        }

        @Override // d1.c.AbstractC0108c
        public void k(View view, int i10, int i11, int i12, int i13) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f7125i;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f7126j;
            float abs = Math.abs(i10 - this.f7128a);
            if (abs <= width) {
                view.setAlpha(1.0f);
            } else if (abs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.G(0.0f, 1.0f - SwipeDismissBehavior.J(width, width2, abs), 1.0f));
            }
        }

        @Override // d1.c.AbstractC0108c
        public void l(View view, float f10, float f11) {
            int i10;
            boolean z9;
            c cVar;
            this.f7129b = -1;
            int width = view.getWidth();
            if (n(view, f10)) {
                if (f10 >= 0.0f) {
                    int left = view.getLeft();
                    int i11 = this.f7128a;
                    if (left >= i11) {
                        i10 = i11 + width;
                        z9 = true;
                    }
                }
                i10 = this.f7128a - width;
                z9 = true;
            } else {
                i10 = this.f7128a;
                z9 = false;
            }
            if (SwipeDismissBehavior.this.f7117a.F(i10, view.getTop())) {
                v0.j0(view, new d(view, z9));
            } else if (!z9 || (cVar = SwipeDismissBehavior.this.f7118b) == null) {
            } else {
                cVar.a(view);
            }
        }

        @Override // d1.c.AbstractC0108c
        public boolean m(View view, int i10) {
            int i11 = this.f7129b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.F(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements t {
        b() {
        }

        @Override // x0.t
        public boolean a(View view, t.a aVar) {
            boolean z9 = false;
            if (SwipeDismissBehavior.this.F(view)) {
                boolean z10 = v0.D(view) == 1;
                int i10 = SwipeDismissBehavior.this.f7123g;
                if ((i10 == 0 && z10) || (i10 == 1 && !z10)) {
                    z9 = true;
                }
                int width = view.getWidth();
                if (z9) {
                    width = -width;
                }
                v0.b0(view, width);
                view.setAlpha(0.0f);
                c cVar = SwipeDismissBehavior.this.f7118b;
                if (cVar != null) {
                    cVar.a(view);
                }
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(View view);

        void b(int i10);
    }

    /* loaded from: classes.dex */
    private class d implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        private final View f7132e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f7133f;

        d(View view, boolean z9) {
            this.f7132e = view;
            this.f7133f = z9;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            d1.c cVar2 = SwipeDismissBehavior.this.f7117a;
            if (cVar2 != null && cVar2.k(true)) {
                v0.j0(this.f7132e, this);
            } else if (!this.f7133f || (cVar = SwipeDismissBehavior.this.f7118b) == null) {
            } else {
                cVar.a(this.f7132e);
            }
        }
    }

    static float G(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    static int H(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    private void I(ViewGroup viewGroup) {
        if (this.f7117a == null) {
            this.f7117a = this.f7122f ? d1.c.l(viewGroup, this.f7121e, this.f7127k) : d1.c.m(viewGroup, this.f7127k);
        }
    }

    static float J(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    private void O(View view) {
        v0.l0(view, 1048576);
        if (F(view)) {
            v0.n0(view, n.a.f16095y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        if (this.f7117a != null) {
            if (this.f7120d && motionEvent.getActionMasked() == 3) {
                return true;
            }
            this.f7117a.z(motionEvent);
            return true;
        }
        return false;
    }

    public boolean F(View view) {
        return true;
    }

    public void K(float f10) {
        this.f7126j = G(0.0f, f10, 1.0f);
    }

    public void L(c cVar) {
        this.f7118b = cVar;
    }

    public void M(float f10) {
        this.f7125i = G(0.0f, f10, 1.0f);
    }

    public void N(int i10) {
        this.f7123g = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        boolean z9 = this.f7119c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z9 = coordinatorLayout.v(v9, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f7119c = z9;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f7119c = false;
        }
        if (z9) {
            I(coordinatorLayout);
            return !this.f7120d && this.f7117a.G(motionEvent);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        boolean l10 = super.l(coordinatorLayout, v9, i10);
        if (v0.B(v9) == 0) {
            v0.B0(v9, 1);
            O(v9);
        }
        return l10;
    }
}
