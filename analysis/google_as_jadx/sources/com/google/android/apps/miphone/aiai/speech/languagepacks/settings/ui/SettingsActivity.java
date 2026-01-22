package com.google.android.apps.miphone.aiai.speech.languagepacks.settings.ui;

import android.os.Bundle;
import android.view.MenuItem;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class SettingsActivity extends glf {
    private final lph q = fmb.a;

    @Override // defpackage.glf, defpackage.bin, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((lpe) ((lpe) this.q.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsActivity", "onCreate", 57, "SettingsActivity.java")).s("#onCreate SettingsActivity");
        setContentView(R.layout.activity_language_pack_settings);
        d dVar = new d(bj());
        dVar.u(R.id.language_pack_settings_fragment_container, new glm());
        dVar.q("LanguagePackSettings");
        dVar.i();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
            return true;
        }
        onOptionsItemSelected(menuItem);
        return true;
    }
}
