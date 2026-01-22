package defpackage;

import android.content.Context;
import android.util.Log;
import androidx.work.WorkerParameters;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/* compiled from: PG */
/* renamed from: apd  reason: default package */
/* loaded from: classes.dex */
public final class apd extends aql {
    private final List a = new CopyOnWriteArrayList();

    @Override // defpackage.aql
    public final aps a(Context context, String str, WorkerParameters workerParameters) {
        ogo.e(context, "appContext");
        ogo.e(str, "workerClassName");
        ogo.e(workerParameters, "workerParameters");
        for (aql aqlVar : this.a) {
            try {
                aps a = aqlVar.a(context, str, workerParameters);
                if (a != null) {
                    return a;
                }
            } catch (Throwable th) {
                apt.b();
                Log.e(ape.a, "Unable to instantiate a ListenableWorker (" + str + ')', th);
                throw th;
            }
        }
        return null;
    }

    public final void b(aql aqlVar) {
        ogo.e(aqlVar, "workerFactory");
        this.a.add(aqlVar);
    }
}
