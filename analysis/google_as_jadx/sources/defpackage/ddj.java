package defpackage;

import android.os.Bundle;
import android.telecom.Call;
import android.text.TextUtils;
import com.google.android.apps.miphone.aiai.captions.tulip.audiosource.impl.CIS;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ddj  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ddj implements Runnable {
    public final /* synthetic */ CIS a;
    public final /* synthetic */ Call b;
    private final /* synthetic */ int c;

    public /* synthetic */ ddj(CIS cis, Call call, int i) {
        this.c = i;
        this.a = cis;
        this.b = call;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle intentExtras;
        if (this.c != 0) {
            ((lpe) ((lpe) CIS.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS", "onCallRemoved", 151, "CIS.java")).s("CaptionsInCallService.onCallRemoved()");
            CIS cis = this.a;
            Set set = cis.d;
            Call call = this.b;
            if (!set.contains(call)) {
                ((lpe) ((lpe) CIS.a.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS", "onCallRemoved", 153, "CIS.java")).s("CaptionsInCallService.onCallRemoved() called for non active call");
                return;
            }
            call.unregisterCallback(cis.b);
            cis.d.remove(call);
            return;
        }
        ((lpe) ((lpe) CIS.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS", "onCallAdded", 131, "CIS.java")).s("CaptionsInCallService.onCallAdded()");
        Call call2 = this.b;
        Call.Details details = call2.getDetails();
        if (details == null) {
            ((lpe) ((lpe) ddm.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CallCompat", "getDetailsIntentExtras", 28, "CallCompat.java")).s("getDetailsIntentExtras(): call details are null");
            intentExtras = null;
        } else {
            intentExtras = details.getIntentExtras();
        }
        if (intentExtras == null) {
            ((lpe) ((lpe) CIS.a.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS", "isFiVoipCall", 192, "CIS.java")).s("CaptionsInCallService.isFiVoipCall: intent extra is null");
        } else {
            String string = intentExtras.getString("callid");
            if (!TextUtils.isEmpty(string)) {
                ((lpe) CIS.a.l().j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS", "isFiVoipCall", 207, "CIS.java")).v("CaptionsInCallService.isFiVoipCall(): callid not empty: %s", string);
                ((lpe) ((lpe) CIS.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/CIS", "onCallAdded", 134, "CIS.java")).s("CaptionsInCallService.onCallAdded(): call is not supported, skipping");
                return;
            }
        }
        CIS cis2 = this.a;
        cis2.d.add(call2);
        call2.registerCallback(cis2.b);
    }
}
