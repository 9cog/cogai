package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import com.google.android.as.R;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.SnackbarContentLayout;
import java.util.List;
/* compiled from: PG */
/* renamed from: kon  reason: default package */
/* loaded from: classes.dex */
public class kon {
    public final int c;
    public final int d;
    public final int e;
    public final TimeInterpolator f;
    public final TimeInterpolator g;
    public final ViewGroup h;
    public final Context i;
    protected final kom j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public final SnackbarContentLayout r;
    private final TimeInterpolator x;
    private final AccessibilityManager z;
    private static final TimeInterpolator t = khf.b;
    private static final TimeInterpolator u = khf.a;
    private static final TimeInterpolator v = khf.d;
    private static final int[] w = {R.attr.snackbarStyle};
    public static final String b = "kon";
    static final Handler a = new Handler(Looper.getMainLooper(), new kog());
    private final Runnable y = new koj(this, 1);
    public final pac s = new pac(this, null);

    /* JADX INFO: Access modifiers changed from: protected */
    public kon(Context context, ViewGroup viewGroup, View view, SnackbarContentLayout snackbarContentLayout) {
        int i;
        if (view != null) {
            if (snackbarContentLayout != null) {
                this.h = viewGroup;
                this.r = snackbarContentLayout;
                this.i = context;
                kla.a(context);
                LayoutInflater from = LayoutInflater.from(context);
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(w);
                int resourceId = obtainStyledAttributes.getResourceId(0, -1);
                obtainStyledAttributes.recycle();
                if (resourceId != -1) {
                    i = R.layout.mtrl_layout_snackbar;
                } else {
                    i = R.layout.design_layout_snackbar;
                }
                kom komVar = (kom) from.inflate(i, viewGroup, false);
                this.j = komVar;
                komVar.a = this;
                float f = komVar.d;
                if (f != 1.0f) {
                    SnackbarContentLayout snackbarContentLayout2 = (SnackbarContentLayout) view;
                    snackbarContentLayout2.b.setTextColor(kjt.i(kjt.g(view, R.attr.colorSurface), snackbarContentLayout2.b.getCurrentTextColor(), f));
                }
                ((SnackbarContentLayout) view).d = komVar.e;
                komVar.addView(view);
                komVar.setAccessibilityLiveRegion(1);
                komVar.setImportantForAccessibility(1);
                komVar.setFitsSystemWindows(true);
                koh kohVar = new koh(this);
                int i2 = wt.a;
                wn.i(komVar, kohVar);
                wt.g(komVar, new koi(this));
                this.z = (AccessibilityManager) context.getSystemService("accessibility");
                this.e = knj.n(context, R.attr.motionDurationLong2, 250);
                this.c = knj.n(context, R.attr.motionDurationLong2, 150);
                this.d = knj.n(context, R.attr.motionDurationMedium1, 75);
                this.x = kjt.l(context, R.attr.motionEasingEmphasizedInterpolator, u);
                this.g = kjt.l(context, R.attr.motionEasingEmphasizedInterpolator, v);
                this.f = kjt.l(context, R.attr.motionEasingEmphasizedInterpolator, t);
                return;
            }
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        throw new IllegalArgumentException("Transient bottom bar must have non-null content");
    }

    public int a() {
        throw null;
    }

    public final int b() {
        kom komVar = this.j;
        int height = komVar.getHeight();
        ViewGroup.LayoutParams layoutParams = komVar.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return height;
    }

    public final ValueAnimator c(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.x);
        ofFloat.addUpdateListener(new kod(this, 1));
        return ofFloat;
    }

    public final void d(int i) {
        kos a2 = kos.a();
        Object obj = a2.a;
        pac pacVar = this.s;
        synchronized (obj) {
            if (a2.g(pacVar)) {
                a2.d(a2.c, i);
            } else if (a2.h(pacVar)) {
                a2.d(a2.d, i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e() {
        kos a2 = kos.a();
        Object obj = a2.a;
        pac pacVar = this.s;
        synchronized (obj) {
            if (a2.g(pacVar)) {
                a2.b(a2.c);
            }
        }
    }

    public final void f() {
        kos a2 = kos.a();
        Object obj = a2.a;
        int a3 = a();
        pac pacVar = this.s;
        synchronized (obj) {
            if (a2.g(pacVar)) {
                kor korVar = a2.c;
                korVar.a = a3;
                a2.b.removeCallbacksAndMessages(korVar);
                a2.b(a2.c);
                return;
            }
            if (a2.h(pacVar)) {
                a2.d.a = a3;
            } else {
                a2.d = new kor(a3, pacVar);
            }
            kor korVar2 = a2.c;
            if (korVar2 != null && a2.d(korVar2, 4)) {
                return;
            }
            a2.c = null;
            a2.c();
        }
    }

    public final void g() {
        int i = wt.a;
        if (wq.a(this.j) == null) {
            wt.h(this.j, this.i.getString(R.string.snackbar_accessibility_pane_title));
        }
        if (i()) {
            this.j.post(new koj(this, 2));
            return;
        }
        if (this.j.getParent() != null) {
            this.j.setVisibility(0);
        }
        e();
    }

    public final void h() {
        ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Log.w(b, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        kom komVar = this.j;
        if (komVar.f == null) {
            Log.w(b, "Unable to update margins because original view margins are not set");
        } else if (komVar.getParent() != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i = this.j.f.bottom + this.l;
            int i2 = this.j.f.left + this.m;
            int i3 = this.j.f.right + this.n;
            int i4 = this.j.f.top;
            if (marginLayoutParams.bottomMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3 && marginLayoutParams.topMargin == i4) {
                if (this.p == this.o) {
                    return;
                }
            } else {
                marginLayoutParams.bottomMargin = i;
                marginLayoutParams.leftMargin = i2;
                marginLayoutParams.rightMargin = i3;
                marginLayoutParams.topMargin = i4;
                this.j.requestLayout();
            }
            if (this.o > 0) {
                ViewGroup.LayoutParams layoutParams2 = this.j.getLayoutParams();
                if ((layoutParams2 instanceof td) && (((td) layoutParams2).a instanceof SwipeDismissBehavior)) {
                    this.j.removeCallbacks(this.y);
                    this.j.post(this.y);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean i() {
        AccessibilityManager accessibilityManager = this.z;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        if (enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void j() {
        kos a2 = kos.a();
        Object obj = a2.a;
        pac pacVar = this.s;
        synchronized (obj) {
            if (a2.g(pacVar)) {
                a2.c = null;
                if (a2.d != null) {
                    a2.c();
                }
            }
        }
        ViewParent parent = this.j.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.j);
        }
    }
}
