package com.google.android.apps.miphone.aiai.speech.languagepacks.settings.ui;

import android.content.Context;
import android.widget.ImageView;
import androidx.preference.DialogPreference;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class NonDownloadedLanguageDialogPreference extends DialogPreference {
    public final gly f;
    private final Context g;

    public NonDownloadedLanguageDialogPreference(Context context, gly glyVar) {
        super(context);
        this.f = glyVar;
        this.g = context;
    }

    @Override // androidx.preference.Preference
    public final void a(afc afcVar) {
        super.a(afcVar);
        gkb.l(this.g, (ImageView) afcVar.C(16908294));
    }

    @Override // androidx.preference.Preference
    protected final void i(Object obj) {
        Y();
    }
}
