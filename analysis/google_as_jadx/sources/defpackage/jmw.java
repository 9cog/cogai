package defpackage;

import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jmw  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jmw implements Predicate {
    public final /* synthetic */ mdc a;
    private final /* synthetic */ int b;

    public /* synthetic */ jmw(mdc mdcVar, int i) {
        this.b = i;
        this.a = mdcVar;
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
            int intValue = ((Integer) obj).intValue();
            mdc mdcVar = this.a;
            return jna.d(intValue, mdcVar.d, mdcVar.f);
        }
        int intValue2 = ((Integer) obj).intValue();
        mdc mdcVar2 = this.a;
        return jna.d(intValue2, mdcVar2.d, mdcVar2.f);
    }
}
