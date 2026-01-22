package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: ovr  reason: default package */
/* loaded from: classes.dex */
public final class ovr {
    public final oyj a;
    public boolean c;
    public ovp[] e;
    public int f;
    public int g;
    public int h;
    public int b = Integer.MAX_VALUE;
    public int d = 4096;

    public ovr(oyj oyjVar) {
        this.a = oyjVar;
        ovp[] ovpVarArr = new ovp[8];
        this.e = ovpVarArr;
        this.f = ovpVarArr.length - 1;
    }

    public final void a() {
        obr.aP(r0, null, 0, this.e.length);
        this.f = this.e.length - 1;
        this.g = 0;
        this.h = 0;
    }

    public final void b(ovp ovpVar) {
        int i = ovpVar.i;
        int i2 = this.d;
        if (i > i2) {
            a();
            return;
        }
        e((this.h + i) - i2);
        int i3 = this.g + 1;
        ovp[] ovpVarArr = this.e;
        int length = ovpVarArr.length;
        if (i3 > length) {
            ovp[] ovpVarArr2 = new ovp[length + length];
            System.arraycopy(ovpVarArr, 0, ovpVarArr2, length, length);
            this.f = this.e.length - 1;
            this.e = ovpVarArr2;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        this.e[i4] = ovpVar;
        this.g++;
        this.h += i;
    }

    public final void c(oym oymVar) {
        long j;
        ogo.e(oymVar, "data");
        int[] iArr = ows.a;
        ogo.e(oymVar, "bytes");
        int i = 0;
        long j2 = 0;
        for (int i2 = 0; i2 < oymVar.b(); i2++) {
            j2 += ows.b[oty.z(oymVar.a(i2))];
        }
        if (((int) ((j2 + 7) >> 3)) < oymVar.b()) {
            oyj oyjVar = new oyj();
            ogo.e(oymVar, "source");
            int b = oymVar.b();
            long j3 = 0;
            int i3 = 0;
            while (i < b) {
                int z = oty.z(oymVar.a(i));
                int i4 = ows.a[z];
                byte b2 = ows.b[z];
                long j4 = j3 << b2;
                long j5 = i4;
                i3 += b2;
                while (true) {
                    j = j4 | j5;
                    if (i3 >= 8) {
                        i3 = (i3 == true ? 1 : 0) - 8;
                        oyjVar.I((int) (j >> i3));
                    }
                }
                i++;
                j3 = j;
            }
            if (i3 > 0) {
                oyjVar.I((int) ((255 >>> i3) | (j3 << (8 - i3))));
            }
            oym p = oyjVar.p();
            d(p.b(), 127, 128);
            this.a.E(p);
            return;
        }
        d(oymVar.b(), 127, 0);
        this.a.E(oymVar);
    }

    public final void d(int i, int i2, int i3) {
        if (i < i2) {
            this.a.I(i | i3);
            return;
        }
        this.a.I(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            this.a.I(128 | (i4 & 127));
            i4 >>>= 7;
        }
        this.a.I(i4);
    }

    public final void e(int i) {
        int i2;
        if (i > 0) {
            int length = this.e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                ovp ovpVar = this.e[length];
                ogo.b(ovpVar);
                i -= ovpVar.i;
                int i4 = this.h;
                ovp ovpVar2 = this.e[length];
                ogo.b(ovpVar2);
                this.h = i4 - ovpVar2.i;
                this.g--;
                i3++;
                length--;
            }
            ovp[] ovpVarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(ovpVarArr, i5, ovpVarArr, i5 + i3, this.g);
            ovp[] ovpVarArr2 = this.e;
            int i6 = this.f + 1;
            Arrays.fill(ovpVarArr2, i6, i6 + i3, (Object) null);
            this.f += i3;
        }
    }
}
