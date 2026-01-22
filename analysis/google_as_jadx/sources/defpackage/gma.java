package defpackage;

import android.content.Context;
import androidx.preference.DialogPreference;
import androidx.preference.PreferenceCategory;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: gma  reason: default package */
/* loaded from: classes.dex */
public final class gma {
    private static final lob a = lob.m("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/utils/LanguagePackListPreferenceHelper");

    public static void a(DialogPreference dialogPreference, gly glyVar, Context context) {
        int a2 = glyVar.a() - 1;
        if (a2 != 1) {
            if (a2 != 2) {
                dialogPreference.G(R.drawable.quantum_gm_ic_download_done_googblue_24);
                return;
            } else {
                dialogPreference.H(gkb.j(context));
                return;
            }
        }
        dialogPreference.G(R.drawable.quantum_gm_ic_download_for_offline_googblue_24);
    }

    public static void b(PreferenceCategory preferenceCategory, lgq lgqVar) {
        if (preferenceCategory == null) {
            ((lnz) ((lnz) ((lnz) a.g().h(lpi.a, "LPListPreferenceHelper")).k(lpd.MEDIUM)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/utils/LanguagePackListPreferenceHelper", "maybeReplaceAllPreferences", 76, "LanguagePackListPreferenceHelper.java")).s("LanguagePack Settings page error: languagesPreferences was null");
            return;
        }
        preferenceCategory.ac();
        Objects.requireNonNull(preferenceCategory);
        Collection.EL.forEach(lgqVar, new glz(preferenceCategory, 1));
    }

    public static final void c(DialogPreference dialogPreference, gly glyVar, Context context, String str) {
        String str2 = glyVar.b.e;
        dialogPreference.I(str.concat(String.valueOf(str2)));
        dialogPreference.L(str2);
        Optional k = gkb.k(context, glyVar.b);
        Objects.requireNonNull(dialogPreference);
        k.ifPresent(new glz(dialogPreference, 0));
    }
}
