package com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.ec;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import androidx.preference.TwoStatePreference;
import com.android.settingslib.widget.IllustrationPreference;
import com.android.settingslib.widget.MainSwitchPreference;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.ec.ExpressiveCaptionsPreferenceFragment;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class ExpressiveCaptionsPreferenceFragment extends dao implements SharedPreferences.OnSharedPreferenceChangeListener {
    private static final lph ah = flc.a;
    public SwitchPreference ae;
    public cpc af;
    public cnt ag;
    private IllustrationPreference ai;
    public MainSwitchPreference c;
    public SwitchPreference d;

    private final void aG() {
        if (!((TwoStatePreference) this.d).a && !((TwoStatePreference) this.ae).a) {
            this.c.j(false);
        }
        aH();
    }

    private final void aH() {
        boolean z = ((TwoStatePreference) this.d).a;
        boolean z2 = ((TwoStatePreference) this.ae).a;
        boolean z3 = ((TwoStatePreference) this.c).a;
        int i = R.raw.ec_asr_only;
        if (z3) {
            if (!z) {
                if (z2) {
                    z2 = true;
                }
            }
            i = (z && z2) ? R.raw.ec_intensity_soundlabels : z ? R.raw.ec_soundlabels : R.raw.ec_intensity;
        }
        IllustrationPreference illustrationPreference = this.ai;
        if (i != illustrationPreference.a) {
            illustrationPreference.a = 0;
            illustrationPreference.a = i;
            illustrationPreference.e();
        }
    }

    private final void aI() {
        boolean H = this.af.H();
        this.c.j(H);
        if (H) {
            SwitchPreference switchPreference = this.d;
            if (!((TwoStatePreference) switchPreference).a && !((TwoStatePreference) this.ae).a) {
                switchPreference.j(true);
                this.ae.j(true);
            }
        }
        aD(H);
        aH();
    }

    @Override // defpackage.ac
    public final void T() {
        super.T();
        this.af.x(this);
    }

    public final void aD(boolean z) {
        this.d.M(z);
        this.ae.M(z);
    }

    @Override // defpackage.aen
    public final void ax(Bundle bundle, String str) {
        ((aen) this).a.f(this.af.j());
        o(R.xml.pref_expressive_captions);
        MainSwitchPreference mainSwitchPreference = (MainSwitchPreference) a(N(R.string.captions_settings_ec_effects_switch_key));
        this.c = mainSwitchPreference;
        mainSwitchPreference.ae(new bjc() { // from class: dam
            @Override // defpackage.bjc
            public final void aR(boolean z) {
                ExpressiveCaptionsPreferenceFragment expressiveCaptionsPreferenceFragment = ExpressiveCaptionsPreferenceFragment.this;
                expressiveCaptionsPreferenceFragment.aD(z);
                cnt cntVar = expressiveCaptionsPreferenceFragment.ag;
                MainSwitchPreference mainSwitchPreference2 = expressiveCaptionsPreferenceFragment.c;
                cntVar.w(mainSwitchPreference2.q, dor.u(mainSwitchPreference2));
            }
        });
        IllustrationPreference illustrationPreference = (IllustrationPreference) a(N(R.string.expressive_captions_settings_illustration_key));
        this.ai = illustrationPreference;
        illustrationPreference.j(R.string.expressive_captions_illustration_content_description);
        this.ai.Z();
        SwitchPreference switchPreference = (SwitchPreference) a(N(R.string.captions_settings_sound_labels_switch_key));
        this.d = switchPreference;
        switchPreference.m = new aec(this) { // from class: dan
            public final /* synthetic */ ExpressiveCaptionsPreferenceFragment a;

            {
                this.a = this;
            }

            @Override // defpackage.aec
            public final boolean a(Preference preference, Object obj) {
                if (r2 != 0) {
                    ExpressiveCaptionsPreferenceFragment expressiveCaptionsPreferenceFragment = this.a;
                    expressiveCaptionsPreferenceFragment.d.j(((Boolean) obj).booleanValue());
                    expressiveCaptionsPreferenceFragment.ag.w(preference.q, dor.u(preference));
                    return true;
                }
                ExpressiveCaptionsPreferenceFragment expressiveCaptionsPreferenceFragment2 = this.a;
                expressiveCaptionsPreferenceFragment2.ae.j(((Boolean) obj).booleanValue());
                expressiveCaptionsPreferenceFragment2.ag.w(preference.q, dor.u(preference));
                return true;
            }
        };
        SwitchPreference switchPreference2 = (SwitchPreference) a(N(R.string.captions_settings_emotion_intensity_switch_key));
        this.ae = switchPreference2;
        switchPreference2.m = new aec(this) { // from class: dan
            public final /* synthetic */ ExpressiveCaptionsPreferenceFragment a;

            {
                this.a = this;
            }

            @Override // defpackage.aec
            public final boolean a(Preference preference, Object obj) {
                if (r2 != 0) {
                    ExpressiveCaptionsPreferenceFragment expressiveCaptionsPreferenceFragment = this.a;
                    expressiveCaptionsPreferenceFragment.d.j(((Boolean) obj).booleanValue());
                    expressiveCaptionsPreferenceFragment.ag.w(preference.q, dor.u(preference));
                    return true;
                }
                ExpressiveCaptionsPreferenceFragment expressiveCaptionsPreferenceFragment2 = this.a;
                expressiveCaptionsPreferenceFragment2.ae.j(((Boolean) obj).booleanValue());
                expressiveCaptionsPreferenceFragment2.ag.w(preference.q, dor.u(preference));
                return true;
            }
        };
        this.af.n(this);
        aI();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        ((lpe) ((lpe) ah.c()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ec/ExpressiveCaptionsPreferenceFragment", "onSharedPreferenceChanged", 88, "ExpressiveCaptionsPreferenceFragment.java")).v("onSharedPreferenceChanged(), key: %s", str);
        if (this.c.q.equals(str)) {
            aI();
        } else if (this.d.q.equals(str)) {
            this.d.j(this.af.J());
            aG();
        } else if (this.ae.q.equals(str)) {
            this.ae.j(this.af.I());
            aG();
        }
    }
}
