package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.preference.Preference;
import com.android.settingslib.widget.TwoTargetSwitchPreference;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsactivity.ec.ExpressiveCaptionsSettingsActivity;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: dar  reason: default package */
/* loaded from: classes.dex */
public final class dar implements SharedPreferences.OnSharedPreferenceChangeListener, dah {
    public static final lph a = flc.a;
    public TwoTargetSwitchPreference b;
    private final cpc c;

    public dar(cpc cpcVar) {
        this.c = cpcVar;
    }

    @Override // defpackage.dah
    public final void a(TwoTargetSwitchPreference twoTargetSwitchPreference) {
        this.b = twoTargetSwitchPreference;
        this.b.L(twoTargetSwitchPreference.i.getString(R.string.captions_settings_ec_switch_title));
        this.b.n(twoTargetSwitchPreference.i.getString(R.string.captions_settings_ec_switch_summary));
        this.b.M(true);
        this.b.o(this.c.H());
        TwoTargetSwitchPreference twoTargetSwitchPreference2 = this.b;
        twoTargetSwitchPreference2.n = new aed() { // from class: dap
            @Override // defpackage.aed
            public final void a(Preference preference) {
                lph lphVar = dar.a;
                Intent intent = new Intent();
                Context context = preference.i;
                intent.setClass(context, ExpressiveCaptionsSettingsActivity.class);
                if (context instanceof Application) {
                    ((lpe) dar.a.l().j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ecimpl/ExpressiveCaptionSettingsAttacherImpl", "attachToPreference", 50, "ExpressiveCaptionSettingsAttacherImpl.java")).s("Context is an Application");
                    intent.setFlags(268435456);
                }
                context.startActivity(intent);
            }
        };
        twoTargetSwitchPreference2.m = new aec() { // from class: daq
            @Override // defpackage.aec
            public final boolean a(Preference preference, Object obj) {
                TwoTargetSwitchPreference twoTargetSwitchPreference3 = dar.this.b;
                if (twoTargetSwitchPreference3 != null) {
                    twoTargetSwitchPreference3.o(((Boolean) obj).booleanValue());
                    return true;
                }
                return true;
            }
        };
        this.c.n(this);
    }

    @Override // defpackage.dah
    public final void b() {
        this.c.x(this);
        TwoTargetSwitchPreference twoTargetSwitchPreference = this.b;
        if (twoTargetSwitchPreference != null) {
            twoTargetSwitchPreference.m = null;
            twoTargetSwitchPreference.n = null;
            this.b = null;
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        TwoTargetSwitchPreference twoTargetSwitchPreference = this.b;
        if (twoTargetSwitchPreference != null && twoTargetSwitchPreference.q.equals(str)) {
            this.b.o(this.c.H());
        }
    }
}
