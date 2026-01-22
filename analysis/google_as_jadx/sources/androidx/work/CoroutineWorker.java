package androidx.work;

import android.content.Context;
/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class CoroutineWorker extends aps {
    public final okd a;
    private final WorkerParameters f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        ogo.e(context, "appContext");
        ogo.e(workerParameters, "params");
        this.f = workerParameters;
        this.a = aox.a;
    }

    @Override // defpackage.aps
    public final man a() {
        oeo oeoVar;
        if (!ogo.i(this.a, aox.a)) {
            oeoVar = this.a;
        } else {
            oeoVar = this.f.d;
        }
        ogo.d(oeoVar, "if (coroutineContext != …rkerContext\n            }");
        return yf.g(oeoVar.plus(new olo()), new aoy(this, null));
    }

    public abstract Object b(oei oeiVar);
}
