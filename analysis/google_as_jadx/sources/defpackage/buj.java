package defpackage;

import j$.util.Collection;
import j$.util.Comparator;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: buj  reason: default package */
/* loaded from: classes.dex */
public final class buj implements bug, bod {
    public static final /* synthetic */ int a = 0;
    private static final lph b = flb.a;
    private final edg c;
    private final Deque d = new ArrayDeque();

    public buj(edg edgVar) {
        this.c = edgVar;
    }

    private final synchronized void e() {
        final long epochMilli = hnd.K().toEpochMilli() - Math.min(((bvx) this.c.b()).c, 300000L);
        for (buy buyVar : this.d) {
            if (buyVar.d <= epochMilli) {
                buyVar.c.clear();
            } else {
                Collection.EL.removeIf(buyVar.c.entrySet(), new Predicate() { // from class: buw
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
                    public final boolean test(Object obj) {
                        if (((boa) ((Map.Entry) obj).getValue()).f <= epochMilli) {
                            return true;
                        }
                        return false;
                    }
                });
            }
        }
    }

    @Override // defpackage.bod
    public final synchronized void a(jbo jboVar) {
        long j = jboVar.d;
        String str = jboVar.c;
        buy buyVar = (buy) this.d.peekFirst();
        if (buyVar != null && (buyVar.a.equals(str) || buyVar.b >= j)) {
            return;
        }
        if (this.d.size() >= 5) {
            this.d.removeLast();
        }
        this.d.addFirst(new buy(str, j));
        ((lpe) b.m().j("com/google/android/apps/miphone/aiai/autofill/candidates/screen/ScreenCandidateManager", "onObserveAppSwitch", 174, "ScreenCandidateManager.java")).v("Observed app switch to [%s]", str);
        e();
    }

    @Override // defpackage.bod
    public final synchronized void b(lgq lgqVar) {
        int i;
        for (int i2 = 0; i2 < ((lmc) lgqVar).c; i2++) {
            jbw jbwVar = (jbw) lgqVar.get(i2);
            jcn jcnVar = jbwVar.c;
            if (jcnVar == null) {
                jcnVar = jcn.a;
            }
            boq b2 = boq.b(jcnVar.c, jcnVar.d, jcnVar.e);
            long j = jbwVar.d;
            Optional empty = Optional.empty();
            if ((jbwVar.b & 16) != 0) {
                empty = Optional.of(jbwVar.g);
            }
            bpo bpoVar = new bpo(null, null);
            bpoVar.g(jbwVar.e);
            bpoVar.h(jbwVar.f);
            if (empty != null) {
                bpoVar.b = empty;
                bnz f = bpoVar.f();
                e();
                Iterator it = this.d.iterator();
                while (true) {
                    if (it.hasNext()) {
                        buy buyVar = (buy) it.next();
                        if (buyVar.a.equals(b2.a)) {
                            if (buyVar.c.containsKey(f)) {
                                i = ((boa) buyVar.c.get(f)).e + 1;
                            } else {
                                i = 1;
                            }
                            buyVar.c.put(f, boa.b(f, b2, gax.VISUAL_CORTEX, i, j));
                            buyVar.d = Math.max(buyVar.d, j);
                            ((lpe) b.m().j("com/google/android/apps/miphone/aiai/autofill/candidates/screen/ScreenCandidateManager", "onObserveEntity", 150, "ScreenCandidateManager.java")).K("Observed entity '%s' [%s] from [%s]", f.a, f.b, b2.a);
                        }
                    }
                }
            } else {
                throw new NullPointerException("Null webrefMid");
            }
        }
    }

    @Override // defpackage.bug
    public final synchronized lgq c(boc bocVar) {
        String str = bocVar.d.a;
        e();
        for (buy buyVar : this.d) {
            if (!buyVar.a.equals(str)) {
                return lgq.C(Comparator.EL.reversed(Comparator.CC.comparing(new Function() { // from class: bux
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return Long.valueOf(((boa) obj).f);
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                })), buyVar.c.values());
            }
        }
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.bug
    public final synchronized void d(final eay eayVar) {
        if (eayVar.b.isPresent()) {
            ((lpe) b.m().j("com/google/android/apps/miphone/aiai/autofill/candidates/screen/ScreenCandidateManager", "clearData", 57, "ScreenCandidateManager.java")).v("ScreenCandidateManager clearByPackage %s", eayVar.b);
            Stream filter = Collection.EL.stream(this.d).filter(new Predicate() { // from class: bui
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
                public final boolean test(Object obj) {
                    int i = buj.a;
                    return ((buy) obj).a.equals(eay.this.b.get());
                }
            });
            int i = lgq.d;
            this.d.removeAll((lgq) filter.collect(led.a));
            return;
        }
        this.d.clear();
    }
}
