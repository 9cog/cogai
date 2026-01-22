package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import com.google.android.apps.miphone.aiai.speech.languagepacks.settings.ui.AutoUpdateDialogPreference;
import com.google.android.apps.miphone.aiai.speech.languagepacks.settings.ui.DownloadedLanguageDialogPreference;
import com.google.android.as.R;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: glm  reason: default package */
/* loaded from: classes.dex */
public final class glm extends glg {
    public oan ae;
    public final lph c = fmb.a;
    public mar d;

    @Override // defpackage.jxb, defpackage.aen, defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Optional.ofNullable(C()).ifPresent(new Consumer() { // from class: glj
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((ah) obj).setTitle(R.string.recognizer_service_label);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return super.H(layoutInflater, viewGroup, bundle);
    }

    public final glx aF() {
        return (glx) new acj(D(), new glu(this.ae, this.d)).a(glx.class);
    }

    @Override // defpackage.aen
    public final void ax(Bundle bundle, String str) {
        ((lpe) ((lpe) this.c.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment", "onCreatePreferences", 93, "SettingsFragment.java")).s("onCreatePreferences SettingsFragment");
        aA(R.xml.language_pack_settings, str);
        e().ad(2);
        PreferenceScreen e = e();
        Preference l = e.l(N(R.string.add_language_key));
        if (l != null) {
            l.n = new aed() { // from class: glk
                @Override // defpackage.aed
                public final void a(Preference preference) {
                    glm glmVar = glm.this;
                    ((lpe) ((lpe) glmVar.c.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment", "onCreatePreferences", 104, "SettingsFragment.java")).s("'Add a language' preference clicked");
                    d dVar = new d(glmVar.F());
                    dVar.u(R.id.language_pack_settings_fragment_container, new gkx());
                    dVar.t();
                    dVar.i = 4099;
                    dVar.q("Add a language");
                    dVar.i();
                }
            };
        }
        ((PreferenceGroup) Optional.of((PreferenceCategory) e.l(N(R.string.downloaded_languages_category))).get()).c = false;
        Preference l2 = e.l(N(R.string.auto_update_key));
        hgz.at(l2);
        AutoUpdateDialogPreference autoUpdateDialogPreference = (AutoUpdateDialogPreference) l2;
        ((ListPreference) autoUpdateDialogPreference).g = (CharSequence[]) AutoUpdateDialogPreference.D.toArray(new String[0]);
        autoUpdateDialogPreference.m = new gll(this);
    }

    @Override // defpackage.aen, defpackage.aew
    public final void ay(Preference preference) {
        ((lpe) ((lpe) this.c.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment", "onDisplayPreferenceDialog", 131, "SettingsFragment.java")).v("#onDisplayPreferenceDialog: %s", preference);
        if (F().e(preference.q) != null) {
            ((lpe) ((lpe) this.c.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment", "onDisplayPreferenceDialog", 134, "SettingsFragment.java")).v("Did not find preference fragment with tag %s", preference.q);
        } else if (preference instanceof AutoUpdateDialogPreference) {
            String str = preference.q;
            gky gkyVar = new gky();
            Bundle bundle = new Bundle();
            bundle.putString("key", str);
            gkyVar.aa(bundle);
            gkyVar.ap(this);
            gkyVar.p(F(), preference.q);
        } else if (preference instanceof DownloadedLanguageDialogPreference) {
            ((lpe) ((lpe) this.c.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment", "onDisplayPreferenceDialog", 143, "SettingsFragment.java")).s("onDisplayPreferenceDialog DownloadedLanguageDialogPreference");
            gkz aB = gkz.aB(preference.q);
            aB.ap(this);
            aB.p(F(), preference.q);
        }
    }

    @Override // defpackage.jxb, defpackage.aen, defpackage.ac
    public final void g(Bundle bundle) {
        super.g(bundle);
        glx aF = aF();
        if (aF.c.isEmpty()) {
            aF.c = Optional.of(new glt(aF));
        }
        ((abk) aF.c.get()).d(this, new abm(this) { // from class: gli
            public final /* synthetic */ glm a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                if (r2 != 0) {
                    jnl jnlVar = (jnl) obj;
                    glm glmVar = this.a;
                    AutoUpdateDialogPreference autoUpdateDialogPreference = (AutoUpdateDialogPreference) glmVar.e().l(glmVar.N(R.string.auto_update_key));
                    if (autoUpdateDialogPreference == null) {
                        ((lpe) ((lpe) glmVar.c.g()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment", "onCreate", 55, "SettingsFragment.java")).s("No auto_update_key preference found in #onCreate(). Settings page may not function correctly.");
                        return;
                    }
                    ((lpe) ((lpe) AutoUpdateDialogPreference.C.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AutoUpdateDialogPreference", "setValueAndSummary", 41, "AutoUpdateDialogPreference.java")).t("#setValueAndSummary: %d", jnlVar.e);
                    autoUpdateDialogPreference.o(Integer.toString(jnlVar.e));
                    autoUpdateDialogPreference.n(autoUpdateDialogPreference.l());
                    autoUpdateDialogPreference.F(true);
                    return;
                }
                glm glmVar2 = this.a;
                gma.b((PreferenceCategory) glmVar2.e().l(glmVar2.N(R.string.downloaded_languages_category)), gkx.aD((lgq) ((icq) obj).b, glmVar2.u(), "settings-downloaded-"));
            }
        });
        aF().a().d(this, new abm(this) { // from class: gli
            public final /* synthetic */ glm a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                if (r2 != 0) {
                    jnl jnlVar = (jnl) obj;
                    glm glmVar = this.a;
                    AutoUpdateDialogPreference autoUpdateDialogPreference = (AutoUpdateDialogPreference) glmVar.e().l(glmVar.N(R.string.auto_update_key));
                    if (autoUpdateDialogPreference == null) {
                        ((lpe) ((lpe) glmVar.c.g()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment", "onCreate", 55, "SettingsFragment.java")).s("No auto_update_key preference found in #onCreate(). Settings page may not function correctly.");
                        return;
                    }
                    ((lpe) ((lpe) AutoUpdateDialogPreference.C.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AutoUpdateDialogPreference", "setValueAndSummary", 41, "AutoUpdateDialogPreference.java")).t("#setValueAndSummary: %d", jnlVar.e);
                    autoUpdateDialogPreference.o(Integer.toString(jnlVar.e));
                    autoUpdateDialogPreference.n(autoUpdateDialogPreference.l());
                    autoUpdateDialogPreference.F(true);
                    return;
                }
                glm glmVar2 = this.a;
                gma.b((PreferenceCategory) glmVar2.e().l(glmVar2.N(R.string.downloaded_languages_category)), gkx.aD((lgq) ((icq) obj).b, glmVar2.u(), "settings-downloaded-"));
            }
        });
    }
}
