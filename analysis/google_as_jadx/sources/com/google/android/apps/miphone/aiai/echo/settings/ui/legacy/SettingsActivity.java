package com.google.android.apps.miphone.aiai.echo.settings.ui.legacy;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class SettingsActivity extends fiw {
    public ebm q;

    @Override // defpackage.fiw, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ck bk = bk();
        if (bk != null) {
            bk.d(true);
        }
        setContentView(R.layout.echo_settings_activity);
        setTitle(R.string.echo_suggestion_pref_screen_title);
        View findViewById = findViewById(R.id.video_view_animation);
        ogo.d(findViewById, "findViewById(...)");
        s();
        findViewById.setVisibility(8);
        fiz fizVar = new fiz(this, 2);
        SettingsFragment settingsFragment = (SettingsFragment) bj().e("echo");
        if (settingsFragment != null) {
            SettingsFragment.aG(settingsFragment, 5, new fiz(fizVar, 1), 4);
        } else {
            int i = SettingsFragment.ah;
            settingsFragment = doz.k(R.xml.echo_settings, 5, new fiz(fizVar, 0), null);
        }
        d dVar = new d(bj());
        dVar.s(R.id.echo_fragment_container, settingsFragment, "echo");
        dVar.i();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ogo.e(menuItem, "item");
        if (menuItem.getItemId() == 16908332) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public final void s() {
        if (this.q != null) {
            return;
        }
        ogo.h("buildInfo");
    }
}
