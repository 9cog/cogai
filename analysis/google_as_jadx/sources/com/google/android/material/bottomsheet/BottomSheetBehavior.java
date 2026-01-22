package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.animation.PathInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.as.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* loaded from: classes.dex */
public class BottomSheetBehavior extends ta {
    public WeakReference A;
    public WeakReference B;
    public int C;
    public boolean D;
    final SparseIntArray E;
    private int F;
    private float G;
    private boolean H;
    private int I;
    private int J;
    private ColorStateList K;
    private int L;
    private int M;
    private boolean N;
    private boolean O;
    private boolean P;
    private knr Q;
    private boolean R;
    private final kix S;
    private ValueAnimator T;
    private boolean U;
    private boolean V;
    private boolean W;
    private int X;
    private boolean Y;
    private final float Z;
    public boolean a;
    private int aa;
    private final ArrayList ab;
    private VelocityTracker ac;
    private int ad;
    private Map ae;
    private final yt af;
    public int b;
    public int c;
    public knm d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    int n;
    public int o;
    public int p;
    float q;
    public int r;
    float s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public yu x;
    int y;
    public int z;

    public BottomSheetBehavior() {
        this.F = 0;
        this.a = true;
        this.L = -1;
        this.M = -1;
        this.S = new kix(this);
        this.q = 0.5f;
        this.s = -1.0f;
        this.v = true;
        this.U = true;
        this.w = 4;
        this.Z = 0.1f;
        this.ab = new ArrayList();
        this.ad = -1;
        this.E = new SparseIntArray();
        this.af = new kir(this);
    }

    private final boolean aA() {
        if (this.x == null) {
            return false;
        }
        if (!this.v && this.w != 1) {
            return false;
        }
        return true;
    }

