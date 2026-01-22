package com.google.android.apps.miphone.aiai.chronicle.data.storage.datacache.workmanager;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class UpdateDataCacheStorageScheduler implements bnt {
    private static final lph a;
    private static final String b;
    private final Context c;

    static {
        lph lphVar = fld.a;
        ogo.d(lphVar, "chronicle(...)");
        a = lphVar;
        b = "UpdateDataCacheStorageScheduler";
    }

    public UpdateDataCacheStorageScheduler(Context context) {
        ogo.e(context, "context");
        this.c = context;
    }

    @Override // defpackage.bnt
    public final void k() {
        lph lphVar = a;
        loq l = lphVar.l();
        String str = b;
        l.v("[%s] : initializing.", str);
        lphVar.l().v("[%s] : queuing update data cache storage work request.", str);
        aow g = xm.g(false, new axv((byte[]) null), apu.NOT_REQUIRED, false, new LinkedHashSet());
        aqe aqeVar = new aqe(UpdateDataCacheStorageWorker.class, 1L, TimeUnit.DAYS);
        aqeVar.c(g);
        aqeVar.b("UpdateDataCacheStorageWorker");
        aaw.c(this.c).b("UpdateDataCacheStorageWorker", 1, aqeVar.d());
    }
}
