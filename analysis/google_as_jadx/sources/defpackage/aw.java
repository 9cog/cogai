package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: aw  reason: default package */
/* loaded from: classes.dex */
public final class aw extends op {
    @Override // defpackage.op
    public final /* synthetic */ Object a(int i, Intent intent) {
        return new oe(i, intent);
    }

    @Override // defpackage.op
    public final /* bridge */ /* synthetic */ Intent b(Object obj) {
        Bundle bundleExtra;
        oo ooVar = (oo) obj;
        Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
        Intent intent2 = ooVar.b;
        if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
            intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                IntentSender intentSender = ooVar.a;
                ogo.e(intentSender, "intentSender");
                ooVar = new oo(intentSender, null, ooVar.c, ooVar.d);
            }
        }
        intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", ooVar);
        if (bd.V(2)) {
            intent.toString();
        }
        return intent;
    }
}
