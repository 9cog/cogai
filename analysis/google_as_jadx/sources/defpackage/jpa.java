package defpackage;

import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.util.List;
import java.util.function.Predicate;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jpa  reason: default package */
/* loaded from: classes.dex */
public final class jpa implements maa {
    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) jpb.a.g()).i(th)).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator$3", "onFailure", (char) 397, "ZipfileLanguagePackPopulator.java")).s("Failed to remove LanguagePack file groups");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        List list = (List) obj;
        if (list.isEmpty()) {
            return;
        }
        if (Collection.EL.stream(list).allMatch(new Predicate() { // from class: joz
            public final /* synthetic */ Predicate and(Predicate predicate) {
                if (r1 != 0) {
                    return Predicate$CC.$default$and(this, predicate);
                }
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                if (r1 != 0) {
                    return Predicate$CC.$default$negate(this);
                }
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                if (r1 != 0) {
                    return Predicate$CC.$default$or(this, predicate);
                }
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj2) {
                if (r1 != 0) {
                    Boolean bool = (Boolean) obj2;
                    return true;
                }
                Boolean bool2 = (Boolean) obj2;
                return false;
            }
        })) {
            ((lpe) ((lpe) jpb.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator$3", "onSuccess", 386, "ZipfileLanguagePackPopulator.java")).t("Successfully removed %d LanguagePack file groups", list.size());
        } else {
            ((lpe) ((lpe) jpb.a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator$3", "onSuccess", 389, "ZipfileLanguagePackPopulator.java")).u("Failed to completely remove LanguagePack file groups. %d remain.", Collection.EL.stream(list).filter(new Predicate() { // from class: joz
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    if (r1 != 0) {
                        return Predicate$CC.$default$and(this, predicate);
                    }
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    if (r1 != 0) {
                        return Predicate$CC.$default$negate(this);
                    }
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    if (r1 != 0) {
                        return Predicate$CC.$default$or(this, predicate);
                    }
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj2) {
                    if (r1 != 0) {
                        Boolean bool = (Boolean) obj2;
                        return true;
                    }
                    Boolean bool2 = (Boolean) obj2;
                    return false;
                }
            }).count());
        }
    }
}
