package defpackage;

import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: gyh  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gyh implements Predicate {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ gyh(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    public final /* synthetic */ Predicate and(Predicate predicate) {
        if (this.b != 0) {
            return Predicate$CC.$default$and(this, predicate);
        }
        return Predicate$CC.$default$and(this, predicate);
    }

    public final /* synthetic */ Predicate negate() {
        if (this.b != 0) {
            return Predicate$CC.$default$negate(this);
        }
        return Predicate$CC.$default$negate(this);
    }

    public final /* synthetic */ Predicate or(Predicate predicate) {
        if (this.b != 0) {
            return Predicate$CC.$default$or(this, predicate);
        }
        return Predicate$CC.$default$or(this, predicate);
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [bqq, java.lang.Object] */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        if (this.b != 0) {
            lph lphVar = gyl.a;
            return ((gvs) obj).e((gvs) this.a);
        }
        gvs gvsVar = (gvs) obj;
        lph lphVar2 = gyl.a;
        if (gvs.h(gvsVar)) {
            if (this.a.a().e().c(((hdg) gvsVar.d.b.get()).b()) != null) {
                return true;
            }
            return false;
        }
        ((lpe) gyl.a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/MessageOrderUtils", "isPresentInHierarchy", 193, "MessageOrderUtils.java")).s("[MessageOrderUtils] Text node is not present for current existingTurns");
        return true;
    }
}
