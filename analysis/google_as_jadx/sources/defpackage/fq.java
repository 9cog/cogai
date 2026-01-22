package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: fq  reason: default package */
/* loaded from: classes.dex */
public class fq {
    public View a;
    public int b;
    public PopupWindow.OnDismissListener c;
    private final Context d;
    private final fg e;
    private final boolean f;
    private final int g;
    private boolean h;
    private fr i;
    private fo j;
    private final PopupWindow.OnDismissListener k;

    public fq(Context context, fg fgVar, View view, boolean z) {
        this(context, fgVar, view, z, R.attr.actionOverflowMenuStyle);
    }

    public final fo a() {
        fo fzVar;
        if (this.j == null) {
            Display defaultDisplay = ((WindowManager) this.d.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= this.d.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                fzVar = new fa(this.d, this.a, this.g, this.f);
            } else {
                fzVar = new fz(this.d, this.e, this.a, this.g, this.f);
            }
            fzVar.j(this.e);
            fzVar.p(this.k);
            fzVar.l(this.a);
            fzVar.d(this.i);
            fzVar.m(this.h);
            fzVar.n(this.b);
            this.j = fzVar;
        }
        return this.j;
    }

    public final void b() {
        if (g()) {
            this.j.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.c;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(boolean z) {
        this.h = z;
        fo foVar = this.j;
        if (foVar != null) {
            foVar.m(z);
        }
    }

    public final void e(fr frVar) {
        this.i = frVar;
        fo foVar = this.j;
        if (foVar != null) {
            foVar.d(frVar);
        }
    }

    public final void f(int i, int i2, boolean z, boolean z2) {
        fo a = a();
        a.q(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.b, this.a.getLayoutDirection()) & 7) == 5) {
                i -= this.a.getWidth();
            }
            a.o(i);
            a.r(i2);
            int i3 = (int) ((this.d.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            int i4 = i + i3;
            a.g = new Rect(i - i3, i2 - i3, i4, i2 + i3);
        }
        a.s();
    }

    public final boolean g() {
        fo foVar = this.j;
        if (foVar != null && foVar.u()) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        if (g()) {
            return true;
        }
        if (this.a == null) {
            return false;
        }
        f(0, 0, false, false);
        return true;
    }

    public fq(Context context, fg fgVar, View view, boolean z, int i) {
        this.b = 8388611;
        this.k = new fp(this);
        this.d = context;
        this.e = fgVar;
        this.a = view;
        this.f = z;
        this.g = i;
    }
}
