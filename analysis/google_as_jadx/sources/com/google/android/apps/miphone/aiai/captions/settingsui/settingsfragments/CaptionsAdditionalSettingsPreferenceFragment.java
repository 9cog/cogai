package com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.android.settingslib.widget.TwoTargetSwitchPreference;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.CaptionsAdditionalSettingsPreferenceFragment;
import com.google.android.as.R;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CaptionsAdditionalSettingsPreferenceFragment extends dai implements SharedPreferences.OnSharedPreferenceChangeListener {
    public SwitchPreference ae;
    public SwitchPreference af;
    public SwitchPreference ag;
    public SwitchPreference ah;
    public TwoTargetSwitchPreference ai;
    String aj;
    public crk ak;
    public cic al;
    public cpc am;
    public cji an;
    public Optional ao;
    public Optional ap;
    public cnt aq;
    public cly ar;
    private cyy as;
    public daf c;
    public Preference d;

    @Override // defpackage.ac
    public final void T() {
        if (!this.an.T()) {
            this.an.am();
        } else {
            this.ao.ifPresent(new Consumer() { // from class: daa
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    if (r1 != 0) {
                        ((dau) obj).h();
                    } else {
                        ((dah) obj).b();
                    }
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    if (r1 != 0) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        if (this.an.Q()) {
            this.ap.ifPresent(new Consumer() { // from class: daa
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    if (r1 != 0) {
                        ((dau) obj).h();
                    } else {
                        ((dah) obj).b();
                    }
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    if (r1 != 0) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        this.am.x(this);
        super.T();
    }

    @Override // defpackage.ac
    public final void V() {
        super.V();
        aF();
        this.ag.j(this.am.D());
    }

    public final void aD(final boolean z) {
        this.ag.F(z);
        this.d.F(z);
        this.ae.F(z);
        if (this.an.Q()) {
            this.ap.ifPresent(new Consumer() { // from class: dae
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    dah dahVar = (dah) obj;
                    CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment = CaptionsAdditionalSettingsPreferenceFragment.this;
                    captionsAdditionalSettingsPreferenceFragment.ai = (TwoTargetSwitchPreference) captionsAdditionalSettingsPreferenceFragment.a(captionsAdditionalSettingsPreferenceFragment.N(R.string.captions_settings_ec_effects_switch_key));
                    TwoTargetSwitchPreference twoTargetSwitchPreference = captionsAdditionalSettingsPreferenceFragment.ai;
                    boolean z2 = z;
                    twoTargetSwitchPreference.ac(z2);
                    captionsAdditionalSettingsPreferenceFragment.ai.F(z2);
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        this.af.F(z);
    }

    public final void aE(boolean z) {
        boolean z2 = false;
        if (z && this.al.e() && this.al.c()) {
            z2 = true;
        }
        this.ah.j(z2);
        this.ah.F(z);
        this.ah.P(Boolean.valueOf(z2));
    }

    public final void aF() {
        cyy cyyVar = this.as;
        cyyVar.b.d(this, new abm(this) { // from class: czz
            public final /* synthetic */ CaptionsAdditionalSettingsPreferenceFragment a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                if (r2 != 0) {
                    Boolean bool = (Boolean) obj;
                    if (bool == null) {
                        return;
                    }
                    CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment = this.a;
                    if (bool.booleanValue() && dor.v(captionsAdditionalSettingsPreferenceFragment.u())) {
                        captionsAdditionalSettingsPreferenceFragment.aE(true);
                        captionsAdditionalSettingsPreferenceFragment.aD(true);
                        return;
                    }
                    captionsAdditionalSettingsPreferenceFragment.aE(false);
                    captionsAdditionalSettingsPreferenceFragment.aD(false);
                    return;
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment2 = this.a;
                if (captionsAdditionalSettingsPreferenceFragment2.an.Q() && booleanValue) {
                    captionsAdditionalSettingsPreferenceFragment2.ap.ifPresent(new dab(captionsAdditionalSettingsPreferenceFragment2, 1));
                }
            }
        });
        cyyVar.c.d(this, new abm(this) { // from class: czz
            public final /* synthetic */ CaptionsAdditionalSettingsPreferenceFragment a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                if (r2 != 0) {
                    Boolean bool = (Boolean) obj;
                    if (bool == null) {
                        return;
                    }
                    CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment = this.a;
                    if (bool.booleanValue() && dor.v(captionsAdditionalSettingsPreferenceFragment.u())) {
                        captionsAdditionalSettingsPreferenceFragment.aE(true);
                        captionsAdditionalSettingsPreferenceFragment.aD(true);
                        return;
                    }
                    captionsAdditionalSettingsPreferenceFragment.aE(false);
                    captionsAdditionalSettingsPreferenceFragment.aD(false);
                    return;
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment2 = this.a;
                if (captionsAdditionalSettingsPreferenceFragment2.an.Q() && booleanValue) {
                    captionsAdditionalSettingsPreferenceFragment2.ap.ifPresent(new dab(captionsAdditionalSettingsPreferenceFragment2, 1));
                }
            }
        });
        cyyVar.b(this.ak, this.ar);
    }

    @Override // defpackage.aen
    public final void ax(Bundle bundle, String str) {
        this.am.z();
        this.am.J();
        ((aen) this).a.f(this.am.j());
        o(R.xml.pref_additional);
        this.d = a(N(R.string.captions_settings_language_chooser_key));
        Preference a = a(N(R.string.captions_settings_caption_preferences_key));
        hgz.at(a);
        a.n = new aed() { // from class: dac
            @Override // defpackage.aed
            public final void a(Preference preference) {
                preference.i.startActivity(new Intent("android.settings.CAPTIONING_SETTINGS"));
                CaptionsAdditionalSettingsPreferenceFragment.this.aq.w(preference.q, dor.u(preference));
            }
        };
        SwitchPreference switchPreference = (SwitchPreference) a(N(R.string.captions_settings_profanity_switch_key));
        this.ae = switchPreference;
        switchPreference.m = new aec(this) { // from class: dad
            public final /* synthetic */ CaptionsAdditionalSettingsPreferenceFragment a;

            {
                this.a = this;
            }

            @Override // defpackage.aec
            public final boolean a(Preference preference, Object obj) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment = this.a;
                            Boolean bool = (Boolean) obj;
                            captionsAdditionalSettingsPreferenceFragment.ah.j(bool.booleanValue());
                            daf dafVar = captionsAdditionalSettingsPreferenceFragment.c;
                            if (dafVar != null) {
                                dafVar.w(bool.booleanValue());
                                captionsAdditionalSettingsPreferenceFragment.aq.w(preference.q, dor.u(preference));
                                return true;
                            }
                            return false;
                        }
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment2 = this.a;
                        captionsAdditionalSettingsPreferenceFragment2.ag.j(booleanValue);
                        if (booleanValue) {
                            captionsAdditionalSettingsPreferenceFragment2.am.o();
                        }
                        captionsAdditionalSettingsPreferenceFragment2.aq.w(preference.q, dor.u(preference));
                        return true;
                    }
                    CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment3 = this.a;
                    captionsAdditionalSettingsPreferenceFragment3.ae.j(((Boolean) obj).booleanValue());
                    captionsAdditionalSettingsPreferenceFragment3.aq.w(preference.q, dor.u(preference));
                    return true;
                }
                CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment4 = this.a;
                captionsAdditionalSettingsPreferenceFragment4.af.j(((Boolean) obj).booleanValue());
                captionsAdditionalSettingsPreferenceFragment4.aq.w(preference.q, dor.u(preference));
                return true;
            }
        };
        SwitchPreference switchPreference2 = (SwitchPreference) a(N(R.string.captions_settings_sound_labels_switch_key));
        this.af = switchPreference2;
        switchPreference2.m = new aec(this) { // from class: dad
            public final /* synthetic */ CaptionsAdditionalSettingsPreferenceFragment a;

            {
                this.a = this;
            }

            @Override // defpackage.aec
            public final boolean a(Preference preference, Object obj) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment = this.a;
                            Boolean bool = (Boolean) obj;
                            captionsAdditionalSettingsPreferenceFragment.ah.j(bool.booleanValue());
                            daf dafVar = captionsAdditionalSettingsPreferenceFragment.c;
                            if (dafVar != null) {
                                dafVar.w(bool.booleanValue());
                                captionsAdditionalSettingsPreferenceFragment.aq.w(preference.q, dor.u(preference));
                                return true;
                            }
                            return false;
                        }
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment2 = this.a;
                        captionsAdditionalSettingsPreferenceFragment2.ag.j(booleanValue);
                        if (booleanValue) {
                            captionsAdditionalSettingsPreferenceFragment2.am.o();
                        }
                        captionsAdditionalSettingsPreferenceFragment2.aq.w(preference.q, dor.u(preference));
                        return true;
                    }
                    CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment3 = this.a;
                    captionsAdditionalSettingsPreferenceFragment3.ae.j(((Boolean) obj).booleanValue());
                    captionsAdditionalSettingsPreferenceFragment3.aq.w(preference.q, dor.u(preference));
                    return true;
                }
                CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment4 = this.a;
                captionsAdditionalSettingsPreferenceFragment4.af.j(((Boolean) obj).booleanValue());
                captionsAdditionalSettingsPreferenceFragment4.aq.w(preference.q, dor.u(preference));
                return true;
            }
        };
        String N = N(R.string.captions_settings_lang_id_switch_key);
        this.aj = N;
        SwitchPreference switchPreference3 = (SwitchPreference) a(N);
        this.ag = switchPreference3;
        this.an.am();
        switchPreference3.aa();
        this.ag.m = new aec(this) { // from class: dad
            public final /* synthetic */ CaptionsAdditionalSettingsPreferenceFragment a;

            {
                this.a = this;
            }

            @Override // defpackage.aec
            public final boolean a(Preference preference, Object obj) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment = this.a;
                            Boolean bool = (Boolean) obj;
                            captionsAdditionalSettingsPreferenceFragment.ah.j(bool.booleanValue());
                            daf dafVar = captionsAdditionalSettingsPreferenceFragment.c;
                            if (dafVar != null) {
                                dafVar.w(bool.booleanValue());
                                captionsAdditionalSettingsPreferenceFragment.aq.w(preference.q, dor.u(preference));
                                return true;
                            }
                            return false;
                        }
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment2 = this.a;
                        captionsAdditionalSettingsPreferenceFragment2.ag.j(booleanValue);
                        if (booleanValue) {
                            captionsAdditionalSettingsPreferenceFragment2.am.o();
                        }
                        captionsAdditionalSettingsPreferenceFragment2.aq.w(preference.q, dor.u(preference));
                        return true;
                    }
                    CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment3 = this.a;
                    captionsAdditionalSettingsPreferenceFragment3.ae.j(((Boolean) obj).booleanValue());
                    captionsAdditionalSettingsPreferenceFragment3.aq.w(preference.q, dor.u(preference));
                    return true;
                }
                CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment4 = this.a;
                captionsAdditionalSettingsPreferenceFragment4.af.j(((Boolean) obj).booleanValue());
                captionsAdditionalSettingsPreferenceFragment4.aq.w(preference.q, dor.u(preference));
                return true;
            }
        };
        if (!this.an.ai()) {
            this.ag.M(false);
        }
        this.ah = (SwitchPreference) a(N(R.string.captions_settings_icon_in_volume_switch_key));
        this.an.ak();
        this.ah.m = new aec(this) { // from class: dad
            public final /* synthetic */ CaptionsAdditionalSettingsPreferenceFragment a;

            {
                this.a = this;
            }

            @Override // defpackage.aec
            public final boolean a(Preference preference, Object obj) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment = this.a;
                            Boolean bool = (Boolean) obj;
                            captionsAdditionalSettingsPreferenceFragment.ah.j(bool.booleanValue());
                            daf dafVar = captionsAdditionalSettingsPreferenceFragment.c;
                            if (dafVar != null) {
                                dafVar.w(bool.booleanValue());
                                captionsAdditionalSettingsPreferenceFragment.aq.w(preference.q, dor.u(preference));
                                return true;
                            }
                            return false;
                        }
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment2 = this.a;
                        captionsAdditionalSettingsPreferenceFragment2.ag.j(booleanValue);
                        if (booleanValue) {
                            captionsAdditionalSettingsPreferenceFragment2.am.o();
                        }
                        captionsAdditionalSettingsPreferenceFragment2.aq.w(preference.q, dor.u(preference));
                        return true;
                    }
                    CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment3 = this.a;
                    captionsAdditionalSettingsPreferenceFragment3.ae.j(((Boolean) obj).booleanValue());
                    captionsAdditionalSettingsPreferenceFragment3.aq.w(preference.q, dor.u(preference));
                    return true;
                }
                CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment4 = this.a;
                captionsAdditionalSettingsPreferenceFragment4.af.j(((Boolean) obj).booleanValue());
                captionsAdditionalSettingsPreferenceFragment4.aq.w(preference.q, dor.u(preference));
                return true;
            }
        };
        this.as = (cyy) new acj(this).a(cyy.class);
        if (!this.an.T()) {
            this.an.am();
        } else {
            this.ao.ifPresent(new dab(this, 0));
        }
        this.am.n(this);
    }

    @Override // defpackage.aen
    public final RecyclerView b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView b = super.b(layoutInflater, viewGroup, bundle);
        b.am();
        b.setLayoutAnimation(null);
        return b;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (this.aj.equals(str)) {
            this.ag.j(this.am.D());
        }
    }
}
