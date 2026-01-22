package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
/* compiled from: PG */
/* renamed from: gtz  reason: default package */
/* loaded from: classes.dex */
class gtz extends ac implements ndy {
    private ContextWrapper a;
    private boolean b;
    private volatile ndj c;
    private final Object d = new Object();
    private boolean ae = false;

    private final void o() {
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
        o();
        e();
    }

    @Override // defpackage.ndy
    /* renamed from: a */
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

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // defpackage.ac
    public final LayoutInflater d(Bundle bundle) {
        LayoutInflater am = am();
        return am.cloneInContext(new ndt(am, this));
    }

    protected final void e() {
        if (!this.ae) {
            this.ae = true;
            bh();
            gtc gtcVar = (gtc) this;
        }
    }

    @Override // defpackage.ac
    public final void f(Context context) {
        super.f(context);
        o();
        e();
    }

    @Override // defpackage.ac
    public final Context u() {
        if (super.u() == null && !this.b) {
            return null;
        }
        o();
        return this.a;
    }
}
