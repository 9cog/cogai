package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.function.Consumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dbu  reason: default package */
/* loaded from: classes.dex */
public final class dbu implements clw {
    final /* synthetic */ dbv a;

    public dbu(dbv dbvVar) {
        this.a = dbvVar;
    }

    @Override // defpackage.clo
    public final void aY(final lgy lgyVar) {
        ((lpe) ((lpe) dbv.a.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesViewModel$RemoteLanguageManagerChangeListener", "onLanguageStatesChanged", 201, "TtsVoicesViewModel.java")).t("TypingVoicesViewModel::onLanguageStatesChanged(): Size: %d", lgyVar.size());
        dbv dbvVar = this.a;
        dbvVar.i.a(dbvVar.e.b(), "TypingVoicesViewModel::onLanguageStatesChanged()", new Consumer() { // from class: dbs
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Void r8 = (Void) obj;
                dbv dbvVar2 = dbu.this.a;
                dgk dgkVar = dbvVar2.e;
                lgy lgyVar2 = lgyVar;
                lhz a = clu.a(lgyVar2);
                lgy a2 = dgkVar.a(a, Math.min(8, dbvVar2.j));
                ((lpe) ((lpe) dbv.a.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesViewModel", "handleLanguagesUpdate", 166, "TtsVoicesViewModel.java")).z("TypingVoicesViewModel::handleLanguagesUpdate(): Filtered size: %d. States: %s", a.size(), lgyVar2);
                dbvVar2.c.i(a);
                dbvVar2.d.i(a2);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        }, new dbt(0));
    }

    @Override // defpackage.clw
    public final void j(Locale locale) {
        ((lpe) ((lpe) dbv.a.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesViewModel$RemoteLanguageManagerChangeListener", "onUserSelectedAudioLanguageChanged", 177, "TtsVoicesViewModel.java")).v("TypingVoicesViewModel::onUserSelectedAudioLanguageChanged(): Selected: %s", locale);
        this.a.b.i(locale);
    }

    @Override // defpackage.clw
    public final void k(Optional optional, dzi dziVar) {
        ((lpe) ((lpe) dbv.a.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesViewModel$RemoteLanguageManagerChangeListener", "onDetectedAudioLanguageChanged", 187, "TtsVoicesViewModel.java")).G("TypingVoicesViewModel::onDetectedAudioLanguageChanged(): Detected: %s, switch %s", optional, dziVar);
        if (!optional.isEmpty()) {
            if (dziVar != dzi.SWITCH_SUCCEEDED && dziVar != dzi.NO_SWITCH_ALREADY_DETECTED) {
                return;
            }
            this.a.b.i((Locale) optional.get());
        }
    }

    @Override // defpackage.clw
    public final /* synthetic */ void a() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void f() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void g() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void i() {
    }

    @Override // defpackage.clo
    public final /* synthetic */ void c(boolean z) {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void d(Locale locale) {
    }
}
