package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: glg  reason: default package */
/* loaded from: classes.dex */
public abstract class glg extends jxb implements ndy {
    private volatile ndj ae;
    private final Object ag = new Object();
    private boolean ah = false;
    private ContextWrapper c;
    private boolean d;

    private final void aF() {
        if (this.c == null) {
            this.c = new ndt(super.u(), this);
            this.d = mic.F(super.u());
        }
    }

    @Override // defpackage.ac, defpackage.aat
    public final acg K() {
        return ogl.aa(this, super.K());
    }

    @Override // defpackage.jxb, defpackage.ac
    public final void R(Activity activity) {
        super.R(activity);
        ContextWrapper contextWrapper = this.c;
        boolean z = true;
        if (contextWrapper != null && ndj.a(contextWrapper) != activity) {
            z = false;
        }
        ogl.W(z, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        aF();
        aE();
    }

    @Override // defpackage.ndy
    /* renamed from: aD */
    public final ndj aV() {
        if (this.ae == null) {
            synchronized (this.ag) {
                if (this.ae == null) {
                    this.ae = new ndj(this);
                }
            }
        }
        return this.ae;
    }

    protected final void aE() {
        if (!this.ah) {
            this.ah = true;
            Object bh = bh();
            glm glmVar = (glm) this;
            bjz bjzVar = (bjz) bh;
            glmVar.ae = (oan) bjzVar.a.a();
            glmVar.d = (mar) bjzVar.b.I.a();
        }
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

    @Override // defpackage.ac
    public final void f(Context context) {
        super.f(context);
        aF();
        aE();
    }

    @Override // defpackage.ac
    public final Context u() {
        if (super.u() == null && !this.d) {
            return null;
        }
        aF();
        return this.c;
    }
}
