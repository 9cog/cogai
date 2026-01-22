package defpackage;

import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: dzh  reason: default package */
/* loaded from: classes.dex */
public final class dzh {
    public static final lph a = fky.a;
    public static final double b = 0.03125d;

    public static dzi a(mzs mzsVar) {
        if ((mzsVar.b & 2) != 0) {
            int B = dor.B(mzsVar.f);
            if (B == 0) {
                B = 1;
            }
            int i = B - 1;
            if (i != 1) {
                if (i != 3) {
                    return dzi.SWITCH_ERROR;
                }
                return dzi.SWITCH_SKIPPED_NO_LP;
            }
            return dzi.SWITCH_SUCCEEDED;
        }
        return dzi.NO_SWITCH_UNREFINED;
    }

    public static Optional b(final lhz lhzVar, mzs mzsVar) {
        Locale forLanguageTag = Locale.forLanguageTag(((mzt) mzsVar.c.get(0)).c);
        if (lhzVar.contains(forLanguageTag)) {
            return Optional.of(forLanguageTag);
        }
        Stream map = Collection.EL.stream(mzsVar.e).map(new Function() { // from class: dzf
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Locale.forLanguageTag((String) obj);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        Objects.requireNonNull(lhzVar);
        return map.filter(new Predicate() { // from class: dzg
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return lhz.this.contains((Locale) obj);
            }
        }).findFirst();
    }

    public static boolean c(mzs mzsVar) {
        if (mzsVar.c.isEmpty() || (((mzt) mzsVar.c.get(0)).b & 1) == 0) {
            return false;
        }
        return true;
    }
}
