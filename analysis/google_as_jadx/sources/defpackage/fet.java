package defpackage;

import android.content.Context;
import com.google.android.libraries.barhopper.Barcode;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: PG */
/* renamed from: fet  reason: default package */
/* loaded from: classes.dex */
public final class fet implements fdc {
    public static final /* synthetic */ int f = 0;
    public final ReentrantReadWriteLock a;
    public eyk b;
    public List c;
    public boolean d;
    public final fjp e;
    private final ofi g;
    private final eyu h;
    private final hdy i;
    private final Optional j;
    private final fil k;
    private final Optional l;
    private final obx m;
    private final obx n;
    private List o;
    private final Instant p;
    private List q;
    private final Instant r;
    private List s;
    private final Instant t;
    private fen u;
    private int v;
    private final fhy w;
    private final fau x;

    static {
        obr.aW(new kxe[]{kxe.MUSIC, kxe.AUDIOBOOKS, kxe.PODCASTS});
    }

    public fet(lxu lxuVar, ofi ofiVar, fhy fhyVar, faj fajVar, fam famVar, fjp fjpVar, eyu eyuVar, hdy hdyVar, Context context, fau fauVar, Optional optional, fil filVar, ebm ebmVar, Optional optional2, nco ncoVar) {
        ogo.e(lxuVar, "timeSource");
        ogo.e(ofiVar, "numAvailableHotseatPredictionSpots");
        ogo.e(fhyVar, "sessionManager");
        ogo.e(fajVar, "echoBroadcastReceiver");
        ogo.e(famVar, "onPackageChangedListener");
        ogo.e(fjpVar, "systemRequest");
        ogo.e(eyuVar, "eventBuffer");
        ogo.e(hdyVar, "configReader");
        ogo.e(context, "context");
        ogo.e(fauVar, "predictorScorer");
        ogo.e(optional, "peoplePromoter");
        ogo.e(filVar, "echoSettingsRepository");
        ogo.e(ebmVar, "buildInfo");
        ogo.e(optional2, "mediaAppProvider");
        ogo.e(ncoVar, "predictionTrigger");
        this.g = ofiVar;
        this.w = fhyVar;
        this.e = fjpVar;
        this.h = eyuVar;
        this.i = hdyVar;
        this.x = fauVar;
        this.j = optional;
        this.k = filVar;
        this.l = optional2;
        this.a = new ReentrantReadWriteLock();
        this.m = new ocf(new fes(this, 1));
        this.n = new ocf(new fes(this, 0));
        this.o = odc.a;
        Instant instant = Instant.EPOCH;
        ogo.d(instant, "EPOCH");
        this.p = instant;
        this.q = odc.a;
        Instant instant2 = Instant.EPOCH;
        ogo.d(instant2, "EPOCH");
        this.r = instant2;
        this.s = odc.a;
        Instant instant3 = Instant.EPOCH;
        ogo.d(instant3, "EPOCH");
        this.t = instant3;
        Instant now = Instant.now();
        ogo.d(now, "instant(...)");
        this.b = new eyj(now);
        this.c = new ArrayList();
        this.u = fen.a;
        this.v = -1;
        this.d = filVar.c("echo_pref_key_hotseat_shortcut_suggestions_enabled", false);
        fajVar.a(fad.e, new fek(this));
        famVar.a(new fel(this));
        filVar.h(new fem(this));
    }

    private final List b() {
        return (List) this.m.a();
    }

