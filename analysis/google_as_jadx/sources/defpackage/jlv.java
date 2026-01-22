package defpackage;

import j$.util.Collection;
import j$.util.stream.Stream;
/* compiled from: PG */
/* renamed from: jlv  reason: default package */
/* loaded from: classes.dex */
public final class jlv {
    public static final lph a = lph.o("LPRequestState");
    public final String b;
    public final boolean c;
    private final maq d;
    private final kas e;

    public jlv(kas kasVar, maq maqVar, String str, boolean z) {
        this.e = kasVar;
        this.d = maqVar;
        this.b = str;
        this.c = z;
    }

    public final man a(jno jnoVar) {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackRequestState", "addRequest", 85, "LanguagePackRequestState.java")).v("[%s] #addRequest", this.b);
        return this.e.b(new jlt(jnoVar, 0), this.d);
    }

    public final man b(final jno jnoVar) {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackRequestState", "deleteRequest", 66, "LanguagePackRequestState.java")).v("[%s] #deleteRequest", this.b);
        return this.e.b(new kza() { // from class: jls
            @Override // defpackage.kza
            public final Object a(Object obj) {
                jnp jnpVar = (jnp) obj;
                Stream stream = Collection.EL.stream(jnpVar.b);
                jno jnoVar2 = jnoVar;
                Stream filter = stream.filter(new jlu(jnoVar2, 0));
                int i = lgq.d;
                lgq lgqVar = (lgq) filter.collect(led.a);
                if (jnpVar.b.size() == lgqVar.size()) {
                    jlv jlvVar = jlv.this;
                    ((lpe) ((lpe) jlv.a.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackRequestState", "deleteRequest", 74, "LanguagePackRequestState.java")).G("[%s] LP request deletion found no match. Was API invoked properly? Locale: %s", jlvVar.b, jnoVar2.d);
                }
                mns createBuilder = jnp.a.createBuilder();
                createBuilder.Z(lgqVar);
                return (jnp) createBuilder.m();
            }
        }, this.d);
    }

    public final man c(lhz lhzVar) {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackRequestState", "resolveDesiredLanguagePacks", 106, "LanguagePackRequestState.java")).v("[%s] #resolveDesiredLanguagePacks", this.b);
        return knj.C(knj.C(this.e.a(), new jlt(this, 2), this.d), new jlt(lhzVar, 1), this.d);
    }

    public final man d(lhz lhzVar) {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackRequestState", "resolveUnusedLanguagePacks", 138, "LanguagePackRequestState.java")).v("[%s] #resolveUnusedLanguagePacks", this.b);
        return knj.C(c(lhzVar), new jlt(lhzVar, 3), this.d);
    }
}
