package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.apps.miphone.aiai.captions.CaptionsOnboardingService;
/* compiled from: PG */
/* renamed from: cco  reason: default package */
/* loaded from: classes.dex */
final class cco extends BroadcastReceiver {
    final /* synthetic */ CaptionsOnboardingService a;

    public cco(CaptionsOnboardingService captionsOnboardingService) {
        this.a = captionsOnboardingService;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.a.stopSelf();
    }
}
