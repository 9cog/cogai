package defpackage;
/* compiled from: PG */
/* renamed from: ejn  reason: default package */
/* loaded from: classes.dex */
final class ejn implements kza {
    public static final bhn b(lwk lwkVar) {
        lwi lwiVar;
        lwg lwgVar;
        lwi lwiVar2;
        lwg lwgVar2;
        mns createBuilder = bhn.a.createBuilder();
        if ((lwkVar.b & 1) != 0) {
            String str = lwkVar.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhn bhnVar = (bhn) createBuilder.b;
            str.getClass();
            bhnVar.b |= 1;
            bhnVar.c = str;
        }
        if ((lwkVar.b & 2) != 0) {
            String str2 = lwkVar.f;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhn bhnVar2 = (bhn) createBuilder.b;
            str2.getClass();
            bhnVar2.b |= 2;
            bhnVar2.d = str2;
        }
        if ((lwkVar.b & 4) != 0) {
            long j = lwkVar.g;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhn bhnVar3 = (bhn) createBuilder.b;
            bhnVar3.b |= 4;
            bhnVar3.e = j;
        }
        if ((lwkVar.b & 8) != 0) {
            long j2 = lwkVar.h;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhn bhnVar4 = (bhn) createBuilder.b;
            bhnVar4.b |= 8;
            bhnVar4.f = j2;
        }
        if ((lwkVar.b & 16) != 0) {
            long j3 = lwkVar.i;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bhn bhnVar5 = (bhn) createBuilder.b;
            bhnVar5.b |= 16;
            bhnVar5.g = j3;
        }
        kyv kyvVar = ejw.a;
        if (lwkVar.c == 7) {
            lwiVar = (lwi) lwkVar.d;
        } else {
            lwiVar = lwi.a;
        }
        if (lwiVar.b == 2) {
            lwgVar = (lwg) lwiVar.c;
        } else {
            lwgVar = lwg.a;
        }
        lwb b = lwb.b(lwgVar.c);
        if (b == null) {
            b = lwb.UNKNOWN;
        }
        mss mssVar = (mss) kyvVar.c(b);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bhn bhnVar6 = (bhn) createBuilder.b;
        bhnVar6.h = mssVar.k;
        bhnVar6.b |= 32;
        kyv kyvVar2 = ejw.b;
        if (lwkVar.c == 7) {
            lwiVar2 = (lwi) lwkVar.d;
        } else {
            lwiVar2 = lwi.a;
        }
        if (lwiVar2.b == 2) {
            lwgVar2 = (lwg) lwiVar2.c;
        } else {
            lwgVar2 = lwg.a;
        }
        lwf b2 = lwf.b(lwgVar2.d);
        if (b2 == null) {
            b2 = lwf.UNKNOWN;
        }
        msq msqVar = (msq) kyvVar2.c(b2);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bhn bhnVar7 = (bhn) createBuilder.b;
        bhnVar7.i = msqVar.x;
        bhnVar7.b |= 64;
        return (bhn) createBuilder.m();
    }

    @Override // defpackage.kza
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        throw null;
    }
}
