package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
/* compiled from: PG */
/* renamed from: ggb  reason: default package */
/* loaded from: classes.dex */
abstract class ggb extends aen implements ndy {
    private volatile ndj ae;
    private final Object af = new Object();
    private ContextWrapper c;
    private boolean d;

    private void aF() {
        if (this.c == null) {
            this.c = new ndt(super.u(), this);
            this.d = mic.F(super.u());
        }
    }

    @Override // defpackage.ac, defpackage.aat
    public final acg K() {
        return ogl.aa(this, super.K());
    }

    @Override // defpackage.ac
    public void R(Activity activity) {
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
    public void aD() {
        throw null;
    }

    @Override // defpackage.ndy
    /* renamed from: aE */
    public final ndj aV() {
        if (this.ae == null) {
            synchronized (this.af) {
                if (this.ae == null) {
                    this.ae = new ndj(this);
                }
            }
        }
        return this.ae;
    }

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // defpackage.ac
    public void f(Context context) {
        super.f(context);
        aF();
        aD();
    }

    @Override // defpackage.ac
    public Context u() {
        if (super.u() == null && !this.d) {
            return null;
        }
        aF();
        return this.c;
    }
}
