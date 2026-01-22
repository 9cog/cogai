package com.google.android.apps.miphone.aiai.captions.notificationbroadcastreceiver;

import android.content.Context;
import android.content.Intent;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CaptionsNotificationBroadcastReceiver extends coz {
    private static final lph d = flc.a;
    public cot a;

    @Override // defpackage.coz, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (!this.b) {
            synchronized (this.c) {
                if (!this.b) {
                    ((coy) ogl.Y(context)).X(this);
                    this.b = true;
                }
            }
        }
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        if ("com.google.android.apps.miphone.aiai.captions.CLOSE_CAPTIONS".equals(action)) {
            this.a.l();
        } else {
            ((lpe) ((lpe) d.f()).j("com/google/android/apps/miphone/aiai/captions/notificationbroadcastreceiver/CaptionsNotificationBroadcastReceiver", "onReceive", 89, "CaptionsNotificationBroadcastReceiver.java")).v("Unexpected action '%s'", action);
        }
    }
}
