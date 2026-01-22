package defpackage;

import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jot  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jot implements Predicate {
    public final /* synthetic */ jkw a;
    private final /* synthetic */ int b;

    public /* synthetic */ jot(jkw jkwVar, int i) {
        this.b = i;
        this.a = jkwVar;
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

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    lph lphVar = jpb.a;
                    return Collection.EL.stream(((jnh) obj).c).anyMatch(new jot(this.a, 1));
                }
                lph lphVar2 = jpb.a;
                return ((jnh) obj).b.equals(this.a.a.toLanguageTag());
            }
            lph lphVar3 = jpb.a;
            if (((Long) obj).longValue() == this.a.b) {
                return true;
            }
            return false;
        }
        lph lphVar4 = jpb.a;
        Stream stream = Collection.EL.stream(((jnj) obj).h);
        jkw jkwVar = this.a;
        return stream.filter(new jot(jkwVar, 2)).anyMatch(new jot(jkwVar, 3));
    }
}
