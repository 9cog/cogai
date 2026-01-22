package defpackage;

import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.pm.PackageManager;
/* compiled from: PG */
/* renamed from: fwl  reason: default package */
/* loaded from: classes.dex */
public final class fwl implements ned {
    public static fwi b(iys iysVar, fwr fwrVar, fwp fwpVar, fwq fwqVar, fvz fvzVar, nzn nznVar, lxu lxuVar, jay jayVar, dqg dqgVar, Context context) {
        ogo.e(iysVar, "chronicle");
        ogo.e(fwrVar, "signatureCalculator");
        ogo.e(fwpVar, "newMessageReviser");
        ogo.e(fwqVar, "senderReviser");
        ogo.e(fvzVar, "configReader");
        ogo.e(nznVar, "diagnosticsLogger");
        ogo.e(lxuVar, "timeSource");
        ogo.e(jayVar, "conversationFragmentListenerPolicy");
        ogo.e(dqgVar, "deletionTrigger");
        ogo.e(context, "context");
        PackageManager packageManager = context.getPackageManager();
        ogo.d(packageManager, "getPackageManager(...)");
        Object systemService = context.getSystemService("usagestats");
        ogo.c(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
        UsageStatsManager usageStatsManager = (UsageStatsManager) systemService;
        oms omsVar = efh.a;
        return new fwi(iysVar, fwrVar, fwpVar, fwqVar, packageManager, usageStatsManager, fvzVar, ogy.U(efh.c.plus(new okg("ConversationReconstructionConnector"))), nznVar, lxuVar, jayVar, dqgVar);
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
