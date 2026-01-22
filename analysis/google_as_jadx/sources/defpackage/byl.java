package defpackage;

import android.content.ComponentName;
import android.os.SystemClock;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import kotlinx.coroutines.TimeoutCoroutine;
/* compiled from: PG */
/* renamed from: byl  reason: default package */
/* loaded from: classes.dex */
public final class byl implements bxx {
    public static final lph a = flb.a;
    public final cap b;
    public final ehd c;
    private final hdy d;
    private final edg e;
    private final bxv f;
    private boe g;
    private int h;
    private final hnd i;
    private final nzn j;

    public byl(hdy hdyVar, edg edgVar, nzn nznVar, cap capVar, ehd ehdVar, hnd hndVar, bxv bxvVar) {
        ogo.e(hdyVar, "configReader");
        ogo.e(edgVar, "modelReader");
        ogo.e(nznVar, "screenContextProvider");
        ogo.e(capVar, "learningController");
        ogo.e(hndVar, "clock");
        ogo.e(bxvVar, "conversationSnapshotHolder");
        this.d = hdyVar;
        this.e = edgVar;
        this.j = nznVar;
        this.b = capVar;
        this.c = ehdVar;
        this.i = hndVar;
        this.f = bxvVar;
        i();
        ((byy) nznVar.b).k(new pac(this, null));
    }

    private final void j() {
        this.h = 5;
        h();
    }

