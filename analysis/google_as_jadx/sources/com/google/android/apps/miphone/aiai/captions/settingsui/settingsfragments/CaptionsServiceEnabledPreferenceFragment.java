package com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments;

import android.os.Bundle;
import com.android.settingslib.widget.IllustrationPreference;
import com.android.settingslib.widget.MainSwitchPreference;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.CaptionsServiceEnabledPreferenceFragment;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CaptionsServiceEnabledPreferenceFragment extends daj {
    public cot ae;
    public cnt af;
    public daf c;
    public MainSwitchPreference d;

    public final void aD() {
        boolean e = this.ae.e();
        this.d.j(e);
        daf dafVar = this.c;
        if (dafVar != null) {
            dafVar.r(e);
        }
    }

    @Override // defpackage.aen
    public final void ax(Bundle bundle, String str) {
        o(R.xml.pref_service_enabled);
        MainSwitchPreference mainSwitchPreference = (MainSwitchPreference) a(N(R.string.captions_settings_service_enabled_switch_key));
        this.d = mainSwitchPreference;
        mainSwitchPreference.ae(new bjc() { // from class: dag
            @Override // defpackage.bjc
            public final void aR(boolean z) {
                CaptionsServiceEnabledPreferenceFragment captionsServiceEnabledPreferenceFragment = CaptionsServiceEnabledPreferenceFragment.this;
                if (captionsServiceEnabledPreferenceFragment.ae.e() != z) {
                    captionsServiceEnabledPreferenceFragment.ae.g(z, "Toggle preference changed");
                    if (z) {
                        captionsServiceEnabledPreferenceFragment.af.b(1);
                    } else {
                        captionsServiceEnabledPreferenceFragment.af.h(1);
                    }
                    captionsServiceEnabledPreferenceFragment.c.r(z);
                }
            }
        });
        aD();
        IllustrationPreference illustrationPreference = (IllustrationPreference) a(N(R.string.captions_settings_illustration_key));
        hgz.at(illustrationPreference);
        illustrationPreference.j(R.string.captions_illustration_content_description);
    }
}
