package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.CaptionsServiceEnabledPreferenceFragment;
/* compiled from: PG */
/* renamed from: daj  reason: default package */
/* loaded from: classes.dex */
public abstract class daj extends aen implements ndy {
    private volatile ndj ae;
    private final Object af = new Object();
    private boolean ag = false;
    private ContextWrapper c;
    private boolean d;

    private final void aD() {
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
    public final void R(Activity activity) {
        super.R(activity);
        ContextWrapper contextWrapper = this.c;
        boolean z = true;
        if (contextWrapper != null && ndj.a(contextWrapper) != activity) {
            z = false;
        }
        ogl.W(z, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        aD();
        aF();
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

    protected final void aF() {
        if (!this.ag) {
            this.ag = true;
            Object bh = bh();
            CaptionsServiceEnabledPreferenceFragment captionsServiceEnabledPreferenceFragment = (CaptionsServiceEnabledPreferenceFragment) this;
            bjz bjzVar = (bjz) bh;
            captionsServiceEnabledPreferenceFragment.ae = (cot) bjzVar.b.aJ.a();
            captionsServiceEnabledPreferenceFragment.af = (cnt) bjzVar.b.aE.a();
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
        aD();
        aF();
    }

    @Override // defpackage.ac
    public final Context u() {
        if (super.u() == null && !this.d) {
            return null;
        }
        aD();
        return this.c;
    }
}
