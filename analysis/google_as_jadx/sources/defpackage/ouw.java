package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
/* compiled from: PG */
/* renamed from: ouw  reason: default package */
/* loaded from: classes.dex */
public final class ouw implements otk {
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ec, code lost:
        if (r9 >= 200) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0150 A[Catch: IOException -> 0x01a7, TryCatch #0 {IOException -> 0x01a7, blocks: (B:42:0x00c1, B:43:0x00c8, B:50:0x00ee, B:51:0x010e, B:53:0x013e, B:55:0x0150, B:63:0x0166, B:65:0x016a, B:69:0x0177, B:71:0x017d, B:72:0x0185, B:73:0x019c, B:57:0x015a, B:76:0x019f, B:77:0x01a6, B:52:0x011e), top: B:85:0x00c1, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016a A[Catch: IOException -> 0x01a7, TryCatch #0 {IOException -> 0x01a7, blocks: (B:42:0x00c1, B:43:0x00c8, B:50:0x00ee, B:51:0x010e, B:53:0x013e, B:55:0x0150, B:63:0x0166, B:65:0x016a, B:69:0x0177, B:71:0x017d, B:72:0x0185, B:73:0x019c, B:57:0x015a, B:76:0x019f, B:77:0x01a6, B:52:0x011e), top: B:85:0x00c1, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0177 A[Catch: IOException -> 0x01a7, TryCatch #0 {IOException -> 0x01a7, blocks: (B:42:0x00c1, B:43:0x00c8, B:50:0x00ee, B:51:0x010e, B:53:0x013e, B:55:0x0150, B:63:0x0166, B:65:0x016a, B:69:0x0177, B:71:0x017d, B:72:0x0185, B:73:0x019c, B:57:0x015a, B:76:0x019f, B:77:0x01a6, B:52:0x011e), top: B:85:0x00c1, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v16, types: [ouz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [ouz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [ouz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [ouz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12, types: [ouz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v22, types: [ouz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    @Override // defpackage.otk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ots a(ovb ovbVar) {
        otr otrVar;
        otr otrVar2;
        int i;
        ots a;
        otu otuVar;
        long j;
        otr otrVar3;
        oyz oyzVar = ovbVar.f;
        ogo.b(oyzVar);
        otp otpVar = ovbVar.b;
        otq otqVar = otpVar.d;
        long currentTimeMillis = System.currentTimeMillis();
        Long l = null;
        try {
            ogo.e(otpVar, "request");
            try {
                Object obj = oyzVar.e;
                Object obj2 = oyzVar.c;
                oyzVar.g.i(otpVar);
                ((otd) oyzVar.e).a((oum) oyzVar.c, otpVar);
                otrVar = nxl.F(otpVar.b);
            } catch (IOException e) {
                Object obj3 = oyzVar.e;
                Object obj4 = oyzVar.c;
                oyzVar.d(e);
                throw e;
            }
        } catch (IOException e2) {
            e = e2;
            otrVar = null;
        }
        try {
            if (otrVar != 0 && otqVar != null) {
                if (ogy.A("100-continue", otpVar.a("Expect"))) {
                    try {
                        oyzVar.g.h();
                        otrVar3 = oyzVar.a(true);
                    } catch (IOException e3) {
                        Object obj5 = oyzVar.e;
                        Object obj6 = oyzVar.c;
                        oyzVar.d(e3);
                        throw e3;
                    }
                } else {
                    otrVar3 = null;
                }
                if (otrVar3 == null) {
                    ogo.e(otpVar, "request");
                    oyzVar.b = false;
                    otq otqVar2 = otpVar.d;
                    ogo.b(otqVar2);
                    long a2 = otqVar2.a();
                    Object obj7 = oyzVar.e;
                    Object obj8 = oyzVar.c;
                    oyk br = obr.br(new oug(oyzVar, oyzVar.g.d(otpVar, a2), a2));
                    otqVar.b(br);
                    br.close();
                    otrVar = otrVar3;
                } else {
                    oyzVar.c();
                    otrVar = otrVar3;
                    if (!((oup) oyzVar.f).i()) {
                        oyzVar.b();
                        otrVar = otrVar3;
                    }
                }
            } else {
                oyzVar.c();
                otrVar = 0;
            }
            try {
                oyzVar.g.g();
                e = null;
                otrVar2 = otrVar;
            } catch (IOException e4) {
                Object obj9 = oyzVar.e;
                Object obj10 = oyzVar.c;
                oyzVar.d(e4);
                throw e4;
            }
        } catch (IOException e5) {
            e = e5;
            if (!(e instanceof ovn)) {
                otrVar2 = otrVar;
                if (!oyzVar.a) {
                    throw e;
                }
                if (otrVar2 == null) {
                }
                otrVar2.f(otpVar);
                otrVar2.b = ((oup) oyzVar.f).d;
                otrVar2.g = currentTimeMillis;
                otrVar2.h = System.currentTimeMillis();
                ots a3 = otrVar2.a();
                i = a3.d;
                if (i != 100) {
                }
                otr a4 = oyzVar.a(false);
                ogo.b(a4);
                a4.f(otpVar);
                a4.b = ((oup) oyzVar.f).d;
                a4.g = currentTimeMillis;
                a4.h = System.currentTimeMillis();
                a3 = a4.a();
                i = a3.d;
                ((otd) oyzVar.e).b((oum) oyzVar.c, a3);
                otr otrVar4 = new otr(a3);
                ots.a(a3, "Content-Type");
                long a5 = oyzVar.g.a(a3);
                otrVar4.c = new ovc(a5, new ozc(new ouh(oyzVar, oyzVar.g.e(a3), a5)));
                a = otrVar4.a();
                if (!ogy.A("close", a.a.a("Connection"))) {
                }
                oyzVar.b();
                if (i != 204) {
                }
                otuVar = a.g;
                if (otuVar != null) {
                }
                if (j > 0) {
                }
                return a;
            }
            throw e;
        }
        if (otrVar2 == null) {
            try {
                otrVar2 = oyzVar.a(false);
                ogo.b(otrVar2);
            } catch (IOException e6) {
                if (e != null) {
                    obr.m(e, e6);
                    throw e;
                }
                throw e6;
            }
        }
        otrVar2.f(otpVar);
        otrVar2.b = ((oup) oyzVar.f).d;
        otrVar2.g = currentTimeMillis;
        otrVar2.h = System.currentTimeMillis();
        ots a32 = otrVar2.a();
        i = a32.d;
        try {
            if (i != 100) {
                if (i < 102) {
                }
                ((otd) oyzVar.e).b((oum) oyzVar.c, a32);
                otr otrVar42 = new otr(a32);
                ots.a(a32, "Content-Type");
                long a52 = oyzVar.g.a(a32);
                otrVar42.c = new ovc(a52, new ozc(new ouh(oyzVar, oyzVar.g.e(a32), a52)));
                a = otrVar42.a();
                if (!ogy.A("close", a.a.a("Connection")) || ogy.A("close", ots.a(a, "Connection"))) {
                    oyzVar.b();
                }
                if (i != 204) {
                    if (i == 205) {
                        i = 205;
                    }
                    return a;
                }
                otuVar = a.g;
                if (otuVar != null) {
                    j = otuVar.a();
                } else {
                    j = -1;
                }
                if (j > 0) {
                    otu otuVar2 = a.g;
                    if (otuVar2 != null) {
                        l = Long.valueOf(otuVar2.a());
                    }
                    throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + l);
                }
                return a;
            }
            ots.a(a32, "Content-Type");
            long a522 = oyzVar.g.a(a32);
            otrVar42.c = new ovc(a522, new ozc(new ouh(oyzVar, oyzVar.g.e(a32), a522)));
            a = otrVar42.a();
            if (!ogy.A("close", a.a.a("Connection"))) {
            }
            oyzVar.b();
            if (i != 204) {
            }
            otuVar = a.g;
            if (otuVar != null) {
            }
            if (j > 0) {
            }
            return a;
        } catch (IOException e7) {
            Object obj11 = oyzVar.e;
            Object obj12 = oyzVar.c;
            oyzVar.d(e7);
            throw e7;
        }
        otr a42 = oyzVar.a(false);
        ogo.b(a42);
        a42.f(otpVar);
        a42.b = ((oup) oyzVar.f).d;
        a42.g = currentTimeMillis;
        a42.h = System.currentTimeMillis();
        a32 = a42.a();
        i = a32.d;
        ((otd) oyzVar.e).b((oum) oyzVar.c, a32);
        otr otrVar422 = new otr(a32);
    }
}
