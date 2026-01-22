package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
/* compiled from: PG */
/* renamed from: gld  reason: default package */
/* loaded from: classes.dex */
abstract class gld extends aeg implements ndy {
    private ContextWrapper ae;
    private boolean af;
    private volatile ndj ag;
    private final Object ah = new Object();
    private boolean ai = false;

    private final void aD() {
        if (this.ae == null) {
            this.ae = new ndt(super.u(), this);
            this.af = mic.F(super.u());
        }
    }

    @Override // defpackage.ac, defpackage.aat
    public final acg K() {
        return ogl.aa(this, super.K());
    }

    @Override // defpackage.ac
    public final void R(Activity activity) {
        super.R(activity);
        ContextWrapper contextWrapper = this.ae;
        boolean z = true;
        if (contextWrapper != null && ndj.a(contextWrapper) != activity) {
            z = false;
        }
        ogl.W(z, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        aD();
        aC();
    }

    @Override // defpackage.ndy
    /* renamed from: aB */
    public final ndj aV() {
        if (this.ag == null) {
            synchronized (this.ah) {
                if (this.ag == null) {
                    this.ag = new ndj(this);
                }
            }
        }
        return this.ag;
    }

    protected final void aC() {
        if (!this.ai) {
            this.ai = true;
            ((glh) this).ae = ((bjz) bh()).a();
        }
    }

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // defpackage.w, defpackage.ac
    public final LayoutInflater d(Bundle bundle) {
        LayoutInflater d = super.d(bundle);
        return d.cloneInContext(new ndt(d, this));
    }

    @Override // defpackage.w, defpackage.ac
    public final void f(Context context) {
        super.f(context);
        aD();
        aC();
    }

    @Override // defpackage.ac
    public final Context u() {
        if (super.u() == null && !this.af) {
            return null;
        }
        aD();
        return this.ae;
    }
}
