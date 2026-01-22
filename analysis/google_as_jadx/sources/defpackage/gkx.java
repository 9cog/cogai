package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import com.google.android.apps.miphone.aiai.speech.languagepacks.settings.ui.DownloadedLanguageDialogPreference;
import com.google.android.apps.miphone.aiai.speech.languagepacks.settings.ui.NonDownloadedLanguageDialogPreference;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.function.Consumer;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: gkx  reason: default package */
/* loaded from: classes.dex */
public final class gkx extends gla {
    private static final lph ae = fmb.a;
    public static final /* synthetic */ int d = 0;
    private Optional ag;
    private Optional ah;
    public icq c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static lgq aD(lgq lgqVar, final Context context, final String str) {
        Stream map = Collection.EL.stream(lgqVar).map(new Function() { // from class: gku
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                gly glyVar = (gly) obj;
                int i = gkx.d;
                Context context2 = context;
                DownloadedLanguageDialogPreference downloadedLanguageDialogPreference = new DownloadedLanguageDialogPreference(context2, glyVar);
                gma.c(downloadedLanguageDialogPreference, glyVar, context2, str);
                gma.a(downloadedLanguageDialogPreference, glyVar, context2);
                return downloadedLanguageDialogPreference;
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i = lgq.d;
        return (lgq) map.collect(led.a);
    }

    @Override // defpackage.jxb, defpackage.aen, defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Optional.ofNullable(C()).ifPresent(new Consumer() { // from class: gkt
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i = gkx.d;
                ((ah) obj).setTitle(R.string.add_language_title);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return super.H(layoutInflater, viewGroup, bundle);
    }

    @Override // defpackage.aen
    public final void ax(Bundle bundle, String str) {
        ((lpe) ((lpe) ae.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AddLanguagesFragment", "onCreatePreferences", 114, "AddLanguagesFragment.java")).s("#onCreatePreferences AddLanguagesFragment");
        aA(R.xml.add_languages_settings, str);
        PreferenceScreen e = e();
        Optional of = Optional.of((PreferenceCategory) e.l(N(R.string.your_languages_key)));
        this.ah = of;
        ((PreferenceGroup) of.get()).c = false;
        Optional of2 = Optional.of((PreferenceCategory) e.l(N(R.string.available_languages_key)));
        this.ag = of2;
        ((PreferenceGroup) of2.get()).c = false;
    }

    @Override // defpackage.aen, defpackage.aew
    public final void ay(Preference preference) {
        lph lphVar = ae;
        ((lpe) ((lpe) lphVar.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AddLanguagesFragment", "onDisplayPreferenceDialog", 135, "AddLanguagesFragment.java")).s("#onDisplayPreferenceDialog");
        if (F().e(preference.q) != null) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AddLanguagesFragment", "onDisplayPreferenceDialog", 138, "AddLanguagesFragment.java")).v("onDisplayPreferenceDialog did not find fragment with tag %s", preference.q);
        } else if (preference instanceof DownloadedLanguageDialogPreference) {
            ((lpe) ((lpe) lphVar.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AddLanguagesFragment", "onDisplayPreferenceDialog", 144, "AddLanguagesFragment.java")).s("onDisplayPreferenceDialog DownloadedLanguageDialogPreference");
            gkz aB = gkz.aB(preference.q);
            aB.ap(this);
            aB.p(F(), preference.q);
        } else if (preference instanceof NonDownloadedLanguageDialogPreference) {
            ((lpe) ((lpe) lphVar.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AddLanguagesFragment", "onDisplayPreferenceDialog", 149, "AddLanguagesFragment.java")).s("onDisplayPreferenceDialog NondownloadedLanguageDialogPreference");
            String str = preference.q;
            glh glhVar = new glh();
            Bundle bundle = new Bundle();
            bundle.putString("key", str);
            glhVar.aa(bundle);
            glhVar.ap(this);
            glhVar.p(F(), preference.q);
        }
    }

    @Override // defpackage.jxb, defpackage.aen, defpackage.ac
    public final void g(Bundle bundle) {
        ((lpe) ((lpe) ae.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/AddLanguagesFragment", "onCreate", 40, "AddLanguagesFragment.java")).s("#onCreate AddLanguagesFragment");
        super.g(bundle);
        this.c.m(D()).a().d(this, new abm() { // from class: gkw
            /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Collection, java.lang.Object] */
            @Override // defpackage.abm
            public final void a(Object obj) {
                final gkx gkxVar = gkx.this;
                icq icqVar = (icq) obj;
                lgq aD = gkx.aD((lgq) icqVar.b, gkxVar.u(), "add-settings-downloaded-");
                Stream map = Collection.EL.stream(icqVar.a).map(new Function() { // from class: gkv
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        gkx gkxVar2 = gkx.this;
                        gly glyVar = (gly) obj2;
                        NonDownloadedLanguageDialogPreference nonDownloadedLanguageDialogPreference = new NonDownloadedLanguageDialogPreference(gkxVar2.u(), glyVar);
                        gma.c(nonDownloadedLanguageDialogPreference, glyVar, gkxVar2.u(), "add-settings-nondownloaded-");
                        gma.a(nonDownloadedLanguageDialogPreference, glyVar, gkxVar2.u());
                        return nonDownloadedLanguageDialogPreference;
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                int i = lgq.d;
                gma.b((PreferenceCategory) gkxVar.e().l(gkxVar.N(R.string.your_languages_key)), aD);
                gma.b((PreferenceCategory) gkxVar.e().l(gkxVar.N(R.string.available_languages_key)), (lgq) map.collect(led.a));
            }
        });
    }
}
