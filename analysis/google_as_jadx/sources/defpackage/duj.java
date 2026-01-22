package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.google.android.apps.miphone.aiai.chronicle.integration.BlobStoreMaintenanceWorker;
/* compiled from: PG */
/* renamed from: duj  reason: default package */
/* loaded from: classes.dex */
public final class duj extends aql {
    final /* synthetic */ jes a;

    public duj(jes jesVar) {
        this.a = jesVar;
    }

    @Override // defpackage.aql
    public final aps a(Context context, String str, WorkerParameters workerParameters) {
        ogo.e(context, "context");
        ogo.e(str, "workerClassName");
        ogo.e(workerParameters, "workerParameters");
        if (ogo.i(str, BlobStoreMaintenanceWorker.class.getName())) {
            jes jesVar = this.a;
            context.getClass();
            workerParameters.getClass();
            jesVar.getClass();
            return new BlobStoreMaintenanceWorker(context, workerParameters, jesVar);
        }
        return null;
    }
}
