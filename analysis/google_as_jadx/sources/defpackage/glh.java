package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import com.google.android.apps.miphone.aiai.speech.languagepacks.settings.ui.NonDownloadedLanguageDialogPreference;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: glh  reason: default package */
/* loaded from: classes.dex */
public final class glh extends gld {
    private static final lph af = lph.o("NDLangDialogFrag");
    public icq ae;

    private static boolean aD(NonDownloadedLanguageDialogPreference nonDownloadedLanguageDialogPreference) {
        if (nonDownloadedLanguageDialogPreference.f.a() != 3) {
            return false;
        }
        return true;
    }

    @Override // defpackage.aeg
    public final void aP(ct ctVar) {
        ((lpe) ((lpe) af.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogFragment", "onPrepareDialogBuilder", 42, "NonDownloadedLanguageDialogFragment.java")).s("#onPrepareDialogBuilder");
        NonDownloadedLanguageDialogPreference nonDownloadedLanguageDialogPreference = (NonDownloadedLanguageDialogPreference) aA();
        gly glyVar = nonDownloadedLanguageDialogPreference.f;
        Context u = u();
        if (aD(nonDownloadedLanguageDialogPreference)) {
            String string = u.getString(R.string.pending_title, glyVar.b.e);
            gkk gkkVar = glyVar.b;
            gkb.m(ctVar, this, string, u.getString(R.string.pending_language_pack_details, gkkVar.e, gkb.k(u, gkkVar)), u.getString(R.string.stop_pending_download_prompt), u.getString(R.string.cancel_prompt));
            return;
        }
        gkb.m(ctVar, this, u.getString(R.string.asr_settings_download_title, glyVar.b.e), u.getString(R.string.asr_settings_download_language_pack_details, gkb.k(u, glyVar.b)), u.getString(R.string.asr_settings_download_prompt), u.getString(R.string.cancel_prompt));
    }

    @Override // defpackage.aeg, android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        lph lphVar = af;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogFragment", "onClick", 83, "NonDownloadedLanguageDialogFragment.java")).s("#onClick");
        if (i != -1) {
            return;
        }
        NonDownloadedLanguageDialogPreference nonDownloadedLanguageDialogPreference = (NonDownloadedLanguageDialogPreference) aA();
        if (aD(nonDownloadedLanguageDialogPreference)) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogFragment", "onClick", 92, "NonDownloadedLanguageDialogFragment.java")).s("#onClick starting LP uninstall");
            this.ae.m(D()).d(nonDownloadedLanguageDialogPreference.f.b);
            return;
        }
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/NonDownloadedLanguageDialogFragment", "onClick", 98, "NonDownloadedLanguageDialogFragment.java")).s("#onClick starting LP download");
        this.ae.m(D()).b(nonDownloadedLanguageDialogPreference.f.b);
        nonDownloadedLanguageDialogPreference.H(gkb.j(u()));
        nonDownloadedLanguageDialogPreference.f.a = true;
    }

    @Override // defpackage.aeg
    public final void ax(boolean z) {
    }
}
