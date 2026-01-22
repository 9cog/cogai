package defpackage;

import com.google.android.apps.miphone.aiai.people.common.shortcut.Shortcut;
import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: fbt  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class fbt implements Predicate {
    private final /* synthetic */ int a;

    public final /* synthetic */ Predicate and(Predicate predicate) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }
            return Predicate$CC.$default$and(this, predicate);
        }
        return Predicate$CC.$default$and(this, predicate);
    }

    public final /* synthetic */ Predicate negate() {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }
            return Predicate$CC.$default$negate(this);
        }
        return Predicate$CC.$default$negate(this);
    }

    public final /* synthetic */ Predicate or(Predicate predicate) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Predicate$CC.$default$or(this, predicate);
                    }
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
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        Integer num = fce.a;
                        if (((Float) obj).compareTo(Float.valueOf(0.0f)) >= 0) {
                            return false;
                        }
                        return true;
                    }
                    Integer num2 = fce.a;
                    if (((Float) obj).compareTo(Float.valueOf(0.0f)) <= 0) {
                        return false;
                    }
                    return true;
                }
                Integer num3 = fce.a;
                if (((Shortcut) obj).b <= 0) {
                    return false;
                }
                return true;
            }
            Integer num4 = fce.a;
            return ewz.b.equals(((ewq) obj).f);
        }
        Integer num5 = fce.a;
        if (((fcd) obj).b <= 0.0f) {
            return false;
        }
        return true;
    }
}
