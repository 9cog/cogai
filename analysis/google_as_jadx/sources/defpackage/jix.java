package defpackage;

import j$.time.Duration;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
/* compiled from: PG */
/* renamed from: jix  reason: default package */
/* loaded from: classes.dex */
public final class jix implements jir {
    public static final lob a = lob.m("com/google/android/libraries/search/appflows/GenericAppFlowLogger");
    private static final Random i = new Random();
    private static final man j = mgb.I(msn.a);
    public final Object b = new Object();
    public final nco c;
    public final lhz d;
    public final jjb e;
    public final Executor f;
    public final jis g;
    public final jjf h;

    /* JADX WARN: Type inference failed for: r3v8, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [obt, java.lang.Object] */
    public jix(kzi kziVar, kzi kziVar2, Set set, osh oshVar, kzi kziVar3, nco ncoVar, jjb jjbVar) {
        jjf jjfVar = (jjf) kziVar.c(jjf.a());
        this.h = jjfVar;
        jjg jjgVar = (jjg) kziVar2.c(new jjg());
        this.d = lhz.G(set);
        this.c = ncoVar;
        this.e = jjbVar;
        ((Integer) jjbVar.e.c(0)).intValue();
        this.f = new mbb(jjfVar.b);
        i.nextLong();
        ict ictVar = (ict) oshVar.b.a();
        ictVar.getClass();
        ((hnd) oshVar.e.a()).getClass();
        ((jro) oshVar.c.a()).getClass();
        jja jjaVar = new jja(ictVar, (kzi) ((nee) oshVar.a).a, (kzi) ((nee) oshVar.d).a, jjbVar);
        this.g = jjaVar;
        if (jjbVar.a && kziVar3.e()) {
            ((ico) kziVar3.b()).g(jjbVar.b, jjaVar);
        }
        synchronized (jjaVar.c) {
            kzi.h(this);
        }
    }

