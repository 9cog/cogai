package defpackage;

import android.content.Context;
import android.util.Log;
import androidx.work.WorkerParameters;
/* compiled from: PG */
/* renamed from: aql  reason: default package */
/* loaded from: classes.dex */
public abstract class aql {
    public abstract aps a(Context context, String str, WorkerParameters workerParameters);

    public final aps c(Context context, String str, WorkerParameters workerParameters) {
        ogo.e(context, "appContext");
        ogo.e(str, "workerClassName");
        ogo.e(workerParameters, "workerParameters");
        aps a = a(context, str, workerParameters);
        if (a == null) {
            try {
                Class<? extends U> asSubclass = Class.forName(str).asSubclass(aps.class);
                ogo.d(asSubclass, "{\n                Class.…class.java)\n            }");
                try {
                    Object newInstance = asSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                    ogo.d(newInstance, "{\n                val co…Parameters)\n            }");
                    a = (aps) newInstance;
                } catch (Throwable th) {
                    apt.b();
                    Log.e(aqm.a, "Could not instantiate ".concat(String.valueOf(str)), th);
                    throw th;
                }
            } catch (Throwable th2) {
                apt.b();
                Log.e(aqm.a, "Invalid class: ".concat(String.valueOf(str)), th2);
                throw th2;
            }
        }
        if (!a.e) {
            return a;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}