    private final List c(ewx ewxVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList<ewi> arrayList2 = new ArrayList();
        for (Object obj : ewxVar.b) {
            if (obr.az(b(), (ewi) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(obr.aC(arrayList2));
        for (ewi ewiVar : arrayList2) {
            ogo.c(ewiVar, "null cannot be cast to non-null type com.google.android.apps.miphone.aiai.echo.commons.EchoAppTarget");
            arrayList3.add(ewiVar);
        }
        List au = obr.au(arrayList3);
        List list = ewxVar.b;
        ArrayList<ewi> arrayList4 = new ArrayList();
        for (Object obj2 : list) {
            if (obr.az(d(), (ewi) obj2)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList(obr.aC(arrayList4));
        for (ewi ewiVar2 : arrayList4) {
            ogo.c(ewiVar2, "null cannot be cast to non-null type com.google.android.apps.miphone.aiai.echo.commons.EchoAppTarget");
            arrayList5.add(ewiVar2);
        }
        List au2 = obr.au(arrayList5);
        ewi ewiVar3 = (ewi) obr.X(au);
        ewi ewiVar4 = (ewi) obr.X(au2);
        if (ewiVar3 != null) {
            arrayList.add(ewiVar3);
        }
        if (ewiVar4 != null) {
            arrayList.add(ewiVar4);
        }
        arrayList.addAll(au);
        arrayList.addAll(au2);
        return arrayList;
    }

    private final List d() {
        return (List) this.n.a();
    }

    private static final void f(llh llhVar, Map map) {
        if (map.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            llhVar.q((ewi) entry.getKey(), Float.valueOf(((Number) entry.getValue()).floatValue()));
        }
        map.clear();
    }

    public final void a(fen fenVar) {
        this.u = fenVar;
        this.v = ohg.a.b(100000000);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object, ewl] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v28, types: [odc] */
    /* JADX WARN: Type inference failed for: r2v29, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.fdc
    public final ewx e(ewx ewxVar) {
        int i;
        int a;
        List ap;
        ewi ewiVar;
        float f2;
        int i2;
        List list;
        bgf bgfVar;
        ArrayList arrayList;
        ?? R;
        Object obj;
        ogo.e(ewxVar, "predictionUpdate");
        ReentrantReadWriteLock reentrantReadWriteLock = this.a;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i3 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i4 = 0; i4 < i; i4++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Collection.EL.removeIf(this.c, new fej(new fer(), 0));
            if (this.c.size() >= 6) {
                List list2 = this.c;
                int size = list2.size() - 3;
                ogo.e(list2, "<this>");
                if (size >= 0) {
                    if (size == 0) {
                        R = obr.as(list2);
                    } else {
                        if (list2 instanceof java.util.Collection) {
                            int size2 = list2.size() - size;
                            if (size2 <= 0) {
                                R = odc.a;
                            } else if (size2 == 1) {
                                ogo.e(list2, "<this>");
                                if (list2 instanceof List) {
                                    obj = obr.aj(list2);
                                } else {
                                    Iterator it = list2.iterator();
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        while (it.hasNext()) {
                                            next = it.next();
                                        }
                                        obj = next;
                                    } else {
                                        throw new NoSuchElementException("Collection is empty.");
                                    }
                                }
                                R = obr.P(obj);
                            } else {
                                R = new ArrayList(size2);
                                arrayList = R;
                                if (list2 instanceof List) {
                                    if (list2 instanceof RandomAccess) {
                                        int size3 = list2.size();
                                        while (size < size3) {
                                            R.add(list2.get(size));
                                            size++;
                                        }
                                    } else {
                                        ListIterator listIterator = list2.listIterator(size);
                                        while (listIterator.hasNext()) {
                                            R.add(listIterator.next());
                                        }
                                    }
                                }
                            }
                        } else {
                            arrayList = new ArrayList();
                        }
                        int i5 = 0;
                        for (Object obj2 : list2) {
                            if (i5 >= size) {
                                arrayList.add(obj2);
                            } else {
                                i5++;
                            }
                        }
                        R = obr.R(arrayList);
                    }
                    this.c = obr.au(R);
                } else {
                    throw new IllegalArgumentException(a.ar(size, "Requested element count ", " is less than zero."));
                }
            }
            for (int i6 = 0; i6 < i; i6++) {
                readLock.lock();
            }
            writeLock.unlock();
            if (ogo.i(ewxVar.a, "hotseat")) {
                a = ((Number) this.g.a()).intValue();
            } else {
                a = this.w.a(ewxVar.a);
            }
            if (fha.g(a) == 0) {
                return ewxVar;
            }
            fen fenVar = this.u;
            fen fenVar2 = fen.a;
            switch (fenVar.ordinal()) {
                case 1:
                    ogo.e(ewxVar, "predictionUpdate");
                    if (Duration.between(this.t, Instant.now()).compareTo(fen.b.a()) > 0) {
                        ap = odc.a;
                        this.s = ap;
                        break;
                    } else {
                        Map F = obr.F(new ArrayList(obr.aC(this.s)));
                        List<ewi> list3 = ewxVar.b;
                        ArrayList arrayList2 = new ArrayList(obr.aC(list3));
                        for (ewi ewiVar2 : list3) {
                            ogo.c(ewiVar2, "null cannot be cast to non-null type com.google.android.apps.miphone.aiai.echo.commons.EchoAppTarget");
                            arrayList2.add(ewiVar2);
                        }
                        List<ewi> au = obr.au(arrayList2);
                        ArrayList arrayList3 = new ArrayList();
                        for (ewi ewiVar3 : au) {
                            ewi ewiVar4 = (ewi) F.get(ewiVar3.b);
                            if (ewiVar4 != null) {
                                ewiVar = new ewi(ewiVar3.a, ewiVar3.b, ewiVar3.c, ewiVar3.d, ewiVar3.e, ewiVar3.f * ewiVar4.f);
                            } else {
                                ewiVar = null;
                            }
                            if (ewiVar != null) {
                                arrayList3.add(ewiVar);
                            }
                        }
                        ap = obr.ap(arrayList3, new fep(0));
                        if (!ap.isEmpty()) {
                            fli.a.l().v("getEntityInteractionAppsForPromotion: %s", ((ewi) ap.get(0)).b);
                            break;
                        }
                    }
                    break;
                case 2:
                    ogo.e(ewxVar, "predictionUpdate");
                    eyk eykVar = this.b;
                    if (!(eykVar instanceof eyj) && (!(eykVar instanceof eyi) || Duration.between(((eyi) eykVar).a, Instant.now()).compareTo(fen.c.a()) <= 0)) {
                        if (((exb) this.i.f()).A) {
                            this.l.isPresent();
                        }
                        if (b().isEmpty() && d().isEmpty()) {
                            ap = odc.a;
                            break;
                        } else if (!((exb) this.i.f()).y) {
                            ap = c(ewxVar);
                            break;
                        } else {
                            ldv ldvVar = new ldv();
                            HashMap hashMap = new HashMap();
                            Instant now = Instant.now();
                            ogo.d(now, "instant(...)");
                            eyj eyjVar = new eyj(now);
                            int i7 = 0;
                            int i8 = 0;
                            int i9 = 0;
                            float f3 = 0.0f;
                            for (?? r15 : this.h.c()) {
                                if (r15 instanceof eyk) {
                                    f(ldvVar, hashMap);
                                    long days = Duration.between(((eyk) r15).b(), Instant.now()).toDays();
                                    if (days >= 0 && days < 4) {
                                        f3 = 1.0f;
                                    } else {
                                        if (days >= 4 && days < 8) {
                                            f2 = 0.9f;
                                        } else if (days >= 8 && days < 12) {
                                            f2 = 0.8f;
                                        } else {
                                            f3 = 0.7f;
                                        }
                                        f3 = f2;
                                    }
                                    i8 = i3;
                                    i9 = i8;
                                    eyjVar = r15;
                                } else {
                                    eyj eyjVar2 = eyjVar;
                                    long millis = Duration.between(eyjVar2.b(), r15.b()).toMillis();
                                    if ((r15 instanceof ewk) && !(eyjVar2 instanceof eyj) && millis <= 900000) {
                                        ogo.c(r15, "null cannot be cast to non-null type com.google.android.apps.miphone.aiai.echo.commons.EchoAppTargetEvent");
                                        ewk ewkVar = (ewk) r15;
                                        i8++;
                                        if (i8 == 1) {
                                            i7++;
                                            i2 = 1;
                                        } else {
                                            i2 = i8;
                                        }
                                        if (!hashMap.containsKey(ewkVar.c)) {
                                            i9++;
                                            int i10 = ((int) (millis / 900000)) + 1;
                                            int i11 = i2 + i9;
                                            if (i11 != 0) {
                                                float f4 = i10;
                                                if (f4 != 0.0f) {
                                                    hashMap.put(ewkVar.c, Float.valueOf(f3 / (i11 * f4)));
                                                }
                                                i3 = 0;
                                            }
                                        }
                                    }
                                    i3 = 0;
                                }
                            }
                            f(ldvVar, hashMap);
                            float f5 = i7;
                            HashMap hashMap2 = new HashMap();
                            for (ewi ewiVar5 : ldvVar.r()) {
                                float f6 = 0.0f;
                                for (Float f7 : ldvVar.b(ewiVar5)) {
                                    ogo.b(f7);
                                    f6 += (1.0f / f5) * f7.floatValue();
                                }
                                hashMap2.put(ewiVar5, Float.valueOf(f6));
                            }
                            List<ocb> ap2 = obr.ap(obr.K(hashMap2), new fep(1));
                            ArrayList arrayList4 = new ArrayList(obr.aC(ap2));
                            for (ocb ocbVar : ap2) {
                                arrayList4.add((ewi) ocbVar.a);
                            }
                            ap = new ArrayList();
                            for (Object obj3 : arrayList4) {
                                ewi ewiVar6 = (ewi) obj3;
                                if (b().contains(ewiVar6) || d().contains(ewiVar6)) {
                                    ap.add(obj3);
                                }
                            }
                            if (ap.isEmpty()) {
                                ap = c(ewxVar);
                                break;
                            }
                        }
                    } else {
                        ap = odc.a;
                        break;
                    }
                    break;
                case 3:
                    ReentrantReadWriteLock.ReadLock readLock2 = this.a.readLock();
                    readLock2.lock();
                    try {
                        if (!this.c.isEmpty() && Duration.between(((feo) obr.aj(this.c)).b, Instant.now()).compareTo(fen.d.a()) <= 0) {
                            list = obr.N(((feo) obr.aj(this.c)).a);
                            ap = list;
                            break;
                        }
                        list = odc.a;
                        ap = list;
                    } finally {
                        readLock2.unlock();
                    }
                    break;
                case 4:
                    if (Duration.between(this.p, Instant.now()).compareTo(fen.e.a()) > 0) {
                        this.o = odc.a;
                    }
                    ap = this.o;
                    break;
                case Barcode.PRODUCT /* 5 */:
                    if (!((exb) this.i.f()).N) {
                        ap = odc.a;
                        break;
                    } else if (Duration.between(this.r, Instant.now()).compareTo(fen.f.a()) > 0) {
                        this.q = odc.a;
                        a(fen.a);
                        ap = odc.a;
                        break;
                    } else {
                        List list4 = ewxVar.b;
                        ArrayList<ewi> arrayList5 = new ArrayList();
                        for (Object obj4 : list4) {
                            if (obr.az(this.q, (ewi) obj4)) {
                                arrayList5.add(obj4);
                            }
                        }
                        ap = new ArrayList(obr.aC(arrayList5));
                        for (ewi ewiVar7 : arrayList5) {
                            ogo.c(ewiVar7, "null cannot be cast to non-null type com.google.android.apps.miphone.aiai.echo.commons.EchoAppTarget");
                            ap.add(ewiVar7);
                        }
                        break;
                    }
                case Barcode.SMS /* 6 */:
                    boolean z = ((exb) this.i.f()).z;
                    ap = odc.a;
                    break;
                default:
                    ap = odc.a;
                    break;
            }
            if (this.d && ((exb) this.i.f()).C) {
                this.j.isPresent();
            }
            if (ap.isEmpty()) {
                this.x.b();
                a(fen.a);
                return ewxVar;
            }
            ArrayList arrayList6 = new ArrayList();
            List list5 = ewxVar.b;
            int min = Math.min(ap.size(), fha.g(a));
            if (min <= a) {
                int i12 = 0;
                for (Object obj5 : ap.subList(0, min)) {
                    int i13 = a - min;
                    int i14 = i12 + 1;
                    if (i12 < 0) {
                        obr.T();
                    }
                    ewi ewiVar8 = (ewi) obj5;
                    if (list5.contains(ewiVar8) && list5.indexOf(ewiVar8) < i13) {
                        arrayList6.add(new ocb(ewiVar8, bge.APP_PRESENT));
                    } else {
                        list5.remove(ewiVar8);
                        list5.add(Math.min(list5.size(), i13 + i12), ewiVar8);
                        arrayList6.add(new ocb(ewiVar8, bge.APP_PROMOTED));
                    }
                    i12 = i14;
                }
            }
            fau fauVar = this.x;
            int ordinal = this.u.ordinal();
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        if (ordinal != 6) {
                            bgfVar = bgf.UNKNOWN_SOURCE;
                        } else {
                            bgfVar = bgf.PROMOTER_LOCATION_AT_A_STORE;
                        }
                    } else {
                        bgfVar = bgf.PROMOTER_CLIPBOARD_COPY;
                    }
                } else {
                    bgfVar = bgf.PROMOTER_APP_INSTALL;
                }
            } else {
                bgfVar = bgf.PROMOTER_HEADSET;
            }
            String str = ewxVar.a;
            int i15 = this.v;
            ogo.e(bgfVar, "source");
            ogo.e(str, "uiSurface");
            fauVar.b();
            fauVar.f.put(new fas(bgfVar, str), new faq(str, bgfVar, i15, arrayList6));
            return ewxVar;
        } catch (Throwable th) {
            while (i3 < i) {
                readLock.lock();
                i3++;
            }
            writeLock.unlock();
            throw th;
        }
    }
}
