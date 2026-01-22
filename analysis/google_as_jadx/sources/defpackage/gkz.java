package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.google.android.apps.miphone.aiai.speech.languagepacks.settings.ui.DownloadedLanguageDialogPreference;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: gkz  reason: default package */
/* loaded from: classes.dex */
public final class gkz extends glc {
    private static final lph ag = lph.o("DLangDialogFrag");
    public mar ae;
    public oan af;

    public static gkz aB(String str) {
        ((lpe) ((lpe) ag.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "create", 39, "DownloadedLanguageDialogFragment.java")).s("DownloadedLanguageDialogFragment constructor");
        gkz gkzVar = new gkz();
        Bundle bundle = new Bundle();
        bundle.putString("key", str);
        gkzVar.aa(bundle);
        return gkzVar;
    }

    private final glx aE() {
        return (glx) new acj(D(), new glu(this.af, this.ae)).a(glx.class);
    }

    private final void aF(DownloadedLanguageDialogPreference downloadedLanguageDialogPreference) {
        lph lphVar = ag;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onDownloadButtonClick", 111, "DownloadedLanguageDialogFragment.java")).s("#onClick starting LP download");
        if (downloadedLanguageDialogPreference.f.c.isEmpty()) {
            ((lpe) ((lpe) lphVar.g()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onDownloadButtonClick", 113, "DownloadedLanguageDialogFragment.java")).s("LP download requested on preference with no downloadable pack! The UI should not allow the user to do this.");
        }
        aE().b((gkk) downloadedLanguageDialogPreference.f.c.get());
        downloadedLanguageDialogPreference.H(gkb.j(u()));
        downloadedLanguageDialogPreference.f.a = true;
    }

    private final void aG(DownloadedLanguageDialogPreference downloadedLanguageDialogPreference) {
        lph lphVar = ag;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onUninstallButtonClick", 123, "DownloadedLanguageDialogFragment.java")).s("#onClick starting LP uninstall");
        if (!downloadedLanguageDialogPreference.f.b.g) {
            ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onUninstallButtonClick", 125, "DownloadedLanguageDialogFragment.java")).s("LP uninstall requested on preference that is not uninstallable! The UI should not allow the user to do this.");
        }
        aE().d(downloadedLanguageDialogPreference.f.b);
    }

    private static boolean aH(DownloadedLanguageDialogPreference downloadedLanguageDialogPreference) {
        return downloadedLanguageDialogPreference.f.b.g;
    }

    private static boolean aI(DownloadedLanguageDialogPreference downloadedLanguageDialogPreference) {
        if (downloadedLanguageDialogPreference.f.a() != 3) {
            return false;
        }
        return true;
    }

    private static boolean aJ(DownloadedLanguageDialogPreference downloadedLanguageDialogPreference) {
        if (downloadedLanguageDialogPreference.f.c.isPresent() && downloadedLanguageDialogPreference.f.a() == 2) {
            return true;
        }
        return false;
    }

    @Override // defpackage.aeg
    public final void aP(ct ctVar) {
        lph lphVar = ag;
        ((lpe) ((lpe) lphVar.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onPrepareDialogBuilder", 52, "DownloadedLanguageDialogFragment.java")).s("#onPrepareDialogBuilder");
        DownloadedLanguageDialogPreference downloadedLanguageDialogPreference = (DownloadedLanguageDialogPreference) aA();
        if (aI(downloadedLanguageDialogPreference)) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onPrepareDialogBuilder", 57, "DownloadedLanguageDialogFragment.java")).s("#onPrepareDialogBuilder download-pending dialog");
            Context u = u();
            gly glyVar = ((DownloadedLanguageDialogPreference) aA()).f;
            gkb.m(ctVar, this, u.getString(R.string.pending_title, glyVar.b.e), u.getString(R.string.pending_language_pack_details, glyVar.b.e, gkb.k(u, (gkk) glyVar.c.get())), u.getString(R.string.stop_pending_download_prompt), u.getString(R.string.cancel_prompt));
        } else if (aJ(downloadedLanguageDialogPreference) && aH(downloadedLanguageDialogPreference)) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onPrepareDialogBuilder", 60, "DownloadedLanguageDialogFragment.java")).s("#onPrepareDialogBuilder three-button dialog");
            gly glyVar2 = ((DownloadedLanguageDialogPreference) aA()).f;
            Context u2 = u();
            gkb.m(ctVar, this, u2.getString(R.string.asr_settings_download_title, glyVar2.b.e), u2.getString(R.string.asr_settings_download_language_pack_details, gkb.k(u2, (gkk) glyVar2.c.get())), u2.getString(R.string.asr_settings_download_prompt), u2.getString(R.string.uninstall_prompt));
            cp cpVar = ctVar.a;
            cpVar.k = cpVar.a.getText(R.string.cancel_prompt);
            cpVar.l = this;
        } else if (aJ(downloadedLanguageDialogPreference)) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onPrepareDialogBuilder", 63, "DownloadedLanguageDialogFragment.java")).s("#onPrepareDialogBuilder download-only dialog");
            gly glyVar3 = ((DownloadedLanguageDialogPreference) aA()).f;
            Context u3 = u();
            gkb.m(ctVar, this, u3.getString(R.string.asr_settings_download_title, glyVar3.b.e), u3.getString(R.string.asr_settings_download_language_pack_details, gkb.k(u3, (gkk) glyVar3.c.get())), u3.getString(R.string.asr_settings_download_prompt), u3.getString(R.string.cancel_prompt));
        } else if (aH(downloadedLanguageDialogPreference)) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onPrepareDialogBuilder", 66, "DownloadedLanguageDialogFragment.java")).s("#onPrepareDialogBuilder uninstall-only dialog");
            gly glyVar4 = ((DownloadedLanguageDialogPreference) aA()).f;
            Context u4 = u();
            gkb.m(ctVar, this, u4.getString(R.string.uninstall_title, glyVar4.b.e), u4.getString(R.string.uninstall_language_pack_details), u4.getString(R.string.uninstall_prompt), u4.getString(R.string.cancel_prompt));
        } else {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onPrepareDialogBuilder", 69, "DownloadedLanguageDialogFragment.java")).s("DownloadedLanguageDialogPreference cannot be mutated. This preference should be greyed out.");
        }
    }

