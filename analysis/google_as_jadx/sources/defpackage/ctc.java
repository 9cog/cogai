package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: ctc  reason: default package */
/* loaded from: classes.dex */
public final class ctc {
    static final lgy a = lgy.l("asr", "asr_model", "punctuation", "punctuation_model", "sound", "sound_model");
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Locale locale) {
        return "captions_i18n_v0_".concat(String.valueOf(locale.toLanguageTag()));
    }

    public static String b(cre creVar) {
        if (creVar == cre.FOREGROUND) {
            return "captions_i18n_v0_foreground";
        }
        return "captions_i18n_v0_background";
    }
}
