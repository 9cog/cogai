package defpackage;

import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: cmr  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cmr implements kza {
    public final /* synthetic */ Locale a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ cmr(cmw cmwVar, Locale locale, cll cllVar, int i) {
        this.d = i;
        this.b = cmwVar;
        this.a = locale;
        this.c = cllVar;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        if (this.d != 0) {
            Void r11 = (Void) obj;
            final cmw cmwVar = (cmw) this.c;
            Map map = cmwVar.n;
            Locale locale = this.a;
            cll cllVar = (cll) map.get(locale);
            Object obj2 = this.b;
            if (cllVar == null) {
                ((lpe) ((lpe) cmw.a.g()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "triggerLanguageResourcesDelete", 424, "PersistentLanguageManagerImpl.java")).v("deleteLanguageResources(): resources for %s do not exist.", locale);
                ((Optional) obj2).ifPresent(new cme(3));
                return false;
            } else if (cllVar == cll.AVAILABLE_FOR_DOWNLOAD) {
                ((lpe) ((lpe) cmw.a.f()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "triggerLanguageResourcesDelete", 432, "PersistentLanguageManagerImpl.java")).v("deleteLanguageResources(): resources for %s have already been deleted.", locale);
                return false;
            } else {
                cll cllVar2 = cll.DOWNLOADED;
                if (cllVar == cllVar2) {
                    final List asList = Arrays.asList(cllVar2);
                    if (((Set) Collection.EL.stream(cmwVar.n.keySet()).filter(new Predicate() { // from class: cmj
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            if (r3 != 0) {
                                return Predicate$CC.$default$and(this, predicate);
                            }
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        public final /* synthetic */ Predicate negate() {
                            if (r3 != 0) {
                                return Predicate$CC.$default$negate(this);
                            }
                            return Predicate$CC.$default$negate(this);
                        }

                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            if (r3 != 0) {
                                return Predicate$CC.$default$or(this, predicate);
                            }
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj3) {
                            if (r3 != 0) {
                                Locale locale2 = (Locale) obj3;
                                if (cmwVar.n.get(locale2) == cll.DOWNLOADED && !locale2.equals(asList)) {
                                    return true;
                                }
                                return false;
                            }
                            return asList.contains(cmwVar.n.get((Locale) obj3));
                        }
                    }).collect(Collectors.toCollection(new Supplier() { // from class: cml
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return new HashSet();
                        }
                    }))).size() <= 1) {
                        ((lpe) ((lpe) cmw.a.g()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "triggerLanguageResourcesDelete", 442, "PersistentLanguageManagerImpl.java")).s("deleteLanguageResources(): trying to delete the only downloaded language.");
                        ((Optional) obj2).ifPresent(new cme(3));
                        return false;
                    }
                }
                if (!cmwVar.f.S() && cmwVar.g().equals(locale)) {
                    final Locale g = cmwVar.g();
                    if (!g.equals(Locale.US) && cmwVar.n.get(Locale.US) == cll.DOWNLOADED) {
                        cmwVar.k(Locale.US);
                    } else {
                        Optional findFirst = Collection.EL.stream(cmwVar.n.keySet()).filter(new Predicate() { // from class: cmj
                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                if (r3 != 0) {
                                    return Predicate$CC.$default$and(this, predicate);
                                }
                                return Predicate$CC.$default$and(this, predicate);
                            }

                            public final /* synthetic */ Predicate negate() {
                                if (r3 != 0) {
                                    return Predicate$CC.$default$negate(this);
                                }
                                return Predicate$CC.$default$negate(this);
                            }

                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                if (r3 != 0) {
                                    return Predicate$CC.$default$or(this, predicate);
                                }
                                return Predicate$CC.$default$or(this, predicate);
                            }

                            /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj3) {
                                if (r3 != 0) {
                                    Locale locale2 = (Locale) obj3;
                                    if (cmwVar.n.get(locale2) == cll.DOWNLOADED && !locale2.equals(g)) {
                                        return true;
                                    }
                                    return false;
                                }
                                return g.contains(cmwVar.n.get((Locale) obj3));
                            }
                        }).findFirst();
                        if (findFirst.isPresent()) {
                            cmwVar.k((Locale) findFirst.get());
                        }
                    }
                }
                cmwVar.r(locale, cll.AVAILABLE_FOR_DOWNLOAD);
                return true;
            }
        }
        Void r112 = (Void) obj;
        cmw cmwVar2 = (cmw) this.b;
        Map map2 = cmwVar2.n;
        Locale locale2 = this.a;
        if (!map2.containsKey(locale2)) {
            ((lpe) ((lpe) cmw.a.g()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "updateLanguageState", 202, "PersistentLanguageManagerImpl.java")).v("updateLanguageState(): language %s does not exist.", locale2);
            return null;
        }
        Object obj3 = this.c;
        if (cmwVar2.n.get(locale2) != obj3) {
            ((lpe) cmw.a.l().j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "updateLanguageState", 208, "PersistentLanguageManagerImpl.java")).K("updateLanguageState(%s), State:%s -> %s", locale2, cmwVar2.n.get(locale2), obj3);
            cmwVar2.r(locale2, (cll) obj3);
            return null;
        }
        return null;
    }

    public /* synthetic */ cmr(cmw cmwVar, Locale locale, Optional optional, int i) {
        this.d = i;
        this.c = cmwVar;
        this.a = locale;
        this.b = optional;
    }
}
