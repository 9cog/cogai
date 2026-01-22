package defpackage;

import android.os.SystemClock;
import j$.time.Instant;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
/* compiled from: PG */
/* renamed from: fyw  reason: default package */
/* loaded from: classes.dex */
public final class fyw implements fzb {
    public final dpe b;
    private final fyn d;
    private final Set e;
    private final Optional f;
    private final okh g;
    private final dqa h;
    private final dqb i;
    private final dpv j;
    private final dpw k;
    private final dpp l;
    private final dos m;
    private final dpa n;
    private final dpi o;
    private final nzn p;
    private static final lph c = flt.a;
    public static final String a = "fyw";

    public fyw(iys iysVar, jay jayVar, fxn fxnVar, fyn fynVar, Set set, lxu lxuVar, Optional optional, nzn nznVar) {
        ogo.e(iysVar, "chronicle");
        ogo.e(jayVar, "policy");
        ogo.e(fynVar, "labelingPipeline");
        ogo.e(lxuVar, "timeSource");
        ogo.e(optional, "pecanDumpSysServiceConnector");
        ogo.e(nznVar, "diagnosticsLogger");
        this.d = fynVar;
        this.e = set;
        this.f = optional;
        this.p = nznVar;
        oms omsVar = efh.a;
        this.g = ogy.U(efh.h.plus(new okg("ConversationProcessorImpl")));
        lph lphVar = c;
        ogo.d(lphVar, "logger");
        this.h = (dqa) iysVar.b(new iyx(dqa.class, fxnVar, jayVar), fye.c(lphVar, "ParticipantReader"));
        ogo.d(lphVar, "logger");
        this.i = (dqb) iysVar.b(new iyx(dqb.class, fxnVar, null), fye.c(lphVar, "ParticipantWriter"));
        ogo.d(lphVar, "logger");
        this.j = (dpv) iysVar.b(new iyx(dpv.class, fxnVar, jayVar), fye.c(lphVar, "ConversationThreadReader"));
        ogo.d(lphVar, "logger");
        this.k = (dpw) iysVar.b(new iyx(dpw.class, fxnVar, null), fye.c(lphVar, "ConversationThreadWriter"));
        ogo.d(lphVar, "logger");
        this.l = (dpp) iysVar.b(new iyx(dpp.class, fxnVar, null), fye.c(lphVar, "PecanUsageEventWriter"));
        ogo.d(lphVar, "logger");
        this.b = (dpe) iysVar.b(new iyx(dpe.class, fxnVar, null), fye.c(lphVar, "PecanLatencyAnalyticsEventWriter"));
        ogo.d(lphVar, "logger");
        this.m = (dos) iysVar.b(new iyx(dos.class, fxnVar, null), fye.c(lphVar, "PecanConversationFragmentEventWriter"));
        ogo.d(lphVar, "logger");
        this.n = (dpa) iysVar.b(new iyx(dpa.class, fxnVar, null), fye.c(lphVar, "PecanConversationThreadEventWriter"));
        ogo.d(lphVar, "logger");
        this.o = (dpi) iysVar.b(new iyx(dpi.class, fxnVar, null), fye.c(lphVar, "PecanMessageEventWriter"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0188 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0133 -> B:43:0x0136). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fww fwwVar, Instant instant, oei oeiVar) {
        fys fysVar;
        oeq oeqVar;
        int i;
        dos dosVar;
        fyw fywVar;
        Instant instant2;
        fyw fywVar2;
        Iterator it;
        dpa dpaVar;
        dpi dpiVar;
        fyw fywVar3 = this;
        fww fwwVar2 = fwwVar;
        Instant instant3 = instant;
        if (oeiVar instanceof fys) {
            fysVar = (fys) oeiVar;
            int i2 = fysVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fysVar.d = i2 - Integer.MIN_VALUE;
                Object obj = fysVar.b;
                oeqVar = oeq.a;
                i = fysVar.d;
                if (i == 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    obr.k(obj);
                                    return ocn.a;
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Object obj2 = fysVar.a;
                            Instant instant4 = fysVar.g;
                            fww fwwVar3 = fysVar.f;
                            fywVar2 = fysVar.e;
                            obr.k(obj);
                            instant3 = instant4;
                            fwwVar2 = fwwVar3;
                            Iterator it2 = obj2;
                            Boolean bool = (Boolean) obj;
                            it = it2;
                            while (it.hasNext()) {
                                fxj fxjVar = (fxj) it.next();
                                if (fxjVar.e && (dpiVar = fywVar2.o) != null) {
                                    String uuid = UUID.randomUUID().toString();
                                    ogo.d(uuid, "toString(...)");
                                    String str = fwwVar2.b.a;
                                    String fvcVar = fwwVar2.f.toString();
                                    String fvvVar = fwwVar2.h.toString();
                                    String str2 = fwwVar2.e.a;
                                    String valueOf = String.valueOf(fxjVar.e);
                                    boolean z = fxjVar.d;
                                    new dph(uuid, str, fvcVar, fvvVar, valueOf, instant3);
                                    fysVar.e = fywVar2;
                                    fysVar.f = fwwVar2;
                                    fysVar.g = instant3;
                                    fysVar.a = it;
                                    fysVar.d = 3;
                                    obj = dpiVar.a();
                                    it2 = it;
                                    if (obj == oeqVar) {
                                        return oeqVar;
                                    }
                                    Boolean bool2 = (Boolean) obj;
                                    it = it2;
                                    while (it.hasNext()) {
                                    }
                                }
                            }
                            if ((!fwwVar2.h.equals(fvv.b) || fwwVar2.h.equals(fvv.j)) && (dpaVar = fywVar2.n) != null) {
                                String uuid2 = UUID.randomUUID().toString();
                                ogo.d(uuid2, "toString(...)");
                                String str3 = fwwVar2.b.a;
                                String fvcVar2 = fwwVar2.f.toString();
                                String fvvVar2 = fwwVar2.h.toString();
                                String str4 = fwwVar2.e.a;
                                new doz(uuid2, str3, fvcVar2, fvvVar2, instant3);
                                fysVar.e = null;
                                fysVar.f = null;
                                fysVar.g = null;
                                fysVar.a = null;
                                fysVar.d = 4;
                                if (dpaVar.a() == oeqVar) {
                                    return oeqVar;
                                }
                            }
                            return ocn.a;
                        }
                        instant2 = fysVar.g;
                        fwwVar2 = fysVar.f;
                        fywVar = fysVar.e;
                        obr.k(obj);
                        Boolean bool3 = (Boolean) obj;
                        fyw fywVar4 = fywVar;
                        instant3 = instant2;
                        fywVar3 = fywVar4;
                        fywVar2 = fywVar3;
                        it = fwwVar2.c.iterator();
                        while (it.hasNext()) {
                        }
                        if (!fwwVar2.h.equals(fvv.b)) {
                        }
                        String uuid22 = UUID.randomUUID().toString();
                        ogo.d(uuid22, "toString(...)");
                        String str32 = fwwVar2.b.a;
                        String fvcVar22 = fwwVar2.f.toString();
                        String fvvVar22 = fwwVar2.h.toString();
                        String str42 = fwwVar2.e.a;
                        new doz(uuid22, str32, fvcVar22, fvvVar22, instant3);
                        fysVar.e = null;
                        fysVar.f = null;
                        fysVar.g = null;
                        fysVar.a = null;
                        fysVar.d = 4;
                        if (dpaVar.a() == oeqVar) {
                        }
                        return ocn.a;
                    }
                    Instant instant5 = fysVar.g;
                    fwwVar2 = fysVar.f;
                    fyw fywVar5 = fysVar.e;
                    obr.k(obj);
                    instant3 = instant5;
                    fywVar3 = fywVar5;
                } else {
                    obr.k(obj);
                    dpp dppVar = fywVar3.l;
                    if (dppVar != null) {
                        String uuid3 = UUID.randomUUID().toString();
                        ogo.d(uuid3, "toString(...)");
                        new dpo(uuid3, fwwVar2.b.a, instant3);
                        fysVar.e = fywVar3;
                        fysVar.f = fwwVar2;
                        fysVar.g = instant3;
                        fysVar.d = 1;
                        obj = dppVar.a();
                        if (obj == oeqVar) {
                            return oeqVar;
                        }
                    }
                    dosVar = fywVar3.m;
                    if (dosVar != null) {
                        String str5 = fwwVar2.b.a;
                        String fvcVar3 = fwwVar2.f.toString();
                        String fvvVar3 = fwwVar2.h.toString();
                        String str6 = fwwVar2.e.a;
                        fwwVar2.c.size();
                        new dor(str5, fvcVar3, fvvVar3, fwwVar2.i);
                        fysVar.e = fywVar3;
                        fysVar.f = fwwVar2;
                        fysVar.g = instant3;
                        fysVar.d = 2;
                        obj = dosVar.a();
                        if (obj != oeqVar) {
                            Instant instant6 = instant3;
                            fywVar = fywVar3;
                            instant2 = instant6;
                            Boolean bool32 = (Boolean) obj;
                            fyw fywVar42 = fywVar;
                            instant3 = instant2;
                            fywVar3 = fywVar42;
                        } else {
                            return oeqVar;
                        }
                    }
                    fywVar2 = fywVar3;
                    it = fwwVar2.c.iterator();
                    while (it.hasNext()) {
                    }
                    if (!fwwVar2.h.equals(fvv.b)) {
                    }
                    String uuid222 = UUID.randomUUID().toString();
                    ogo.d(uuid222, "toString(...)");
                    String str322 = fwwVar2.b.a;
                    String fvcVar222 = fwwVar2.f.toString();
                    String fvvVar222 = fwwVar2.h.toString();
                    String str422 = fwwVar2.e.a;
                    new doz(uuid222, str322, fvcVar222, fvvVar222, instant3);
                    fysVar.e = null;
                    fysVar.f = null;
                    fysVar.g = null;
                    fysVar.a = null;
                    fysVar.d = 4;
                    if (dpaVar.a() == oeqVar) {
                    }
                    return ocn.a;
                }
                Boolean bool4 = (Boolean) obj;
                dosVar = fywVar3.m;
                if (dosVar != null) {
                }
                fywVar2 = fywVar3;
                it = fwwVar2.c.iterator();
                while (it.hasNext()) {
                }
                if (!fwwVar2.h.equals(fvv.b)) {
                }
                String uuid2222 = UUID.randomUUID().toString();
                ogo.d(uuid2222, "toString(...)");
                String str3222 = fwwVar2.b.a;
                String fvcVar2222 = fwwVar2.f.toString();
                String fvvVar2222 = fwwVar2.h.toString();
                String str4222 = fwwVar2.e.a;
                new doz(uuid2222, str3222, fvcVar2222, fvvVar2222, instant3);
                fysVar.e = null;
                fysVar.f = null;
                fysVar.g = null;
                fysVar.a = null;
                fysVar.d = 4;
                if (dpaVar.a() == oeqVar) {
                }
                return ocn.a;
            }
        }
        fysVar = new fys(fywVar3, oeiVar);
        Object obj3 = fysVar.b;
        oeqVar = oeq.a;
        i = fysVar.d;
        if (i == 0) {
        }
        Boolean bool42 = (Boolean) obj3;
        dosVar = fywVar3.m;
        if (dosVar != null) {
        }
        fywVar2 = fywVar3;
        it = fwwVar2.c.iterator();
        while (it.hasNext()) {
        }
        if (!fwwVar2.h.equals(fvv.b)) {
        }
        String uuid22222 = UUID.randomUUID().toString();
        ogo.d(uuid22222, "toString(...)");
        String str32222 = fwwVar2.b.a;
        String fvcVar22222 = fwwVar2.f.toString();
        String fvvVar22222 = fwwVar2.h.toString();
        String str42222 = fwwVar2.e.a;
        new doz(uuid22222, str32222, fvcVar22222, fvvVar22222, instant3);
        fysVar.e = null;
        fysVar.f = null;
        fysVar.g = null;
        fysVar.a = null;
        fysVar.d = 4;
        if (dpaVar.a() == oeqVar) {
        }
        return ocn.a;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, fzp] */
    @Override // defpackage.fzb
    public final Object b() {
        this.f.isPresent();
        this.f.get().a();
        return ocn.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x037b  */
    @Override // defpackage.fzb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fww fwwVar) {
        fxa fxaVar;
        fyk fykVar;
        oib oikVar;
        boolean z;
        Object obj;
        fvn fvnVar;
        if (this.h != null && this.i != null) {
            ogl.s(this.g, null, null, new fyu(this, fwwVar, null), 3);
            this.p.F(new fyt(fwwVar, 2));
            fvu fvuVar = fwwVar.b;
            String str = fvuVar.a;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            lph lphVar = fyr.a;
            dpv dpvVar = this.j;
            dqa dqaVar = this.h;
            String str2 = a;
            ogo.d(str2, "className");
            ogo.e(str2, "className");
            if (dpvVar == null) {
                fyr.a.l().v("[%s] ConversationThreadReader not ready - Skip processing ConversationFragment.", str2);
            } else if (dqaVar == null) {
                fyr.a.l().v("[%s] ParticipantReader not ready - Skip processing ConversationFragment.", str2);
            } else {
                fxa a2 = dpvVar.a();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List list = fwwVar.c;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((fxj) obj2).d) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    fvu fvuVar2 = fwwVar.b;
                    int i = fxk.g;
                    fxk d = fye.d(fvuVar2);
                    linkedHashMap.put(d.b, d);
                }
                List list2 = fwwVar.c;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    fxj fxjVar = (fxj) next;
                    Iterator it2 = it;
                    boolean z2 = !fxjVar.d;
                    if (fxjVar.b.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z2 & z) {
                        arrayList2.add(next);
                    }
                    it = it2;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Object obj3 : arrayList2) {
                    String str3 = ((fxj) obj3).b;
                    Object obj4 = linkedHashMap2.get(str3);
                    if (obj4 == null) {
                        ArrayList arrayList3 = new ArrayList();
                        linkedHashMap2.put(str3, arrayList3);
                        obj4 = arrayList3;
                    }
                    ((List) obj4).add(obj3);
                }
                ArrayList arrayList4 = new ArrayList(linkedHashMap2.size());
                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                    fxk fxkVar = new fxk((String) entry.getKey(), fwwVar.b, false, fwwVar.f, 57);
                    linkedHashMap.put(fxkVar.b, fxkVar);
                    arrayList4.add(ocn.a);
                }
                List<fxk> as = obr.as(linkedHashMap.values());
                ArrayList arrayList5 = new ArrayList(obr.aC(as));
                for (fxk fxkVar2 : as) {
                    fxk b = dqaVar.b();
                    if (b != null) {
                        fxkVar2 = b;
                    }
                    arrayList5.add(fxkVar2);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(ogl.i(obr.B(obr.aC(arrayList5)), 16));
                for (Object obj5 : arrayList5) {
                    linkedHashMap3.put(((fxk) obj5).a, obj5);
                }
                Map H = obr.H(linkedHashMap3);
                if (H.size() < 5) {
                    int size = 5 - H.size();
                    oii oiiVar = new oii(new ohy(obr.ay(dqaVar.a()), new fyq(H)), new fyp());
                    if (size >= 0) {
                        if (size == 0) {
                            oikVar = ohw.a;
                        } else {
                            oikVar = new oik(oiiVar, size);
                        }
                        Iterator a3 = oikVar.a();
                        while (a3.hasNext()) {
                            fxk fxkVar3 = (fxk) a3.next();
                            H.put(fxkVar3.a, fxkVar3);
                        }
                    } else {
                        throw new IllegalArgumentException(a.ar(size, "Requested element count ", " is less than zero."));
                    }
                }
                fvu fvuVar3 = fwwVar.b;
                int i2 = fxk.g;
                fxk d2 = fye.d(fvuVar3);
                Collection<fxk> values = H.values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    for (fxk fxkVar4 : values) {
                        if (ogo.i(fxkVar4.b, d2.b) && ogo.i(fxkVar4.c, d2.c) && fxkVar4.d == d2.d) {
                            break;
                        }
                    }
                }
                fxk c2 = dqaVar.c();
                if (c2 != null) {
                    d2 = c2;
                }
                H.put(d2.a, d2);
                List<fxk> as2 = obr.as(H.values());
                if (a2 != null) {
                    Set set = fwwVar.g;
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj6 : set) {
                        if (((fvj) obj6).b()) {
                            arrayList6.add(obj6);
                        }
                    }
                    Set z3 = obr.z(a2.c, arrayList6);
                    Set set2 = a2.d;
                    ArrayList arrayList7 = new ArrayList(obr.aC(as2));
                    for (fxk fxkVar5 : as2) {
                        arrayList7.add(fxkVar5.a);
                    }
                    fxaVar = fxa.b(a2, z3, obr.z(set2, arrayList7), null, 39);
                } else {
                    fvl fvlVar = fwwVar.e;
                    fxj fxjVar2 = (fxj) obr.ai(fwwVar.c);
                    String str4 = (fxjVar2 == null || (r7 = fxjVar2.a) == null) ? "" : "";
                    fvu fvuVar4 = fwwVar.b;
                    Set set3 = fwwVar.g;
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj7 : set3) {
                        if (((fvj) obj7).b()) {
                            arrayList8.add(obj7);
                        }
                    }
                    Set ax = obr.ax(arrayList8);
                    ArrayList arrayList9 = new ArrayList(obr.aC(as2));
                    for (fxk fxkVar6 : as2) {
                        arrayList9.add(fxkVar6.a);
                    }
                    fxaVar = new fxa(fvlVar, str4, fvuVar4, ax, obr.ax(arrayList9), Instant.now());
                }
                if (a2 == null) {
                    fyr.a.l().G("[%s] Failed to resolve existing ConversationThread, created a new instance {%s}.", str2, fxaVar);
                }
                ArrayList arrayList10 = new ArrayList(obr.aC(as2));
                for (fxk fxkVar7 : as2) {
                    if (!fxkVar7.f.contains(fxaVar.a)) {
                        fxkVar7 = fxk.b(fxkVar7, null, obr.A(fxkVar7.f, fxaVar.a), 95);
                    }
                    arrayList10.add(fxkVar7);
                }
                fykVar = new fyk(fwwVar, fxaVar, arrayList10);
                long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime2;
                lph lphVar2 = c;
                lphVar2.l().F("[TIMER] %s - %dms", "parse fragment", elapsedRealtime3);
                if (fykVar != null) {
                    this.p.F(new fyt(fwwVar, 3));
                    return ocn.a;
                }
                String str5 = fwwVar.b.a;
                fyn fynVar = this.d;
                long elapsedRealtime4 = SystemClock.elapsedRealtime();
                fynVar.a(fykVar);
                lphVar2.l().F("[TIMER] %s - %dms", "Label", SystemClock.elapsedRealtime() - elapsedRealtime4);
                String str6 = fwwVar.b.a;
                long elapsedRealtime5 = SystemClock.elapsedRealtime();
                Instant now = Instant.now();
                ogo.d(now, "instant(...)");
                ogo.e(now, "time");
                fxa b2 = fxa.b(fykVar.b, null, null, now, 31);
                Collection collection = fykVar.c;
                ArrayList arrayList11 = new ArrayList(obr.aC(collection));
                for (Iterator it3 = collection.iterator(); it3.hasNext(); it3 = it3) {
                    arrayList11.add(fxk.b((fxk) it3.next(), now, null, 111));
                }
                fyk fykVar2 = new fyk(fykVar.a, b2, arrayList11);
                dpw dpwVar = this.k;
                if (dpwVar != null) {
                    dpwVar.a();
                }
                for (fxk fxkVar8 : fykVar2.c) {
                    dqb dqbVar = this.i;
                    if (dqbVar != null) {
                        dqbVar.a();
                    }
                }
                c.l().F("[TIMER] %s - %dms", "Persist results", SystemClock.elapsedRealtime() - elapsedRealtime5);
                Instant now2 = Instant.now();
                ogo.d(now2, "instant(...)");
                String str7 = fwwVar.b.a;
                long elapsedRealtime6 = SystemClock.elapsedRealtime();
                ogo.e(now2, "processingTimestamp");
                Iterator it4 = fykVar.c.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        obj = it4.next();
                        if (((fxk) obj).d) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                fxk fxkVar9 = (fxk) obj;
                if (fxkVar9 != null) {
                    fvnVar = fxkVar9.a;
                } else {
                    fvnVar = null;
                }
                if (fvnVar != null) {
                    fww fwwVar2 = fykVar.a;
                    fxa fxaVar2 = fykVar.b;
                    Collection collection2 = fykVar.c;
                    ArrayList<fxk> arrayList12 = new ArrayList();
                    for (Object obj8 : collection2) {
                        if (!ogo.i(((fxk) obj8).b, "DEVICE_USER")) {
                            arrayList12.add(obj8);
                        }
                    }
                    ArrayList arrayList13 = new ArrayList();
                    for (fxk fxkVar10 : arrayList12) {
                        fvn fvnVar2 = fxkVar10.a;
                        if (fvnVar2 != null) {
                            arrayList13.add(fvnVar2);
                        }
                    }
                    fvs fvsVar = new fvs(fwwVar2.f, fwwVar2.j, fwwVar2.h, fwwVar2.a, fxaVar2.a, fvnVar, arrayList13, now2);
                    this.p.F(new fyt(fykVar, 1));
                    lnq it5 = ((lmy) this.e).iterator();
                    while (it5.hasNext()) {
                        ((fvt) it5.next()).c(fvsVar);
                    }
                }
                String str8 = fvuVar.a;
                lph lphVar3 = c;
                lphVar3.l().F("[TIMER] %s - %dms", "Notify pipeline event listeners", SystemClock.elapsedRealtime() - elapsedRealtime6);
                long elapsedRealtime7 = SystemClock.elapsedRealtime() - elapsedRealtime;
                lphVar3.l().F("[TIMER] %s - %dms", "Process Conversation Fragment Overall Took ", elapsedRealtime7);
                ogl.s(this.g, null, null, new fyv(this, str8, elapsedRealtime7, null), 3);
                return ocn.a;
            }
            fykVar = null;
            long elapsedRealtime32 = SystemClock.elapsedRealtime() - elapsedRealtime2;
            lph lphVar22 = c;
            lphVar22.l().F("[TIMER] %s - %dms", "parse fragment", elapsedRealtime32);
            if (fykVar != null) {
            }
        } else {
            this.p.F(new fyt(fwwVar, 0));
            return ocn.a;
        }
    }
}
