package defpackage;

import j$.util.Collection;
import j$.util.Objects;
import j$.util.stream.Stream;
/* compiled from: PG */
/* renamed from: jlx  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jlx implements lzc {
    public final /* synthetic */ jmd a;
    private final /* synthetic */ int b;

    public /* synthetic */ jlx(jmd jmdVar, int i) {
        this.b = i;
        this.a = jmdVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.b != 0) {
            lgq lgqVar = (lgq) obj;
            ((lpe) ((lpe) jmd.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/LanguagePackMaintenance", "purgeStalePacks", 154, "LanguagePackMaintenance.java")).z("Background deleting %d stale packs: %s", lgqVar.size(), jkw.a(lgqVar));
            Stream stream = Collection.EL.stream(lgqVar);
            jkz jkzVar = this.a.b;
            Objects.requireNonNull(jkzVar);
            return mgb.E((Iterable) stream.map(new jmb(jkzVar, 0)).collect(led.a));
        }
        int i = lgq.d;
        man I = mgb.I(lmc.a);
        boolean equals = ((jnl) obj).equals(jnl.MANUAL_UPDATES_ONLY);
        final jmd jmdVar = this.a;
        if (!equals) {
            jkz jkzVar2 = jmdVar.b;
            final man a = jkzVar2.a();
            final man d = jkzVar2.d();
            I = knj.L(a, d).n(new lzb() { // from class: jly
                @Override // defpackage.lzb
                public final man a() {
                    lhz G = lhz.G((lgq) mgb.P(a));
                    Stream filter = Collection.EL.stream(G).filter(new jma(lhz.G((lgq) mgb.P(d)), 1));
                    int i2 = lgq.d;
                    lgq lgqVar2 = (lgq) filter.collect(led.a);
                    ((lpe) ((lpe) jmd.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/LanguagePackMaintenance", "downloadNewPacks", 133, "LanguagePackMaintenance.java")).x("Background downloading %d packs, for an ideal set of %d total packs", lgqVar2.size(), G.size());
                    ((lpe) ((lpe) jmd.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/LanguagePackMaintenance", "downloadNewPacks", 136, "LanguagePackMaintenance.java")).v("Background downloading packs [%s]", jkw.a(lgqVar2));
                    ((lpe) ((lpe) jmd.a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/LanguagePackMaintenance", "downloadNewPacks", 137, "LanguagePackMaintenance.java")).v("Ideal set: [%s]", jkw.a(G));
                    Stream stream2 = Collection.EL.stream(lgqVar2);
                    jkz jkzVar3 = jmd.this.b;
                    Objects.requireNonNull(jkzVar3);
                    return mgb.E((Iterable) stream2.map(new jmb(jkzVar3, 1)).collect(led.a));
                }
            }, jmdVar.e);
        }
        return knj.L(I, knj.D(jmdVar.b.g(), new jlx(jmdVar, 1), jmdVar.e)).n(new lzb() { // from class: jlz
            @Override // defpackage.lzb
            public final man a() {
                return mai.a;
            }
        }, jmdVar.e);
    }
}
