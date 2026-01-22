package defpackage;

import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: jom  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jom implements kza {
    private final /* synthetic */ int a;

    public /* synthetic */ jom(int i) {
        this.a = i;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        if (this.a != 0) {
            Stream filter = Collection.EL.stream((lgq) obj).filter(new Predicate() { // from class: jok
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
                    boolean z;
                    boolean z2;
                    boolean z3;
                    if (r1 != 0) {
                        mdc mdcVar = (mdc) obj2;
                        int i = mdcVar.c;
                        boolean z4 = true;
                        if ((i & 1) != 0 && (i & 4) != 0 && (i & 2) != 0 && (i & 2048) != 0) {
                            return true;
                        }
                        lpe lpeVar = (lpe) ((lpe) jop.a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackMonitor", "isValidLanguagePackConfig", 150, "MddLanguagePackMonitor.java");
                        if (1 != (mdcVar.c & 1)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        Boolean valueOf = Boolean.valueOf(z);
                        if ((mdcVar.c & 4) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Boolean valueOf2 = Boolean.valueOf(z2);
                        if ((mdcVar.c & 2) != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        Boolean valueOf3 = Boolean.valueOf(z3);
                        if ((mdcVar.c & 2048) == 0) {
                            z4 = false;
                        }
                        lpeVar.L("LanguagePack config is incompatible with Zipfile downloader due to missing field(s). Existence of [locale: %b, version: %b, downloadUrl: %b, hashValueSha1: %b]", valueOf, valueOf2, valueOf3, Boolean.valueOf(z4));
                        return false;
                    }
                    return jor.a.matcher(((hug) obj2).c).matches();
                }
            });
            int i = lgq.d;
            return (lgq) filter.collect(led.a);
        }
        Stream filter2 = Collection.EL.stream((lgq) obj).filter(new Predicate() { // from class: jok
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
                boolean z;
                boolean z2;
                boolean z3;
                if (r1 != 0) {
                    mdc mdcVar = (mdc) obj2;
                    int i2 = mdcVar.c;
                    boolean z4 = true;
                    if ((i2 & 1) != 0 && (i2 & 4) != 0 && (i2 & 2) != 0 && (i2 & 2048) != 0) {
                        return true;
                    }
                    lpe lpeVar = (lpe) ((lpe) jop.a.g()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackMonitor", "isValidLanguagePackConfig", 150, "MddLanguagePackMonitor.java");
                    if (1 != (mdcVar.c & 1)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    Boolean valueOf = Boolean.valueOf(z);
                    if ((mdcVar.c & 4) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Boolean valueOf2 = Boolean.valueOf(z2);
                    if ((mdcVar.c & 2) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Boolean valueOf3 = Boolean.valueOf(z3);
                    if ((mdcVar.c & 2048) == 0) {
                        z4 = false;
                    }
                    lpeVar.L("LanguagePack config is incompatible with Zipfile downloader due to missing field(s). Existence of [locale: %b, version: %b, downloadUrl: %b, hashValueSha1: %b]", valueOf, valueOf2, valueOf3, Boolean.valueOf(z4));
                    return false;
                }
                return jor.a.matcher(((hug) obj2).c).matches();
            }
        });
        int i2 = lgq.d;
        return (lgq) filter2.collect(led.a);
    }
}
