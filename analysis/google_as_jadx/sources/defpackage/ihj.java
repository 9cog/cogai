package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
/* compiled from: PG */
/* renamed from: ihj  reason: default package */
/* loaded from: classes.dex */
public final class ihj extends aql {
    private final chy a;

    public ihj(chy chyVar) {
        this.a = chyVar;
    }

    @Override // defpackage.aql
    public final aps a(Context context, String str, WorkerParameters workerParameters) {
        ogl.U(workerParameters);
        chy chyVar = this.a;
        chyVar.a = workerParameters;
        ogl.T(chyVar.a, WorkerParameters.class);
        obt obtVar = (obt) lgy.j("com.google.android.libraries.mdi.download.workmanager.workers.PeriodicWorker", new fhq((bkc) chyVar.b, (WorkerParameters) chyVar.a).d).get(str);
        if (obtVar == null) {
            return null;
        }
        return (aps) obtVar.a();
    }
}
