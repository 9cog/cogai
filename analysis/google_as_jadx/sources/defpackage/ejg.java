package defpackage;
/* compiled from: PG */
/* renamed from: ejg  reason: default package */
/* loaded from: classes.dex */
final class ejg implements kza {
    public static final bhf b(lwk lwkVar) {
        lvv lvvVar;
        lvn lvnVar;
        mns createBuilder = bhf.a.createBuilder();
        if ((lwkVar.b & 1) != 0) {
            String str = lwkVar.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhf bhfVar = (bhf) createBuilder.b;
            str.getClass();
            bhfVar.b |= 1;
            bhfVar.c = str;
        }
        if ((lwkVar.b & 2) != 0) {
            String str2 = lwkVar.f;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhf bhfVar2 = (bhf) createBuilder.b;
            str2.getClass();
            bhfVar2.b |= 2;
            bhfVar2.d = str2;
        }
        if ((lwkVar.b & 4) != 0) {
            long j = lwkVar.g;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhf bhfVar3 = (bhf) createBuilder.b;
            bhfVar3.b |= 4;
            bhfVar3.e = j;
        }
        if ((lwkVar.b & 8) != 0) {
            long j2 = lwkVar.h;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhf bhfVar4 = (bhf) createBuilder.b;
            bhfVar4.b |= 8;
            bhfVar4.f = j2;
        }
        if ((lwkVar.b & 16) != 0) {
            long j3 = lwkVar.i;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhf bhfVar5 = (bhf) createBuilder.b;
            bhfVar5.b |= 16;
            bhfVar5.g = j3;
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
        bhf bhfVar6 = (bhf) createBuilder.b;
        bhfVar6.b |= 32;
        bhfVar6.h = i;
        return (bhf) createBuilder.m();
    }

    @Override // defpackage.kza
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        throw null;
    }
}
