package com.google.android.apps.miphone.aiai.chronicle.integration;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class BlobStoreMaintenanceWorker extends CoroutineWorker {
    public static final lph f = fld.a;
    public static final String g = "BlobStoreMaintenanceWorker";
    public final jes h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlobStoreMaintenanceWorker(Context context, WorkerParameters workerParameters, jes jesVar) {
        super(context, workerParameters);
        ogo.e(context, "context");
        ogo.e(workerParameters, "workerParams");
        ogo.e(jesVar, "blobStoreManager");
        this.h = jesVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(oei oeiVar) {
        due dueVar;
        int i;
        if (oeiVar instanceof due) {
            dueVar = (due) oeiVar;
            int i2 = dueVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dueVar.c = i2 - Integer.MIN_VALUE;
                Object obj = dueVar.a;
                oeq oeqVar = oeq.a;
                i = dueVar.c;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    oms omsVar = efh.a;
                    oeo plus = efh.f.plus(new okg("BlobStoreWorker"));
                    duf dufVar = new duf(this, null);
                    dueVar.c = 1;
                    obj = ogo.u(plus, dufVar, dueVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                ogo.d(obj, "withContext(...)");
                return obj;
            }
        }
        dueVar = new due(this, oeiVar);
        Object obj2 = dueVar.a;
        oeq oeqVar2 = oeq.a;
        i = dueVar.c;
        if (i == 0) {
        }
        ogo.d(obj2, "withContext(...)");
        return obj2;
    }
}
