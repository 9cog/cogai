package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: dhf  reason: default package */
/* loaded from: classes.dex */
public final class dhf implements dgn {
    public static final lph a = flc.a;
    public final cpc b;
    public final dgk c;

    public dhf(dgk dgkVar, cpc cpcVar) {
        this.b = cpcVar;
        this.c = dgkVar;
    }

    @Override // defpackage.dgn
    public final String a(Locale locale) {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsVoicesManagerNonPersistentImpl", "defaultVoiceForLocale", 32, "TtsVoicesManagerNonPersistentImpl.java")).v("TtsVoicesManagerNonPersistentImpl::defaultVoiceForLocale(): Locale: %s. ", locale);
        if (!this.c.e()) {
            ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsVoicesManagerNonPersistentImpl", "defaultVoiceForLocale", 36, "TtsVoicesManagerNonPersistentImpl.java")).s("TtsVoicesManagerNonPersistentImpl::defaultVoiceForLocale(): synthesizer is not initialized.");
            return null;
        }
        String i = this.b.i(locale);
        lgq lgqVar = (lgq) this.c.a(new lmy(locale), Integer.MAX_VALUE).get(locale);
        if (lgqVar != null && !lgqVar.isEmpty()) {
            if (i == null || !lgqVar.contains(i)) {
                ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsVoicesManagerNonPersistentImpl", "defaultVoiceForLocale", 56, "TtsVoicesManagerNonPersistentImpl.java")).G("TtsVoicesManagerNonPersistentImpl::defaultVoiceForLocale(): Locale: %s. Updated default voice: %s", locale, lgqVar.get(0));
                this.b.q(locale, (String) lgqVar.get(0));
                i = (String) lgqVar.get(0);
            }
            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsVoicesManagerNonPersistentImpl", "defaultVoiceForLocale", 64, "TtsVoicesManagerNonPersistentImpl.java")).G("TtsVoicesManagerNonPersistentImpl::defaultVoiceForLocale(): New default %s voice: %s.", locale, i);
            return i;
        }
        ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsVoicesManagerNonPersistentImpl", "defaultVoiceForLocale", 47, "TtsVoicesManagerNonPersistentImpl.java")).v("TtsVoicesManagerNonPersistentImpl::defaultVoiceForLocale(): Voices are not available for locale: %s", locale);
        return null;
    }
}
