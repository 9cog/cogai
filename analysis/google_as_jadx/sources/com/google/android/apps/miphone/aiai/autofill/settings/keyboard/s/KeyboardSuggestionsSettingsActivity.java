package com.google.android.apps.miphone.aiai.autofill.settings.keyboard.s;

import android.os.Bundle;
import androidx.preference.SwitchPreference;
import androidx.preference.TwoStatePreference;
import com.android.settingslib.widget.MainSwitchPreference;
import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class KeyboardSuggestionsSettingsActivity extends bin {
    @Override // defpackage.bin, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle(R.string.keyboard_suggestions_settings_activity_title);
        setContentView(R.layout.keyboard_suggestions_settings_activity);
        SettingsFragment settingsFragment = (SettingsFragment) bj().e("keyboard_suggestions");
        if (settingsFragment != null) {
            SettingsFragment.aG(settingsFragment, 1, null, 6);
        } else {
            oft oftVar = new oft() { // from class: caf
                @Override // defpackage.oft
                public final Object a(Object obj) {
                    SettingsFragment settingsFragment2 = (SettingsFragment) obj;
                    MainSwitchPreference mainSwitchPreference = (MainSwitchPreference) settingsFragment2.a(settingsFragment2.N(R.string.setting_autofill_enabled));
                    final SwitchPreference switchPreference = (SwitchPreference) settingsFragment2.a(settingsFragment2.N(R.string.setting_autofill_smart_reply_enabled));
                    if (mainSwitchPreference != null && switchPreference != null) {
                        switchPreference.M(((TwoStatePreference) mainSwitchPreference).a);
                        mainSwitchPreference.ae(new bjc() { // from class: cae
                            @Override // defpackage.bjc
                            public final void aR(boolean z) {
                                SwitchPreference.this.M(z);
                            }
                        });
                        return ocn.a;
                    }
                    return ocn.a;
                }
            };
            int i = SettingsFragment.ah;
            settingsFragment = doz.k(R.xml.smart_reply_settings, 1, null, oftVar);
        }
        d dVar = new d(bj());
        dVar.s(R.id.fragment_container, settingsFragment, "keyboard_suggestions");
        dVar.i();
    }
}