    @Override // defpackage.aeg, android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        lph lphVar = ag;
        ((lpe) ((lpe) lphVar.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onClick", 77, "DownloadedLanguageDialogFragment.java")).t("#onClick: %d", i);
        DownloadedLanguageDialogPreference downloadedLanguageDialogPreference = (DownloadedLanguageDialogPreference) aA();
        if (aJ(downloadedLanguageDialogPreference) && aH(downloadedLanguageDialogPreference) && !aI(downloadedLanguageDialogPreference)) {
            ((lpe) ((lpe) lphVar.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onClick", 83, "DownloadedLanguageDialogFragment.java")).s("#onClick running for three-button dialog.");
            if (i == -1) {
                aF(downloadedLanguageDialogPreference);
                return;
            } else if (i == -2) {
                aG(downloadedLanguageDialogPreference);
                return;
            } else {
                return;
            }
        }
        ((lpe) ((lpe) lphVar.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onClick", 92, "DownloadedLanguageDialogFragment.java")).s("#onClick running for two-button dialog.");
        if (i == -1) {
            if (aI(downloadedLanguageDialogPreference)) {
                aG(downloadedLanguageDialogPreference);
            } else if (aJ(downloadedLanguageDialogPreference)) {
                aF(downloadedLanguageDialogPreference);
            } else if (aH(downloadedLanguageDialogPreference)) {
                aG(downloadedLanguageDialogPreference);
            } else {
                ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment", "onClick", 104, "DownloadedLanguageDialogFragment.java")).s("DownloadedLanguageDialogPreference cannot be mutated. It should be impossible for #onClick to have been triggered.");
            }
        }
    }

    @Override // defpackage.aeg
    public final void ax(boolean z) {
    }
}
