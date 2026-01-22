package com.google.android.libraries.social.licenses;

import android.os.Bundle;
import android.view.MenuItem;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class LicenseMenuActivity extends cx {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.libraries_social_licenses_license_menu_activity);
        if (bk() != null) {
            bk().d(true);
        }
        bd bj = bj();
        if (!(bj.d(R.id.license_menu_fragment_container) instanceof jko)) {
            jko jkoVar = new jko();
            d dVar = new d(bj);
            dVar.n(R.id.license_menu_fragment_container, jkoVar);
            dVar.c();
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
