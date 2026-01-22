package defpackage;

import j$.util.function.Predicate$CC;
import java.util.Locale;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: clr  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class clr implements Predicate {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ clr(Object obj, int i) {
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

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        if (this.b != 0) {
            return clu.c((Locale) obj).equals(this.a);
        }
        return clu.g((Locale) obj, (Locale) this.a);
    }
}
