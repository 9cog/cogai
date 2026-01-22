package defpackage;
/* compiled from: PG */
/* renamed from: ejo  reason: default package */
/* loaded from: classes.dex */
final class ejo implements kza {
    public static final bho b(lwk lwkVar) {
        lwe lweVar;
        lwc lwcVar;
        mns createBuilder = bho.a.createBuilder();
        if ((lwkVar.b & 1) != 0) {
            String str = lwkVar.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bho bhoVar = (bho) createBuilder.b;
            str.getClass();
            bhoVar.b |= 1;
            bhoVar.c = str;
        }
        if ((lwkVar.b & 2) != 0) {
            String str2 = lwkVar.f;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bho bhoVar2 = (bho) createBuilder.b;
            str2.getClass();
            bhoVar2.b |= 2;
            bhoVar2.d = str2;
        }
        if ((lwkVar.b & 4) != 0) {
            long j = lwkVar.g;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bho bhoVar3 = (bho) createBuilder.b;
            bhoVar3.b |= 4;
            bhoVar3.e = j;
        }
        if ((lwkVar.b & 8) != 0) {
            long j2 = lwkVar.h;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bho bhoVar4 = (bho) createBuilder.b;
            bhoVar4.b |= 8;
            bhoVar4.f = j2;
        }
        if ((lwkVar.b & 16) != 0) {
            long j3 = lwkVar.i;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bho bhoVar5 = (bho) createBuilder.b;
            bhoVar5.b |= 16;
            bhoVar5.g = j3;
        }
        kyv kyvVar = ejw.a;
        if (lwkVar.c == 8) {
            lweVar = (lwe) lwkVar.d;
        } else {
            lweVar = lwe.a;
        }
        if (lweVar.b == 1) {
            lwcVar = (lwc) lweVar.c;
        } else {
            lwcVar = lwc.a;
        }
        lwb b = lwb.b(lwcVar.c);
        if (b == null) {
            b = lwb.UNKNOWN;
        }
        mss mssVar = (mss) kyvVar.c(b);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bho bhoVar6 = (bho) createBuilder.b;
        bhoVar6.h = mssVar.k;
        bhoVar6.b |= 32;
        return (bho) createBuilder.m();
    }

    @Override // defpackage.kza
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        throw null;
    }
}
