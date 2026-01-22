package defpackage;
/* compiled from: PG */
/* renamed from: ejk  reason: default package */
/* loaded from: classes.dex */
final class ejk implements kza {
    public static final bhk b(lwk lwkVar) {
        lvz lvzVar;
        mns createBuilder = bhk.a.createBuilder();
        if ((lwkVar.b & 1) != 0) {
            String str = lwkVar.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhk bhkVar = (bhk) createBuilder.b;
            str.getClass();
            bhkVar.b |= 1;
            bhkVar.c = str;
        }
        if ((lwkVar.b & 2) != 0) {
            String str2 = lwkVar.f;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhk bhkVar2 = (bhk) createBuilder.b;
            str2.getClass();
            bhkVar2.b |= 2;
            bhkVar2.d = str2;
        }
        if ((lwkVar.b & 4) != 0) {
            long j = lwkVar.g;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhk bhkVar3 = (bhk) createBuilder.b;
            bhkVar3.b |= 4;
            bhkVar3.e = j;
        }
        if ((lwkVar.b & 8) != 0) {
            long j2 = lwkVar.h;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhk bhkVar4 = (bhk) createBuilder.b;
            bhkVar4.b |= 8;
            bhkVar4.f = j2;
        }
        if ((lwkVar.b & 16) != 0) {
            long j3 = lwkVar.i;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhk bhkVar5 = (bhk) createBuilder.b;
            bhkVar5.b |= 16;
            bhkVar5.g = j3;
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
        bhk bhkVar6 = (bhk) createBuilder.b;
        bhkVar6.b |= 32;
        bhkVar6.h = j4;
        return (bhk) createBuilder.m();
    }

    @Override // defpackage.kza
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        throw null;
    }
}
