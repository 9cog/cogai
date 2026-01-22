package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
/* loaded from: classes.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    private final x<?> f4509a;

    private v(x<?> xVar) {
        this.f4509a = xVar;
    }

    public static v b(x<?> xVar) {
        return new v((x) w0.h.l(xVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        x<?> xVar = this.f4509a;
        xVar.f4534i.m(xVar, xVar, fragment);
    }

    public void c() {
        this.f4509a.f4534i.y();
    }

    public boolean d(MenuItem menuItem) {
        return this.f4509a.f4534i.B(menuItem);
    }

    public void e() {
        this.f4509a.f4534i.C();
    }

    public void f() {
        this.f4509a.f4534i.E();
    }

    public void g() {
        this.f4509a.f4534i.N();
    }

    public void h() {
        this.f4509a.f4534i.R();
    }

    public void i() {
        this.f4509a.f4534i.S();
    }

    public void j() {
        this.f4509a.f4534i.U();
    }

    public boolean k() {
        return this.f4509a.f4534i.b0(true);
    }

    public f0 l() {
        return this.f4509a.f4534i;
    }

    public void m() {
        this.f4509a.f4534i.Z0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f4509a.f4534i.x0().onCreateView(view, str, context, attributeSet);
    }
}
