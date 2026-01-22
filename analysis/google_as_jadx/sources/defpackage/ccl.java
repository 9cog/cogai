package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService;
import j$.util.Objects;
import j$.util.Optional;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: ccl  reason: default package */
/* loaded from: classes.dex */
final class ccl extends BroadcastReceiver {
    final /* synthetic */ CaptionsForegroundService a;

    public ccl(CaptionsForegroundService captionsForegroundService) {
        this.a = captionsForegroundService;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("com.google.android.apps.miphone.aiai.captions.DISMISS_ONBOARDING".equals(intent.getAction())) {
            this.a.c.f(1, new Supplier() { // from class: ccj
                @Override // java.util.function.Supplier
                public final Object get() {
                    return Optional.empty();
                }
            });
        } else if ("com.google.android.apps.miphone.aiai.captions.DISMISS_CAPTIONS".equals(intent.getAction())) {
            ((cyh) this.a.q).j = 2;
            this.a.h.h("User dismissed captions");
        } else if ("com.google.android.apps.miphone.aiai.captions.DISMISS_CALL_CONFIRMATION".equals(intent.getAction())) {
            boolean booleanExtra = intent.getBooleanExtra("extra_call_confirmation_action_enable", false);
            boolean booleanExtra2 = intent.getBooleanExtra("extra_call_confirmation_action_dont_ask_again", false);
            ((lpe) ((lpe) CaptionsForegroundService.a.e()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService$3", "onReceive", 412, "CaptionsForegroundService.java")).J("CaptionsForegroundService::onReceive(): Dismiss confirmation dialog. shouldEnable %s, dontAskAgain %s", booleanExtra, booleanExtra2);
            if (booleanExtra) {
                CaptionsForegroundService captionsForegroundService = this.a;
                Objects.requireNonNull(captionsForegroundService);
                captionsForegroundService.f(true, booleanExtra2, new cck(captionsForegroundService, 0));
                return;
            }
            this.a.f(false, booleanExtra2, new cck(this, 2));
        }
    }
}
