package defpackage;
/* compiled from: PG */
/* renamed from: ezs  reason: default package */
/* loaded from: classes.dex */
public final class ezs extends ofb implements ofx {
    final /* synthetic */ egr a;
    final /* synthetic */ long b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezs(egr egrVar, long j, oei oeiVar, int i) {
        super(2, oeiVar);
        this.c = i;
        this.a = egrVar;
        this.b = j;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.c != 0) {
            return ((ezs) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((ezs) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.c != 0) {
            obr.k(obj);
            mns createBuilder = bgm.a.createBuilder();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            bgm bgmVar = (bgm) mnzVar;
            bgmVar.c = 1;
            bgmVar.b |= 1;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar2 = createBuilder.b;
            bgm bgmVar2 = (bgm) mnzVar2;
            bgmVar2.d = 1;
            bgmVar2.b = 2 | bgmVar2.b;
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            long j = this.b;
            bgm bgmVar3 = (bgm) createBuilder.b;
            bgmVar3.b |= 4;
            bgmVar3.e = j;
            this.a.l((bgm) createBuilder.m());
            return ocn.a;
        }
        obr.k(obj);
        mns createBuilder2 = bgm.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar3 = createBuilder2.b;
        bgm bgmVar4 = (bgm) mnzVar3;
        bgmVar4.c = 1;
        bgmVar4.b = 1 | bgmVar4.b;
        if (!mnzVar3.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar4 = createBuilder2.b;
        bgm bgmVar5 = (bgm) mnzVar4;
        bgmVar5.d = 2;
        bgmVar5.b = 2 | bgmVar5.b;
        if (!mnzVar4.isMutable()) {
            createBuilder2.o();
        }
        long j2 = this.b;
        bgm bgmVar6 = (bgm) createBuilder2.b;
        bgmVar6.b |= 4;
        bgmVar6.e = j2;
        this.a.l((bgm) createBuilder2.m());
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.c != 0) {
            return new ezs(this.a, this.b, oeiVar, 1, null);
        }
        return new ezs(this.a, this.b, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezs(egr egrVar, long j, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.c = i;
        this.a = egrVar;
        this.b = j;
    }
}
