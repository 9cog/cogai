package defpackage;

import android.app.job.JobScheduler;
import android.content.Context;
/* compiled from: PG */
/* renamed from: iuz  reason: default package */
/* loaded from: classes.dex */
public final class iuz {
    public JobScheduler a;
    public Context b;
    public Class c = iuj.class;
    public final int d = iva.a;
    public final int e = iva.b;
    public int f = 0;
    public int g = 16383;

    public final iva a() {
        if (this.a == null) {
            Context context = this.b;
            hgz.at(context);
            this.a = (JobScheduler) context.getSystemService("jobscheduler");
        }
        return new iva(this);
    }
}
