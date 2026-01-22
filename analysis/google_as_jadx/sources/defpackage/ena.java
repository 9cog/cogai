package defpackage;

import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import androidx.preference.TwoStatePreference;
import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
/* compiled from: PG */
/* renamed from: ena  reason: default package */
/* loaded from: classes.dex */
public final class ena extends ogp implements ofi {
    final /* synthetic */ boolean a;
    final /* synthetic */ SettingsFragment b;
    final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ena(boolean z, SettingsFragment settingsFragment, String str) {
        super(0);
        this.a = z;
        this.b = settingsFragment;
        this.c = str;
    }

    @Override // defpackage.ofi
    public final /* bridge */ /* synthetic */ Object a() {
        SwitchPreference switchPreference;
        if (this.a) {
            SettingsFragment settingsFragment = this.b;
            Preference l = settingsFragment.e().l(this.c);
            if (l instanceof SwitchPreference) {
                switchPreference = (SwitchPreference) l;
            } else {
                switchPreference = null;
            }
            if (switchPreference != null) {
                switchPreference.j(!((TwoStatePreference) switchPreference).a);
            }
        }
        return ocn.a;
    }
}
