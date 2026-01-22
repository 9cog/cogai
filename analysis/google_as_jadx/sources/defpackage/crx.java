package defpackage;

import j$.util.Objects;
import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: crx  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class crx implements Predicate {
    private final /* synthetic */ int a;

    public /* synthetic */ crx(int i) {
        this.a = i;
    }

    public final /* synthetic */ Predicate and(Predicate predicate) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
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
                lph lphVar = csh.a;
                if (!"illegal_locale".equals((String) obj)) {
                    return true;
                }
                return false;
            }
            return ((csf) obj).b;
        }
        return Objects.nonNull((ino) obj);
    }
}
