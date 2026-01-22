package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: opv  reason: default package */
/* loaded from: classes.dex */
public final class opv extends ofb implements ofx {
    Object a;
    Object b;
    int c;
    int d;
    int e;
    final /* synthetic */ ooa[] f;
    final /* synthetic */ ofi g;
    final /* synthetic */ ofy h;
    final /* synthetic */ oob i;
    private /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public opv(ooa[] ooaVarArr, ofi ofiVar, ofy ofyVar, oob oobVar, oei oeiVar) {
        super(2, oeiVar);
        this.f = ooaVarArr;
        this.g = ofiVar;
        this.h = ofyVar;
        this.i = oobVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((opv) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008d A[LOOP:0: B:17:0x008d->B:23:0x00af, LOOP_START, PHI: r5 r6 
      PHI: (r5v5 odg) = (r5v4 odg), (r5v16 odg) binds: [B:16:0x008b, B:23:0x00af] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r6v3 int) = (r6v2 int), (r6v4 int) binds: [B:16:0x008b, B:23:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00df -> B:13:0x0071). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e2 -> B:13:0x0071). Please submit an issue!!! */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        int length;
        Object[] objArr;
        int i;
        Object obj2;
        ond ondVar;
        Object obj3;
        odg odgVar;
        ond ondVar2;
        Object obj4;
        oeq oeqVar = oeq.a;
        int i2 = this.e;
        if (i2 != 0) {
            if (i2 != 1) {
                i = this.d;
                length = this.c;
                Object obj5 = this.b;
                Object obj6 = this.a;
                objArr = (Object[]) this.j;
                obr.k(obj);
                obj4 = obj5;
                ondVar2 = obj6;
            } else {
                i = this.d;
                length = this.c;
                Object obj7 = this.b;
                Object obj8 = this.a;
                objArr = (Object[]) this.j;
                obr.k(obj);
                obj2 = ((onh) obj).b;
                obj3 = obj7;
                ondVar = obj8;
                odgVar = (odg) onh.a(obj2);
                if (odgVar != null) {
                    do {
                        int i3 = odgVar.a;
                        Object obj9 = objArr[i3];
                        objArr[i3] = odgVar.b;
                        if (obj9 == oqb.b) {
                            length--;
                        }
                        byte[] bArr = (byte[]) obj3;
                        if (bArr[i3] == i) {
                            break;
                        }
                        bArr[i3] = (byte) i;
                        odgVar = (odg) onh.a(ondVar.g());
                    } while (odgVar != null);
                    if (length == 0) {
                        Object a = this.g.a();
                        obr.bd(objArr, (Object[]) a, 0, 0, 14);
                        oob oobVar = this.i;
                        this.j = objArr;
                        this.a = ondVar;
                        this.b = obj3;
                        this.c = 0;
                        this.d = i;
                        this.e = 3;
                        auh auhVar = new auh(this);
                        auhVar.b = oobVar;
                        auhVar.c = a;
                        obj4 = obj3;
                        ondVar2 = ondVar;
                        if (auhVar.b(ocn.a) == oeqVar) {
                            return oeqVar;
                        }
                    } else {
                        obj4 = obj3;
                        ondVar2 = ondVar;
                    }
                }
                return ocn.a;
            }
        } else {
            obr.k(obj);
            okh okhVar = (okh) this.j;
            length = this.f.length;
            if (length != 0) {
                objArr = new Object[length];
                obr.aP(objArr, oqb.b, 0, objArr.length);
                ond B = ogo.B(length, 0, 6);
                AtomicInteger atomicInteger = new AtomicInteger(length);
                for (int i4 = 0; i4 < length; i4++) {
                    ogl.s(okhVar, null, null, new opu(this.f, i4, atomicInteger, B, null), 3);
                }
                i = 0;
                obj4 = new byte[length];
                ondVar2 = B;
            }
            return ocn.a;
        }
        this.j = objArr;
        this.a = ondVar2;
        this.b = obj4;
        this.c = length;
        i = (byte) (i + 1);
        this.d = i;
        this.e = 1;
        obj2 = ondVar2.d(this);
        obj3 = obj4;
        ondVar = ondVar2;
        if (obj2 == oeqVar) {
            return oeqVar;
        }
        odgVar = (odg) onh.a(obj2);
        if (odgVar != null) {
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        opv opvVar = new opv(this.f, this.g, this.h, this.i, oeiVar);
        opvVar.j = obj;
        return opvVar;
    }
}
