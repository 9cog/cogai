package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: fz  reason: default package */
/* loaded from: classes.dex */
final class fz extends fo implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, View.OnKeyListener, fs {
    final kh a;
    View c;
    ViewTreeObserver d;
    private final Context e;
    private final fg f;
    private final fd h;
    private final boolean i;
    private final int j;
    private final int k;
    private PopupWindow.OnDismissListener m;
    private View n;
    private fr o;
    private boolean p;
    private boolean q;
    private int r;
    private boolean t;
    final ViewTreeObserver.OnGlobalLayoutListener b = new fx(this);
    private final View.OnAttachStateChangeListener l = new fy(this);
    private int s = 0;

    public fz(Context context, fg fgVar, View view, int i, boolean z) {
        this.e = context;
        this.f = fgVar;
        this.i = z;
        this.h = new fd(fgVar, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.k = i;
        Resources resources = context.getResources();
        this.j = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.n = view;
        this.a = new kh(context, i);
        fgVar.h(this, context);
    }

    @Override // defpackage.fw
    public final ListView aL() {
        return this.a.e;
    }

    @Override // defpackage.fs
    public final void c(fg fgVar, boolean z) {
        if (fgVar == this.f) {
            k();
            fr frVar = this.o;
            if (frVar != null) {
                frVar.a(fgVar, z);
            }
        }
    }

    @Override // defpackage.fs
    public final void d(fr frVar) {
        this.o = frVar;
    }

    @Override // defpackage.fs
    public final boolean e() {
        return false;
    }

    @Override // defpackage.fs
    public final boolean f(ga gaVar) {
        if (gaVar.hasVisibleItems()) {
            fq fqVar = new fq(this.e, gaVar, this.c, this.i, this.k);
            fqVar.e(this.o);
            fqVar.d(fo.w(gaVar));
            fqVar.c = this.m;
            this.m = null;
            this.f.i(false);
            kh khVar = this.a;
            int i = khVar.g;
            int b = khVar.b();
            if ((Gravity.getAbsoluteGravity(this.s, this.n.getLayoutDirection()) & 7) == 5) {
                i += this.n.getWidth();
            }
            if (!fqVar.g()) {
                if (fqVar.a != null) {
                    fqVar.f(i, b, true, true);
                }
            }
            fr frVar = this.o;
            if (frVar != null) {
                frVar.b(gaVar);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.fs
    public final void i() {
        this.q = false;
        fd fdVar = this.h;
        if (fdVar != null) {
            fdVar.notifyDataSetChanged();
        }
    }

    @Override // defpackage.fw
    public final void k() {
        if (u()) {
            this.a.k();
        }
    }

    @Override // defpackage.fo
    public final void l(View view) {
        this.n = view;
    }

    @Override // defpackage.fo
    public final void m(boolean z) {
        this.h.b = z;
    }

    @Override // defpackage.fo
    public final void n(int i) {
        this.s = i;
    }

    @Override // defpackage.fo
    public final void o(int i) {
        this.a.g = i;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.p = true;
        this.f.close();
        ViewTreeObserver viewTreeObserver = this.d;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.d = this.c.getViewTreeObserver();
            }
            this.d.removeGlobalOnLayoutListener(this.b);
            this.d = null;
        }
        this.c.removeOnAttachStateChangeListener(this.l);
        PopupWindow.OnDismissListener onDismissListener = this.m;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 82) {
            k();
            return true;
        }
        return false;
    }

    @Override // defpackage.fo
    public final void p(PopupWindow.OnDismissListener onDismissListener) {
        this.m = onDismissListener;
    }

    @Override // defpackage.fo
    public final void q(boolean z) {
        this.t = z;
    }

    @Override // defpackage.fo
    public final void r(int i) {
        this.a.j(i);
    }

    @Override // defpackage.fw
    public final void s() {
        View view;
        if (u()) {
            return;
        }
        if (!this.p && (view = this.n) != null) {
            this.c = view;
            this.a.v(this);
            kh khVar = this.a;
            khVar.m = this;
            khVar.y();
            View view2 = this.c;
            ViewTreeObserver viewTreeObserver = this.d;
            ViewTreeObserver viewTreeObserver2 = view2.getViewTreeObserver();
            this.d = viewTreeObserver2;
            if (viewTreeObserver == null) {
                viewTreeObserver2.addOnGlobalLayoutListener(this.b);
            }
            view2.addOnAttachStateChangeListener(this.l);
            kh khVar2 = this.a;
            khVar2.l = view2;
            khVar2.j = this.s;
            if (!this.q) {
                this.r = x(this.h, this.e, this.j);
                this.q = true;
            }
            this.a.r(this.r);
            this.a.x();
            this.a.t(this.g);
            this.a.s();
            je jeVar = this.a.e;
            jeVar.setOnKeyListener(this);
            if (this.t && this.f.e != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.e).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) jeVar, false);
                TextView textView = (TextView) frameLayout.findViewById(16908310);
                if (textView != null) {
                    textView.setText(this.f.e);
                }
                frameLayout.setEnabled(false);
                jeVar.addHeaderView(frameLayout, null, false);
            }
            this.a.e(this.h);
            this.a.s();
            return;
        }
        throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
    }

    @Override // defpackage.fw
    public final boolean u() {
        if (!this.p && this.a.u()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.fo
    public final void j(fg fgVar) {
    }
}
