package com.google.android.apps.miphone.aiai.captions.downloadservice;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import j$.util.Optional;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CaptionsDownloadService extends cke {
    public static final lph a = flc.a;
    public Context c;
    public cto d;
    public epa e;
    public dct f;
    public Optional g;
    public cji h;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final ctn i = new cjz(this);
    public final Map j = new ConcurrentHashMap();
    public final Map k = new ConcurrentHashMap();
    private final ckm l = new ckm(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.l;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        for (IBinder iBinder : this.j.keySet()) {
            iBinder.unlinkToDeath(((ckd) this.j.get(iBinder)).b, 0);
        }
        return super.onUnbind(intent);
    }
}
