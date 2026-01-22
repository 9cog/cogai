package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.Collections;
import java.util.List;
import m9.b;
/* loaded from: classes.dex */
public class NewHtcHomeBadger implements m9.a {
    @Override // m9.a
    public List<String> a() {
        return Collections.singletonList("com.htc.launcher");
    }

    @Override // m9.a
    public void b(Context context, ComponentName componentName, int i10) {
        boolean z9;
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", componentName.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i10);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", componentName.getPackageName());
        intent2.putExtra("count", i10);
        boolean z10 = false;
        try {
            o9.a.c(context, intent);
            z9 = true;
        } catch (b unused) {
            z9 = false;
        }
        try {
            o9.a.c(context, intent2);
            z10 = true;
        } catch (b unused2) {
        }
        if (z9 || z10) {
            return;
        }
        throw new b("unable to resolve intent: " + intent2.toString());
    }
}
