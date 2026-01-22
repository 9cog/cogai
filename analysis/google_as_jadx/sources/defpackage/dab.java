package defpackage;

import com.android.settingslib.widget.TwoTargetSwitchPreference;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.CaptionsAdditionalSettingsPreferenceFragment;
import com.google.android.as.R;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dab  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dab implements Consumer {
    public final /* synthetic */ CaptionsAdditionalSettingsPreferenceFragment a;
    private final /* synthetic */ int b;

    public /* synthetic */ dab(CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment, int i) {
        this.b = i;
        this.a = captionsAdditionalSettingsPreferenceFragment;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.b != 0) {
            CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment = this.a;
            captionsAdditionalSettingsPreferenceFragment.ai = (TwoTargetSwitchPreference) captionsAdditionalSettingsPreferenceFragment.a(captionsAdditionalSettingsPreferenceFragment.N(R.string.captions_settings_ec_effects_switch_key));
            ((dah) obj).a(captionsAdditionalSettingsPreferenceFragment.ai);
            captionsAdditionalSettingsPreferenceFragment.ai.M(true);
            captionsAdditionalSettingsPreferenceFragment.af.M(false);
            return;
        }
        ((dau) obj).e(this.a.d);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.b != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
