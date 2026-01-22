package defpackage;

import android.util.Pair;
import j$.util.Collection;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.BiFunction$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: bun  reason: default package */
/* loaded from: classes.dex */
public final class bun implements bon {
    private static final lph a = flb.a;
    private final edg b;
    private final bug c;
    private msf d;
    private final gax e;

    public bun(edg edgVar, bug bugVar) {
        ogo.e(edgVar, "modelReader");
        ogo.e(bugVar, "candidateManager");
        this.b = edgVar;
        this.c = bugVar;
        this.d = msf.MODEL_STATUS_UNKNOWN;
        this.e = gax.VISUAL_CORTEX;
    }

    @Override // defpackage.bon
    public final int a() {
        gaw gawVar = ((bvx) this.b.b()).b;
        if ((gawVar.b & 4) != 0) {
            return gawVar.g;
        }
        return 1;
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.Iterable] */
    @Override // defpackage.bon
    public final bom b() {
        ?? r2 = ((bvx) this.b.b()).e.a;
        ogo.d(r2, "targetComponents(...)");
        return new bom(obr.ax(r2));
    }

    @Override // defpackage.bon
    public final gax c() {
        return this.e;
    }

    @Override // defpackage.bon
    public final /* synthetic */ gbj d() {
        return gbj.SUPPORT_ALL;
    }

    @Override // defpackage.bon
    public final msf e() {
        return this.d;
    }

    @Override // defpackage.bon
    public final void f() {
        this.d = msf.MODEL_STATUS_TIME_OUT;
    }

