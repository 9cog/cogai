package defpackage;
/* compiled from: PG */
/* renamed from: eji  reason: default package */
/* loaded from: classes.dex */
final class eji implements kza {
    public static final bhh b(lwk lwkVar) {
        lvv lvvVar;
        lvn lvnVar;
        mns createBuilder = bhh.a.createBuilder();
        if ((lwkVar.b & 1) != 0) {
            String str = lwkVar.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhh bhhVar = (bhh) createBuilder.b;
            str.getClass();
            bhhVar.b |= 1;
            bhhVar.c = str;
        }
        if ((lwkVar.b & 2) != 0) {
            String str2 = lwkVar.f;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhh bhhVar2 = (bhh) createBuilder.b;
            str2.getClass();
            bhhVar2.b |= 2;
            bhhVar2.d = str2;
        }
        if ((lwkVar.b & 4) != 0) {
            long j = lwkVar.g;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhh bhhVar3 = (bhh) createBuilder.b;
            bhhVar3.b |= 4;
            bhhVar3.e = j;
        }
        if ((lwkVar.b & 8) != 0) {
            long j2 = lwkVar.h;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhh bhhVar4 = (bhh) createBuilder.b;
            bhhVar4.b |= 8;
            bhhVar4.f = j2;
        }
        if ((lwkVar.b & 16) != 0) {
            long j3 = lwkVar.i;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhh bhhVar5 = (bhh) createBuilder.b;
            bhhVar5.b |= 16;
            bhhVar5.g = j3;
        }
        if (lwkVar.c == 10) {
            lvvVar = (lvv) lwkVar.d;
        } else {
            lvvVar = lvv.a;
        }
        if (lvvVar.b == 2) {
            lvnVar = (lvn) lvvVar.c;
        } else {
            lvnVar = lvn.a;
        }
        int i = (int) lvnVar.e;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bhh bhhVar6 = (bhh) createBuilder.b;
        bhhVar6.b |= 32;
        bhhVar6.h = i;
        return (bhh) createBuilder.m();
    }

    @Override // defpackage.kza
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        throw null;
    }
}
