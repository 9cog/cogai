package defpackage;
/* compiled from: PG */
/* renamed from: eje  reason: default package */
/* loaded from: classes.dex */
final class eje implements kza {
    public static final bhb b(lwk lwkVar) {
        lvv lvvVar;
        lvn lvnVar;
        mns createBuilder = bhb.a.createBuilder();
        if ((lwkVar.b & 1) != 0) {
            String str = lwkVar.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhb bhbVar = (bhb) createBuilder.b;
            str.getClass();
            bhbVar.b |= 1;
            bhbVar.c = str;
        }
        if ((lwkVar.b & 2) != 0) {
            String str2 = lwkVar.f;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhb bhbVar2 = (bhb) createBuilder.b;
            str2.getClass();
            bhbVar2.b |= 2;
            bhbVar2.d = str2;
        }
        if ((lwkVar.b & 4) != 0) {
            long j = lwkVar.g;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhb bhbVar3 = (bhb) createBuilder.b;
            bhbVar3.b |= 4;
            bhbVar3.e = j;
        }
        if ((lwkVar.b & 8) != 0) {
            long j2 = lwkVar.h;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhb bhbVar4 = (bhb) createBuilder.b;
            bhbVar4.b |= 8;
            bhbVar4.f = j2;
        }
        if ((lwkVar.b & 16) != 0) {
            long j3 = lwkVar.i;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhb bhbVar5 = (bhb) createBuilder.b;
            bhbVar5.b |= 16;
            bhbVar5.g = j3;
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
        bhb bhbVar6 = (bhb) createBuilder.b;
        bhbVar6.b |= 32;
        bhbVar6.h = i;
        return (bhb) createBuilder.m();
    }

    @Override // defpackage.kza
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        throw null;
    }
}
