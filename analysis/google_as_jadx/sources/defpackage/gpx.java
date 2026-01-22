package defpackage;

import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Predicate$CC;
import java.util.Collection;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: gpx  reason: default package */
/* loaded from: classes.dex */
public final class gpx implements gps, gpt {
    public static final /* synthetic */ int a = 0;
    private static final lph b = fmf.a;
    private lgy c;
    private lgy d;

    public gpx() {
        lgy lgyVar = lmh.a;
        this.c = lgyVar;
        this.d = lgyVar;
        lmi lmiVar = lmi.a;
    }

    private final synchronized void e(lgy lgyVar) {
        this.d = lgyVar;
    }

    private final synchronized void f(lgy lgyVar) {
        this.c = lgyVar;
    }

    @Override // defpackage.gps
    public final synchronized Optional a(String str) {
        return Optional.ofNullable((mfa) this.c.getOrDefault(str, null));
    }

    @Override // defpackage.gps
    public final synchronized boolean b(String str, gpr gprVar, float f) {
        if (this.d.containsKey(str)) {
            if (((Float) ((lgy) this.d.get(str)).getOrDefault(gprVar, Float.valueOf(Float.MAX_VALUE))).floatValue() <= f) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.gps
    public final /* synthetic */ boolean c(Collection collection, final gpr gprVar, final float f) {
        return Collection.EL.stream(collection).anyMatch(new Predicate() { // from class: gpq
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
                return gps.this.b((String) obj, gprVar, f);
            }
        });
    }

    @Override // defpackage.gpt
    public final void d(mrs mrsVar) {
        final lgu lguVar = new lgu();
        final lgu lguVar2 = new lgu();
        final lhx lhxVar = new lhx();
        Collection.EL.stream(DesugarCollections.unmodifiableMap(mrsVar.b).entrySet()).forEach(new Consumer() { // from class: gpv
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                int i = gpx.a;
                String str = (String) entry.getKey();
                mrr mrrVar = (mrr) entry.getValue();
                if ((mrrVar.b & 1) != 0) {
                    mfa b2 = mfa.b(mrrVar.c);
                    if (b2 == null) {
                        b2 = mfa.UNKNOWN_VERTICAL_TYPE;
                    }
                    lgu.this.h(str, b2);
                }
                lgu lguVar3 = new lgu();
                if ((mrrVar.b & 4) != 0) {
                    lguVar3.h(gpr.SUGGEST_SELECTION, Float.valueOf(mrrVar.e));
                }
                if ((mrrVar.b & 16) != 0) {
                    lguVar3.h(gpr.CLASSIFY_TEXT, Float.valueOf(mrrVar.g));
                }
                if ((mrrVar.b & 8) != 0) {
                    lguVar3.h(gpr.GENERATE_LINKS, Float.valueOf(mrrVar.f));
                }
                lguVar2.h(str, lguVar3.b());
                if (mrrVar.d) {
                    lhxVar.c(str);
                }
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        f(lguVar.b());
        e(lguVar2.b());
        lhxVar.f();
        ((lpe) b.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/kgcollections/impl/KnowledgeGraphCollectionsManagerImpl", "updateKnowledgeGraphCollectionsTable", 93, "KnowledgeGraphCollectionsManagerImpl.java")).v("[KnowledgeGraphCollectionsManagerImpl] Successfully updated KnowledgeGraphCollectionsTable %s", mrsVar);
    }
}
