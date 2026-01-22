package com.google.android.apps.miphone.aiai.settings.ui.user;

import android.os.Bundle;
import com.google.android.apps.miphone.aiai.settings.ui.user.AsiSettingsActivity;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AsiSettingsActivity extends gfx {
    public egr p;
    public eqg q;

    @Override // defpackage.gfx, defpackage.bin, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        eqg eqgVar = this.q;
        eqgVar.a("AsiSettingsActivity", "onCreate");
        eqgVar.h(new Runnable() { // from class: gfk
            @Override // java.lang.Runnable
            public final void run() {
                AsiSettingsActivity asiSettingsActivity = AsiSettingsActivity.this;
                egr egrVar = asiSettingsActivity.p;
                mns createBuilder = bgp.a.createBuilder();
                mrz mrzVar = mrz.ASI_SETTINGS_OPENED;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                bgp bgpVar = (bgp) createBuilder.b;
                bgpVar.c = mrzVar.bu;
                bgpVar.b |= 1;
                egrVar.s((bgp) createBuilder.m());
                ((lpe) fly.a.l().j("com/google/android/apps/miphone/aiai/settings/ui/user/AsiSettingsActivity", "onCreate", 45, "AsiSettingsActivity.java")).s("ASI settings opened");
                asiSettingsActivity.setTitle(R.string.asi_settings_activity_title);
                asiSettingsActivity.setContentView(R.layout.privacy_hub_settings_activity_oem);
                d dVar = new d(asiSettingsActivity.bj());
                dVar.n(R.id.fragment_container, new gfl());
                dVar.i();
            }
        });
    }
}
