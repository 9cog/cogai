package defpackage;

import j$.time.format.DateTimeFormatter;
import j$.util.function.Predicate$CC;
import java.util.Locale;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: gwv  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gwv implements Predicate {
    private final /* synthetic */ int a;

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
                DateTimeFormatter dateTimeFormatter = gww.a;
                return ((mfh) obj).b.equals(Locale.getDefault().getLanguage());
            }
            DateTimeFormatter dateTimeFormatter2 = gww.a;
            mfe b = mfe.b(((mfc) obj).d);
            if (b == null) {
                b = mfe.UNKNOWN_ACTIVITY;
            }
            if (b != mfe.CONVERSATION_VIEW) {
                return false;
            }
            return true;
        }
        DateTimeFormatter dateTimeFormatter3 = gww.a;
        mft b2 = mft.b(((mfs) obj).b);
        if (b2 == null) {
            b2 = mft.UNKNOWN_VIEW;
        }
        if (b2 != mft.CONTACT_NAME) {
            return false;
        }
        return true;
    }
}
