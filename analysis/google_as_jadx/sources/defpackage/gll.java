package defpackage;

import androidx.preference.Preference;
import com.google.android.as.R;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: gll  reason: default package */
/* loaded from: classes.dex */
final class gll implements aec {
    final /* synthetic */ glm a;

    public gll(glm glmVar) {
        this.a = glmVar;
    }

    @Override // defpackage.aec
    public final boolean a(Preference preference, Object obj) {
        ((lpe) ((lpe) this.a.c.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment$DownloadSettingChangeListener", "onPreferenceChange", 154, "SettingsFragment.java")).v("DownloadSettingChangeListener#onPreferenceChange: %s", obj);
        jnl b = jnl.b(Integer.parseInt(obj.toString()));
        if (b == null || b.equals(jnl.SETTING_UNSPECIFIED)) {
            if (dph.b(this.a.u())) {
                b = jnl.MANUAL_UPDATES_ONLY;
            } else {
                b = jnl.WIFI_ONLY;
            }
            ((lpe) ((lpe) this.a.c.h()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment$DownloadSettingChangeListener", "onPreferenceChange", 162, "SettingsFragment.java")).G("AutoUpdate Setting did not resolve to a valid value: '%s'. Defaulting to %s.", obj, b);
        }
        glm glmVar = this.a;
        Preference l = glmVar.e().l(glmVar.N(R.string.auto_update_key));
        if (l == null) {
            ((lpe) ((lpe) this.a.c.g()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment$DownloadSettingChangeListener", "onPreferenceChange", 171, "SettingsFragment.java")).s("No auto_update_key preference found for preference change. Settings page may not function correctly.");
            return true;
        }
        l.F(false);
        glx aF = this.a.aF();
        if (aF.c.isEmpty()) {
            aF.c = Optional.of(new glt(aF));
        }
        oan oanVar = aF.e;
        mns createBuilder = gkn.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        gkn gknVar = (gkn) createBuilder.b;
        gknVar.c = b.e;
        gknVar.b = 1 | gknVar.b;
        knj.E(oax.a(oanVar.a.a(gkb.d(), oanVar.b), (gkn) createBuilder.m()), new glr(aF, b), aF.b);
        return false;
    }
}
