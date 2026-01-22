package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: ovq  reason: default package */
/* loaded from: classes.dex */
public final class ovq {
    public int a = 4096;
    public final List b = new ArrayList();
    public final oyl c;
    public ovp[] d;
    public int e;
    public int f;
    private int g;

    public ovq(ozi oziVar) {
        this.c = new ozc(oziVar);
        ovp[] ovpVarArr = new ovp[8];
        this.d = ovpVarArr;
        this.g = ovpVarArr.length - 1;
    }

    public static final boolean h(int i) {
        if (i >= 0) {
            ovp[] ovpVarArr = ovs.a;
            int length = ovs.a.length;
            if (i <= 60) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final int i() {
        return oty.z(this.c.d());
    }

    public final int a(int i) {
        return this.g + 1 + i;
    }

    public final int b(int i, int i2) {
        int i3 = i & i2;
        if (i3 >= i2) {
            int i4 = 0;
            while (true) {
                int i5 = i();
                if ((i5 & 128) != 0) {
                    i2 += (i5 & 127) << i4;
                    i4 += 7;
                } else {
                    return i2 + (i5 << i4);
                }
            }
        } else {
            return i3;
        }
    }

    public final oym c(int i) {
        if (h(i)) {
            ovp[] ovpVarArr = ovs.a;
            return ovs.a[i].g;
        }
        ovp[] ovpVarArr2 = ovs.a;
        int length = ovs.a.length;
        int a = a(i - 61);
        if (a >= 0) {
            ovp[] ovpVarArr3 = this.d;
            if (a < ovpVarArr3.length) {
                ovp ovpVar = ovpVarArr3[a];
                ogo.b(ovpVar);
                return ovpVar.g;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public final oym d() {
        int i;
        int i2 = i();
        int i3 = i2 & 128;
        long b = b(i2, 127);
        if (i3 == 128) {
            oyj oyjVar = new oyj();
            int[] iArr = ows.a;
            oyl oylVar = this.c;
            oa oaVar = ows.c;
            int i4 = 0;
            long j = 0;
            int i5 = 0;
            while (j < b) {
                int z = oty.z(oylVar.d());
                int i6 = i4 << 8;
                i5 += 8;
                while (true) {
                    i = i6 | z;
                    if (i5 >= 8) {
                        int i7 = i5 - 8;
                        Object obj = oaVar.c;
                        ogo.b(obj);
                        oaVar = ((oa[]) obj)[(i >>> i7) & 255];
                        ogo.b(oaVar);
                        if (oaVar.c == null) {
                            oyjVar.I(oaVar.b);
                            i5 -= oaVar.a;
                            oaVar = ows.c;
                        } else {
                            i5 = i7;
                        }
                    }
                }
                j++;
                i4 = i;
            }
            while (i5 > 0) {
                Object obj2 = oaVar.c;
                ogo.b(obj2);
                oa oaVar2 = ((oa[]) obj2)[(i4 << (8 - i5)) & 255];
                ogo.b(oaVar2);
                if (oaVar2.c != null || oaVar2.a > i5) {
                    break;
                }
                oyjVar.I(oaVar2.b);
                i5 -= oaVar2.a;
                oaVar = ows.c;
            }
            return oyjVar.p();
        }
        return this.c.q(b);
    }

    public final void e() {
        obr.aP(r0, null, 0, this.d.length);
        this.g = this.d.length - 1;
        this.e = 0;
        this.f = 0;
    }

    public final void f(int i) {
        int i2;
        if (i > 0) {
            int length = this.d.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.g;
                if (length < i2 || i <= 0) {
                    break;
                }
                ovp ovpVar = this.d[length];
                ogo.b(ovpVar);
                int i4 = ovpVar.i;
                i -= i4;
                this.f -= i4;
                this.e--;
                i3++;
                length--;
            }
            ovp[] ovpVarArr = this.d;
            int i5 = i2 + 1;
            System.arraycopy(ovpVarArr, i5, ovpVarArr, i5 + i3, this.e);
            this.g += i3;
        }
    }

    public final void g(ovp ovpVar) {
        this.b.add(ovpVar);
        int i = ovpVar.i;
        int i2 = this.a;
        if (i > i2) {
            e();
            return;
        }
        f((this.f + i) - i2);
        int i3 = this.e + 1;
        ovp[] ovpVarArr = this.d;
        int length = ovpVarArr.length;
        if (i3 > length) {
            ovp[] ovpVarArr2 = new ovp[length + length];
            System.arraycopy(ovpVarArr, 0, ovpVarArr2, length, length);
            this.g = this.d.length - 1;
            this.d = ovpVarArr2;
        }
        int i4 = this.g;
        this.g = i4 - 1;
        this.d[i4] = ovpVar;
        this.e++;
        this.f += i;
    }
}
