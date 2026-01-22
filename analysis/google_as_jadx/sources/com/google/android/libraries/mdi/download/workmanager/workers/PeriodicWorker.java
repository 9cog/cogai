package com.google.android.libraries.mdi.download.workmanager.workers;

import android.content.Context;
import android.util.Log;
import androidx.work.WorkerParameters;
import com.google.android.libraries.mdi.download.workmanager.workers.PeriodicWorker;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class PeriodicWorker extends aps {
    public final hwb a;
    private final Executor f;

    public PeriodicWorker(Context context, WorkerParameters workerParameters, hwb hwbVar, maq maqVar) {
        super(context, workerParameters);
        this.a = hwbVar;
        this.f = maqVar;
    }

    @Override // defpackage.aps
    public final man a() {
        final String b = c().b("MDD_TASK_TAG_KEY");
        if (b == null) {
            Log.e("MddPeriodicWorker", "can't find MDD task tag");
            return mgb.I(new app());
        }
        return knj.C(knj.B(new lzb() { // from class: ihk
            @Override // defpackage.lzb
            public final man a() {
                return PeriodicWorker.this.a.j(b);
            }
        }, this.f), new kza() { // from class: ihl
            @Override // defpackage.kza
            public final Object a(Object obj) {
                Void r1 = (Void) obj;
                return new apr();
            }
        }, this.f);
    }
}
