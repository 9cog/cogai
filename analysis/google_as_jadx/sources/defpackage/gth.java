package defpackage;

import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: gth  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gth implements Predicate {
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
            gsf gsfVar = (gsf) obj;
            int i = gsfVar.b;
            lph lphVar = gtn.a;
            if (!gvo.f(i)) {
                int i2 = gsfVar.b;
                if (!gvo.e(i2) && i2 != 7) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return ((gsf) obj).e;
    }
}
