package com.google.android.apps.miphone.aiai.speech.languagepacks.settings.ui;

import android.content.Context;
import android.widget.ImageView;
import androidx.preference.DialogPreference;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class DownloadedLanguageDialogPreference extends DialogPreference {
    private static final lph g = lph.o("DownloadedLPDialogPref");
    public final gly f;
    private final Context h;

    public DownloadedLanguageDialogPreference(Context context, gly glyVar) {
        super(context);
        ((lpe) ((lpe) g.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference", "<init>", 24, "DownloadedLanguageDialogPreference.java")).s("DownloadedLanguageDialogPreference constructor");
        this.f = glyVar;
        this.h = context;
    }

    @Override // androidx.preference.Preference
    public final void a(afc afcVar) {
        super.a(afcVar);
        gkb.l(this.h, (ImageView) afcVar.C(16908294));
    }

    @Override // androidx.preference.Preference
    protected final void i(Object obj) {
        Y();
        gly glyVar = this.f;
        if (!glyVar.b.g && glyVar.c.isEmpty()) {
            F(false);
        }
    }
}
