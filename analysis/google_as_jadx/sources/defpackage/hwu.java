package defpackage;

import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: hwu  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hwu implements Callable {
    public final /* synthetic */ hxj a;
    private final /* synthetic */ int b;

    public /* synthetic */ hwu(hxj hxjVar, int i) {
        this.b = i;
        this.a = hxjVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        if (this.b != 0) {
            hxj hxjVar = this.a;
            if (!hxjVar.c.e()) {
                iey.d("%s: Called schedulePeriodicTasksInternal when taskScheduler is not provided.", "MobileDataDownload");
            } else {
                icq icqVar = (icq) hxjVar.c.b();
                icqVar.b("MDD.CHARGING.PERIODIC.TASK", 21600L, 3, kyi.a);
                icqVar.b("MDD.MAINTENANCE.PERIODIC.GCM.TASK", 86400L, 3, kyi.a);
                icqVar.b("MDD.CELLULAR.CHARGING.PERIODIC.TASK", 21600L, 1, kyi.a);
                icqVar.b("MDD.WIFI.CHARGING.PERIODIC.TASK", 21600L, 2, kyi.a);
            }
            return null;
        }
        hxj hxjVar2 = this.a;
        if (!hxjVar2.c.e()) {
            iey.h("%s: Called cancelPeriodicTasksInternal when taskScheduler is not provided.", "MobileDataDownload");
        } else {
            icq icqVar2 = (icq) hxjVar2.c.b();
            icqVar2.a("MDD.CHARGING.PERIODIC.TASK");
            icqVar2.a("MDD.MAINTENANCE.PERIODIC.GCM.TASK");
            icqVar2.a("MDD.CELLULAR.CHARGING.PERIODIC.TASK");
            icqVar2.a("MDD.WIFI.CHARGING.PERIODIC.TASK");
        }
        return null;
    }
}
