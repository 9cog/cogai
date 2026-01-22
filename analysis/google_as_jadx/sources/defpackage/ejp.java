package defpackage;
/* compiled from: PG */
/* renamed from: ejp  reason: default package */
/* loaded from: classes.dex */
final class ejp implements kza {
    public static final bhp b(lwk lwkVar) {
        lwe lweVar;
        lwd lwdVar;
        lwe lweVar2;
        lwd lwdVar2;
        mns createBuilder = bhp.a.createBuilder();
        if ((lwkVar.b & 1) != 0) {
            String str = lwkVar.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhp bhpVar = (bhp) createBuilder.b;
            str.getClass();
            bhpVar.b |= 1;
            bhpVar.c = str;
        }
        if ((lwkVar.b & 2) != 0) {
            String str2 = lwkVar.f;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhp bhpVar2 = (bhp) createBuilder.b;
            str2.getClass();
            bhpVar2.b |= 2;
            bhpVar2.d = str2;
        }
        if ((lwkVar.b & 4) != 0) {
            long j = lwkVar.g;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhp bhpVar3 = (bhp) createBuilder.b;
            bhpVar3.b |= 4;
            bhpVar3.e = j;
        }
        if ((lwkVar.b & 8) != 0) {
            long j2 = lwkVar.h;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhp bhpVar4 = (bhp) createBuilder.b;
            bhpVar4.b |= 8;
            bhpVar4.f = j2;
        }
        if ((lwkVar.b & 16) != 0) {
            long j3 = lwkVar.i;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhp bhpVar5 = (bhp) createBuilder.b;
            bhpVar5.b |= 16;
            bhpVar5.g = j3;
        }
        kyv kyvVar = ejw.a;
        if (lwkVar.c == 8) {
            lweVar = (lwe) lwkVar.d;
        } else {
            lweVar = lwe.a;
        }
        if (lweVar.b == 2) {
            lwdVar = (lwd) lweVar.c;
        } else {
            lwdVar = lwd.a;
        }
        lwb b = lwb.b(lwdVar.c);
        if (b == null) {
            b = lwb.UNKNOWN;
        }
        mss mssVar = (mss) kyvVar.c(b);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bhp bhpVar6 = (bhp) mnzVar;
        bhpVar6.h = mssVar.k;
        bhpVar6.b |= 32;
        if (lwkVar.c == 8) {
            lweVar2 = (lwe) lwkVar.d;
        } else {
            lweVar2 = lwe.a;
        }
        if (lweVar2.b == 2) {
            lwdVar2 = (lwd) lweVar2.c;
        } else {
            lwdVar2 = lwd.a;
        }
        long j4 = lwdVar2.d;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        bhp bhpVar7 = (bhp) createBuilder.b;
        bhpVar7.b |= 64;
        bhpVar7.i = j4;
        return (bhp) createBuilder.m();
    }

    @Override // defpackage.kza
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        throw null;
    }
}
