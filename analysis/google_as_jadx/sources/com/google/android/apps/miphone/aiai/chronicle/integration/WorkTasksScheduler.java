package com.google.android.apps.miphone.aiai.chronicle.integration;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class WorkTasksScheduler implements bnt {
    private static final lph a = fld.a;
    private static final String b = "WorkTasksScheduler";
    private final Context c;

    public WorkTasksScheduler(Context context) {
        ogo.e(context, "context");
        this.c = context;
    }

    @Override // defpackage.bnt
    public final void k() {
        lph lphVar = a;
        loq l = lphVar.l();
        String str = b;
        l.v("[%s] : initializing.", str);
        lphVar.l().v("[%s] : queuing BlobStore maintenance work request.", str);
        aow g = xm.g(false, new axv((byte[]) null), apu.NOT_REQUIRED, false, new LinkedHashSet());
        aqe aqeVar = new aqe(BlobStoreMaintenanceWorker.class, 1L, TimeUnit.DAYS);
        aqeVar.c(g);
        aqeVar.b("BlobStoreMaintenanceWorker");
        aaw.c(this.c).b("BlobStoreMaintenanceWorker", 3, aqeVar.d());
    }
}
