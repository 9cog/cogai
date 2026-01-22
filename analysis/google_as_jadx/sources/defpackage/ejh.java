package defpackage;
/* compiled from: PG */
/* renamed from: ejh  reason: default package */
/* loaded from: classes.dex */
final class ejh implements kza {
    public static final bhg b(lwk lwkVar) {
        lvv lvvVar;
        lvs lvsVar;
        mns createBuilder = bhg.a.createBuilder();
        if ((lwkVar.b & 1) != 0) {
            String str = lwkVar.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhg bhgVar = (bhg) createBuilder.b;
            str.getClass();
            bhgVar.b |= 1;
            bhgVar.c = str;
        }
        if ((lwkVar.b & 2) != 0) {
            String str2 = lwkVar.f;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhg bhgVar2 = (bhg) createBuilder.b;
            str2.getClass();
            bhgVar2.b |= 2;
            bhgVar2.d = str2;
        }
        if ((lwkVar.b & 4) != 0) {
            long j = lwkVar.g;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhg bhgVar3 = (bhg) createBuilder.b;
            bhgVar3.b |= 4;
            bhgVar3.e = j;
        }
        if ((lwkVar.b & 8) != 0) {
            long j2 = lwkVar.h;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhg bhgVar4 = (bhg) createBuilder.b;
            bhgVar4.b |= 8;
            bhgVar4.f = j2;
        }
        if ((lwkVar.b & 16) != 0) {
            long j3 = lwkVar.i;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhg bhgVar5 = (bhg) createBuilder.b;
            bhgVar5.b |= 16;
            bhgVar5.g = j3;
        }
        if (lwkVar.c == 10) {
            lvvVar = (lvv) lwkVar.d;
        } else {
            lvvVar = lvv.a;
        }
        if (lvvVar.b == 1) {
            lvsVar = (lvs) lvvVar.c;
        } else {
            lvsVar = lvs.a;
        }
        int i = (int) lvsVar.e;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bhg bhgVar6 = (bhg) createBuilder.b;
        bhgVar6.b |= 32;
        bhgVar6.h = i;
        return (bhg) createBuilder.m();
    }

    @Override // defpackage.kza
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        throw null;
    }
}
