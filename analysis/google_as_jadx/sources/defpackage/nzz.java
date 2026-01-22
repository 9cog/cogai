package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* renamed from: nzz  reason: default package */
/* loaded from: classes.dex */
public final class nzz {
    public final oyl b;
    nzy[] e;
    int f;
    public final List a = new ArrayList();
    int g = 0;
    int h = 0;
    public int c = 4096;
    public int d = 4096;

    public nzz(ozi oziVar) {
        nzy[] nzyVarArr = new nzy[8];
        this.e = nzyVarArr;
        this.f = nzyVarArr.length - 1;
        this.b = new ozc(oziVar);
    }

    public static final boolean g(int i) {
        if (i >= 0) {
            int length = oab.b.length;
            if (i <= 60) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final int h() {
        return this.b.d() & 255;
    }

    private final void i() {
        Arrays.fill(this.e, (Object) null);
        this.f = this.e.length - 1;
        this.g = 0;
        this.h = 0;
    }

    private final void j(int i) {
        int i2;
        if (i > 0) {
            int length = this.e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = this.e[length].h;
                i -= i4;
                this.h -= i4;
                this.g--;
                i3++;
                length--;
            }
            nzy[] nzyVarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(nzyVarArr, i5, nzyVarArr, i5 + i3, this.g);
            this.f += i3;
        }
    }

    public final int a(int i) {
        return this.f + 1 + i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int b(int i, int i2) {
        int i3 = i & i2;
        if (i3 >= i2) {
            int i4 = 0;
            while (true) {
                int h = h();
                if ((h & 128) != 0) {
                    i2 += (h & 127) << i4;
                    i4 += 7;
                } else {
                    return i2 + (h << i4);
                }
            }
        } else {
            return i3;
        }
    }

    public final oym c(int i) {
        if (g(i)) {
            return oab.b[i].f;
        }
        int length = oab.b.length;
        int a = a(i - 61);
        if (a >= 0) {
            nzy[] nzyVarArr = this.e;
            if (a < nzyVarArr.length) {
                return nzyVarArr[a].f;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final oym d() {
        int i;
        int h = h();
        int i2 = h & 128;
        long b = b(h, 127);
        if (i2 == 128) {
            oyl oylVar = this.b;
            oah oahVar = oah.a;
            byte[] C = oylVar.C(b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            oa oaVar = oahVar.b;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i3 < C.length) {
                int i6 = C[i3] & 255;
                int i7 = i4 << 8;
                i5 += 8;
                while (true) {
                    i = i7 | i6;
                    if (i5 >= 8) {
                        int i8 = i5 - 8;
                        oaVar = ((oa[]) oaVar.c)[(i >>> i8) & 255];
                        if (oaVar.c == null) {
                            byteArrayOutputStream.write(oaVar.b);
                            i5 -= oaVar.a;
                            oaVar = oahVar.b;
                        } else {
                            i5 = i8;
                        }
                    }
                }
                i3++;
                i4 = i;
            }
            while (i5 > 0) {
                oa oaVar2 = ((oa[]) oaVar.c)[(i4 << (8 - i5)) & 255];
                if (oaVar2.c != null || oaVar2.a > i5) {
                    break;
                }
                byteArrayOutputStream.write(oaVar2.b);
                i5 -= oaVar2.a;
                oaVar = oahVar.b;
            }
            return oym.f(byteArrayOutputStream.toByteArray());
        }
        return this.b.q(b);
    }

    public final void e() {
        int i = this.d;
        int i2 = this.h;
        if (i < i2) {
            if (i == 0) {
                i();
            } else {
                j(i2 - i);
            }
        }
    }

    public final void f(nzy nzyVar) {
        this.a.add(nzyVar);
        int i = nzyVar.h;
        int i2 = this.d;
        if (i > i2) {
            i();
            return;
        }
        j((this.h + i) - i2);
        int i3 = this.g + 1;
        nzy[] nzyVarArr = this.e;
        int length = nzyVarArr.length;
        if (i3 > length) {
            nzy[] nzyVarArr2 = new nzy[length + length];
            System.arraycopy(nzyVarArr, 0, nzyVarArr2, length, length);
            this.f = this.e.length - 1;
            this.e = nzyVarArr2;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        this.e[i4] = nzyVar;
        this.g++;
        this.h += i;
    }
}
