package defpackage;

import android.content.Context;
import android.support.v7.widget.ActionBarContextView;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.lang.ref.WeakReference;
/* compiled from: PG */
/* renamed from: eb  reason: default package */
/* loaded from: classes.dex */
public final class eb extends ei implements fe {
    public final fg a;
    public eh b;
    final /* synthetic */ ec c;
    private final Context f;
    private WeakReference g;

    public eb(ec ecVar, Context context, eh ehVar) {
        this.c = ecVar;
        this.f = context;
        this.b = ehVar;
        fg fgVar = new fg(context);
        fgVar.D();
        this.a = fgVar;
        fgVar.b = this;
    }

    @Override // defpackage.fe
    public final void C(fg fgVar) {
        if (this.b == null) {
            return;
        }
        g();
        this.c.d.n();
    }

    @Override // defpackage.fe
    public final boolean G(fg fgVar, MenuItem menuItem) {
        eh ehVar = this.b;
        if (ehVar != null) {
            return ehVar.b(this, menuItem);
        }
        return false;
    }

    @Override // defpackage.ei
    public final Menu a() {
        return this.a;
    }

    @Override // defpackage.ei
    public final MenuInflater b() {
        return new eo(this.f);
    }

    @Override // defpackage.ei
    public final View c() {
        WeakReference weakReference = this.g;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.ei
    public final CharSequence d() {
        return this.c.d.h;
    }

    @Override // defpackage.ei
    public final CharSequence e() {
        return this.c.d.g;
    }

    @Override // defpackage.ei
    public final void f() {
        ec ecVar = this.c;
        if (ecVar.f != this) {
            return;
        }
        if (!ec.j(ecVar.k, false)) {
            ecVar.g = this;
            ecVar.h = this.b;
        } else {
            this.b.a(this);
        }
        this.b = null;
        this.c.g(false);
        ActionBarContextView actionBarContextView = this.c.d;
        if (actionBarContextView.i == null) {
            actionBarContextView.i();
        }
        ec ecVar2 = this.c;
        ecVar2.b.k(ecVar2.m);
        this.c.f = null;
    }

    @Override // defpackage.ei
    public final void g() {
        if (this.c.f != this) {
            return;
        }
        this.a.s();
        try {
            this.b.d(this, this.a);
        } finally {
            this.a.r();
        }
    }

    @Override // defpackage.ei
    public final void h(View view) {
        this.c.d.j(view);
        this.g = new WeakReference(view);
    }

    @Override // defpackage.ei
    public final void i(int i) {
        j(this.c.a.getResources().getString(i));
    }

    @Override // defpackage.ei
    public final void j(CharSequence charSequence) {
        this.c.d.k(charSequence);
    }

    @Override // defpackage.ei
    public final void k(int i) {
        l(this.c.a.getResources().getString(i));
    }

    @Override // defpackage.ei
    public final void l(CharSequence charSequence) {
        this.c.d.l(charSequence);
    }

    @Override // defpackage.ei
    public final void m(boolean z) {
        this.e = z;
        this.c.d.m(z);
    }

    @Override // defpackage.ei
    public final boolean n() {
        return this.c.d.j;
    }
}
