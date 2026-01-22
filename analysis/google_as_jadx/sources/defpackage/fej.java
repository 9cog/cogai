package defpackage;

import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: fej  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class fej implements Predicate {
    public final /* synthetic */ oft a;
    private final /* synthetic */ int b;

    public /* synthetic */ fej(oft oftVar, int i) {
        this.b = i;
        this.a = oftVar;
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
        boolean booleanValue;
        boolean booleanValue2;
        if (this.b != 0) {
            oft oftVar = this.a;
            int i = fet.f;
            booleanValue2 = ((Boolean) oftVar.a(obj)).booleanValue();
            return booleanValue2;
        }
        oft oftVar2 = this.a;
        int i2 = fet.f;
        booleanValue = ((Boolean) oftVar2.a(obj)).booleanValue();
        return booleanValue;
    }
}
