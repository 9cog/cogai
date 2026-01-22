package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: dgw  reason: default package */
/* loaded from: classes.dex */
public final class dgw implements dgf {
    public static final lph a = flc.a;
    public final maq b;
    public final Context c;
    public final dgk d;
    public volatile boolean e = false;

    public dgw(Context context, dgk dgkVar, maq maqVar) {
        this.c = context;
        this.b = maqVar;
        this.d = dgkVar;
    }

    @Override // defpackage.dgf
    public final man a(final Set set) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsLangFetcherImpl", "fetch", 58, "TtsLangFetcherImpl.java")).v("TtsLangFetcherImpl::fetch(). Fetching locales %s", TextUtils.join(" ; ", set));
        return lys.h(maf.q(this.d.b()), new lzc() { // from class: dgo
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Void r10 = (Void) obj;
                final Set set2 = set;
                ArrayList arrayList = new ArrayList(set2.size());
                Iterator it = set2.iterator();
                while (true) {
                    final dgw dgwVar = dgw.this;
                    if (it.hasNext()) {
                        Locale locale = (Locale) it.next();
                        dgg a2 = dgh.a();
                        a2.c(locale);
                        a2.d(String.format("%s%s%s_%s.mp3", dgwVar.c.getCacheDir(), File.separator, "prewarm", locale.toLanguageTag()));
                        a2.e("1");
                        a2.f(dgm.BEST_AVAILABLE_FOR_LOCALE);
                        man d = dgwVar.d.d(a2.a());
                        mgb.Q(d, new dgu(locale), dgwVar.b);
                        arrayList.add(d);
                    } else {
                        return lys.g(maf.q(new lze(lgq.i(arrayList), false)), new kza() { // from class: dgp
                            @Override // defpackage.kza
                            public final Object a(Object obj2) {
                                dgw dgwVar2 = dgw.this;
                                mgb.Q(dgwVar2.d.c(), new dgv(), dgwVar2.b);
                                final Set set3 = (Set) Collection.EL.stream((List) obj2).filter(new Predicate() { // from class: dgq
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
                                        return Objects.nonNull((dgi) obj3);
                                    }
                                }).map(new Function() { // from class: dgr
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo39andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj3) {
                                        lph lphVar = dgw.a;
                                        return ((dgi) obj3).a.c;
                                    }

                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).collect(Collectors.toCollection(new Supplier() { // from class: dgs
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        return new HashSet();
                                    }
                                }));
                                Set set4 = set2;
                                Set set5 = (Set) Collection.EL.stream(set4).filter(new Predicate() { // from class: dgt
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
                                        lph lphVar = dgw.a;
                                        if (!set3.contains((Locale) obj3)) {
                                            return true;
                                        }
                                        return false;
                                    }
                                }).collect(Collectors.toCollection(new Supplier() { // from class: dgs
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        return new HashSet();
                                    }
                                }));
                                ((lpe) ((lpe) dgw.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsLangFetcherImpl", "processFetchResult", 110, "TtsLangFetcherImpl.java")).x("TtsLangFetcherImpl::fetch(). Fetching %d lang packs is finished. Failures count: %s", set4.size(), set5.size());
                                dgwVar2.e = set5.isEmpty();
                                return Boolean.valueOf(dgwVar2.e);
                            }
                        }, dgwVar.b);
                    }
                }
            }
        }, this.b);
    }

    @Override // defpackage.dgf
    public final boolean b() {
        return this.e;
    }
}
