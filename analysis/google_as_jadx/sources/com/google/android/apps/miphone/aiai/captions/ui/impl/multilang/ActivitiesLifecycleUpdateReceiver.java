package com.google.android.apps.miphone.aiai.captions.ui.impl.multilang;

import android.content.Context;
import android.content.Intent;
/* compiled from: PG */
/* loaded from: classes.dex */
public class ActivitiesLifecycleUpdateReceiver extends dmn {
    private static final lph d = flc.a;
    public kbj a;

    private static final String a(Intent intent) {
        return hgz.ax(intent.getStringExtra("extra_activity_name"));
    }

    @Override // defpackage.dmn, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        char c;
        if (!this.b) {
            synchronized (this.c) {
                if (!this.b) {
                    ((dmh) ogl.Y(context)).W(this);
                    this.b = true;
                }
            }
        }
        String action = intent.getAction();
        if (action == null) {
            ((lpe) ((lpe) d.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver", "onReceive", 66, "ActivitiesLifecycleUpdateReceiver.java")).s("unexpected null action received");
            return;
        }
        int hashCode = action.hashCode();
        if (hashCode != -1459931471) {
            if (hashCode != -943890311) {
                if (hashCode == -931024443 && action.equals("com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STOPPED")) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (action.equals("com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STARTED")) {
                    c = 1;
                }
                c = 65535;
            }
        } else {
            if (action.equals("com.google.android.apps.miphone.aiai.translate.FIRST_TIME_USE")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    ((lpe) ((lpe) d.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver", "onReceive", 85, "ActivitiesLifecycleUpdateReceiver.java")).s("unexpected action received");
                    return;
                } else {
                    this.a.g().i(a(intent));
                    return;
                }
            }
            this.a.g().h(a(intent));
            return;
        }
        this.a.g().q();
        this.a.g().i("TranslateBottomSheetActivity");
    }
}
