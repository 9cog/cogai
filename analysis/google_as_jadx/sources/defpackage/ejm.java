package defpackage;
/* compiled from: PG */
/* renamed from: ejm  reason: default package */
/* loaded from: classes.dex */
final class ejm implements kza {
    public static final bhm b(lwk lwkVar) {
        lvz lvzVar;
        lvz lvzVar2;
        lvy lvyVar;
        mns createBuilder = bhm.a.createBuilder();
        if ((lwkVar.b & 1) != 0) {
            String str = lwkVar.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhm bhmVar = (bhm) createBuilder.b;
            str.getClass();
            bhmVar.b |= 1;
            bhmVar.c = str;
        }
        if ((lwkVar.b & 2) != 0) {
            String str2 = lwkVar.f;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhm bhmVar2 = (bhm) createBuilder.b;
            str2.getClass();
            bhmVar2.b |= 2;
            bhmVar2.d = str2;
        }
        if ((lwkVar.b & 4) != 0) {
            long j = lwkVar.g;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhm bhmVar3 = (bhm) createBuilder.b;
            bhmVar3.b |= 4;
            bhmVar3.e = j;
        }
        if ((lwkVar.b & 8) != 0) {
            long j2 = lwkVar.h;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhm bhmVar4 = (bhm) createBuilder.b;
            bhmVar4.b |= 8;
            bhmVar4.f = j2;
        }
        if ((lwkVar.b & 16) != 0) {
            long j3 = lwkVar.i;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhm bhmVar5 = (bhm) createBuilder.b;
            bhmVar5.b |= 16;
            bhmVar5.g = j3;
        }
        if (lwkVar.c == 9) {
            lvzVar = (lvz) lwkVar.d;
        } else {
            lvzVar = lvz.a;
        }
        long j4 = lvzVar.e;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bhm bhmVar6 = (bhm) createBuilder.b;
        bhmVar6.b |= 32;
        bhmVar6.h = j4;
        if (lwkVar.c == 9) {
            lvzVar2 = (lvz) lwkVar.d;
        } else {
            lvzVar2 = lvz.a;
        }
        if (lvzVar2.c == 5) {
            lvyVar = (lvy) lvzVar2.d;
        } else {
            lvyVar = lvy.a;
        }
        long j5 = lvyVar.c;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bhm bhmVar7 = (bhm) createBuilder.b;
        bhmVar7.b |= 64;
        bhmVar7.i = j5;
        return (bhm) createBuilder.m();
    }

    @Override // defpackage.kza
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        throw null;
    }
}
