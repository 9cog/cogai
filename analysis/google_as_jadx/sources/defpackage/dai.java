package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.CaptionsAdditionalSettingsPreferenceFragment;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: dai  reason: default package */
/* loaded from: classes.dex */
public abstract class dai extends aen implements ndy {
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
        aH();
    }

    @Override // defpackage.ndy
    /* renamed from: aG */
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

    protected final void aH() {
        if (!this.ag) {
            this.ag = true;
            Object bh = bh();
            CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment = (CaptionsAdditionalSettingsPreferenceFragment) this;
            bjz bjzVar = (bjz) bh;
            captionsAdditionalSettingsPreferenceFragment.ak = (crk) bjzVar.b.aI.a();
            captionsAdditionalSettingsPreferenceFragment.al = (cic) bjzVar.b.aK.a();
            captionsAdditionalSettingsPreferenceFragment.am = (cpc) bjzVar.b.aA.a();
            captionsAdditionalSettingsPreferenceFragment.an = (cji) bjzVar.b.ay.a();
            captionsAdditionalSettingsPreferenceFragment.ao = Optional.of(bjzVar.c.c());
            captionsAdditionalSettingsPreferenceFragment.ap = Optional.of(bjzVar.c.b());
            captionsAdditionalSettingsPreferenceFragment.aq = (cnt) bjzVar.b.aE.a();
            captionsAdditionalSettingsPreferenceFragment.ar = (cly) bjzVar.b.aH.a();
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
        aH();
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
