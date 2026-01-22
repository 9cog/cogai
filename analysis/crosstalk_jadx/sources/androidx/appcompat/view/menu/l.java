package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.m;
import androidx.core.view.v0;
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private final Context f826a;

    /* renamed from: b  reason: collision with root package name */
    private final g f827b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f828c;

    /* renamed from: d  reason: collision with root package name */
    private final int f829d;

    /* renamed from: e  reason: collision with root package name */
    private final int f830e;

    /* renamed from: f  reason: collision with root package name */
    private View f831f;

    /* renamed from: g  reason: collision with root package name */
    private int f832g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f833h;

    /* renamed from: i  reason: collision with root package name */
    private m.a f834i;

    /* renamed from: j  reason: collision with root package name */
    private k f835j;

    /* renamed from: k  reason: collision with root package name */
    private PopupWindow.OnDismissListener f836k;

    /* renamed from: l  reason: collision with root package name */
    private final PopupWindow.OnDismissListener f837l;

    /* loaded from: classes.dex */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            l.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        static void a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public l(Context context, g gVar, View view, boolean z9, int i10) {
        this(context, gVar, view, z9, i10, 0);
    }

    public l(Context context, g gVar, View view, boolean z9, int i10, int i11) {
        this.f832g = 8388611;
        this.f837l = new a();
        this.f826a = context;
        this.f827b = gVar;
        this.f831f = view;
        this.f828c = z9;
        this.f829d = i10;
        this.f830e = i11;
    }

    private k a() {
        Display defaultDisplay = ((WindowManager) this.f826a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        b.a(defaultDisplay, point);
        k dVar = Math.min(point.x, point.y) >= this.f826a.getResources().getDimensionPixelSize(h.d.f9152c) ? new d(this.f826a, this.f831f, this.f829d, this.f830e, this.f828c) : new q(this.f826a, this.f827b, this.f831f, this.f829d, this.f830e, this.f828c);
        dVar.l(this.f827b);
        dVar.u(this.f837l);
        dVar.p(this.f831f);
        dVar.h(this.f834i);
        dVar.r(this.f833h);
        dVar.s(this.f832g);
        return dVar;
    }

    private void l(int i10, int i11, boolean z9, boolean z10) {
        k c10 = c();
        c10.v(z10);
        if (z9) {
            if ((androidx.core.view.i.b(this.f832g, v0.D(this.f831f)) & 7) == 5) {
                i10 -= this.f831f.getWidth();
            }
            c10.t(i10);
            c10.w(i11);
            int i12 = (int) ((this.f826a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            c10.q(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        c10.a();
    }

    public void b() {
        if (d()) {
            this.f835j.dismiss();
        }
    }

    public k c() {
        if (this.f835j == null) {
            this.f835j = a();
        }
        return this.f835j;
    }

    public boolean d() {
        k kVar = this.f835j;
        return kVar != null && kVar.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e() {
        this.f835j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f836k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f831f = view;
    }

    public void g(boolean z9) {
        this.f833h = z9;
        k kVar = this.f835j;
        if (kVar != null) {
            kVar.r(z9);
        }
    }

    public void h(int i10) {
        this.f832g = i10;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f836k = onDismissListener;
    }

    public void j(m.a aVar) {
        this.f834i = aVar;
        k kVar = this.f835j;
        if (kVar != null) {
            kVar.h(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f831f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i10, int i11) {
        if (d()) {
            return true;
        }
        if (this.f831f == null) {
            return false;
        }
        l(i10, i11, true, true);
        return true;
    }
}
