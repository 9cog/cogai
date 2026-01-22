package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
/* compiled from: PG */
/* renamed from: hoi  reason: default package */
/* loaded from: classes.dex */
final class hoi extends hie {
    public hoi() {
        super(null);
    }

    @Override // defpackage.hie
    public final /* bridge */ /* synthetic */ hjo b(Context context, Looper looper, hlq hlqVar, Object obj, hjs hjsVar, hjt hjtVar) {
        hok hokVar = (hok) obj;
        hok hokVar2 = hlqVar.f;
        Integer num = hlqVar.g;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", hlqVar.a);
        if (num != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return new hor(context, looper, hlqVar, bundle, hjsVar, hjtVar);
    }
}
