package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
/* compiled from: PG */
/* renamed from: bmz  reason: default package */
/* loaded from: classes.dex */
public final class bmz implements ned {
    public static bmv b(Context context, bma bmaVar, bmc bmcVar, bme bmeVar, hdy hdyVar) {
        ogo.e(context, "context");
        ogo.e(bmaVar, "actionInvocationDataManager");
        ogo.e(bmcVar, "appUsageStatsDataManager");
        ogo.e(bmeVar, "brellaDataManager");
        ogo.e(hdyVar, "configReader");
        PackageManager packageManager = context.getPackageManager();
        ogo.d(packageManager, "getPackageManager(...)");
        oms omsVar = efh.a;
        final bmv bmvVar = new bmv(packageManager, bmcVar, bmaVar, bmeVar, context, ogy.U(efh.i.plus(new okg("AppUsageStatsTrackerImpl"))));
        hdyVar.g(new hel() { // from class: bmw
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                bku bkuVar = (bku) obj;
                ogo.b(bkuVar);
                bmv.this.b(bkuVar, (bku) obj2);
            }
        });
        Object f = hdyVar.f();
        ogo.d(f, "getConfig(...)");
        bmvVar.b((bku) f, null);
        return bmvVar;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
