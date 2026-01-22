package com.google.android.apps.miphone.aiai.settings.ui.quicksettings;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class QuickSettingsTileDispatchActivity extends gfj {
    public Map q;

    @Override // defpackage.gfj, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent data = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.parse("package:".concat(String.valueOf(getPackageName()))));
        ComponentName componentName = (ComponentName) getIntent().getParcelableExtra("android.intent.extra.COMPONENT_NAME");
        if (componentName != null) {
            String className = componentName.getClassName();
            Iterator it = ((lgy) this.q).keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Class cls = (Class) it.next();
                if (cls.getName().equals(className)) {
                    data = ((Intent) this.q.get(cls)).setPackage(getPackageName());
                    break;
                }
            }
        }
        startActivity(data.putExtra("android.intent.extra.COMPONENT_NAME", componentName));
        finish();
    }
}
