package defpackage;

import android.app.Service;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: PG */
/* renamed from: mbx  reason: default package */
/* loaded from: classes.dex */
public final class mbx {
    private static final lob e = lob.m("com/google/frameworks/client/data/android/server/Endpoint");
    public final abe a;
    public final ScheduledExecutorService b;
    public final nhf c;
    public final nkt d;

    public mbx(Service service, ScheduledExecutorService scheduledExecutorService, nhf nhfVar) {
        hgz.ab(service instanceof abe, "A service hosting an Endpoint must be a LifecycleService");
        this.a = (abe) service;
        this.b = scheduledExecutorService;
        this.c = nhfVar;
        this.d = new nkt();
        ((lnz) ((lnz) e.f()).j("com/google/frameworks/client/data/android/server/Endpoint", "<init>", 59, "Endpoint.java")).v("Created gRPC endpoint for service %s", service.getClass());
    }
}
