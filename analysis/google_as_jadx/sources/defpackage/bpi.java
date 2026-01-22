package defpackage;

import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: bpi  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bpi implements Predicate {
    public final /* synthetic */ lgh a;
    private final /* synthetic */ int b;

    public /* synthetic */ bpi(lgh lghVar, int i) {
        this.b = i;
        this.a = lghVar;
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

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        if (this.b != 0) {
            lgq lgqVar = bpj.a;
            if (!this.a.contains((String) obj)) {
                return true;
            }
            return false;
        }
        return this.a.contains((String) obj);
    }
}
