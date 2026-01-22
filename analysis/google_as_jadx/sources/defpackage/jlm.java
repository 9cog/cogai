package defpackage;

import j$.util.Optional;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jlm  reason: default package */
/* loaded from: classes.dex */
public final class jlm extends ogp implements oft {
    final /* synthetic */ jlp a;
    final /* synthetic */ jkw b;
    final /* synthetic */ Optional c;
    final /* synthetic */ kzi d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jlm(jlp jlpVar, jkw jkwVar, Optional optional, kzi kziVar) {
        super(1);
        this.a = jlpVar;
        this.b = jkwVar;
        this.c = optional;
        this.d = kziVar;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        Optional empty;
        Void r4 = (Void) obj;
        Optional empty2 = Optional.empty();
        ogo.d(empty2, "empty(...)");
        if (this.c.isPresent()) {
            Optional optional = this.c;
            mns createBuilder = huq.a.createBuilder();
            ogo.e(createBuilder, "builder");
            Object obj2 = optional.get();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            huq huqVar = (huq) createBuilder.b;
            huqVar.d = ((hun) obj2).d;
            huqVar.b |= 2;
            hup hupVar = hup.BLOCK_DOWNLOAD_LOWER_THRESHOLD;
            ogo.e(hupVar, "value");
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            huq huqVar2 = (huq) createBuilder.b;
            huqVar2.c = hupVar.d;
            huqVar2.b |= 1;
            mnz m = createBuilder.m();
            ogo.d(m, "build(...)");
            empty2 = Optional.of((huq) m);
        }
        jlp jlpVar = this.a;
        jkw jkwVar = this.b;
        jkr jkrVar = new jkr(empty2);
        kzi kziVar = this.d;
        if (kziVar.e()) {
            empty = Optional.of(kziVar.b());
        } else {
            empty = Optional.empty();
        }
        return jlpVar.b.i(jkwVar, jkrVar, empty);
    }
}
