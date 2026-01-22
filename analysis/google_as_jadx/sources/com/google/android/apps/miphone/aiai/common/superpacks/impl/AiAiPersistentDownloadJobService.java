package com.google.android.apps.miphone.aiai.common.superpacks.impl;

import android.app.job.JobScheduler;
import android.content.Context;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AiAiPersistentDownloadJobService extends epc {
    private static final lph e = fme.a;
    public Set b;
    public nco c;
    public Context d;

    @Override // defpackage.eom
    protected final JobScheduler a() {
        return (JobScheduler) this.d.getSystemService(JobScheduler.class);
    }

    @Override // defpackage.eom
    protected final Set f() {
        lhz G = lhz.G(this.b);
        ((lpe) e.l().j("com/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiPersistentDownloadJobService", "getDownloadProtocolPlugins", 39, "AiAiPersistentDownloadJobService.java")).v("Download plugins: %s", G);
        return G;
    }

    @Override // defpackage.iuj
    protected final ivr i(Context context) {
        return (ivr) this.c.a();
    }
}