    @Override // defpackage.bxx
    public final man a(eay eayVar) {
        lnr listIterator = ((bvw) this.e.b()).b.listIterator();
        ogo.d(listIterator, "iterator(...)");
        while (listIterator.hasNext()) {
            ((bon) listIterator.next()).g(eayVar);
        }
        ((byy) this.j.b).i(eayVar);
        man a2 = this.b.a(eayVar);
        final bye byeVar = new bye(0);
        return lys.g(a2, new kza() { // from class: bxz
            @Override // defpackage.kza
            public final Object a(Object obj) {
                lph lphVar = byl.a;
                return oft.this.a(obj);
            }
        }, lzj.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0169 A[LOOP:0: B:40:0x0163->B:42:0x0169, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a6 A[LOOP:1: B:44:0x019f->B:46:0x01a6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02e0  */
    @Override // defpackage.bxx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(boc bocVar, okh okhVar, bor borVar, ond ondVar, oei oeiVar) {
        byj byjVar;
        oeq oeqVar;
        int i;
        ond ondVar2;
        Object obj;
        bvw bvwVar;
        okh okhVar2;
        Object e;
        bor borVar2;
        ond ondVar3;
        oqt oqtVar;
        byl bylVar;
        boc bocVar2;
        bvw bvwVar2;
        bxu bxuVar;
        lgq lgqVar;
        can canVar;
        Iterator it;
        boolean z;
        String concat;
        byl bylVar2 = this;
        boc bocVar3 = bocVar;
        bor borVar3 = borVar;
        if (oeiVar instanceof byj) {
            byjVar = (byj) oeiVar;
            int i2 = byjVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byjVar.d = i2 - Integer.MIN_VALUE;
                Object obj2 = byjVar.b;
                oeqVar = oeq.a;
                i = byjVar.d;
                if (i != 0) {
                    obr.k(obj2);
                    lph lphVar = a;
                    lphVar.m().v("AutofillRequestHandlerImpl.handleRequest: %s", bocVar3);
                    bvw bvwVar3 = (bvw) bylVar2.e.b();
                    if (!bvwVar3.b.isEmpty()) {
                        gbj gbjVar = bvwVar3.a;
                        ogo.d(gbjVar, "uiMode(...)");
                        if (!wr.t(gbjVar)) {
                            ((lpe) lphVar.f()).s("UiMode unsupported by ranker");
                            borVar3.a(bos.i);
                        }
                        ComponentName a2 = bocVar3.d.a();
                        ecm ecmVar = bvwVar3.c;
                        if (!ecmVar.b.contains(a2.getPackageName()) && !ecmVar.c.contains(a2)) {
                            ((lpe) lphVar.f()).s("Autofill requested for suppressed component");
                            borVar3.a(bos.j);
                            return null;
                        }
                        nzn nznVar = bylVar2.j;
                        boq f = boq.f(bocVar3.d);
                        bqi bqiVar = bocVar3.e;
                        long j = bocVar3.b;
                        byjVar.e = bylVar2;
                        byjVar.f = bocVar3;
                        byjVar.g = (oqt) okhVar;
                        byjVar.h = borVar3;
                        ondVar2 = ondVar;
                        byjVar.a = ondVar2;
                        byjVar.i = bvwVar3;
                        byjVar.d = 1;
                        Object S = nznVar.S(f, bqiVar, j, byjVar);
                        if (S != oeqVar) {
                            obj = S;
                            bvwVar = bvwVar3;
                            okhVar2 = okhVar;
                        }
                        return oeqVar;
                    }
                    ((lpe) lphVar.f()).s("No augmented autofill candidate provider is registered");
                    borVar3.a(bos.h);
                    return null;
                } else if (i == 1) {
                    bvw bvwVar4 = byjVar.i;
                    Object obj3 = byjVar.a;
                    borVar3 = byjVar.h;
                    okhVar2 = byjVar.g;
                    boc bocVar4 = byjVar.f;
                    byl bylVar3 = byjVar.e;
                    obr.k(obj2);
                    bvwVar = bvwVar4;
                    bylVar2 = bylVar3;
                    obj = obj2;
                    ondVar2 = obj3;
                    bocVar3 = bocVar4;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bvwVar2 = byjVar.i;
                    Object obj4 = byjVar.a;
                    bor borVar4 = byjVar.h;
                    oqt oqtVar2 = byjVar.g;
                    boc bocVar5 = byjVar.f;
                    bylVar = byjVar.e;
                    obr.k(obj2);
                    borVar2 = borVar4;
                    oqtVar = oqtVar2;
                    bocVar2 = bocVar5;
                    ondVar3 = obj4;
                    List list = (List) obj2;
                    ogo.b(bvwVar2);
                    lgq<bon> lgqVar2 = bvwVar2.b;
                    ogo.d(lgqVar2, "candidateProviders(...)");
                    LinkedHashMap linkedHashMap = new LinkedHashMap(ogl.i(obr.B(obr.aC(lgqVar2)), 16));
                    for (bon bonVar : lgqVar2) {
                        ocb ocbVar = new ocb(bonVar.c(), bonVar.e());
                        linkedHashMap.put(ocbVar.a, ocbVar.b);
                    }
                    lgq<bon> lgqVar3 = bvwVar2.b;
                    ogo.d(lgqVar3, "candidateProviders(...)");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(ogl.i(obr.B(obr.aC(lgqVar3)), 16));
                    for (bon bonVar2 : lgqVar3) {
                        gax c = bonVar2.c();
                        bonVar2.i();
                        ocb ocbVar2 = new ocb(c, 0);
                        linkedHashMap2.put(ocbVar2.a, ocbVar2.b);
                    }
                    cai caiVar = new cai(linkedHashMap, linkedHashMap2);
                    Set set = can.a;
                    efu efuVar = bocVar2.c;
                    String str = efuVar == null ? efuVar.a : null;
                    bxuVar = bylVar.f.a;
                    if (bxuVar == null) {
                        int i3 = lgq.d;
                        lgl lglVar = new lgl();
                        lgq lgqVar4 = bxuVar.d;
                        int size = lgqVar4.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            CharSequence charSequence = ((bpl) lgqVar4.get(i4)).b;
                            if (charSequence != null) {
                                lglVar.h(charSequence);
                            }
                        }
                        lgqVar = lglVar.f();
                    } else {
                        lgqVar = null;
                    }
                    if (lgqVar != null || lgqVar.isEmpty() || str == null) {
                        canVar = null;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        lnr listIterator = lgqVar.listIterator();
                        while (listIterator.hasNext()) {
                            arrayList.add(Integer.valueOf(((CharSequence) listIterator.next()).length()));
                        }
                        if (can.a.contains(str)) {
                            canVar = new can(obr.ae(arrayList), obr.ae(arrayList), ((Number) obr.aj(arrayList)).intValue(), ((Number) obr.aj(arrayList)).intValue(), arrayList.size());
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            lnr listIterator2 = lgqVar.listIterator();
                            while (listIterator2.hasNext()) {
                                arrayList2.add(Integer.valueOf(can.g.c((CharSequence) listIterator2.next()).size()));
                            }
                            canVar = new can(obr.ae(arrayList), obr.ae(arrayList2), ((Number) obr.aj(arrayList)).intValue(), ((Number) obr.aj(arrayList2)).intValue(), arrayList.size());
                        }
                    }
                    gbj gbjVar2 = bvwVar2.a;
                    ogo.d(gbjVar2, "uiMode(...)");
                    boolean t = wr.t(gbjVar2);
                    bol bolVar = bol.d;
                    nqj nqjVar = new nqj(null, null, null, null, null);
                    HashSet hashSet = new HashSet();
                    it = list.iterator();
                    int i5 = 1;
                    boolean z2 = false;
                    while (it.hasNext()) {
                        byc bycVar = (byc) it.next();
                        bol bolVar2 = bycVar.d;
                        lgq c2 = bolVar2.c();
                        Iterator it2 = it;
                        EnumSet noneOf = EnumSet.noneOf(bog.class);
                        int i6 = i5;
                        ogo.d(noneOf, "noneOf(...)");
                        if (z2) {
                            noneOf.add(bog.PRIORITY);
                        }
                        boolean z3 = !c2.isEmpty();
                        boolean z4 = t;
                        if (!t || !wr.t(bycVar.b)) {
                            noneOf.add(bog.UI_MODE);
                        }
                        lnr listIterator3 = c2.listIterator();
                        okh okhVar3 = oqtVar;
                        ogo.d(listIterator3, "iterator(...)");
                        int i7 = i6;
                        can canVar2 = canVar;
                        int i8 = 0;
                        while (true) {
                            z = z2 | z3;
                            if (listIterator3.hasNext()) {
                                lnr lnrVar = listIterator3;
                                boa boaVar = (boa) listIterator3.next();
                                boolean z5 = z2;
                                EnumSet copyOf = EnumSet.copyOf(noneOf);
                                EnumSet enumSet = noneOf;
                                ogo.d(copyOf, "copyOf(...)");
                                boolean z6 = z3;
                                if (hashSet.size() >= bocVar2.f || i8 >= bycVar.c) {
                                    copyOf.add(bog.TOO_MANY_VIABLE_CANDIDATES);
                                }
                                ogo.b(boaVar);
                                Stream stream = Collection.EL.stream(hashSet);
                                final byd bydVar = new byd(boaVar);
                                cai caiVar2 = caiVar;
                                if (stream.anyMatch(new Predicate() { // from class: byb
                                    public final /* synthetic */ Predicate and(Predicate predicate) {
                                        return Predicate$CC.$default$and(this, predicate);
                                    }

                                    public final /* synthetic */ Predicate negate() {
                                        return Predicate$CC.$default$negate(this);
                                    }

                                    public final /* synthetic */ Predicate or(Predicate predicate) {
                                        return Predicate$CC.$default$or(this, predicate);
                                    }

                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj5) {
                                        boolean booleanValue;
                                        booleanValue = ((Boolean) oft.this.a(obj5)).booleanValue();
                                        return booleanValue;
                                    }
                                })) {
                                    copyOf.add(bog.ALREADY_CONSIDERED);
                                }
                                boolean isEmpty = copyOf.isEmpty();
                                if (isEmpty) {
                                    hashSet.add(boaVar);
                                    i8++;
                                }
                                loq m = a.m();
                                String str2 = boaVar.b.a;
                                String name = boaVar.d.name();
                                boc bocVar6 = bocVar2;
                                List list2 = list;
                                Long valueOf = Long.valueOf(bycVar.e);
                                if (isEmpty) {
                                    concat = "recommended.";
                                } else {
                                    Objects.toString(copyOf);
                                    concat = "suppressed due to ".concat(String.valueOf(copyOf));
                                }
                                m.L("[%s] %s (%d ms) is %s", str2, name, valueOf, concat);
                                Comparator comparator = boh.a;
                                jjy jjyVar = new jjy(null, null);
                                jjyVar.f(isEmpty);
                                jjyVar.d(i7);
                                jjyVar.h(hie.r(copyOf));
                                Optional map = bolVar2.g(boaVar).map(new bya(bye.a, 0));
                                ogo.d(map, "map(...)");
                                jjyVar.g((Set) ogy.d(map, lmi.a));
                                jjyVar.d = Optional.of(Long.valueOf(bycVar.e));
                                nqjVar.y(boaVar, jjyVar.c());
                                i7++;
                                listIterator3 = lnrVar;
                                bocVar2 = bocVar6;
                                z2 = z5;
                                noneOf = enumSet;
                                z3 = z6;
                                caiVar = caiVar2;
                                list = list2;
                            }
                        }
                        it = it2;
                        canVar = canVar2;
                        t = z4;
                        i5 = i7;
                        oqtVar = okhVar3;
                        z2 = z;
                    }
                    cai caiVar3 = caiVar;
                    bol w = nqjVar.w();
                    lgq c3 = w.c();
                    a.m().x("AutofillRequestHandlerImpl: recommending %d of %d evaluated candidates.", c3.size(), ((lmh) ((bnw) w).b).c);
                    ogo.b(c3);
                    ogo.e(c3, "candidates");
                    lph lphVar2 = bot.a;
                    String format = String.format(null, "[%d]", Arrays.copyOf(new Object[]{Integer.valueOf(c3.size())}, 1));
                    ogo.d(format, "format(...)");
                    borVar2.f = Optional.of(format);
                    ogl.s(oqtVar, null, null, new byk(ondVar3, bylVar, bylVar.g(), bocVar2, list, w, caiVar3, canVar, null), 3);
                    borVar2.a(bos.g);
                    return new bxy(c3, caiVar3);
                }
                if (!((Boolean) obj).booleanValue()) {
                    a.l().s("Autofill Visual Cortex pipeline did not process.");
                }
                ogo.b(bvwVar);
                byjVar.e = bylVar2;
                byjVar.f = bocVar3;
                byjVar.g = (oqt) okhVar2;
                byjVar.h = borVar3;
                byjVar.a = ondVar2;
                byjVar.i = bvwVar;
                byjVar.d = 2;
                e = bylVar2.e(bocVar3, okhVar2, bvwVar, borVar3, byjVar);
                if (e != oeqVar) {
                    borVar2 = borVar3;
                    ondVar3 = ondVar2;
                    obj2 = e;
                    oqtVar = okhVar2;
                    bylVar = bylVar2;
                    bocVar2 = bocVar3;
                    bvwVar2 = bvwVar;
                    List list3 = (List) obj2;
                    ogo.b(bvwVar2);
                    lgq<bon> lgqVar22 = bvwVar2.b;
                    ogo.d(lgqVar22, "candidateProviders(...)");
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(ogl.i(obr.B(obr.aC(lgqVar22)), 16));
                    while (r1.hasNext()) {
                    }
                    lgq<bon> lgqVar32 = bvwVar2.b;
                    ogo.d(lgqVar32, "candidateProviders(...)");
                    LinkedHashMap linkedHashMap22 = new LinkedHashMap(ogl.i(obr.B(obr.aC(lgqVar32)), 16));
                    while (r1.hasNext()) {
                    }
                    cai caiVar4 = new cai(linkedHashMap3, linkedHashMap22);
                    Set set2 = can.a;
                    efu efuVar2 = bocVar2.c;
                    if (efuVar2 == null) {
                    }
                    bxuVar = bylVar.f.a;
                    if (bxuVar == null) {
                    }
                    if (lgqVar != null) {
                    }
                    canVar = null;
                    gbj gbjVar22 = bvwVar2.a;
                    ogo.d(gbjVar22, "uiMode(...)");
                    boolean t2 = wr.t(gbjVar22);
                    bol bolVar3 = bol.d;
                    nqj nqjVar2 = new nqj(null, null, null, null, null);
                    HashSet hashSet2 = new HashSet();
                    it = list3.iterator();
                    int i52 = 1;
                    boolean z22 = false;
                    while (it.hasNext()) {
                    }
                    cai caiVar32 = caiVar4;
                    bol w2 = nqjVar2.w();
                    lgq c32 = w2.c();
                    a.m().x("AutofillRequestHandlerImpl: recommending %d of %d evaluated candidates.", c32.size(), ((lmh) ((bnw) w2).b).c);
                    ogo.b(c32);
                    ogo.e(c32, "candidates");
                    lph lphVar22 = bot.a;
                    String format2 = String.format(null, "[%d]", Arrays.copyOf(new Object[]{Integer.valueOf(c32.size())}, 1));
                    ogo.d(format2, "format(...)");
                    borVar2.f = Optional.of(format2);
                    ogl.s(oqtVar, null, null, new byk(ondVar3, bylVar, bylVar.g(), bocVar2, list3, w2, caiVar32, canVar, null), 3);
                    borVar2.a(bos.g);
                    return new bxy(c32, caiVar32);
                }
                return oeqVar;
            }
        }
        byjVar = new byj(bylVar2, oeiVar);
        Object obj22 = byjVar.b;
        oeqVar = oeq.a;
        i = byjVar.d;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
        ogo.b(bvwVar);
        byjVar.e = bylVar2;
        byjVar.f = bocVar3;
        byjVar.g = (oqt) okhVar2;
        byjVar.h = borVar3;
        byjVar.a = ondVar2;
        byjVar.i = bvwVar;
        byjVar.d = 2;
        e = bylVar2.e(bocVar3, okhVar2, bvwVar, borVar3, byjVar);
        if (e != oeqVar) {
        }
        return oeqVar;
    }

