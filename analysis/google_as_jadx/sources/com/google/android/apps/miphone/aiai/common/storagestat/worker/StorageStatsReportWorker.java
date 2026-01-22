package com.google.android.apps.miphone.aiai.common.storagestat.worker;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class StorageStatsReportWorker extends CoroutineWorker {
    public static final /* synthetic */ int f = 0;
    private static final lph g = fmd.a;
    private final enm h;
    private final eny i;
    private final hdy j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorageStatsReportWorker(Context context, WorkerParameters workerParameters, enm enmVar, eny enyVar, hdy hdyVar) {
        super(context, workerParameters);
        ogo.e(context, "context");
        ogo.e(workerParameters, "workerParams");
        ogo.e(enmVar, "directoryReportCollector");
        ogo.e(enyVar, "metricRecorder");
        ogo.e(hdyVar, "configReader");
        this.h = enmVar;
        this.i = enyVar;
        this.j = hdyVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
        if (r7 != r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        if (r6.a(r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(oei oeiVar) {
        eok eokVar;
        int i;
        enw enwVar;
        if (oeiVar instanceof eok) {
            eokVar = (eok) oeiVar;
            int i2 = eokVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eokVar.c = i2 - Integer.MIN_VALUE;
                Object obj = eokVar.a;
                oeq oeqVar = oeq.a;
                i = eokVar.c;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            obr.k(obj);
                            return new apr();
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = eokVar.d;
                    obr.k(obj);
                } else {
                    obr.k(obj);
                    if (!((ent) this.j.f()).a) {
                        ((lpe) g.f()).s("Storage stats job is not enabled.");
                        return new app();
                    }
                    ((lpe) g.f()).v("Starting %s.", "StorageStatsReportWorker");
                    enm enmVar = this.h;
                    eokVar.d = this;
                    eokVar.c = 1;
                    obj = enmVar.a(eokVar);
                }
                enwVar = (enw) obj;
                if (enwVar != null) {
                    return new app();
                }
                eny enyVar = this.i;
                eokVar.d = null;
                eokVar.c = 2;
            }
        }
        eokVar = new eok(this, oeiVar);
        Object obj2 = eokVar.a;
        oeq oeqVar2 = oeq.a;
        i = eokVar.c;
        if (i == 0) {
        }
        enwVar = (enw) obj2;
        if (enwVar != null) {
        }
    }
}
