package defpackage;
/* compiled from: PG */
/* renamed from: ejl  reason: default package */
/* loaded from: classes.dex */
final class ejl implements kza {
    public static final bhl b(lwk lwkVar) {
        lvz lvzVar;
        mns createBuilder = bhl.a.createBuilder();
        if ((lwkVar.b & 1) != 0) {
            String str = lwkVar.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhl bhlVar = (bhl) createBuilder.b;
            str.getClass();
            bhlVar.b |= 1;
            bhlVar.c = str;
        }
        if ((lwkVar.b & 2) != 0) {
            String str2 = lwkVar.f;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhl bhlVar2 = (bhl) createBuilder.b;
            str2.getClass();
            bhlVar2.b |= 2;
            bhlVar2.d = str2;
        }
        if ((lwkVar.b & 4) != 0) {
            long j = lwkVar.g;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhl bhlVar3 = (bhl) createBuilder.b;
            bhlVar3.b |= 4;
            bhlVar3.e = j;
        }
        if ((lwkVar.b & 8) != 0) {
            long j2 = lwkVar.h;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhl bhlVar4 = (bhl) createBuilder.b;
            bhlVar4.b |= 8;
            bhlVar4.f = j2;
        }
        if ((lwkVar.b & 16) != 0) {
            long j3 = lwkVar.i;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhl bhlVar5 = (bhl) createBuilder.b;
            bhlVar5.b |= 16;
            bhlVar5.g = j3;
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
        bhl bhlVar6 = (bhl) createBuilder.b;
        bhlVar6.b |= 32;
        bhlVar6.h = j4;
        return (bhl) createBuilder.m();
    }

    @Override // defpackage.kza
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        throw null;
    }
}
