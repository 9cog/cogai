package defpackage;

import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.function.BiFunction$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jna  reason: default package */
/* loaded from: classes.dex */
public final class jna {
    public static final lob a = lob.m("com/google/android/libraries/speech/modeldownload/languagepacks/helper/VoiceSearchConfigProtoUtils");

    public static lgy a(final mdc mdcVar) {
        lgy lgyVar = lmh.a;
        try {
            final lgy lgyVar2 = (lgy) Collection.EL.stream(mdcVar.j).collect(led.b(new jmu(0), new jmu(2), new BinaryOperator() { // from class: jmv
                public final /* synthetic */ BiFunction andThen(Function function) {
                    return BiFunction$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    throw new IllegalStateException(String.format("Duplicate recognizer key found with features: %s and %s", (lhz) obj2, (lhz) obj));
                }
            }));
            luq d = luq.e(DesugarCollections.unmodifiableMap(new mon(mdcVar.k, mdc.l))).c(new jmw(mdcVar, 0)).d(new Predicate() { // from class: jmx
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
                    mxo mxoVar = (mxo) obj;
                    if (!lgy.this.containsKey(mxoVar)) {
                        mdc mdcVar2 = mdcVar;
                        ((lnz) ((lnz) jna.a.g().h(lpi.a, "VoiceSearchConfigUtils")).j("com/google/android/libraries/speech/modeldownload/languagepacks/helper/VoiceSearchConfigProtoUtils", "parseDomainToFeatureIndex", 57, "VoiceSearchConfigProtoUtils.java")).K("Unrecognized recognizer for [%s, %d]: %d. Ignoring it and its associated features.", mdcVar2.d, Integer.valueOf(mdcVar2.f), Integer.valueOf(mxoVar.ai));
                        return false;
                    }
                    return true;
                }
            });
            return (lgy) new luq(((lun) d).a, new lup(d, new BiFunction() { // from class: jmy
                public final /* synthetic */ BiFunction andThen(Function function) {
                    return BiFunction$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    mxo mxoVar = (mxo) obj2;
                    mxu b = mxu.b(((Integer) obj).intValue());
                    hgz.at(b);
                    return b;
                }
            }), new lup(d, new BiFunction() { // from class: jmz
                public final /* synthetic */ BiFunction andThen(Function function) {
                    return BiFunction$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    Integer num = (Integer) obj;
                    lhz lhzVar = (lhz) lgy.this.get((mxo) obj2);
                    hgz.at(lhzVar);
                    return lhzVar;
                }
            })).j(new lue() { // from class: luk
                @Override // defpackage.lue
                public final Collector a(Function function, Function function2) {
                    return led.a(function, function2);
                }
            });
        } catch (RuntimeException e) {
            ((lnz) ((lnz) ((lnz) a.g().h(lpi.a, "VoiceSearchConfigUtils")).i(e)).j("com/google/android/libraries/speech/modeldownload/languagepacks/helper/VoiceSearchConfigProtoUtils", "parseDomainToFeatureIndex", 75, "VoiceSearchConfigProtoUtils.java")).K("Failed to parse domain to feature index for [%s, %d], Reason: %s", mdcVar.d, Integer.valueOf(mdcVar.f), e.getMessage());
            return lgyVar;
        }
    }

    public static lhz b(mdc mdcVar) {
        if (mdcVar.k.size() > 0) {
            return (lhz) Collection.EL.stream(DesugarCollections.unmodifiableMap(new mon(mdcVar.k, mdc.l)).keySet()).filter(new jmw(mdcVar, 1)).map(new jmu(1)).distinct().collect(led.b);
        }
        return lhz.G(new moh(mdcVar.i, mdc.a));
    }

    public static mdc c(mdc mdcVar) {
        int i = mdcVar.f;
        mns builder = mdcVar.toBuilder();
        if (i >= 5042) {
            e(builder, mdcVar, mxu.BALANCED_CONTINUOUS);
            e(builder, mdcVar, mxu.HIGH_QUALITY_CONTINUOUS);
        } else if (i >= 3000) {
            e(builder, mdcVar, mxu.BALANCED_CONTINUOUS);
        }
        return (mdc) builder.m();
    }

    public static boolean d(int i, String str, int i2) {
        if (mxu.b(i) == null) {
            ((lnz) ((lnz) a.g().h(lpi.a, "VoiceSearchConfigUtils")).j("com/google/android/libraries/speech/modeldownload/languagepacks/helper/VoiceSearchConfigProtoUtils", "isCastableToDomainId", 104, "VoiceSearchConfigProtoUtils.java")).K("Unrecognized domain ID for [%s, %d]: %d. Ignoring this domain and its associated features.", str, Integer.valueOf(i2), Integer.valueOf(i));
            return false;
        }
        return true;
    }

    private static void e(mns mnsVar, mdc mdcVar, mxu mxuVar) {
        if (mdcVar.k.size() > 0) {
            if (!mdcVar.k.containsKey(Integer.valueOf(mxuVar.m))) {
                try {
                    int i = mxu.DEFAULT_CONTINUOUS.m;
                    mpf mpfVar = mdcVar.k;
                    Integer valueOf = Integer.valueOf(i);
                    if (mpfVar.containsKey(valueOf)) {
                        mxo mxoVar = (mxo) mdc.l.a((Integer) mpfVar.get(valueOf));
                        int i2 = mxuVar.m;
                        mxoVar.getClass();
                        if (!mnsVar.b.isMutable()) {
                            mnsVar.o();
                        }
                        mdc mdcVar2 = (mdc) mnsVar.b;
                        mpf mpfVar2 = mdcVar2.k;
                        if (!mpfVar2.b) {
                            mdcVar2.k = mpfVar2.a();
                        }
                        new mon(mdcVar2.k, mdc.l).put(Integer.valueOf(i2), mxoVar);
                    } else {
                        throw new IllegalArgumentException();
                    }
                } catch (IllegalArgumentException e) {
                    ((lnz) ((lnz) ((lnz) a.h().h(lpi.a, "VoiceSearchConfigUtils")).i(e)).j("com/google/android/libraries/speech/modeldownload/languagepacks/helper/VoiceSearchConfigProtoUtils", "addDomain", 150, "VoiceSearchConfigProtoUtils.java")).s("DomainToRecognizer map exists, but does not contain recognizer for DEFAULT_CONTINUOUS. This is unexpected. Recognizer selection may not behave as expected.");
                }
            }
        }
        if (mdcVar.i.size() > 0 && !new moh(mdcVar.i, mdc.a).contains(mxuVar)) {
            if (!mnsVar.b.isMutable()) {
                mnsVar.o();
            }
            mdc mdcVar3 = (mdc) mnsVar.b;
            mxuVar.getClass();
            mof mofVar = mdcVar3.i;
            if (!mofVar.c()) {
                mdcVar3.i = mnz.mutableCopy(mofVar);
            }
            mdcVar3.i.g(mxuVar.m);
        }
    }
}