    @Override // defpackage.bon
    public final void g(eay eayVar) {
        this.c.d(eayVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.Set, java.lang.Object] */
    @Override // defpackage.bon
    public final Object h(boc bocVar) {
        bol w;
        boolean z;
        lhz r;
        int i;
        String str;
        lgq c = this.c.c(bocVar);
        if (c.isEmpty()) {
            this.d = msf.MODEL_STATUS_EMPTY_RESULT;
            bol bolVar = bol.d;
            ogo.d(bolVar, "emptyInstance(...)");
            return bolVar;
        }
        bvx bvxVar = (bvx) this.b.b();
        if (c.isEmpty()) {
            w = bol.d;
        } else if (bvxVar != null) {
            if (bocVar != null) {
                final buq buqVar = new buq(bvxVar, bocVar);
                bop bopVar = bop.a;
                int i2 = bvd.a;
                int i3 = bve.a;
                Function function = new Function() { // from class: buo
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function2) {
                        return Function$CC.$default$andThen(this, function2);
                    }

                    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Collection, java.lang.Object] */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        boa boaVar = (boa) obj;
                        final boq boqVar = boaVar.c;
                        bnz bnzVar = boaVar.b;
                        buq buqVar2 = buq.this;
                        final boq boqVar2 = buqVar2.b.d;
                        final String str2 = bnzVar.b;
                        return (lhz) Collection.EL.stream((lhz) Collection.EL.stream(buqVar2.a.e.e).filter(new Predicate() { // from class: ebd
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
                            public final boolean test(Object obj2) {
                                fhq fhqVar = (fhq) obj2;
                                if (((fhq) fhqVar.b).c(boq.this)) {
                                    if (((fhq) fhqVar.c).c(boqVar2)) {
                                        if (((lhz) fhqVar.a).contains(str2)) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                        }).map(new Function() { // from class: ebf
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo39andThen(Function function2) {
                                if (r1 != 0) {
                                    return Function$CC.$default$andThen(this, function2);
                                }
                                return Function$CC.$default$andThen(this, function2);
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                if (r1 != 0) {
                                    return ((fhq) obj2).d;
                                }
                                gbe b = gbe.b(((gbc) obj2).g);
                                if (b == null) {
                                    return gbe.SCENARIO_UNKNOWN;
                                }
                                return b;
                            }

                            public final /* synthetic */ Function compose(Function function2) {
                                if (r1 != 0) {
                                    return Function$CC.$default$compose(this, function2);
                                }
                                return Function$CC.$default$compose(this, function2);
                            }
                        }).collect(led.b)).filter(new Predicate() { // from class: ebe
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
                            public final boolean test(Object obj2) {
                                if (!((gbc) obj2).h) {
                                    return true;
                                }
                                return false;
                            }
                        }).map(new Function() { // from class: ebf
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo39andThen(Function function2) {
                                if (r1 != 0) {
                                    return Function$CC.$default$andThen(this, function2);
                                }
                                return Function$CC.$default$andThen(this, function2);
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                if (r1 != 0) {
                                    return ((fhq) obj2).d;
                                }
                                gbe b = gbe.b(((gbc) obj2).g);
                                if (b == null) {
                                    return gbe.SCENARIO_UNKNOWN;
                                }
                                return b;
                            }

                            public final /* synthetic */ Function compose(Function function2) {
                                if (r1 != 0) {
                                    return Function$CC.$default$compose(this, function2);
                                }
                                return Function$CC.$default$compose(this, function2);
                            }
                        }).collect(led.b);
                    }

                    public final /* synthetic */ Function compose(Function function2) {
                        return Function$CC.$default$compose(this, function2);
                    }
                };
                BiFunction biFunction = new BiFunction() { // from class: bup
                    public final /* synthetic */ BiFunction andThen(Function function2) {
                        return BiFunction$CC.$default$andThen(this, function2);
                    }

                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        boa boaVar = (boa) obj;
                        if (((lhz) obj2).isEmpty()) {
                            return lgk.a(EnumSet.of(bog.NO_SCENARIO, new bog[0]));
                        }
                        return lmi.a;
                    }
                };
                HashMap hashMap = new HashMap();
                int i4 = ((lmc) c).c;
                for (int i5 = 0; i5 < i4; i5++) {
                    boa boaVar = (boa) c.get(i5);
                    bvf bvfVar = new bvf(boaVar);
                    bvfVar.e = (lhz) function.apply(boaVar);
                    bvfVar.d = (lhz) biFunction.apply(boaVar, bvfVar.e);
                    if (true != ((lhz) bvfVar.d).isEmpty()) {
                        str = "suppressed";
                    } else {
                        str = "recommended";
                    }
                    ((List) Map.EL.computeIfAbsent(hashMap, str, new bvd(1))).add(bvfVar);
                }
                bol bolVar2 = bol.d;
                nqj nqjVar = new nqj(null, null, null, null, null);
                lgq n = lgq.n(Pair.create("recommended", true), Pair.create("suppressed", false));
                int i6 = ((lmc) n).c;
                int i7 = 0;
                int i8 = 1;
                while (i7 < i6) {
                    Pair pair = (Pair) n.get(i7);
                    Iterator it = ((List) Map.EL.getOrDefault(hashMap, pair.first, lmc.a)).iterator();
                    while (true) {
                        i = i7 + 1;
                        if (it.hasNext()) {
                            bvf bvfVar2 = (bvf) it.next();
                            bvfVar2.a = ((Boolean) pair.second).booleanValue();
                            bvfVar2.c = Optional.of(Integer.valueOf(i8));
                            Object obj = bvfVar2.b;
                            Comparator comparator = boh.a;
                            jjy jjyVar = new jjy(null, null);
                            jjyVar.f(bvfVar2.a);
                            jjyVar.e((Optional) bvfVar2.c);
                            jjyVar.h(bvfVar2.d);
                            jjyVar.g(bvfVar2.e);
                            nqjVar.y((boa) obj, jjyVar.c());
                            i8++;
                        }
                    }
                    i7 = i;
                }
                if (bopVar != bop.a) {
                    bol w2 = nqjVar.w();
                    lgq c2 = w2.c();
                    boo booVar = new boo(c2, c2.size(), lmi.a);
                    nqj nqjVar2 = new nqj(null, null, null, null, null);
                    lgq lgqVar = booVar.a;
                    int size = lgqVar.size();
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < size) {
                        boa boaVar2 = (boa) lgqVar.get(i10);
                        boh bohVar = (boh) w2.g(boaVar2).orElse(boh.b);
                        if (i9 <= booVar.b) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            r = bohVar.e;
                        } else {
                            lhz lhzVar = bohVar.e;
                            lhz lhzVar2 = booVar.c;
                            a.x(lhzVar, "set1");
                            r = hie.r(new lmr(lhzVar, lhzVar2));
                        }
                        jjy jjyVar2 = new jjy(null, null);
                        jjyVar2.f(z);
                        jjyVar2.d(i9);
                        jjyVar2.h(r);
                        jjyVar2.g(bohVar.f);
                        nqjVar2.y(boaVar2, jjyVar2.c());
                        i10++;
                        i9++;
                    }
                    bnw bnwVar = (bnw) w2;
                    if (bnwVar.c == null) {
                        synchronized (w2) {
                            if (((bnw) w2).c == null) {
                                ((bnw) w2).c = (lgq) Collection.EL.stream(((bnw) w2).b.entrySet()).sorted(new boj(1)).map(new boi()).collect(led.a);
                                if (((bnw) w2).c == null) {
                                    throw new NullPointerException("allCandidatesSortedByRank() cannot return null");
                                }
                            }
                        }
                    }
                    lgq lgqVar2 = bnwVar.c;
                    int size2 = lgqVar2.size();
                    int i11 = i9;
                    for (int i12 = 0; i12 < size2; i12++) {
                        boa boaVar3 = (boa) lgqVar2.get(i12);
                        boh bohVar2 = (boh) w2.g(boaVar3).orElse(boh.b);
                        if (!bohVar2.c) {
                            jjy jjyVar3 = new jjy(bohVar2);
                            jjyVar3.d(i11);
                            nqjVar2.y(boaVar3, jjyVar3.c());
                            i11++;
                        }
                    }
                    w = nqjVar2.w();
                } else {
                    w = nqjVar.w();
                }
            } else {
                throw new NullPointerException("Null autofillContext");
            }
        } else {
            throw new NullPointerException("Null unpackedModel");
        }
        a.m().x("ScreenCandidateProvider: recommending %d of %d evaluated candidates.", w.c().size(), ((lmh) ((bnw) w).b).c);
        this.d = msf.MODEL_STATUS_SUCCEED;
        ogo.b(w);
        return w;
    }

    @Override // defpackage.bon
    public final /* synthetic */ void i() {
    }
}
