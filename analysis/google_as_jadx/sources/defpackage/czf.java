package defpackage;

import com.google.android.apps.miphone.aiai.captions.settingsui.settingsactivity.CaptionsSettingsActivity;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.CaptionsAdditionalSettingsPreferenceFragment;
/* compiled from: PG */
/* renamed from: czf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class czf implements abm {
    public final /* synthetic */ CaptionsSettingsActivity a;
    private final /* synthetic */ int b;

    public /* synthetic */ czf(CaptionsSettingsActivity captionsSettingsActivity, int i) {
        this.b = i;
        this.a = captionsSettingsActivity;
    }

    @Override // defpackage.abm
    public final void a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (((Boolean) obj).booleanValue()) {
                    CaptionsSettingsActivity captionsSettingsActivity = this.a;
                    CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment = captionsSettingsActivity.F;
                    if (captionsAdditionalSettingsPreferenceFragment != null) {
                        captionsAdditionalSettingsPreferenceFragment.aF();
                    }
                    captionsSettingsActivity.s();
                    return;
                }
                return;
            }
            int ordinal = ((cyp) obj).ordinal();
            CaptionsSettingsActivity captionsSettingsActivity2 = this.a;
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            return;
                        }
                    }
                }
                captionsSettingsActivity2.E.set(true);
                return;
            }
            captionsSettingsActivity2.E.set(false);
            return;
        }
        this.a.h(((Boolean) obj).booleanValue());
    }
}
