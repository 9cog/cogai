package defpackage;

import android.app.usage.UsageStats;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ezv  reason: default package */
/* loaded from: classes.dex */
public final class ezv extends ofb implements ofx {
    final /* synthetic */ ezy a;
    final /* synthetic */ ogw b;
    final /* synthetic */ ogw c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezv(ezy ezyVar, ogw ogwVar, ogw ogwVar2, oei oeiVar) {
        super(2, oeiVar);
        this.a = ezyVar;
        this.b = ogwVar;
        this.c = ogwVar2;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ezv) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        List<UsageStats> queryUsageStats = this.a.e.queryUsageStats(0, ((Instant) this.b.a).toEpochMilli(), ((Instant) this.c.a).toEpochMilli());
        ogo.d(queryUsageStats, "queryUsageStats(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : queryUsageStats) {
            UsageStats usageStats = (UsageStats) obj2;
            if (usageStats.getLastTimeStamp() - usageStats.getFirstTimeStamp() >= ezy.a.toMillis() - 1) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new ezv(this.a, this.b, this.c, oeiVar);
    }
}
