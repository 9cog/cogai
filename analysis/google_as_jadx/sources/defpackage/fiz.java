package defpackage;

import androidx.preference.PreferenceCategory;
import androidx.preference.SwitchPreference;
import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
import com.google.android.apps.miphone.aiai.echo.settings.ui.legacy.BlockedAppMultiSelectListPreference;
import com.google.android.apps.miphone.aiai.echo.settings.ui.legacy.SettingsActivity;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: fiz  reason: default package */
/* loaded from: classes.dex */
public final class fiz extends ogp implements oft {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fiz(Object obj, int i) {
        super(1);
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, oft] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, oft] */
    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                ogo.e(settingsFragment, "it");
                SwitchPreference switchPreference = (SwitchPreference) settingsFragment.a(((SettingsActivity) this.a).getResources().getString(R.string.echo_pref_key_master_suggestions_enabled));
                BlockedAppMultiSelectListPreference blockedAppMultiSelectListPreference = (BlockedAppMultiSelectListPreference) settingsFragment.a(((SettingsActivity) this.a).getResources().getString(R.string.echo_pref_key_blocked_apps_multi_select));
                PreferenceCategory preferenceCategory = (PreferenceCategory) settingsFragment.a(((SettingsActivity) this.a).getResources().getString(R.string.echo_preference_category_title));
                ((SettingsActivity) this.a).s();
                if (switchPreference != null) {
                    switchPreference.M(true);
                }
                if (preferenceCategory != null) {
                    preferenceCategory.M(false);
                    return ocn.a;
                }
                return null;
            }
            SettingsFragment settingsFragment2 = (SettingsFragment) obj;
            ogo.e(settingsFragment2, "it");
            this.a.a(settingsFragment2);
            return ocn.a;
        }
        SettingsFragment settingsFragment3 = (SettingsFragment) obj;
        ogo.e(settingsFragment3, "it");
        this.a.a(settingsFragment3);
        return ocn.a;
    }
}
