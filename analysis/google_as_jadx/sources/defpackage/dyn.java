package defpackage;

import android.view.textclassifier.TextClassifier;
import j$.util.DesugarArrays;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: dyn  reason: default package */
/* loaded from: classes.dex */
public final class dyn {
    public static final lhz a = lhz.G(new HashSet(Arrays.asList(mfa.UNKNOWN_VERTICAL_TYPE, mfa.MOVIE_TV_SHOWS, mfa.IMAGE, mfa.CONTEXT_HINT)));

    public static TextClassifier.EntityConfig a(final lhz lhzVar) {
        return TextClassifier.EntityConfig.createWithHints((Collection) DesugarArrays.stream(mfa.values()).filter(new Predicate() { // from class: dyl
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
                mfa mfaVar = (mfa) obj;
                if (!dyn.a.contains(mfaVar) && !lhz.this.contains(mfaVar)) {
                    return true;
                }
                return false;
            }
        }).map(new Function() { // from class: dym
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                lhz lhzVar2 = dyn.a;
                return ((mfa) obj).name().toLowerCase(Locale.ENGLISH);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.toSet()));
    }
}
