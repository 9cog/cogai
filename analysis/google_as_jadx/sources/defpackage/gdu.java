package defpackage;

import j$.util.Optional;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: PG */
/* renamed from: gdu  reason: default package */
/* loaded from: classes.dex */
public final class gdu implements ned {
    public static gdd b(Set set, hnd hndVar, mar marVar, egv egvVar, nzn nznVar, egz egzVar, Optional optional, hdy hdyVar, bko bkoVar, ScheduledExecutorService scheduledExecutorService) {
        lph lphVar = gdw.a;
        TreeSet treeSet = new TreeSet(new Comparator() { // from class: gdv
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                gcd gcdVar = (gcd) obj;
                gcd gcdVar2 = (gcd) obj2;
                lph lphVar2 = gdw.a;
                if (gcdVar.a() - gcdVar2.a() == 0) {
                    return 1;
                }
                return gcdVar.a() - gcdVar2.a();
            }
        });
        treeSet.addAll(set);
        return new gdt(treeSet, scheduledExecutorService, hndVar, egvVar, marVar, nznVar, egzVar, optional, hdyVar, bkoVar);
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
