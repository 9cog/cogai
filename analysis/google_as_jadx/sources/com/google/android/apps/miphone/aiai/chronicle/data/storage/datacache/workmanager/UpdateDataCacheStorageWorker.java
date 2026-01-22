package com.google.android.apps.miphone.aiai.chronicle.data.storage.datacache.workmanager;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class UpdateDataCacheStorageWorker extends CoroutineWorker {
    public static final lph f;
    public static final String g;
    public final jfj h;

    static {
        lph lphVar = fld.a;
        ogo.d(lphVar, "chronicle(...)");
        f = lphVar;
        g = "UpdateDataCacheStorageWorker";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateDataCacheStorageWorker(Context context, WorkerParameters workerParameters, jfj jfjVar, oeo oeoVar) {
        super(context, workerParameters);
        ogo.e(context, "context");
        ogo.e(workerParameters, "workerParams");
        ogo.e(jfjVar, "dataCacheStorage");
        ogo.e(oeoVar, "coroutineContext");
        this.h = jfjVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(oei oeiVar) {
        dqv dqvVar;
        int i;
        if (oeiVar instanceof dqv) {
            dqvVar = (dqv) oeiVar;
            int i2 = dqvVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dqvVar.c = i2 - Integer.MIN_VALUE;
                Object obj = dqvVar.a;
                oeq oeqVar = oeq.a;
                i = dqvVar.c;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    oeo plus = this.a.plus(new okg("UpdateDataCacheStorageWorker"));
                    dqw dqwVar = new dqw(this, null);
                    dqvVar.c = 1;
                    obj = ogo.u(plus, dqwVar, dqvVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                ogo.d(obj, "withContext(...)");
                return obj;
            }
        }
        dqvVar = new dqv(this, oeiVar);
        Object obj2 = dqvVar.a;
        oeq oeqVar2 = oeq.a;
        i = dqvVar.c;
        if (i == 0) {
        }
        ogo.d(obj2, "withContext(...)");
        return obj2;
    }
}
