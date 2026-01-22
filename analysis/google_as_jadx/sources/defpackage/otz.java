package defpackage;
/* compiled from: PG */
/* renamed from: otz  reason: default package */
/* loaded from: classes.dex */
public final class otz implements otk {
    /* JADX WARN: Removed duplicated region for block: B:101:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00fd A[SYNTHETIC] */
    @Override // defpackage.otk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ots a(ovb ovbVar) {
        String str;
        int i;
        int i2;
        String str2;
        int u;
        System.currentTimeMillis();
        otp otpVar = ovbVar.b;
        ogo.e(otpVar, "request");
        if (otpVar != null) {
            osq osqVar = otpVar.f;
            if (osqVar == null) {
                oth othVar = otpVar.c;
                int i3 = osq.b;
                int a = othVar.a();
                int i4 = 0;
                boolean z = true;
                String str3 = null;
                boolean z2 = false;
                boolean z3 = false;
                int i5 = -1;
                int i6 = -1;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                int i7 = -1;
                int i8 = -1;
                boolean z7 = false;
                boolean z8 = false;
                boolean z9 = false;
                while (i4 < a) {
                    String c = othVar.c(i4);
                    String d = othVar.d(i4);
                    if (ogy.A(c, "Cache-Control")) {
                        if (str3 == null) {
                            str3 = d;
                            i = 0;
                            while (i < d.length()) {
                                int u2 = okl.u(d, "=,;", i);
                                int i9 = u2 + 1;
                                String substring = d.substring(i, u2);
                                ogo.d(substring, "substring(...)");
                                String obj = ogy.p(substring).toString();
                                oth othVar2 = othVar;
                                if (u2 != d.length()) {
                                    i2 = a;
                                    if (d.charAt(u2) != ',' && d.charAt(u2) != ';') {
                                        byte[] bArr = oty.a;
                                        ogo.e(d, "<this>");
                                        int length = d.length();
                                        int i10 = i9;
                                        while (true) {
                                            if (i10 < length) {
                                                char charAt = d.charAt(i10);
                                                int i11 = length;
                                                if (charAt != ' ' && charAt != '\t') {
                                                    break;
                                                }
                                                i10++;
                                                length = i11;
                                            } else {
                                                i10 = d.length();
                                                break;
                                            }
                                        }
                                        if (i10 < d.length() && d.charAt(i10) == '\"') {
                                            int i12 = i10 + 1;
                                            int E = ogy.E(d, '\"', i12, 4);
                                            str2 = d.substring(i12, E);
                                            ogo.d(str2, "substring(...)");
                                            u = E + 1;
                                        } else {
                                            u = okl.u(d, ",;", i10);
                                            String substring2 = d.substring(i10, u);
                                            ogo.d(substring2, "substring(...)");
                                            str2 = ogy.p(substring2).toString();
                                        }
                                        i9 = u;
                                        if (!ogy.A("no-cache", obj)) {
                                            i = i9;
                                            othVar = othVar2;
                                            a = i2;
                                            z2 = true;
                                        } else if (ogy.A("no-store", obj)) {
                                            i = i9;
                                            othVar = othVar2;
                                            a = i2;
                                            z3 = true;
                                        } else {
                                            if (ogy.A("max-age", obj)) {
                                                i5 = oty.h(str2, -1);
                                            } else if (ogy.A("s-maxage", obj)) {
                                                i6 = oty.h(str2, -1);
                                            } else if (ogy.A("private", obj)) {
                                                i = i9;
                                                othVar = othVar2;
                                                a = i2;
                                                z4 = true;
                                            } else if (ogy.A("public", obj)) {
                                                i = i9;
                                                othVar = othVar2;
                                                a = i2;
                                                z5 = true;
                                            } else if (ogy.A("must-revalidate", obj)) {
                                                i = i9;
                                                othVar = othVar2;
                                                a = i2;
                                                z6 = true;
                                            } else if (ogy.A("max-stale", obj)) {
                                                i7 = oty.h(str2, Integer.MAX_VALUE);
                                            } else if (ogy.A("min-fresh", obj)) {
                                                i8 = oty.h(str2, -1);
                                            } else if (ogy.A("only-if-cached", obj)) {
                                                i = i9;
                                                othVar = othVar2;
                                                a = i2;
                                                z7 = true;
                                            } else if (ogy.A("no-transform", obj)) {
                                                i = i9;
                                                othVar = othVar2;
                                                a = i2;
                                                z8 = true;
                                            } else {
                                                boolean A = ogy.A("immutable", obj);
                                                i = i9;
                                                othVar = othVar2;
                                                if (!A) {
                                                    a = i2;
                                                } else {
                                                    a = i2;
                                                    z9 = true;
                                                }
                                            }
                                            i = i9;
                                            othVar = othVar2;
                                            a = i2;
                                        }
                                    }
                                } else {
                                    i2 = a;
                                }
                                str2 = null;
                                if (!ogy.A("no-cache", obj)) {
                                }
                            }
                            i4++;
                            othVar = othVar;
                            a = a;
                        }
                    } else if (!ogy.A(c, "Pragma")) {
                        i4++;
                        othVar = othVar;
                        a = a;
                    }
                    z = false;
                    i = 0;
                    while (i < d.length()) {
                    }
                    i4++;
                    othVar = othVar;
                    a = a;
                }
                if (true != z) {
                    str = null;
                } else {
                    str = str3;
                }
                osqVar = new osq(z2, z3, i5, i6, z4, z5, z6, i7, i8, z7, z8, z9, str);
                otpVar.f = osqVar;
            }
            if (osqVar.a) {
                otpVar = null;
            }
        }
        if (otpVar != null) {
            ots a2 = ovbVar.a(otpVar);
            otr otrVar = new otr(a2);
            ots I = nxl.I(null);
            otr.b("cacheResponse", I);
            otrVar.e = I;
            ots I2 = nxl.I(a2);
            otr.b("networkResponse", I2);
            otrVar.d = I2;
            return otrVar.a();
        }
        otr otrVar2 = new otr();
        otrVar2.f(ovbVar.b);
        otrVar2.e(otn.b);
        otrVar2.a = 504;
        otrVar2.d("Unsatisfiable Request (only-if-cached)");
        otrVar2.c = oty.c;
        otrVar2.g = -1L;
        otrVar2.h = System.currentTimeMillis();
        return otrVar2.a();
    }
}
