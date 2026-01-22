package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.google.android.apps.miphone.aiai.common.storagestat.worker.StorageStatsReportWorker;
/* compiled from: PG */
/* renamed from: eol  reason: default package */
/* loaded from: classes.dex */
public final class eol extends aql {
    final /* synthetic */ nzn a;

    public eol(nzn nznVar) {
        this.a = nznVar;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [obt, java.lang.Object] */
    @Override // defpackage.aql
    public final aps a(Context context, String str, WorkerParameters workerParameters) {
        ogo.e(context, "appContext");
        ogo.e(str, "workerClassName");
        ogo.e(workerParameters, "workerParameters");
        if (ogo.i(str, StorageStatsReportWorker.class.getName())) {
            nzn nznVar = this.a;
            context.getClass();
            workerParameters.getClass();
            enm enmVar = (enm) nznVar.c.a();
            enmVar.getClass();
            eny enyVar = (eny) nznVar.a.a();
            enyVar.getClass();
            hdy hdyVar = (hdy) nznVar.b.a();
            hdyVar.getClass();
            return new StorageStatsReportWorker(context, workerParameters, enmVar, enyVar, hdyVar);
        }
        return null;
    }
}
