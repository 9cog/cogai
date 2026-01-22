package defpackage;

import android.text.TextUtils;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: gyl  reason: default package */
/* loaded from: classes.dex */
final class gyl {
    public static final lph a = flh.a;
    private static final ggp b = new ggp(new gyk(), (byte[]) null);

    public static double a(gvs gvsVar) {
        return ((Double) gvsVar.c().map(new gye()).orElse(Double.valueOf(0.3d))).doubleValue();
    }

    public static int b(gvs gvsVar, gvs gvsVar2, boolean z) {
        if (gvsVar.d.b.isPresent() && gvsVar2.d.b.isPresent()) {
            int a2 = (int) (((hdg) gvsVar.d.b.get()).a() - ((hdg) gvsVar2.d.b.get()).a());
            if (z) {
                a2 = -a2;
            }
            if (Math.abs(a2) >= 3) {
                return a2;
            }
        }
        return c(gvsVar, gvsVar2);
    }

    public static int c(gvs gvsVar, gvs gvsVar2) {
        if (gvsVar.c().isPresent() && gvsVar2.c().isPresent()) {
            return Float.compare(((Float) gvsVar.c().get()).floatValue(), ((Float) gvsVar2.c().get()).floatValue());
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static lgq d(List list, List list2, List list3) {
        List f;
        Collection f2;
        ggp ggpVar = b;
        lgq i = ggpVar.i(list, list3, lmc.a);
        if (i.isEmpty()) {
            f = lmc.a;
        } else {
            f = f(i, true, let.v(i.size() - 1));
        }
        lgq i2 = ggpVar.i(f, list2, lmc.a);
        if (i2.isEmpty()) {
            f2 = lmc.a;
        } else {
            f2 = f(i2, false, let.v(i2.size() - 1).descendingSet());
        }
        return lgq.j(f2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static lgq e(final lgq lgqVar, lgq lgqVar2, final bqq bqqVar, final boolean z, boolean z2, boolean z3) {
        lgq C;
        int i;
        final lgq lgqVar3 = (lgq) Collection.EL.stream(lgqVar2).filter(new gyh(bqqVar, 0)).filter(new Predicate() { // from class: gyj
            public final /* synthetic */ Predicate and(Predicate predicate) {
                if (r4 != 0) {
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                if (r4 != 0) {
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                if (r4 != 0) {
                    return Predicate$CC.$default$or(this, predicate);
                }
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                if (r4 != 0) {
                    final boolean z4 = z;
                    lgq lgqVar4 = lgqVar;
                    final gvs gvsVar = (gvs) obj;
                    lph lphVar = gyl.a;
                    Optional findAny = Collection.EL.stream(lgqVar4).filter(new Predicate() { // from class: gyd
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            if (r3 != 0) {
                                return Predicate$CC.$default$and(this, predicate);
                            }
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        public final /* synthetic */ Predicate negate() {
                            if (r3 != 0) {
                                return Predicate$CC.$default$negate(this);
                            }
                            return Predicate$CC.$default$negate(this);
                        }

                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            if (r3 != 0) {
                                return Predicate$CC.$default$or(this, predicate);
                            }
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj2) {
                            if (r3 != 0) {
                                gvs gvsVar2 = (gvs) obj2;
                                lph lphVar2 = gyl.a;
                                gvs gvsVar3 = gvsVar;
                                if (gvsVar3.e(gvsVar2) && !gvsVar3.f(gvsVar2, z4)) {
                                    return true;
                                }
                                return false;
                            }
                            lph lphVar3 = gyl.a;
                            boolean z5 = z4;
                            return gvsVar.g((gvs) obj2, z5);
                        }
                    }).findAny();
                    if (findAny.isPresent()) {
                        gvs gvsVar2 = (gvs) findAny.get();
                        if (gvs.h(gvsVar2) && !TextUtils.isEmpty(gvsVar2.d.c)) {
                            bqq bqqVar2 = bqqVar;
                            ((lpe) gyl.a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageOrderUtils", "isExistingTurnReplacedAndMarkReplacementAsNew", 220, "MessageOrderUtils.java")).v("[MessageOrderUtils] This messageTurn is replacing an existingTurn %s", ((gvs) findAny.get()).j());
                            gzk gzkVar = (gzk) bqqVar2.f((hdg) ((gvs) findAny.get()).d.b.get(), gzk.a);
                            if (gzkVar != null) {
                                bqqVar2.g((hdg) ((gvs) findAny.get()).d.b.get(), gzk.a, new gzk(gzkVar.b, true));
                            }
                        }
                    }
                    return findAny.isEmpty();
                }
                final gvs gvsVar3 = (gvs) obj;
                lph lphVar2 = gyl.a;
                if (!gvs.h(gvsVar3)) {
                    ((lpe) gyl.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageOrderUtils", "isTrulyNewTurn", 244, "MessageOrderUtils.java")).v("[MessageOrderUtils] Text missing for %s", gvsVar3);
                } else {
                    gzk gzkVar2 = (gzk) bqqVar.f((hdg) gvsVar3.d.b.get(), gzk.a);
                    if (gzkVar2 != null && gzkVar2.c) {
                        final boolean z5 = z;
                        if (!Collection.EL.stream(lgqVar).anyMatch(new Predicate() { // from class: gyd
                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                if (r3 != 0) {
                                    return Predicate$CC.$default$and(this, predicate);
                                }
                                return Predicate$CC.$default$and(this, predicate);
                            }

                            public final /* synthetic */ Predicate negate() {
                                if (r3 != 0) {
                                    return Predicate$CC.$default$negate(this);
                                }
                                return Predicate$CC.$default$negate(this);
                            }

                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                if (r3 != 0) {
                                    return Predicate$CC.$default$or(this, predicate);
                                }
                                return Predicate$CC.$default$or(this, predicate);
                            }

                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj2) {
                                if (r3 != 0) {
                                    gvs gvsVar22 = (gvs) obj2;
                                    lph lphVar22 = gyl.a;
                                    gvs gvsVar32 = gvsVar3;
                                    if (gvsVar32.e(gvsVar22) && !gvsVar32.f(gvsVar22, z5)) {
                                        return true;
                                    }
                                    return false;
                                }
                                lph lphVar3 = gyl.a;
                                boolean z52 = z5;
                                return gvsVar3.g((gvs) obj2, z52);
                            }
                        })) {
                            return true;
                        }
                        ((lpe) gyl.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageOrderUtils", "isTrulyNewTurn", 259, "MessageOrderUtils.java")).v("[MessageOrderUtils] currentTurn exactly matches an existingTurn: %s", gvsVar3.d.c);
                    } else {
                        ((lpe) gyl.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageOrderUtils", "isTrulyNewTurn", 251, "MessageOrderUtils.java")).s("[MessageOrderUtils] Node not new");
                    }
                }
                return false;
            }
        }).map(new Function() { // from class: gyi
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                gvs gvsVar = (gvs) obj;
                lph lphVar = gyl.a;
                return (gvs) Collection.EL.stream(lgq.this).filter(new gyh(gvsVar, 1)).findAny().orElse(gvsVar);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(led.a);
        lgq lgqVar4 = (lgq) Collection.EL.stream(lgqVar).filter(new Predicate() { // from class: gyj
            public final /* synthetic */ Predicate and(Predicate predicate) {
                if (r4 != 0) {
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                if (r4 != 0) {
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                if (r4 != 0) {
                    return Predicate$CC.$default$or(this, predicate);
                }
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                if (r4 != 0) {
                    final boolean z4 = z;
                    lgq lgqVar42 = lgqVar3;
                    final gvs gvsVar = (gvs) obj;
                    lph lphVar = gyl.a;
                    Optional findAny = Collection.EL.stream(lgqVar42).filter(new Predicate() { // from class: gyd
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            if (r3 != 0) {
                                return Predicate$CC.$default$and(this, predicate);
                            }
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        public final /* synthetic */ Predicate negate() {
                            if (r3 != 0) {
                                return Predicate$CC.$default$negate(this);
                            }
                            return Predicate$CC.$default$negate(this);
                        }

                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            if (r3 != 0) {
                                return Predicate$CC.$default$or(this, predicate);
                            }
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj2) {
                            if (r3 != 0) {
                                gvs gvsVar22 = (gvs) obj2;
                                lph lphVar22 = gyl.a;
                                gvs gvsVar32 = gvsVar;
                                if (gvsVar32.e(gvsVar22) && !gvsVar32.f(gvsVar22, z4)) {
                                    return true;
                                }
                                return false;
                            }
                            lph lphVar3 = gyl.a;
                            boolean z52 = z4;
                            return gvsVar.g((gvs) obj2, z52);
                        }
                    }).findAny();
                    if (findAny.isPresent()) {
                        gvs gvsVar2 = (gvs) findAny.get();
                        if (gvs.h(gvsVar2) && !TextUtils.isEmpty(gvsVar2.d.c)) {
                            bqq bqqVar2 = bqqVar;
                            ((lpe) gyl.a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageOrderUtils", "isExistingTurnReplacedAndMarkReplacementAsNew", 220, "MessageOrderUtils.java")).v("[MessageOrderUtils] This messageTurn is replacing an existingTurn %s", ((gvs) findAny.get()).j());
                            gzk gzkVar = (gzk) bqqVar2.f((hdg) ((gvs) findAny.get()).d.b.get(), gzk.a);
                            if (gzkVar != null) {
                                bqqVar2.g((hdg) ((gvs) findAny.get()).d.b.get(), gzk.a, new gzk(gzkVar.b, true));
                            }
                        }
                    }
                    return findAny.isEmpty();
                }
                final gvs gvsVar3 = (gvs) obj;
                lph lphVar2 = gyl.a;
                if (!gvs.h(gvsVar3)) {
                    ((lpe) gyl.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageOrderUtils", "isTrulyNewTurn", 244, "MessageOrderUtils.java")).v("[MessageOrderUtils] Text missing for %s", gvsVar3);
                } else {
                    gzk gzkVar2 = (gzk) bqqVar.f((hdg) gvsVar3.d.b.get(), gzk.a);
                    if (gzkVar2 != null && gzkVar2.c) {
                        final boolean z5 = z;
                        if (!Collection.EL.stream(lgqVar3).anyMatch(new Predicate() { // from class: gyd
                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                if (r3 != 0) {
                                    return Predicate$CC.$default$and(this, predicate);
                                }
                                return Predicate$CC.$default$and(this, predicate);
                            }

                            public final /* synthetic */ Predicate negate() {
                                if (r3 != 0) {
                                    return Predicate$CC.$default$negate(this);
                                }
                                return Predicate$CC.$default$negate(this);
                            }

                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                if (r3 != 0) {
                                    return Predicate$CC.$default$or(this, predicate);
                                }
                                return Predicate$CC.$default$or(this, predicate);
                            }

                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj2) {
                                if (r3 != 0) {
                                    gvs gvsVar22 = (gvs) obj2;
                                    lph lphVar22 = gyl.a;
                                    gvs gvsVar32 = gvsVar3;
                                    if (gvsVar32.e(gvsVar22) && !gvsVar32.f(gvsVar22, z5)) {
                                        return true;
                                    }
                                    return false;
                                }
                                lph lphVar3 = gyl.a;
                                boolean z52 = z5;
                                return gvsVar3.g((gvs) obj2, z52);
                            }
                        })) {
                            return true;
                        }
                        ((lpe) gyl.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageOrderUtils", "isTrulyNewTurn", 259, "MessageOrderUtils.java")).v("[MessageOrderUtils] currentTurn exactly matches an existingTurn: %s", gvsVar3.d.c);
                    } else {
                        ((lpe) gyl.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageOrderUtils", "isTrulyNewTurn", 251, "MessageOrderUtils.java")).s("[MessageOrderUtils] Node not new");
                    }
                }
                return false;
            }
        }).collect(led.a);
        if (z3) {
            if (a.l().S()) {
                int size = lgqVar4.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageOrderUtils", "getOrderedTurns", 306, "MessageOrderUtils.java")).u("before: %s", ((hdg) ((gvs) lgqVar4.get(i2)).d.b.get()).a());
                }
            }
            C = lgq.C(new gyc(0), lgqVar4);
            if (a.l().S()) {
                int i3 = ((lmc) C).c;
                for (int i4 = 0; i4 < i3; i4++) {
                    ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageOrderUtils", "getOrderedTurns", 313, "MessageOrderUtils.java")).u("after: %s", ((hdg) ((gvs) C.get(i4)).d.b.get()).a());
                }
            }
        } else {
            C = lgq.C(new gyc(2), lgqVar4);
        }
        if (!lgqVar3.isEmpty()) {
            if (!C.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                if (z2 && lgqVar3.size() < 3 && a((gvs) C.get(0)) > a((gvs) hgz.v(lgqVar3))) {
                    arrayList.addAll(lgqVar3);
                    arrayList.addAll(C);
                    return lgq.j(arrayList);
                }
                ArrayList arrayList2 = new ArrayList(Arrays.asList(0));
                int i5 = 1;
                while (true) {
                    i = ((lmc) C).c;
                    if (i5 >= i) {
                        break;
                    }
                    if (((Double) ((gvs) C.get(i5)).d().map(new gye()).orElse(Double.valueOf(0.3d))).doubleValue() - a((gvs) C.get(i5 - 1)) > 0.2d) {
                        arrayList2.add(Integer.valueOf(i5));
                    }
                    i5++;
                }
                arrayList2.add(Integer.valueOf(i));
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageOrderUtils", "getOrderedTurns", 352, "MessageOrderUtils.java")).v("getOrderedTurns partitionPos: %s", arrayList2);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i6 = 1; i6 < arrayList2.size(); i6++) {
                    lgq subList = C.subList(((Integer) arrayList2.get(i6 - 1)).intValue(), ((Integer) arrayList2.get(i6)).intValue());
                    if (a((gvs) subList.get(0)) < 0.3d) {
                        arrayList3.addAll(lgq.C(new gyc(0), subList));
                    } else {
                        arrayList4.addAll(lgq.C(new gyc(3), subList));
                    }
                }
                arrayList.addAll(arrayList3);
                arrayList.addAll(lgqVar3);
                arrayList.addAll(arrayList4);
                return lgq.j(arrayList);
            }
            return lgqVar3;
        }
        return C;
    }

    private static List f(List list, boolean z, lif lifVar) {
        int i;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            i = -1;
            if (i2 < list.size()) {
                if (((gwx) list.get(i2)).a.isPresent()) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            } else if (((gwx) list.get(size)).a.isPresent()) {
                i = size;
                break;
            } else {
                size--;
            }
        }
        lnq it = lifVar.iterator();
        while (it.hasNext()) {
            int intValue = ((Integer) it.next()).intValue();
            gwx gwxVar = (gwx) list.get(intValue);
            if (intValue >= i2 && intValue <= i) {
                if (gwxVar.a.isPresent()) {
                    if (z) {
                        arrayList.add((gvs) gwxVar.a.get());
                    } else {
                        arrayList.add(0, (gvs) gwxVar.a.get());
                    }
                }
            } else if (z) {
                arrayList.add((gvs) gwxVar.b.get());
            } else {
                arrayList.add(0, (gvs) gwxVar.b.get());
            }
        }
        return arrayList;
    }
}