    private static final float aB(float f, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f > 0.0f) {
                return radius / f;
            }
        }
        return 0.0f;
    }

    private static final int aC(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode != 1073741824) {
            if (size != 0) {
                i3 = Math.min(size, i3);
            }
            return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
    }

    private final float ap() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        if (this.d != null && (weakReference = this.A) != null && weakReference.get() != null) {
            View view = (View) this.A.get();
            if (az() && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                return Math.max(aB(this.d.d(), rootWindowInsets.getRoundedCorner(0)), aB(this.d.e(), rootWindowInsets.getRoundedCorner(1)));
            }
            return 0.0f;
        }
        return 0.0f;
    }

    private final int aq() {
        int i;
        int i2;
        int i3;
        if (this.H) {
            i = Math.min(Math.max(this.I, this.z - ((this.y * 9) / 16)), this.aa);
            i2 = this.l;
        } else if (!this.N && !this.f && (i3 = this.e) > 0) {
            return Math.max(this.c, i3 + this.J);
        } else {
            i = this.c;
            i2 = this.l;
        }
        return i + i2;
    }

    private final int ar(int i) {
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    return this.p;
                }
                return this.z;
            }
            return this.r;
        }
        return ae();
    }

    private final void as() {
        int aq = aq();
        if (this.a) {
            this.r = Math.max(this.z - aq, this.o);
        } else {
            this.r = this.z - aq;
        }
    }

    private final void at() {
        this.p = (int) (this.z * (1.0f - this.q));
    }

    private final void au(View view, xp xpVar, int i) {
        wt.f(view, xpVar, null, new kis(this, i));
    }

    private final void av() {
        this.C = -1;
        this.ad = -1;
        VelocityTracker velocityTracker = this.ac;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.ac = null;
        }
    }

    private final void aw() {
        View view;
        WeakReference weakReference = this.A;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            wt.e(view, 524288);
            wt.e(view, 262144);
            wt.e(view, 1048576);
            int i = this.E.get(0, -1);
            if (i != -1) {
                wt.e(view, i);
                this.E.delete(0);
            }
            int i2 = 6;
            if (!this.a && this.w != 6) {
                this.E.put(0, wt.a(view, view.getResources().getString(R.string.bottomsheet_action_expand_halfway), new kis(this, 6)));
            }
            if (this.t && this.w != 5) {
                au(view, xp.f, 5);
            }
            int i3 = this.w;
            if (i3 != 3) {
                if (i3 != 4) {
                    if (i3 == 6) {
                        au(view, xp.e, 4);
                        au(view, xp.d, 3);
                        return;
                    }
                    return;
                }
                if (true == this.a) {
                    i2 = 3;
                }
                au(view, xp.d, i2);
                return;
            }
            if (true == this.a) {
                i2 = 4;
            }
            au(view, xp.e, i2);
        }
    }

    private final void ax(int i, boolean z) {
        boolean z2;
        ValueAnimator valueAnimator;
        if (i != 2) {
            if (this.w == 3 && (this.P || az())) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.R != z2 && this.d != null) {
                this.R = z2;
                float f = 1.0f;
                if (z && (valueAnimator = this.T) != null) {
                    if (valueAnimator.isRunning()) {
                        this.T.reverse();
                        return;
                    }
                    float f2 = this.d.a.k;
                    if (z2) {
                        f = ap();
                    }
                    this.T.setFloatValues(f2, f);
                    this.T.start();
                    return;
                }
                ValueAnimator valueAnimator2 = this.T;
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    this.T.cancel();
                }
                knm knmVar = this.d;
                if (this.R) {
                    f = ap();
                }
                knmVar.n(f);
            }
        }
    }

    private final void ay(boolean z) {
        WeakReference weakReference = this.A;
        if (weakReference != null) {
            ViewParent parent = ((View) weakReference.get()).getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (z) {
                    if (this.ae == null) {
                        this.ae = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    if (childAt != this.A.get() && z) {
                        this.ae.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    }
                }
                if (!z) {
                    this.ae = null;
                }
            }
        }
    }

    private final boolean az() {
        WeakReference weakReference = this.A;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.A.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ta
    public final void a(td tdVar) {
        this.A = null;
        this.x = null;
    }

    public final int ae() {
        int i;
        if (this.a) {
            return this.o;
        }
        int i2 = this.n;
        if (this.O) {
            i = 0;
        } else {
            i = this.m;
        }
        return Math.max(i2, i);
    }

    final View af(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        int i = wt.a;
        if (wn.k(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View af = af(viewGroup.getChildAt(i2));
                if (af != null) {
                    return af;
                }
            }
        }
        return null;
    }

    public final void ag(int i) {
        if (((View) this.A.get()) != null && !this.ab.isEmpty()) {
            int i2 = this.r;
            if (i <= i2 && i2 != ae()) {
                ae();
            }
            for (int i3 = 0; i3 < this.ab.size(); i3++) {
                ((kit) this.ab.get(i3)).a();
            }
        }
    }

    public final void ah(int i) {
        if (i >= 0) {
            this.n = i;
            ax(this.w, true);
            return;
        }
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    }

    public final void ai(int i) {
        if (i == -1) {
            if (!this.H) {
                this.H = true;
            } else {
                return;
            }
        } else if (!this.H && this.c == i) {
            return;
        } else {
            this.H = false;
            this.c = Math.max(0, i);
        }
        ao();
    }

    public final void aj(int i) {
        int i2;
        if (!this.t && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: 5");
            return;
        }
        if (i == 6 && this.a && ar(6) <= this.o) {
            i2 = 3;
        } else {
            i2 = i;
        }
        WeakReference weakReference = this.A;
        if (weakReference != null && weakReference.get() != null) {
            View view = (View) this.A.get();
            kio kioVar = new kio(this, view, i2);
            ViewParent parent = view.getParent();
            if (parent != null && parent.isLayoutRequested() && view.isAttachedToWindow()) {
                view.post(kioVar);
                return;
            } else {
                kioVar.run();
                return;
            }
        }
        ak(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0030, code lost:
        if (r7 == 4) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ak(int i) {
        if (this.w != i) {
            this.w = i;
            int i2 = 4;
            if (i != 4 && i != 3 && i != 6 && this.t && i == 5) {
                i = 5;
            }
            WeakReference weakReference = this.A;
            if (weakReference != null && ((View) weakReference.get()) != null) {
                if (i == 3) {
                    ay(true);
                } else {
                    if (i == 6 || i == 5) {
                        i2 = i;
                    }
                    ay(false);
                    i = i2;
                }
                ax(i, true);
                for (int i3 = 0; i3 < this.ab.size(); i3++) {
                    ((kit) this.ab.get(i3)).b();
                }
                aw();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
        if (r1.i(r3.getLeft(), r0) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void al(View view, int i, boolean z) {
        int ar = ar(i);
        yu yuVar = this.x;
        if (yuVar != null) {
            if (!z) {
                int left = view.getLeft();
                yuVar.d = view;
                yuVar.c = -1;
                if (!yuVar.g(left, ar, 0, 0)) {
                    if (yuVar.a == 0 && yuVar.d != null) {
                        yuVar.d = null;
                    }
                }
                ak(2);
                ax(i, true);
                this.S.a(i);
                return;
            }
        }
        ak(i);
    }

    public final boolean am() {
        if (this.t) {
            return true;
        }
        return false;
    }

    public final boolean an(View view, float f) {
        if (this.u) {
            return true;
        }
        if (view.getTop() < this.r) {
            return false;
        }
        int aq = aq();
        if (Math.abs((view.getTop() + (f * this.Z)) - this.r) / aq > 0.5f) {
            return true;
        }
        return false;
    }

    public final void ao() {
        View view;
        if (this.A != null) {
            as();
            if (this.w == 4 && (view = (View) this.A.get()) != null) {
                view.requestLayout();
            }
        }
    }

    @Override // defpackage.ta
    public final void b() {
        this.A = null;
        this.x = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0030, code lost:
        if (r4.getTop() <= r2.p) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0072, code lost:
        if (java.lang.Math.abs(r3 - r2.o) < java.lang.Math.abs(r3 - r2.r)) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0081, code lost:
        if (r3 < java.lang.Math.abs(r3 - r2.r)) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.r)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ad, code lost:
        if (java.lang.Math.abs(r3 - r2.p) < java.lang.Math.abs(r3 - r2.r)) goto L18;
     */
    @Override // defpackage.ta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        float yVelocity;
        int i2 = 3;
        if (view.getTop() == ae()) {
            ak(3);
            return;
        }
        WeakReference weakReference = this.B;
        if (weakReference != null && view2 == weakReference.get() && this.Y) {
            if (this.X > 0) {
                if (!this.a) {
                }
                al(view, i2, false);
                this.Y = false;
            }
            if (this.t) {
                VelocityTracker velocityTracker = this.ac;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.G);
                    yVelocity = this.ac.getYVelocity(this.C);
                }
                if (an(view, yVelocity)) {
                    i2 = 5;
                    al(view, i2, false);
                    this.Y = false;
                }
            }
            if (this.X == 0) {
                int top = view.getTop();
                if (!this.a) {
                    int i3 = this.p;
                    if (top < i3) {
                    }
                    i2 = 6;
                }
            } else {
                if (!this.a) {
                    int top2 = view.getTop();
                }
                i2 = 4;
            }
            al(view, i2, false);
            this.Y = false;
        }
    }

    @Override // defpackage.ta
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z;
        View view2;
        int i;
        yu yuVar;
        if (view.isShown() && this.v) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                av();
                actionMasked = 0;
            }
            if (this.ac == null) {
                this.ac = VelocityTracker.obtain();
            }
            this.ac.addMovement(motionEvent);
            View view3 = null;
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.D = false;
                    this.C = -1;
                    if (this.W) {
                        this.W = false;
                        return false;
                    }
                }
            } else {
                int x = (int) motionEvent.getX();
                this.ad = (int) motionEvent.getY();
                if (this.w != 2) {
                    WeakReference weakReference = this.B;
                    if (weakReference != null) {
                        view2 = (View) weakReference.get();
                    } else {
                        view2 = null;
                    }
                    if (view2 != null && coordinatorLayout.k(view2, x, this.ad)) {
                        this.C = motionEvent.getPointerId(motionEvent.getActionIndex());
                        this.D = true;
                    }
                }
                if (this.C == -1 && !coordinatorLayout.k(view, x, this.ad)) {
                    z = true;
                } else {
                    z = false;
                }
                this.W = z;
            }
            if (!this.W && (yuVar = this.x) != null && yuVar.j(motionEvent)) {
                return true;
            }
            WeakReference weakReference2 = this.B;
            if (weakReference2 != null) {
                view3 = (View) weakReference2.get();
            }
            if (actionMasked == 2 && view3 != null && !this.W && this.w != 1 && !coordinatorLayout.k(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) && this.x != null && (i = this.ad) != -1) {
                if (Math.abs(i - motionEvent.getY()) > this.x.b) {
                    return true;
                }
            }
            return false;
        }
        this.W = true;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f5  */
    @Override // defpackage.ta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(CoordinatorLayout coordinatorLayout, View view, int i) {
        boolean z;
        knm knmVar;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.A == null) {
            this.I = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            if (!this.N && !this.H) {
                z = true;
            } else {
                z = false;
            }
            if (!this.f && !this.g && !this.h && !this.i && !this.j && !this.k) {
                if (z) {
                    z = true;
                }
                xb xbVar = new xb(view);
                int i2 = wt.a;
                view.setWindowInsetsAnimationCallback(new xc(xbVar));
                this.A = new WeakReference(view);
                new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);
                Context context = view.getContext();
                knj.n(context, R.attr.motionDurationMedium2, 300);
                knj.n(context, R.attr.motionDurationShort3, 150);
                knj.n(context, R.attr.motionDurationShort2, 100);
                Resources resources = view.getResources();
                resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
                resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
                knmVar = this.d;
                if (knmVar == null) {
                    view.setBackground(knmVar);
                    knm knmVar2 = this.d;
                    float f = this.s;
                    if (f == -1.0f) {
                        f = wn.a(view);
                    }
                    knmVar2.l(f);
                } else {
                    ColorStateList colorStateList = this.K;
                    if (colorStateList != null) {
                        wn.f(view, colorStateList);
                    }
                }
                aw();
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
            }
            kld kldVar = new kld(new kiq(this, z), new klf(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom()));
            int i3 = wt.a;
            wn.i(view, kldVar);
            if (view.isAttachedToWindow()) {
                wl.i(view);
            } else {
                view.addOnAttachStateChangeListener(new kle());
            }
            xb xbVar2 = new xb(view);
            int i22 = wt.a;
            view.setWindowInsetsAnimationCallback(new xc(xbVar2));
            this.A = new WeakReference(view);
            new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);
            Context context2 = view.getContext();
            knj.n(context2, R.attr.motionDurationMedium2, 300);
            knj.n(context2, R.attr.motionDurationShort3, 150);
            knj.n(context2, R.attr.motionDurationShort2, 100);
            Resources resources2 = view.getResources();
            resources2.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
            resources2.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
            knmVar = this.d;
            if (knmVar == null) {
            }
            aw();
            if (view.getImportantForAccessibility() == 0) {
            }
        }
        if (this.x == null) {
            this.x = yu.b(coordinatorLayout, this.af);
        }
        int top = view.getTop();
        coordinatorLayout.j(view, i);
        this.y = coordinatorLayout.getWidth();
        this.z = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.aa = height;
        int i4 = this.z;
        int i5 = i4 - height;
        int i6 = this.m;
        if (i5 < i6) {
            if (this.O) {
                int i7 = this.M;
                if (i7 == -1) {
                    height = i4;
                } else {
                    height = Math.min(i4, i7);
                }
                this.aa = height;
            } else {
                int i8 = i4 - i6;
                int i9 = this.M;
                if (i9 != -1) {
                    height = Math.min(i8, i9);
                } else {
                    height = i8;
                }
                this.aa = height;
            }
        }
        this.o = Math.max(0, this.z - height);
        at();
        as();
        int i10 = this.w;
        if (i10 == 3) {
            int ae = ae();
            int i11 = wt.a;
            view.offsetTopAndBottom(ae);
        } else if (i10 == 6) {
            int i12 = this.p;
            int i13 = wt.a;
            view.offsetTopAndBottom(i12);
        } else if (this.t && i10 == 5) {
            int i14 = this.z;
            int i15 = wt.a;
            view.offsetTopAndBottom(i14);
        } else if (i10 == 4) {
            int i16 = this.r;
            int i17 = wt.a;
            view.offsetTopAndBottom(i16);
        } else if (i10 == 1 || i10 == 2) {
            int top2 = top - view.getTop();
            int i18 = wt.a;
            view.offsetTopAndBottom(top2);
        }
        ax(this.w, false);
        this.B = new WeakReference(af(view));
        for (int i19 = 0; i19 < this.ab.size(); i19++) {
            kit kitVar = (kit) this.ab.get(i19);
        }
        return true;
    }

    @Override // defpackage.ta
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.w == 1 && actionMasked == 0) {
            return true;
        }
        if (aA()) {
            this.x.e(motionEvent);
        }
        if (actionMasked == 0) {
            av();
        }
        if (this.ac == null) {
            this.ac = VelocityTracker.obtain();
        }
        this.ac.addMovement(motionEvent);
        if (aA() && actionMasked == 2 && !this.W) {
            float abs = Math.abs(this.ad - motionEvent.getY());
            yu yuVar = this.x;
            if (abs > yuVar.b) {
                yuVar.d(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        if (this.W) {
            return false;
        }
        return true;
    }

    @Override // defpackage.ta
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(aC(i, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.L, marginLayoutParams.width), aC(i3, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.M, marginLayoutParams.height));
        return true;
    }

    @Override // defpackage.ta
    public final boolean l(View view) {
        WeakReference weakReference = this.B;
        if (weakReference == null || view != weakReference.get() || this.w == 3 || this.V) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0064, code lost:
        if (r2 == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006a, code lost:
        if (r2 == false) goto L35;
     */
    @Override // defpackage.ta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int[] iArr, int i2) {
        View view3;
        if (i2 != 1) {
            WeakReference weakReference = this.B;
            if (weakReference != null) {
                view3 = (View) weakReference.get();
            } else {
                view3 = null;
            }
            if (view2 == view3) {
                int top = view.getTop();
                int i3 = top - i;
                if (i > 0) {
                    if (this.Y || this.U || view2 != view3 || !view2.canScrollVertically(1)) {
                        if (i3 < ae()) {
                            int ae = top - ae();
                            iArr[1] = ae;
                            int i4 = wt.a;
                            view.offsetTopAndBottom(-ae);
                            ak(3);
                        } else if (this.v) {
                            iArr[1] = i;
                            int i5 = wt.a;
                            view.offsetTopAndBottom(-i);
                            ak(1);
                        } else {
                            return;
                        }
                        ag(view.getTop());
                        this.X = i;
                        this.Y = true;
                        this.V = false;
                    }
                    this.V = true;
                    return;
                }
                if (i < 0) {
                    boolean canScrollVertically = view2.canScrollVertically(-1);
                    if (this.Y || this.U || view2 != view3) {
                    }
                    int i6 = this.r;
                    if (i3 > i6 && !am()) {
                        int i7 = top - i6;
                        iArr[1] = i7;
                        int i8 = wt.a;
                        view.offsetTopAndBottom(-i7);
                        ak(4);
                    } else if (this.v) {
                        iArr[1] = i;
                        int i9 = wt.a;
                        view.offsetTopAndBottom(-i);
                        ak(1);
                    } else {
                        return;
                    }
                }
                ag(view.getTop());
                this.X = i;
                this.Y = true;
                this.V = false;
            }
        }
    }

    @Override // defpackage.ta
    public final void o(View view, Parcelable parcelable) {
        kiv kivVar = (kiv) parcelable;
        int i = this.F;
        int i2 = 4;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.c = kivVar.b;
            }
            if (i == -1 || (i & 2) == 2) {
                this.a = kivVar.e;
            }
            if (i == -1 || (i & 4) == 4) {
                this.t = kivVar.f;
            }
            if (i == -1 || (i & 8) == 8) {
                this.u = kivVar.g;
            }
        }
        int i3 = kivVar.a;
        if (i3 != 1 && i3 != 2) {
            i2 = i3;
        }
        this.w = i2;
    }

    @Override // defpackage.ta
    public final Parcelable p(View view) {
        return new kiv(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // defpackage.ta
    public final boolean q(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        this.X = 0;
        this.Y = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = 0;
        this.a = true;
        this.L = -1;
        this.M = -1;
        this.S = new kix(this);
        this.q = 0.5f;
        this.s = -1.0f;
        this.v = true;
        this.U = true;
        this.w = 4;
        this.Z = 0.1f;
        this.ab = new ArrayList();
        this.ad = -1;
        this.E = new SparseIntArray();
        this.af = new kir(this);
        this.J = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kiy.a);
        int i = 3;
        if (obtainStyledAttributes.hasValue(3)) {
            this.K = knj.l(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(22)) {
            this.Q = new knr(knr.c(context, attributeSet, R.attr.bottomSheetStyle, 2132018977));
        }
        if (this.Q != null) {
            knm knmVar = new knm(this.Q);
            this.d = knmVar;
            knmVar.j(context);
            ColorStateList colorStateList = this.K;
            if (colorStateList != null) {
                this.d.m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(16842801, typedValue, true);
                this.d.setTint(typedValue.data);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(ap(), 1.0f);
        this.T = ofFloat;
        ofFloat.setDuration(500L);
        this.T.addUpdateListener(new kip(this));
        this.s = obtainStyledAttributes.getDimension(2, -1.0f);
        if (obtainStyledAttributes.hasValue(0)) {
            this.L = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            this.M = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(10);
        if (peekValue != null && peekValue.data == -1) {
            ai(peekValue.data);
        } else {
            ai(obtainStyledAttributes.getDimensionPixelSize(10, -1));
        }
        boolean z = obtainStyledAttributes.getBoolean(9, false);
        if (this.t != z) {
            this.t = z;
            if (!z && this.w == 5) {
                aj(4);
            }
            aw();
        }
        this.N = obtainStyledAttributes.getBoolean(14, false);
        boolean z2 = obtainStyledAttributes.getBoolean(7, true);
        if (this.a != z2) {
            this.a = z2;
            if (this.A != null) {
                as();
            }
            ak((this.a && this.w == 6) ? i : this.w);
            ax(this.w, true);
            aw();
        }
        this.u = obtainStyledAttributes.getBoolean(13, false);
        this.v = obtainStyledAttributes.getBoolean(4, true);
        this.U = obtainStyledAttributes.getBoolean(5, true);
        this.F = obtainStyledAttributes.getInt(11, 0);
        float f = obtainStyledAttributes.getFloat(8, 0.5f);
        if (f > 0.0f && f < 1.0f) {
            this.q = f;
            if (this.A != null) {
                at();
            }
            TypedValue peekValue2 = obtainStyledAttributes.peekValue(6);
            if (peekValue2 != null && peekValue2.type == 16) {
                ah(peekValue2.data);
            } else {
                ah(obtainStyledAttributes.getDimensionPixelOffset(6, 0));
            }
            this.b = obtainStyledAttributes.getInt(12, 500);
            this.f = obtainStyledAttributes.getBoolean(18, false);
            this.g = obtainStyledAttributes.getBoolean(19, false);
            this.h = obtainStyledAttributes.getBoolean(20, false);
            this.O = obtainStyledAttributes.getBoolean(21, true);
            this.i = obtainStyledAttributes.getBoolean(15, false);
            this.j = obtainStyledAttributes.getBoolean(16, false);
            this.k = obtainStyledAttributes.getBoolean(17, false);
            this.P = obtainStyledAttributes.getBoolean(24, true);
            obtainStyledAttributes.recycle();
            this.G = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    @Override // defpackage.ta
    public final void n(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
    }
}
