package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: glb  reason: default package */
/* loaded from: classes.dex */
public class glb extends adu implements ndy {
    private ContextWrapper af;
    private boolean ag;
    private volatile ndj ah;
    private final Object ai = new Object();
    private boolean aj = false;

    private final void aD() {
        if (this.af == null) {
            this.af = new ndt(super.u(), this);
            this.ag = mic.F(super.u());
        }
    }

    @Override // defpackage.ac, defpackage.aat
    public final acg K() {
        return ogl.aa(this, super.K());
    }

    @Override // defpackage.ac
    public final void R(Activity activity) {
        super.R(activity);
        ContextWrapper contextWrapper = this.af;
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
        if (this.ah == null) {
            synchronized (this.ai) {
                if (this.ah == null) {
                    this.ah = new ndj(this);
                }
            }
        }
        return this.ah;
    }

    protected final void aC() {
        if (!this.aj) {
            this.aj = true;
            bh();
            gky gkyVar = (gky) this;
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
        if (super.u() == null && !this.ag) {
            return null;
        }
        aD();
        return this.af;
    }
}
