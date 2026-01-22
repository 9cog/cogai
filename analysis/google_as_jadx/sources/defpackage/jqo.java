package defpackage;

import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jqo  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jqo implements Predicate {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ jqo(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    public final /* synthetic */ Predicate and(Predicate predicate) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }
            return Predicate$CC.$default$and(this, predicate);
        }
        return Predicate$CC.$default$and(this, predicate);
    }

    public final /* synthetic */ Predicate negate() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }
            return Predicate$CC.$default$negate(this);
        }
        return Predicate$CC.$default$negate(this);
    }

    public final /* synthetic */ Predicate or(Predicate predicate) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Predicate$CC.$default$or(this, predicate);
                }
                return Predicate$CC.$default$or(this, predicate);
            }
            return Predicate$CC.$default$or(this, predicate);
        }
        return Predicate$CC.$default$or(this, predicate);
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.Collection, java.lang.Object] */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Collection.EL.stream(this.a).noneMatch(new jqo((jkw) obj, 0));
                }
                return ((jkw) obj).a.equals(this.a);
            }
            return ((jkw) obj).a.equals(this.a);
        }
        return ((jkw) obj).d((jkw) this.a);
    }
}
