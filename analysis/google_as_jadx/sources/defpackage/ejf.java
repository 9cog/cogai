package defpackage;
/* compiled from: PG */
/* renamed from: ejf  reason: default package */
/* loaded from: classes.dex */
final class ejf implements kza {
    public static final bhe b(lwk lwkVar) {
        lvv lvvVar;
        lvs lvsVar;
        mns createBuilder = bhe.a.createBuilder();
        if ((lwkVar.b & 1) != 0) {
            String str = lwkVar.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhe bheVar = (bhe) createBuilder.b;
            str.getClass();
            bheVar.b |= 1;
            bheVar.c = str;
        }
        if ((lwkVar.b & 2) != 0) {
            String str2 = lwkVar.f;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhe bheVar2 = (bhe) createBuilder.b;
            str2.getClass();
            bheVar2.b |= 2;
            bheVar2.d = str2;
        }
        if ((lwkVar.b & 4) != 0) {
            long j = lwkVar.g;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhe bheVar3 = (bhe) createBuilder.b;
            bheVar3.b |= 4;
            bheVar3.e = j;
        }
        if ((lwkVar.b & 8) != 0) {
            long j2 = lwkVar.h;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhe bheVar4 = (bhe) createBuilder.b;
            bheVar4.b |= 8;
            bheVar4.f = j2;
        }
        if ((lwkVar.b & 16) != 0) {
            long j3 = lwkVar.i;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhe bheVar5 = (bhe) createBuilder.b;
            bheVar5.b |= 16;
            bheVar5.g = j3;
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
        bhe bheVar6 = (bhe) createBuilder.b;
        bheVar6.b |= 32;
        bheVar6.h = i;
        return (bhe) createBuilder.m();
    }

    @Override // defpackage.kza
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        throw null;
    }
}
