package com.google.android.apps.miphone.aiai.settings.ui.user;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class UserSettingsActivity extends ggd {
    @Override // defpackage.cx
    public final boolean g() {
        onBackPressed();
        return true;
    }

    @Override // defpackage.ggd, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.user_settings_activity);
        ck bk = bk();
        if (bk != null) {
            bk.d(true);
        }
        d dVar = new d(bj());
        dVar.n(R.id.fragment_container, new ggh());
        dVar.i();
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        new MenuInflater(this).inflate(R.menu.user_settings_options, menu);
        menu.removeItem(R.id.advanced_settings);
        return menu.hasVisibleItems();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.advanced_settings) {
            return false;
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
