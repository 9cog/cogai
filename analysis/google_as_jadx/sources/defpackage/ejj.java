package defpackage;
/* compiled from: PG */
/* renamed from: ejj  reason: default package */
/* loaded from: classes.dex */
final class ejj implements kza {
    public static final bhi b(lwk lwkVar) {
        lvv lvvVar;
        lvu lvuVar;
        mns createBuilder = bhi.a.createBuilder();
        if ((lwkVar.b & 1) != 0) {
            String str = lwkVar.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhi bhiVar = (bhi) createBuilder.b;
            str.getClass();
            bhiVar.b |= 1;
            bhiVar.c = str;
        }
        if ((lwkVar.b & 2) != 0) {
            String str2 = lwkVar.f;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhi bhiVar2 = (bhi) createBuilder.b;
            str2.getClass();
            bhiVar2.b |= 2;
            bhiVar2.d = str2;
        }
        if ((lwkVar.b & 4) != 0) {
            long j = lwkVar.g;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhi bhiVar3 = (bhi) createBuilder.b;
            bhiVar3.b |= 4;
            bhiVar3.e = j;
        }
        if ((lwkVar.b & 8) != 0) {
            long j2 = lwkVar.h;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhi bhiVar4 = (bhi) createBuilder.b;
            bhiVar4.b |= 8;
            bhiVar4.f = j2;
        }
        if ((lwkVar.b & 16) != 0) {
            long j3 = lwkVar.i;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhi bhiVar5 = (bhi) createBuilder.b;
            bhiVar5.b |= 16;
            bhiVar5.g = j3;
        }
        kyv kyvVar = ejw.c;
        if (lwkVar.c == 10) {
            lvvVar = (lvv) lwkVar.d;
        } else {
            lvvVar = lvv.a;
        }
        if (lvvVar.b == 3) {
            lvuVar = (lvu) lvvVar.c;
        } else {
            lvuVar = lvu.a;
        }
        lvt b = lvt.b(lvuVar.c);
        if (b == null) {
            b = lvt.UNKNOWN;
        }
        mst mstVar = (mst) kyvVar.c(b);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bhi bhiVar6 = (bhi) createBuilder.b;
        bhiVar6.h = mstVar.f;
        bhiVar6.b |= 32;
        return (bhi) createBuilder.m();
    }

    @Override // defpackage.kza
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        throw null;
    }
}