    private final synchronized man b(final jjn jjnVar) {
        final long a2;
        a2 = hqu.a();
        jjnVar.a().booleanValue();
        return knj.D(j, new lzc() { // from class: jiv
            /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.Object, jjk] */
            @Override // defpackage.lzc
            public final man a(Object obj) {
                jje jjeVar;
                mns mnsVar;
                lgy lgyVar;
                lhz lhzVar;
                jix jixVar;
                HashSet hashSet;
                Object obj2;
                Object obj3;
                ?? r11;
                lgh lghVar;
                Iterable lmyVar;
                bjn bjnVar;
                msn msnVar = (msn) obj;
                jjs b = jjnVar.b();
                if (!msnVar.equals(msn.a)) {
                    mns mnsVar2 = b.g;
                    mnx mnxVar = msp.b;
                    bjk bjkVar = ((bjj) mnsVar2.b).e;
                    if (bjkVar == null) {
                        bjkVar = bjk.a;
                    }
                    mnu mnuVar = (mnu) bjkVar.toBuilder();
                    mnuVar.as(mnxVar, msnVar);
                    if (!mnsVar2.b.isMutable()) {
                        mnsVar2.o();
                    }
                    bjj bjjVar = (bjj) mnsVar2.b;
                    bjk bjkVar2 = (bjk) mnuVar.m();
                    bjkVar2.getClass();
                    bjjVar.e = bjkVar2;
                    bjjVar.b |= 4;
                }
                long j2 = a2;
                if (b.f.e() && ((Duration) b.f.c(Duration.ZERO)).toNanos() > j2) {
                    b.f = kzi.h(Duration.ofNanos(j2));
                }
                AtomicLong atomicLong = jjp.a;
                jjo jjoVar = new jjo(null);
                jjoVar.a = jjp.a.getAndIncrement();
                jjoVar.h = (byte) (jjoVar.h | 1);
                jjoVar.f = lmh.a;
                jjoVar.a(lmi.a);
                mns createBuilder = bjj.a.createBuilder((bjj) b.g.m());
                lgu lguVar = new lgu();
                for (Map.Entry entry : b.b.entrySet()) {
                    lguVar.h((String) entry.getKey(), lhz.G((Collection) entry.getValue()));
                }
                jjoVar.f = lguVar.d();
                jjoVar.e = b.a;
                jjoVar.a(b.c);
                mns createBuilder2 = bjn.a.createBuilder();
                mns createBuilder3 = bjl.a.createBuilder();
                int a3 = b.a.a();
                if (!createBuilder3.b.isMutable()) {
                    createBuilder3.o();
                }
                bjl bjlVar = (bjl) createBuilder3.b;
                bjlVar.b |= 2;
                bjlVar.c = a3;
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                bjn bjnVar2 = (bjn) createBuilder2.b;
                bjl bjlVar2 = (bjl) createBuilder3.m();
                bjlVar2.getClass();
                bjnVar2.d = bjlVar2;
                bjnVar2.b |= 8;
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                bjn bjnVar3 = (bjn) createBuilder2.b;
                bjnVar3.c = 1;
                bjnVar3.b |= 1;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                bjj bjjVar2 = (bjj) createBuilder.b;
                bjn bjnVar4 = (bjn) createBuilder2.m();
                bjnVar4.getClass();
                bjjVar2.c = bjnVar4;
                bjjVar2.b |= 1;
                if (b.d.e()) {
                    mns createBuilder4 = mxh.a.createBuilder();
                    int intValue = ((Integer) b.d.b()).intValue();
                    if (!createBuilder4.b.isMutable()) {
                        createBuilder4.o();
                    }
                    mxh mxhVar = (mxh) createBuilder4.b;
                    mxhVar.b |= 1;
                    mxhVar.c = intValue;
                    mnu mnuVar2 = (mnu) mxi.a.createBuilder();
                    if (!mnuVar2.b.isMutable()) {
                        mnuVar2.o();
                    }
                    mxi mxiVar = (mxi) mnuVar2.b;
                    mxh mxhVar2 = (mxh) createBuilder4.m();
                    mxhVar2.getClass();
                    mxiVar.d = mxhVar2;
                    mxiVar.b |= 2;
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    bjj bjjVar3 = (bjj) createBuilder.b;
                    mxi mxiVar2 = (mxi) mnuVar2.m();
                    mxiVar2.getClass();
                    bjjVar3.d = mxiVar2;
                    bjjVar3.b |= 2;
                }
                jjoVar.h = (byte) (jjoVar.h | 2);
                if (b.f.e()) {
                    jjoVar.c = kzi.h(b.f.b());
                    mnu mnuVar3 = (mnu) mxi.a.createBuilder();
                    mqg c = mrc.c(((Duration) b.f.b()).toNanos());
                    if (!mnuVar3.b.isMutable()) {
                        mnuVar3.o();
                    }
                    mxi mxiVar3 = (mxi) mnuVar3.b;
                    c.getClass();
                    mxiVar3.c = c;
                    mxiVar3.b |= 1;
                    createBuilder.s((mxi) mnuVar3.m());
                }
                jjoVar.i = createBuilder;
                kzi kziVar = b.e;
                if (kziVar != null) {
                    jjoVar.b = kziVar;
                    if (jjoVar.h == 3 && (jjeVar = jjoVar.e) != null && (mnsVar = jjoVar.i) != null && (lgyVar = jjoVar.f) != null && (lhzVar = jjoVar.g) != null) {
                        jjp jjpVar = new jjp(jjoVar.a, jjoVar.b, jjoVar.c, jjoVar.d, jjeVar, mnsVar, lgyVar, lhzVar);
                        if (!jjpVar.c.e()) {
                            mns mnsVar3 = jjpVar.h;
                            mnu mnuVar4 = (mnu) mxi.a.createBuilder();
                            mqg c2 = mrc.c(j2);
                            if (!mnuVar4.b.isMutable()) {
                                mnuVar4.o();
                            }
                            mxi mxiVar4 = (mxi) mnuVar4.b;
                            c2.getClass();
                            mxiVar4.c = c2;
                            mxiVar4.b |= 1;
                            mnsVar3.s((mxi) mnuVar4.m());
                        }
                        jix jixVar2 = jix.this;
                        HashSet hashSet2 = new HashSet();
                        synchronized (jixVar2.b) {
                            lnq it = jixVar2.e.d.iterator();
                            while (it.hasNext()) {
                                ((jjm) it.next()).a();
                            }
                            lnq it2 = jixVar2.d.iterator();
                            while (it2.hasNext()) {
                                ((jjl) it2.next()).a();
                            }
                        }
                        jis jisVar = jixVar2.g;
                        jja jjaVar = (jja) jisVar;
                        kzi a4 = jjaVar.e.a(jjpVar);
                        if (a4.e()) {
                            Object b2 = a4.b();
                            lgl lglVar = new lgl();
                            jjy jjyVar = new jjy();
                            int i2 = lgq.d;
                            jjyVar.a(lmc.a);
                            jjyVar.a = false;
                            jjyVar.b = (byte) 1;
                            jjyVar.b(lmi.a);
                            mns createBuilder5 = osl.a.createBuilder();
                            jjv jjvVar = (jjv) b2;
                            jja.a(jjvVar);
                            int i3 = jja.a(jjvVar).a;
                            if (i3 != 1) {
                                mns createBuilder6 = osk.a.createBuilder();
                                int i4 = jjaVar.d;
                                if (!createBuilder6.b.isMutable()) {
                                    createBuilder6.o();
                                }
                                mnz mnzVar = createBuilder6.b;
                                osk oskVar = (osk) mnzVar;
                                oskVar.b |= 1;
                                oskVar.c = i4;
                                if (!mnzVar.isMutable()) {
                                    createBuilder6.o();
                                }
                                osk oskVar2 = (osk) createBuilder6.b;
                                oskVar2.d = i3 - 1;
                                oskVar2.b |= 2;
                                if (!createBuilder5.b.isMutable()) {
                                    createBuilder5.o();
                                }
                                osl oslVar = (osl) createBuilder5.b;
                                osk oskVar3 = (osk) createBuilder6.m();
                                oskVar3.getClass();
                                oslVar.j = oskVar3;
                                oslVar.b |= 64;
                            } else {
                                if (!createBuilder5.b.isMutable()) {
                                    createBuilder5.o();
                                }
                                osl oslVar2 = (osl) createBuilder5.b;
                                oslVar2.b |= 4;
                                oslVar2.f = 1673;
                            }
                            lgq lgqVar = jjvVar.a;
                            HashSet hashSet3 = new HashSet();
                            HashMap hashMap = new HashMap();
                            int size = lgqVar.size();
                            int i5 = 0;
                            while (i5 < size) {
                                jjp jjpVar2 = (jjp) lgqVar.get(i5);
                                kzi kziVar2 = jjpVar2.b;
                                jjpVar2.a();
                                int i6 = size;
                                mns createBuilder7 = bjj.a.createBuilder((bjj) jjpVar2.h.m());
                                mns createBuilder8 = bjl.a.createBuilder();
                                HashSet hashSet4 = hashSet2;
                                int a5 = jjpVar2.a().a();
                                jix jixVar3 = jixVar2;
                                if (a5 != 1 && i3 != a5) {
                                    if (!createBuilder8.b.isMutable()) {
                                        createBuilder8.o();
                                    }
                                    bjl bjlVar3 = (bjl) createBuilder8.b;
                                    bjlVar3.d = a5 - 1;
                                    bjlVar3.b |= 4;
                                }
                                lnq it3 = jjpVar2.f.keySet().iterator();
                                while (it3.hasNext()) {
                                    String str = (String) it3.next();
                                    lnq lnqVar = it3;
                                    Set set = (Set) jjpVar2.f.get(str);
                                    if (set != null) {
                                        Iterator it4 = set.iterator();
                                        while (it4.hasNext()) {
                                            Iterator it5 = it4;
                                            int i7 = i3;
                                            jiz jizVar = new jiz(str, (String) it4.next());
                                            if (!hashMap.containsKey(jizVar)) {
                                                hashMap.put(jizVar, Integer.valueOf(hashMap.size() + 1));
                                            }
                                            int intValue2 = ((Integer) hashMap.get(jizVar)).intValue();
                                            if (!createBuilder8.b.isMutable()) {
                                                createBuilder8.o();
                                            }
                                            bjl bjlVar4 = (bjl) createBuilder8.b;
                                            String str2 = str;
                                            mof mofVar = bjlVar4.e;
                                            if (!mofVar.c()) {
                                                bjlVar4.e = mnz.mutableCopy(mofVar);
                                            }
                                            bjlVar4.e.g(intValue2);
                                            i3 = i7;
                                            it4 = it5;
                                            str = str2;
                                        }
                                    }
                                    it3 = lnqVar;
                                }
                                int i8 = i3;
                                int i9 = ((bjl) createBuilder8.b).b;
                                if ((i9 & 1) != 0 || (i9 & 4) != 0 || !jjpVar2.f.isEmpty()) {
                                    mns createBuilder9 = bjn.a.createBuilder();
                                    if (!createBuilder9.b.isMutable()) {
                                        createBuilder9.o();
                                    }
                                    bjn bjnVar5 = (bjn) createBuilder9.b;
                                    bjl bjlVar5 = (bjl) createBuilder8.m();
                                    bjlVar5.getClass();
                                    bjnVar5.d = bjlVar5;
                                    bjnVar5.b |= 8;
                                    bjn bjnVar6 = (bjn) createBuilder9.n();
                                    if (!createBuilder7.b.isMutable()) {
                                        createBuilder7.o();
                                    }
                                    bjj bjjVar4 = (bjj) createBuilder7.b;
                                    bjnVar6.getClass();
                                    bjn bjnVar7 = bjjVar4.c;
                                    if (bjnVar7 != null && bjnVar7 != (bjnVar = bjn.a)) {
                                        mns createBuilder10 = bjnVar.createBuilder(bjnVar7);
                                        createBuilder10.q(bjnVar6);
                                        bjjVar4.c = (bjn) createBuilder10.n();
                                    } else {
                                        bjjVar4.c = bjnVar6;
                                    }
                                    bjjVar4.b |= 1;
                                }
                                kzi kziVar3 = jjpVar2.d;
                                bjj bjjVar5 = (bjj) createBuilder7.m();
                                if (!createBuilder5.b.isMutable()) {
                                    createBuilder5.o();
                                }
                                osl oslVar3 = (osl) createBuilder5.b;
                                bjjVar5.getClass();
                                moo mooVar = oslVar3.d;
                                if (!mooVar.c()) {
                                    oslVar3.d = mnz.mutableCopy(mooVar);
                                }
                                oslVar3.d.add(bjjVar5);
                                hashSet3.addAll(jjpVar2.g);
                                i5++;
                                size = i6;
                                jixVar2 = jixVar3;
                                hashSet2 = hashSet4;
                                i3 = i8;
                            }
                            jixVar = jixVar2;
                            hashSet = hashSet2;
                            int i10 = jjvVar.b;
                            if (!createBuilder5.b.isMutable()) {
                                createBuilder5.o();
                            }
                            osl oslVar4 = (osl) createBuilder5.b;
                            int i11 = i10 - 1;
                            if (i10 != 0) {
                                oslVar4.c = i11;
                                oslVar4.b |= 1;
                                jjp jjpVar3 = (jjp) lgqVar.get(0);
                                jjp jjpVar4 = (jjp) hgz.v(lgqVar);
                                jjk b3 = jjpVar4.b();
                                jjd jjdVar = (jjd) b3;
                                int i12 = jjdVar.s;
                                if (jjvVar.b != 3) {
                                    bjj bjjVar6 = (bjj) jjpVar3.h.m();
                                    if (!createBuilder5.b.isMutable()) {
                                        createBuilder5.o();
                                    }
                                    osl oslVar5 = (osl) createBuilder5.b;
                                    bjjVar6.getClass();
                                    oslVar5.g = bjjVar6;
                                    oslVar5.b |= 8;
                                }
                                if (jjvVar.b != 4) {
                                    bjj bjjVar7 = (bjj) jjpVar4.h.m();
                                    if (!createBuilder5.b.isMutable()) {
                                        createBuilder5.o();
                                    }
                                    mnz mnzVar2 = createBuilder5.b;
                                    osl oslVar6 = (osl) mnzVar2;
                                    bjjVar7.getClass();
                                    oslVar6.h = bjjVar7;
                                    oslVar6.b |= 16;
                                    int i13 = jjdVar.s;
                                    if (!mnzVar2.isMutable()) {
                                        createBuilder5.o();
                                    }
                                    osl oslVar7 = (osl) createBuilder5.b;
                                    oslVar7.b |= 2;
                                    oslVar7.e = i13;
                                } else if (!jjpVar3.d()) {
                                    b3 = jjpVar3.b();
                                    int i14 = ((jjd) b3).s;
                                    if (!createBuilder5.b.isMutable()) {
                                        createBuilder5.o();
                                    }
                                    osl oslVar8 = (osl) createBuilder5.b;
                                    oslVar8.b |= 2;
                                    oslVar8.e = i14;
                                } else {
                                    if (!createBuilder5.b.isMutable()) {
                                        createBuilder5.o();
                                    }
                                    osl oslVar9 = (osl) createBuilder5.b;
                                    oslVar9.b |= 2;
                                    oslVar9.e = 1;
                                }
                                if (b3 != null) {
                                    jjyVar.e = b3;
                                    int i15 = jjvVar.b;
                                    if (i15 != 3 && i15 != 4) {
                                        mxi mxiVar5 = ((bjj) jjpVar3.h.b).d;
                                        if (mxiVar5 == null) {
                                            mxiVar5 = mxi.a;
                                        }
                                        mqg mqgVar = mxiVar5.c;
                                        if (mqgVar == null) {
                                            mqgVar = mqg.a;
                                        }
                                        mxi mxiVar6 = ((bjj) jjpVar4.h.b).d;
                                        if (mxiVar6 == null) {
                                            mxiVar6 = mxi.a;
                                        }
                                        mqg mqgVar2 = mxiVar6.c;
                                        if (mqgVar2 == null) {
                                            mqgVar2 = mqg.a;
                                        }
                                        mrc.e(mqgVar);
                                        mrc.e(mqgVar2);
                                        long ai = mgb.ai(mqgVar2.b, mqgVar.b);
                                        int i16 = mqgVar2.c;
                                        int i17 = mqgVar.c;
                                        long j3 = i16 - i17;
                                        int i18 = (int) j3;
                                        if (j3 == i18) {
                                            mnj b4 = mra.b(ai, i18);
                                            if (!createBuilder5.b.isMutable()) {
                                                createBuilder5.o();
                                            }
                                            osl oslVar10 = (osl) createBuilder5.b;
                                            b4.getClass();
                                            oslVar10.i = b4;
                                            oslVar10.b |= 32;
                                        } else {
                                            throw new ArithmeticException("overflow: checkedSubtract(" + i16 + ", " + i17 + ")");
                                        }
                                    }
                                    osl oslVar11 = (osl) createBuilder5.m();
                                    if (oslVar11 != null) {
                                        jjyVar.c = oslVar11;
                                        jjyVar.b(hashSet3);
                                        jjyVar.a(lglVar.f());
                                        if (jjyVar.b == 1 && (obj2 = jjyVar.c) != null && (obj3 = jjyVar.d) != null && (r11 = jjyVar.e) != 0 && (lghVar = jjyVar.f) != null) {
                                            jjz jjzVar = new jjz((osl) obj2, (lhz) obj3, r11, false, (lgq) lghVar);
                                            kzi.h(obj2);
                                            hgz.an(true, "AppFlow not set.");
                                            synchronized (jjaVar.b) {
                                                long a6 = hqu.a();
                                                ((jja) jisVar).b.addLast(new jiy(new jjt(jjzVar.a, kzi.h(Long.valueOf(hnd.K().toEpochMilli())), false), a6));
                                                if (((jja) jisVar).b.size() > 10) {
                                                    while (true) {
                                                        if (((jja) jisVar).b.size() <= 30 && (((jja) jisVar).b.size() <= 10 || a6 <= ((jiy) ((jja) jisVar).b.getFirst()).a + jja.a)) {
                                                            break;
                                                        }
                                                        ((jja) jisVar).b.removeFirst();
                                                    }
                                                }
                                            }
                                            lmyVar = new lmy(jjzVar);
                                        } else {
                                            StringBuilder sb = new StringBuilder();
                                            if (jjyVar.c == null) {
                                                sb.append(" appFlow");
                                            }
                                            if (jjyVar.d == null) {
                                                sb.append(" testCodes");
                                            }
                                            if (jjyVar.e == null) {
                                                sb.append(" appFlowType");
                                            }
                                            if (jjyVar.b == 0) {
                                                sb.append(" sampledOut");
                                            }
                                            if (jjyVar.f == null) {
                                                sb.append(" globalMetadata");
                                            }
                                            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                        }
                                    } else {
                                        throw new NullPointerException("Null appFlow");
                                    }
                                } else {
                                    throw new NullPointerException("Null appFlowType");
                                }
                            } else {
                                throw null;
                            }
                        } else {
                            lmyVar = lmi.a;
                            jixVar = jixVar2;
                            hashSet = hashSet2;
                        }
                        lnq it6 = lmyVar.iterator();
                        while (it6.hasNext()) {
                            final jjz jjzVar2 = (jjz) it6.next();
                            boolean z = jjzVar2.b;
                            osl oslVar12 = jjzVar2.a;
                            final jix jixVar4 = jixVar;
                            synchronized (jixVar4.b) {
                                lnq it7 = jixVar4.e.d.iterator();
                                while (it7.hasNext()) {
                                    ((jjm) it7.next()).b();
                                }
                                lnq it8 = jixVar4.d.iterator();
                                while (it8.hasNext()) {
                                    ((jjl) it8.next()).b();
                                }
                            }
                            hashSet.add(knj.B(new lzb() { // from class: jiu
                                @Override // defpackage.lzb
                                public final man a() {
                                    ((lnz) ((lnz) juv.a.f()).j("com/google/android/libraries/speech/transcription/recognition/logging/genericappflow/FakeAppFlowTransport", "send", 28, "FakeAppFlowTransport.java")).G("(%s) Generic AppFlow event: %s", ((juv) jix.this.c.a()).b.a, jjzVar2.a);
                                    return mai.a;
                                }
                            }, jixVar4.f));
                            jixVar = jixVar4;
                        }
                        return knj.K(hashSet).m(new Callable() { // from class: jit
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                lob lobVar = jix.a;
                                return null;
                            }
                        }, jixVar.h.b);
                    }
                    StringBuilder sb2 = new StringBuilder();
                    if ((jjoVar.h & 1) == 0) {
                        sb2.append(" sequenceNo");
                    }
                    if ((jjoVar.h & 2) == 0) {
                        sb2.append(" traceMarkerRequested");
                    }
                    if (jjoVar.e == null) {
                        sb2.append(" event");
                    }
                    if (jjoVar.i == null) {
                        sb2.append(" appEventBuilder");
                    }
                    if (jjoVar.f == null) {
                        sb2.append(" tags");
                    }
                    if (jjoVar.g == null) {
                        sb2.append(" testCodes");
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                }
                throw new NullPointerException("Null globalMetadata");
            }
        }, this.f);
    }

    @Override // defpackage.jir
    public final void a(jjn jjnVar) {
        knj.E(b(jjnVar), new jiw(), lzj.a);
    }

    public final String toString() {
        return "Generic AppFlows Logger: ".concat(String.valueOf(this.e.b));
    }
}