    @Override // defpackage.bxx
    public final void c(boe boeVar) {
        this.g = boeVar;
        j();
    }

    @Override // defpackage.bxx
    public final void d(PrintWriter printWriter) {
        ogo.e(printWriter, "pw");
        printWriter.printf("Active model version: %d\n", Integer.valueOf(this.e.a()));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(boc bocVar, okh okhVar, bvw bvwVar, bor borVar, oei oeiVar) {
        byf byfVar;
        int i;
        if (oeiVar instanceof byf) {
            byfVar = (byf) oeiVar;
            int i2 = byfVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byfVar.c = i2 - Integer.MIN_VALUE;
                Object obj = byfVar.a;
                oeq oeqVar = oeq.a;
                i = byfVar.c;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    borVar.b(bocVar);
                    lgq lgqVar = bvwVar.b;
                    ogo.d(lgqVar, "candidateProviders(...)");
                    ((lpe) a.f()).v("Candidate Providers: [%s]", obr.aE(lgqVar, ", ", null, null, 0, null, bye.b, 30));
                    lgq<bon> lgqVar2 = bvwVar.b;
                    ogo.d(lgqVar2, "candidateProviders(...)");
                    ArrayList arrayList = new ArrayList(obr.aC(lgqVar2));
                    for (bon bonVar : lgqVar2) {
                        arrayList.add(ogl.r(okhVar, new byg(this, bocVar, borVar, bonVar, null)));
                    }
                    byfVar.c = 1;
                    obj = ogl.u(arrayList, byfVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                List list = (List) obj;
                ((lpe) a.f()).v("%s", obr.aE(list, "\n", null, null, 0, null, bye.c, 30));
                return list;
            }
        }
        byfVar = new byf(this, oeiVar);
        Object obj2 = byfVar.a;
        oeq oeqVar2 = oeq.a;
        i = byfVar.c;
        if (i == 0) {
        }
        List list2 = (List) obj2;
        ((lpe) a.f()).v("%s", obr.aE(list2, "\n", null, null, 0, null, bye.c, 30));
        return list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a2  */
    /* JADX WARN: Type inference failed for: r0v11, types: [oei, oey] */
    /* JADX WARN: Type inference failed for: r3v6, types: [oei, oey] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(boc bocVar, bor borVar, bon bonVar, oei oeiVar) {
        byh byhVar;
        int i;
        long elapsedRealtime;
        bor borVar2;
        bol bolVar;
        byl bylVar = this;
        bon bonVar2 = bonVar;
        if (oeiVar instanceof byh) {
            byhVar = (byh) oeiVar;
            int i2 = byhVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byhVar.e = i2 - Integer.MIN_VALUE;
                Object obj = byhVar.c;
                oeq oeqVar = oeq.a;
                i = byhVar.e;
                if (i == 0) {
                    if (i == 1) {
                        long j = byhVar.b;
                        Object obj2 = byhVar.a;
                        borVar2 = byhVar.g;
                        byl bylVar2 = byhVar.f;
                        try {
                            obr.k(obj);
                            elapsedRealtime = j;
                            bylVar = bylVar2;
                            bonVar2 = obj2;
                        } catch (Exception e) {
                            e = e;
                            elapsedRealtime = j;
                            bylVar = bylVar2;
                            bonVar2 = obj2;
                            if (e instanceof omi) {
                                bonVar2.f();
                            }
                            ((lpe) ((lpe) a.h()).i(e)).v("CandidateProvider %s failed.", bonVar2.c().name());
                            bolVar = bol.d;
                            bol bolVar2 = bolVar;
                            hnd hndVar = bylVar.i;
                            byc bycVar = new byc(bonVar2.c(), bonVar2.d(), bonVar2.a(), bolVar2, SystemClock.elapsedRealtime() - elapsedRealtime);
                            gax gaxVar = bycVar.a;
                            bol bolVar3 = bycVar.d;
                            ogo.e(gaxVar, "candidateProviderType");
                            ogo.e(bolVar3, "evaluations");
                            int size = bolVar3.f().size();
                            int size2 = bolVar3.c().size();
                            lph lphVar = bot.a;
                            String format = String.format(null, "cp=[%d-%d/%d][%s]", Arrays.copyOf(new Object[]{Integer.valueOf(gaxVar.D), Integer.valueOf(size2), Integer.valueOf(size), ogy.d(bolVar3.b(), "")}, 4));
                            ogo.d(format, "format(...)");
                            if (borVar2.d == null) {
                            }
                            borVar2.d.h(format);
                            return bycVar;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        long j2 = ((bvh) bylVar.d.f()).b;
                        byi byiVar = new byi(bonVar2, bocVar, null);
                        byhVar.f = bylVar;
                        borVar2 = borVar;
                        try {
                            byhVar.g = borVar2;
                            byhVar.a = bonVar2;
                            byhVar.b = elapsedRealtime;
                            byhVar.e = 1;
                            long d = okl.d(j2);
                            if (d > 0) {
                                TimeoutCoroutine timeoutCoroutine = new TimeoutCoroutine(d, byhVar);
                                okl.j(timeoutCoroutine, true, new okw(okl.f(timeoutCoroutine.e.e()).g(timeoutCoroutine.b, timeoutCoroutine, ((oje) timeoutCoroutine).a)));
                                ogy.c(byiVar, 2);
                                obj = byiVar.a(timeoutCoroutine, timeoutCoroutine);
                                oeq oeqVar2 = oeq.a;
                                if (obj == oeqVar2) {
                                    obj = oeqVar2;
                                } else {
                                    Object C = timeoutCoroutine.C(obj);
                                    if (C == olu.b) {
                                        obj = oeq.a;
                                    } else if (C instanceof ojv) {
                                        Throwable th = ((ojv) C).b;
                                        if ((th instanceof omi) && ((omi) th).a == timeoutCoroutine) {
                                            if (obj instanceof ojv) {
                                                Throwable th2 = ((ojv) obj).b;
                                                ?? r3 = timeoutCoroutine.e;
                                                if (okk.b && (r3 instanceof oey)) {
                                                    throw orq.a(th2, r3);
                                                }
                                                throw th2;
                                            }
                                        }
                                        ?? r0 = timeoutCoroutine.e;
                                        if (okk.b && (r0 instanceof oey)) {
                                            throw orq.a(th, r0);
                                        }
                                        throw th;
                                    } else {
                                        obj = olu.b(C);
                                    }
                                }
                                if (obj == oeq.a) {
                                    ogl.F(byhVar);
                                }
                                if (obj == oeqVar) {
                                    return oeqVar;
                                }
                            } else {
                                throw new omi("Timed out immediately", null);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            if (e instanceof omi) {
                            }
                            ((lpe) ((lpe) a.h()).i(e)).v("CandidateProvider %s failed.", bonVar2.c().name());
                            bolVar = bol.d;
                            bol bolVar22 = bolVar;
                            hnd hndVar2 = bylVar.i;
                            byc bycVar2 = new byc(bonVar2.c(), bonVar2.d(), bonVar2.a(), bolVar22, SystemClock.elapsedRealtime() - elapsedRealtime);
                            gax gaxVar2 = bycVar2.a;
                            bol bolVar32 = bycVar2.d;
                            ogo.e(gaxVar2, "candidateProviderType");
                            ogo.e(bolVar32, "evaluations");
                            int size3 = bolVar32.f().size();
                            int size22 = bolVar32.c().size();
                            lph lphVar2 = bot.a;
                            String format2 = String.format(null, "cp=[%d-%d/%d][%s]", Arrays.copyOf(new Object[]{Integer.valueOf(gaxVar2.D), Integer.valueOf(size22), Integer.valueOf(size3), ogy.d(bolVar32.b(), "")}, 4));
                            ogo.d(format2, "format(...)");
                            if (borVar2.d == null) {
                            }
                            borVar2.d.h(format2);
                            return bycVar2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        borVar2 = borVar;
                    }
                }
                bolVar = (bol) obj;
                bol bolVar222 = bolVar;
                hnd hndVar22 = bylVar.i;
                byc bycVar22 = new byc(bonVar2.c(), bonVar2.d(), bonVar2.a(), bolVar222, SystemClock.elapsedRealtime() - elapsedRealtime);
                gax gaxVar22 = bycVar22.a;
                bol bolVar322 = bycVar22.d;
                ogo.e(gaxVar22, "candidateProviderType");
                ogo.e(bolVar322, "evaluations");
                int size32 = bolVar322.f().size();
                int size222 = bolVar322.c().size();
                lph lphVar22 = bot.a;
                String format22 = String.format(null, "cp=[%d-%d/%d][%s]", Arrays.copyOf(new Object[]{Integer.valueOf(gaxVar22.D), Integer.valueOf(size222), Integer.valueOf(size32), ogy.d(bolVar322.b(), "")}, 4));
                ogo.d(format22, "format(...)");
                if (borVar2.d == null) {
                    borVar2.d = new lgl();
                }
                borVar2.d.h(format22);
                return bycVar22;
            }
        }
        byhVar = new byh(bylVar, oeiVar);
        Object obj3 = byhVar.c;
        oeq oeqVar3 = oeq.a;
        i = byhVar.e;
        if (i == 0) {
        }
        bolVar = (bol) obj3;
        bol bolVar2222 = bolVar;
        hnd hndVar222 = bylVar.i;
        byc bycVar222 = new byc(bonVar2.c(), bonVar2.d(), bonVar2.a(), bolVar2222, SystemClock.elapsedRealtime() - elapsedRealtime);
        gax gaxVar222 = bycVar222.a;
        bol bolVar3222 = bycVar222.d;
        ogo.e(gaxVar222, "candidateProviderType");
        ogo.e(bolVar3222, "evaluations");
        int size322 = bolVar3222.f().size();
        int size2222 = bolVar3222.c().size();
        lph lphVar222 = bot.a;
        String format222 = String.format(null, "cp=[%d-%d/%d][%s]", Arrays.copyOf(new Object[]{Integer.valueOf(gaxVar222.D), Integer.valueOf(size2222), Integer.valueOf(size322), ogy.d(bolVar3222.b(), "")}, 4));
        ogo.d(format222, "format(...)");
        if (borVar2.d == null) {
        }
        borVar2.d.h(format222);
        return bycVar222;
    }

    public final List g() {
        List a2;
        boe boeVar = this.g;
        if (boeVar != null && (a2 = boeVar.a()) != null) {
            return a2;
        }
        return odc.a;
    }

    public final void h() {
        boe boeVar = this.g;
        int i = this.h;
        if (i > 0 && boeVar != null) {
            this.h = i - 1;
            lhx lhxVar = new lhx();
            lhxVar.i(((bvw) this.e.b()).c.b);
            lhxVar.i((Iterable) Collection.EL.stream(((bvw) this.e.b()).c.c).map(new bya(bye.d, 1)).collect(led.b));
            lhz f = lhxVar.f();
            ogo.d(f, "build(...)");
            if (boeVar.c(f)) {
                this.h = 0;
            }
        }
    }

    public final synchronized void i() {
        lnr listIterator = ((bvw) this.e.b()).b.listIterator();
        ogo.d(listIterator, "iterator(...)");
        while (listIterator.hasNext()) {
            ((bon) listIterator.next()).g(eay.a());
        }
        j();
    }
}
