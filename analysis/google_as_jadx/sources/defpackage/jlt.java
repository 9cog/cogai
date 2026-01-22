package defpackage;

import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jlt  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jlt implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ jlt(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r12v21, types: [java.util.Collection, java.lang.Object] */
    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ?? r12 = this.a;
                    lph lphVar = jlv.a;
                    return (lhz) Collection.EL.stream(r12).filter(new jlu((lhz) obj, 1)).collect(led.b);
                }
                lhx lhxVar = new lhx();
                lhxVar.i(((jnp) obj).b);
                if (((jlv) this.a).c) {
                    String languageTag = Locale.getDefault().toLanguageTag();
                    mns createBuilder = jno.b.createBuilder();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    jno jnoVar = (jno) createBuilder.b;
                    languageTag.getClass();
                    jnoVar.c = 1 | jnoVar.c;
                    jnoVar.d = languageTag;
                    lhxVar.c((jno) createBuilder.m());
                }
                return lhxVar.f();
            }
            lph lphVar2 = jlv.a;
            HashMap hashMap = new HashMap();
            lnq it = ((lhz) obj).iterator();
            while (it.hasNext()) {
                Object obj2 = this.a;
                jno jnoVar2 = (jno) it.next();
                kzi kziVar = kyi.a;
                lnq it2 = ((lhz) obj2).iterator();
                while (it2.hasNext()) {
                    jkw jkwVar = (jkw) it2.next();
                    if ((jnoVar2.c & 1) == 0) {
                        ((lpe) ((lpe) jlv.a.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackRequestState", "isPackRelevantForRequest", 199, "LanguagePackRequestState.java")).s("Languagepack request is missing locale. This is probably a bug by the caller.");
                    }
                    if ((jnoVar2.c & 1) == 0 || jnoVar2.d.equals(jkwVar.a.toLanguageTag())) {
                        if ((jnoVar2.c & 2) == 0 || jnoVar2.e == jkwVar.b) {
                            if (!kziVar.e() || ((jkw) kziVar.b()).b < jkwVar.b || (((jkw) kziVar.b()).b == jkwVar.b && !jkwVar.c())) {
                                kziVar = kzi.h(jkwVar);
                            }
                        }
                    }
                }
                ((lpe) ((lpe) jlv.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackRequestState", "resolveDesiredLanguagePacks", 114, "LanguagePackRequestState.java")).G("Assigning language pack %s for request %s", kziVar, jnoVar2);
                hashMap.put(jnoVar2, kziVar);
            }
            return (lhz) Collection.EL.stream(hashMap.entrySet()).filter(new Predicate() { // from class: jlq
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
                public final boolean test(Object obj3) {
                    lph lphVar3 = jlv.a;
                    return ((kzi) ((Map.Entry) obj3).getValue()).e();
                }
            }).map(new Function() { // from class: jlr
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    lph lphVar3 = jlv.a;
                    return (jkw) ((kzi) ((Map.Entry) obj3).getValue()).b();
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).distinct().collect(led.b);
        }
        lph lphVar3 = jlv.a;
        mns createBuilder2 = jnp.a.createBuilder();
        lhx lhxVar2 = new lhx();
        lhxVar2.i(((jnp) obj).b);
        lhxVar2.c(this.a);
        createBuilder2.Z(lhxVar2.f().w());
        return (jnp) createBuilder2.m();
    }
}
