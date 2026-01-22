package defpackage;

import j$.util.function.Predicate$CC;
import java.util.Map;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: ggx  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ggx implements Predicate {
    private final /* synthetic */ int a;

    public final /* synthetic */ Predicate and(Predicate predicate) {
        if (this.a != 0) {
            return Predicate$CC.$default$and(this, predicate);
        }
        return Predicate$CC.$default$and(this, predicate);
    }

    public final /* synthetic */ Predicate negate() {
        if (this.a != 0) {
            return Predicate$CC.$default$negate(this);
        }
        return Predicate$CC.$default$negate(this);
    }

    public final /* synthetic */ Predicate or(Predicate predicate) {
        if (this.a != 0) {
            return Predicate$CC.$default$or(this, predicate);
        }
        return Predicate$CC.$default$or(this, predicate);
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        if (this.a != 0) {
            int i = ggy.a;
            if (!hgz.ay((String) ((Map.Entry) obj).getKey())) {
                return true;
            }
            return false;
        }
        int i2 = ggy.a;
        if (!((lgq) obj).isEmpty()) {
            return true;
        }
        return false;
    }
}
