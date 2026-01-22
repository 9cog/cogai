package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
/* compiled from: PG */
/* renamed from: gtx  reason: default package */
/* loaded from: classes.dex */
class gtx extends ac implements ndy {
    private ContextWrapper a;
    private boolean b;
    private volatile ndj c;
    private final Object d = new Object();
    private boolean ae = false;

    private final void a() {
        if (this.a == null) {
            this.a = new ndt(super.u(), this);
            this.b = mic.F(super.u());
        }
    }

    @Override // defpackage.ac, defpackage.aat
    public final acg K() {
        return ogl.aa(this, super.K());
    }

    @Override // defpackage.ac
    public final void R(Activity activity) {
        super.R(activity);
        ContextWrapper contextWrapper = this.a;
        boolean z = true;
        if (contextWrapper != null && ndj.a(contextWrapper) != activity) {
            z = false;
        }
        ogl.W(z, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        a();
        o();
    }

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // defpackage.ac
    public final LayoutInflater d(Bundle bundle) {
        LayoutInflater am = am();
        return am.cloneInContext(new ndt(am, this));
    }

    @Override // defpackage.ndy
    /* renamed from: e */
    public final ndj aV() {
        if (this.c == null) {
            synchronized (this.d) {
                if (this.c == null) {
                    this.c = new ndj(this);
                }
            }
        }
        return this.c;
    }

    @Override // defpackage.ac
    public final void f(Context context) {
        super.f(context);
        a();
        o();
    }

    protected final void o() {
        if (!this.ae) {
            this.ae = true;
            bh();
            gsr gsrVar = (gsr) this;
        }
    }

    @Override // defpackage.ac
    public final Context u() {
        if (super.u() == null && !this.b) {
            return null;
        }
        a();
        return this.a;
    }
}
