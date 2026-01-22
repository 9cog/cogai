package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.google.android.apps.miphone.aiai.chronicle.data.storage.datacache.workmanager.UpdateDataCacheStorageWorker;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: dqx  reason: default package */
/* loaded from: classes.dex */
public final class dqx extends aql {
    final /* synthetic */ jfj a;
    final /* synthetic */ Executor b;

    public dqx(jfj jfjVar, Executor executor) {
        this.a = jfjVar;
        this.b = executor;
    }

    @Override // defpackage.aql
    public final aps a(Context context, String str, WorkerParameters workerParameters) {
        ogo.e(context, "context");
        ogo.e(str, "workerClassName");
        ogo.e(workerParameters, "workerParameters");
        if (ogo.i(str, UpdateDataCacheStorageWorker.class.getName())) {
            jfj jfjVar = this.a;
            okd p = okl.p(this.b);
            context.getClass();
            workerParameters.getClass();
            jfjVar.getClass();
            return new UpdateDataCacheStorageWorker(context, workerParameters, jfjVar, p);
        }
        return null;
    }
}
