package defpackage;

import android.app.usage.UsageStats;
import android.os.Process;
import j$.time.Duration;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ezw  reason: default package */
/* loaded from: classes.dex */
final class ezw extends ofb implements ofx {
    Object a;
    int b;
    final /* synthetic */ ezy c;
    final /* synthetic */ Instant d;
    final /* synthetic */ List e;
    private /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezw(ezy ezyVar, Instant instant, List list, oei oeiVar) {
        super(2, oeiVar);
        this.c = ezyVar;
        this.d = instant;
        this.e = list;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ezw) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        Instant minus;
        Object obj2;
        ogw ogwVar;
        oeq oeqVar = oeq.a;
        if (this.b != 0) {
            obj2 = this.a;
            ogwVar = (ogw) this.f;
            obr.k(obj);
        } else {
            obr.k(obj);
            okh okhVar = (okh) this.f;
            Instant now = Instant.now();
            ogo.d(now, "instant(...)");
            if (Duration.between(this.d, now).compareTo(ezy.a) <= 0) {
                return new eyw(odc.a, this.d);
            }
            ogw ogwVar2 = new ogw();
            if (Duration.between(this.d, now).compareTo(ezy.b) < 0) {
                minus = this.d.plusMillis(1L);
            } else {
                minus = now.minus(ezy.a);
            }
            ogo.b(minus);
            ogwVar2.a = minus;
            ogw ogwVar3 = new ogw();
            Instant plusMillis = ((Instant) ogwVar2.a).plusMillis(ezy.a.toMillis() - 1);
            ogo.d(plusMillis, "plusMillis(...)");
            ogwVar3.a = plusMillis;
            okn r = ogl.r(okhVar, new ezv(this.c, ogwVar2, ogwVar3, null));
            this.f = ogwVar2;
            this.a = ogwVar3;
            this.b = 1;
            obj = r.l(this);
            if (obj != oeqVar) {
                obj2 = ogwVar3;
                ogwVar = ogwVar2;
            } else {
                return oeqVar;
            }
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            return new eyw(odc.a, this.d);
        }
        long firstTimeStamp = ((UsageStats) list.get(0)).getFirstTimeStamp();
        long lastTimeStamp = ((UsageStats) list.get(0)).getLastTimeStamp();
        ogwVar.a = Instant.ofEpochMilli(firstTimeStamp);
        ogw ogwVar4 = (ogw) obj2;
        ogwVar4.a = Instant.ofEpochMilli(lastTimeStamp);
        ohy ohyVar = new ohy(obr.ay(list), new ezx(new ohl(ezy.c.toMillis())));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ohx ohxVar = new ohx(ohyVar);
        while (ohxVar.hasNext()) {
            UsageStats usageStats = (UsageStats) ohxVar.next();
            ocb ocbVar = (ocb) linkedHashMap.get(usageStats.getPackageName());
            if (ocbVar == null || ((Number) ocbVar.b).longValue() >= usageStats.getLastTimeUsed()) {
                linkedHashMap.put(usageStats.getPackageName(), new ocb(Long.valueOf(usageStats.getTotalTimeInForeground()), Long.valueOf(usageStats.getLastTimeUsed())));
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(obr.B(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), Long.valueOf(((Number) ((ocb) entry.getValue()).a).longValue()));
        }
        List list2 = this.e;
        Instant instant = (Instant) ogwVar.a;
        Instant instant2 = (Instant) ogwVar4.a;
        ogo.e(instant, "windowBegin");
        ogo.e(instant2, "windowEnd");
        Set keySet = linkedHashMap2.keySet();
        lfz lfzVar = new lfz();
        int identifier = Process.myUserHandle().getIdentifier();
        Instant minusMillis = instant.minusMillis(1L);
        ogo.d(minusMillis, "minusMillis(...)");
        Instant plusMillis2 = instant2.plusMillis(1L);
        ogo.d(plusMillis2, "plusMillis(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list2) {
            if (obj3 instanceof ewk) {
                arrayList.add(obj3);
            }
        }
        ArrayList<ewk> arrayList2 = new ArrayList();
        for (Object obj4 : arrayList) {
            ewk ewkVar = (ewk) obj4;
            if (ewkVar.e.isAfter(minusMillis) && ewkVar.e.isBefore(plusMillis2)) {
                ewi ewiVar = ewkVar.c;
                if (ewiVar.d == identifier && keySet.contains(ewiVar.b)) {
                    arrayList2.add(obj4);
                }
            }
        }
        for (ewk ewkVar2 : arrayList2) {
            lfzVar.q(ewkVar2.c.b, ewkVar2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            long longValue = ((Number) entry2.getValue()).longValue();
            Set A = lfzVar.A((String) entry2.getKey());
            if (true == A.isEmpty()) {
                A = null;
            }
            if (A != null) {
                long size = longValue / A.size();
                if (A.size() <= 2 && size <= ezy.d.toMillis()) {
                    arrayList3.addAll(A);
                }
            }
        }
        return new eyw(arrayList3, (Instant) ogwVar4.a);
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        ezw ezwVar = new ezw(this.c, this.d, this.e, oeiVar);
        ezwVar.f = obj;
        return ezwVar;
    }
}
