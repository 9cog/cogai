package defpackage;

import j$.util.function.BiPredicate$CC;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: lul  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class lul implements BiPredicate {
    public final /* synthetic */ Predicate a;
    private final /* synthetic */ int b;

    public /* synthetic */ lul(Predicate predicate, int i) {
        this.b = i;
        this.a = predicate;
    }

    public final /* synthetic */ BiPredicate and(BiPredicate biPredicate) {
        if (this.b != 0) {
            return BiPredicate$CC.$default$and(this, biPredicate);
        }
        return BiPredicate$CC.$default$and(this, biPredicate);
    }

    public final /* synthetic */ BiPredicate negate() {
        if (this.b != 0) {
            return BiPredicate$CC.$default$negate(this);
        }
        return BiPredicate$CC.$default$negate(this);
    }

    public final /* synthetic */ BiPredicate or(BiPredicate biPredicate) {
        if (this.b != 0) {
            return BiPredicate$CC.$default$or(this, biPredicate);
        }
        return BiPredicate$CC.$default$or(this, biPredicate);
    }

    @Override // java.util.function.BiPredicate
    public final boolean test(Object obj, Object obj2) {
        int i = this.b;
        Predicate predicate = this.a;
        if (i != 0) {
            return predicate.test(obj);
        }
        return predicate.test(obj2);
    }
}
