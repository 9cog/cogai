package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.support.v7.widget.ActionBarContainer;
import android.support.v7.widget.ActionBarContextView;
import android.support.v7.widget.ActionBarOverlayLayout;
import android.support.v7.widget.Toolbar;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.google.android.as.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: ec  reason: default package */
/* loaded from: classes.dex */
public final class ec extends ck implements gh {
    private static final Interpolator r = new AccelerateInterpolator();
    private static final Interpolator s = new DecelerateInterpolator();
    Context a;
    ActionBarOverlayLayout b;
    public ActionBarContainer c;
    ActionBarContextView d;
    View e;
    eb f;
    ei g;
    eh h;
    public int i;
    public boolean j;
    public boolean k;
    public eq l;
    boolean m;
    final wz n;
    final wz o;
    public mm p;
    final pac q;
    private Context t;
    private boolean u;
    private boolean v;
    private final ArrayList w;
    private boolean x;
    private boolean y;
    private boolean z;

    public ec(Activity activity, boolean z) {
        new ArrayList();
        this.w = new ArrayList();
        this.i = 0;
        this.j = true;
        this.y = true;
        this.n = new dz(this);
        this.o = new ea(this);
        this.q = new pac(this, null);
        View decorView = activity.getWindow().getDecorView();
        l(decorView);
        if (z) {
            return;
        }
        this.e = decorView.findViewById(16908290);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean j(boolean z, boolean z2) {
        if (z2 || !z) {
            return true;
        }
        return false;
    }

    private final void l(View view) {
        String str;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R.id.decor_content_parent);
        this.b = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.h = this;
            if (actionBarOverlayLayout.getWindowToken() != null) {
                ((ec) actionBarOverlayLayout.h).i = actionBarOverlayLayout.b;
                int i = actionBarOverlayLayout.g;
                if (i != 0) {
                    actionBarOverlayLayout.onWindowSystemUiVisibilityChanged(i);
                    int i2 = wt.a;
                    wl.i(actionBarOverlayLayout);
                }
            }
        }
        View findViewById = view.findViewById(R.id.action_bar);
        if (findViewById instanceof Toolbar) {
            this.p = ((Toolbar) findViewById).y();
            this.d = (ActionBarContextView) view.findViewById(R.id.action_context_bar);
            ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R.id.action_bar_container);
            this.c = actionBarContainer;
            mm mmVar = this.p;
            if (mmVar != null && this.d != null && actionBarContainer != null) {
                this.a = mmVar.a();
                if ((this.p.b & 4) != 0) {
                    this.u = true;
                }
                Context context = this.a;
                int i3 = context.getApplicationInfo().targetSdkVersion;
                a.S(context);
                k();
                TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, ed.a, R.attr.actionBarStyle, 0);
                if (obtainStyledAttributes.getBoolean(14, false)) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.b;
                    if (actionBarOverlayLayout2.d) {
                        this.m = true;
                        actionBarOverlayLayout2.k(true);
                    } else {
                        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    }
                }
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
                if (dimensionPixelSize != 0) {
                    int i4 = wt.a;
                    wn.h(this.c, dimensionPixelSize);
                }
                obtainStyledAttributes.recycle();
                return;
            }
            throw new IllegalStateException(String.valueOf(getClass().getSimpleName()).concat(" can only be used with a compatible window decor layout"));
        }
        StringBuilder sb = new StringBuilder("Can't make a decor toolbar out of ");
        if (findViewById != null) {
            str = findViewById.getClass().getSimpleName();
        } else {
            str = "null";
        }
        sb.append(str);
        throw new IllegalStateException(sb.toString());
    }

    @Override // defpackage.ck
    public final Context a() {
        if (this.t == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.t = new ContextThemeWrapper(this.a, i);
            } else {
                this.t = this.a;
            }
        }
        return this.t;
    }

    @Override // defpackage.ck
    public final void b(boolean z) {
        if (z != this.v) {
            this.v = z;
            int size = this.w.size();
            for (int i = 0; i < size; i++) {
                ((cj) this.w.get(i)).a();
            }
        }
    }

    @Override // defpackage.ck
    public final void c(boolean z) {
        if (!this.u) {
            d(z);
        }
    }

    @Override // defpackage.ck
    public final void d(boolean z) {
        int i;
        if (true != z) {
            i = 0;
        } else {
            i = 4;
        }
        h(i, 4);
    }

    @Override // defpackage.ck
    public final void e(boolean z) {
        eq eqVar;
        this.z = z;
        if (!z && (eqVar = this.l) != null) {
            eqVar.a();
        }
    }

    @Override // defpackage.ck
    public final void f(CharSequence charSequence) {
        this.p.f(charSequence);
    }

    public final void g(boolean z) {
        bdx g;
        bdx bdxVar;
        long j;
        if (z) {
            if (!this.x) {
                this.x = true;
                i(false);
            }
        } else if (this.x) {
            this.x = false;
            i(false);
        }
        if (this.c.isLaidOut()) {
            if (z) {
                g = this.p.g(4, 100L);
                bdxVar = this.d.g(0, 200L);
            } else {
                bdx g2 = this.p.g(0, 200L);
                g = this.d.g(8, 100L);
                bdxVar = g2;
            }
            eq eqVar = new eq();
            eqVar.a.add(g);
            View view = (View) ((WeakReference) g.a).get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) ((WeakReference) bdxVar.a).get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            eqVar.a.add(bdxVar);
            eqVar.b();
        } else if (z) {
            this.p.e(4);
            this.d.setVisibility(0);
        } else {
            this.p.e(0);
            this.d.setVisibility(8);
        }
    }

    public final void h(int i, int i2) {
        mm mmVar = this.p;
        int i3 = mmVar.b;
        if ((i2 & 4) != 0) {
            this.u = true;
        }
        mmVar.b((i & i2) | ((~i2) & i3));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(boolean z) {
        View view;
        int[] iArr;
        View view2;
        ActionBarOverlayLayout actionBarOverlayLayout;
        View view3;
        int[] iArr2;
        if (j(this.k, this.x)) {
            if (!this.y) {
                this.y = true;
                eq eqVar = this.l;
                if (eqVar != null) {
                    eqVar.a();
                }
                this.c.setVisibility(0);
                if (this.i == 0) {
                    if (!this.z) {
                        if (z) {
                            z = true;
                        }
                    }
                    this.c.setTranslationY(0.0f);
                    float f = -this.c.getHeight();
                    if (z) {
                        this.c.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.c.setTranslationY(f);
                    eq eqVar2 = new eq();
                    bdx j = wt.j(this.c);
                    j.z(0.0f);
                    j.J(this.q);
                    eqVar2.f(j);
                    if (this.j && (view3 = this.e) != null) {
                        view3.setTranslationY(f);
                        bdx j2 = wt.j(this.e);
                        j2.z(0.0f);
                        eqVar2.f(j2);
                    }
                    eqVar2.d(s);
                    eqVar2.c();
                    eqVar2.e(this.o);
                    this.l = eqVar2;
                    eqVar2.b();
                    actionBarOverlayLayout = this.b;
                    if (actionBarOverlayLayout == null) {
                        int i = wt.a;
                        wl.i(actionBarOverlayLayout);
                        return;
                    }
                    return;
                }
                this.c.setAlpha(1.0f);
                this.c.setTranslationY(0.0f);
                if (this.j && (view2 = this.e) != null) {
                    view2.setTranslationY(0.0f);
                }
                this.o.a();
                actionBarOverlayLayout = this.b;
                if (actionBarOverlayLayout == null) {
                }
            }
        } else if (this.y) {
            this.y = false;
            eq eqVar3 = this.l;
            if (eqVar3 != null) {
                eqVar3.a();
            }
            if (this.i == 0) {
                if (!this.z) {
                    if (z) {
                        z = true;
                    }
                }
                this.c.setAlpha(1.0f);
                this.c.a(true);
                eq eqVar4 = new eq();
                float f2 = -this.c.getHeight();
                if (z) {
                    this.c.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                bdx j3 = wt.j(this.c);
                j3.z(f2);
                j3.J(this.q);
                eqVar4.f(j3);
                if (this.j && (view = this.e) != null) {
                    bdx j4 = wt.j(view);
                    j4.z(f2);
                    eqVar4.f(j4);
                }
                eqVar4.d(r);
                eqVar4.c();
                eqVar4.e(this.n);
                this.l = eqVar4;
                eqVar4.b();
                return;
            }
            this.n.a();
        }
    }

    public final void k() {
        this.p.a.requestLayout();
        this.b.e = false;
    }

    public ec(Dialog dialog) {
        new ArrayList();
        this.w = new ArrayList();
        this.i = 0;
        this.j = true;
        this.y = true;
        this.n = new dz(this);
        this.o = new ea(this);
        this.q = new pac(this, null);
        l(dialog.getWindow().getDecorView());
    }
}
