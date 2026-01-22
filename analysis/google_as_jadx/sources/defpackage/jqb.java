package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: jqb  reason: default package */
/* loaded from: classes.dex */
public final class jqb {
    public static final lph a = lph.q();
    public final jlp b;
    public final maq c;
    public final Optional d;

    public jqb(jlp jlpVar, maq maqVar, Optional optional) {
        this.b = jlpVar;
        this.c = maqVar;
        this.d = optional;
    }

    public final man a(kzi kziVar, lhz lhzVar, Optional optional) {
        ((lpe) ((lpe) a.b()).j("com/google/android/libraries/speech/modelmanager/languagepack/LanguagePackChooser", "getSupportedPacks", 61, "LanguagePackChooser.java")).v("#getSupportedPacks %s", kziVar);
        this.d.isPresent();
        optional.isPresent();
        this.d.get();
        optional.get();
        mns createBuilder = jno.b.createBuilder();
        createBuilder.Y(lhzVar);
        if (kziVar.e()) {
            Object b = kziVar.b();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            jno jnoVar = (jno) createBuilder.b;
            jnoVar.f = ((mxu) b).m;
            jnoVar.c |= 4;
        }
        return knj.C(this.b.c((jno) createBuilder.m()), new jpz(this, optional, 2), this.c);
    }
}
