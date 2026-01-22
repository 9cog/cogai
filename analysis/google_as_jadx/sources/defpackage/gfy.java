package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gfy  reason: default package */
/* loaded from: classes.dex */
public abstract class gfy extends gfv {
    private boolean ai;
    private boolean aj = false;
    private ContextWrapper c;

    private final void aF() {
        if (this.c == null) {
            this.c = new ndt(super.u(), this);
            this.ai = mic.F(super.u());
        }
    }

    @Override // defpackage.ggb, defpackage.ac
    public final void R(Activity activity) {
        super.R(activity);
        ContextWrapper contextWrapper = this.c;
        boolean z = true;
        if (contextWrapper != null && ndj.a(contextWrapper) != activity) {
            z = false;
        }
        ogl.W(z, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        aF();
        aD();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ggb
    public final void aD() {
        if (!this.aj) {
            this.aj = true;
            Object bh = bh();
            gfl gflVar = (gfl) this;
            bjz bjzVar = (bjz) bh;
            ((gfv) gflVar).d = (ebm) bjzVar.b.q.a();
            ((gfv) gflVar).ah = (hnd) bjzVar.b.F.a();
            ((gfv) gflVar).ae = bjzVar.c.d();
            bjzVar.b.cp();
            bkc bkcVar = bjzVar.b;
            gflVar.c = lhz.J((gfb) bjzVar.b.el.a(), new gln((Context) bkcVar.a.a(), (hdy) bkcVar.E.a()));
        }
    }

    @Override // defpackage.ac
    public final LayoutInflater d(Bundle bundle) {
        LayoutInflater am = am();
        LayoutInflater cloneInContext = am.cloneInContext(new ndt(am, this));
        return cloneInContext.cloneInContext(new ndt(cloneInContext, this));
    }

    @Override // defpackage.ggb, defpackage.ac
    public final void f(Context context) {
        super.f(context);
        aF();
        aD();
    }

    @Override // defpackage.ggb, defpackage.ac
    public final Context u() {
        if (super.u() == null && !this.ai) {
            return null;
        }
        aF();
        return this.c;
    }
}
