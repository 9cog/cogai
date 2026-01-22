package defpackage;
/* compiled from: PG */
/* renamed from: ozf  reason: default package */
/* loaded from: classes.dex */
public final class ozf extends oym {
    public final transient byte[][] e;
    public final transient int[] f;

    public ozf(byte[][] bArr, int[] iArr) {
        super(oym.a.b);
        this.e = bArr;
        this.f = iArr;
    }

    private final oym n() {
        return new oym(k());
    }

    private final Object writeReplace() {
        return n();
    }

    @Override // defpackage.oym
    public final byte a(int i) {
        int i2;
        nxl.v(this.f[this.e.length - 1], i, 1L);
        int bn = obr.bn(this, i);
        if (bn == 0) {
            i2 = 0;
        } else {
            i2 = this.f[bn - 1];
        }
        int[] iArr = this.f;
        byte[][] bArr = this.e;
        return bArr[bn][(i - i2) + iArr[bArr.length + bn]];
    }

    @Override // defpackage.oym
    public final int b() {
        return this.f[this.e.length - 1];
    }

    @Override // defpackage.oym
    public final String d() {
        return n().d();
    }

    @Override // defpackage.oym
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oym) {
            oym oymVar = (oym) obj;
            if (oymVar.b() == b() && l(oymVar, b())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.oym
    public final oym g() {
        return n().g();
    }

    @Override // defpackage.oym
    public final boolean h(int i, byte[] bArr, int i2, int i3) {
        int i4;
        ogo.e(bArr, "other");
        if (i < 0 || i > b() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i5 = i3 + i;
        int bn = obr.bn(this, i);
        while (i < i5) {
            if (bn == 0) {
                bn = 0;
                i4 = 0;
            } else {
                i4 = this.f[bn - 1];
            }
            int[] iArr = this.f;
            int i6 = iArr[this.e.length + bn];
            int min = Math.min(i5, (iArr[bn] - i4) + i4) - i;
            if (!nxl.w(this.e[bn], i6 + (i - i4), bArr, i2, min)) {
                return false;
            }
            i2 += min;
            i += min;
            bn++;
        }
        return true;
    }

    @Override // defpackage.oym
    public final int hashCode() {
        int i = this.c;
        if (i == 0) {
            byte[][] bArr = this.e;
            int i2 = 0;
            int i3 = 1;
            int i4 = 0;
            while (true) {
                int length = bArr.length;
                if (i2 < length) {
                    int[] iArr = this.f;
                    byte[][] bArr2 = this.e;
                    int i5 = iArr[length + i2];
                    int i6 = iArr[i2];
                    int i7 = (i6 - i4) + i5;
                    byte[] bArr3 = bArr2[i2];
                    while (i5 < i7) {
                        i3 = (i3 * 31) + bArr3[i5];
                        i5++;
                    }
                    i2++;
                    i4 = i6;
                } else {
                    this.c = i3;
                    return i3;
                }
            }
        } else {
            return i;
        }
    }

    @Override // defpackage.oym
    public final byte[] j() {
        return k();
    }

    @Override // defpackage.oym
    public final byte[] k() {
        byte[] bArr = new byte[b()];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            byte[][] bArr2 = this.e;
            int length = bArr2.length;
            if (i < length) {
                int[] iArr = this.f;
                int i4 = iArr[length + i];
                int i5 = iArr[i];
                int i6 = i5 - i2;
                obr.aY(bArr2[i], bArr, i3, i4, i4 + i6);
                i3 += i6;
                i++;
                i2 = i5;
            } else {
                return bArr;
            }
        }
    }

    @Override // defpackage.oym
    public final boolean l(oym oymVar, int i) {
        int i2;
        ogo.e(oymVar, "other");
        if (b() - i < 0) {
            return false;
        }
        int bn = obr.bn(this, 0);
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (bn == 0) {
                bn = 0;
                i2 = 0;
            } else {
                i2 = this.f[bn - 1];
            }
            int[] iArr = this.f;
            int i5 = iArr[this.e.length + bn];
            int min = Math.min(i, (iArr[bn] - i2) + i2) - i3;
            if (!oymVar.h(i4, this.e[bn], i5 + (i3 - i2), min)) {
                return false;
            }
            i4 += min;
            i3 += min;
            bn++;
        }
        return true;
    }

    @Override // defpackage.oym
    public final void m(oyj oyjVar, int i) {
        int i2;
        int bn = obr.bn(this, 0);
        int i3 = 0;
        while (i3 < i) {
            if (bn == 0) {
                bn = 0;
                i2 = 0;
            } else {
                i2 = this.f[bn - 1];
            }
            int[] iArr = this.f;
            int i4 = iArr[this.e.length + bn];
            int min = Math.min(i, (iArr[bn] - i2) + i2) - i3;
            int i5 = i4 + (i3 - i2);
            ozd ozdVar = new ozd(this.e[bn], i5, i5 + min, true);
            ozd ozdVar2 = oyjVar.a;
            if (ozdVar2 == null) {
                ozdVar.g = ozdVar;
                ozdVar.f = ozdVar.g;
                oyjVar.a = ozdVar.f;
            } else {
                ozd ozdVar3 = ozdVar2.g;
                ogo.b(ozdVar3);
                ozdVar3.d(ozdVar);
            }
            i3 += min;
            bn++;
        }
        oyjVar.b += i;
    }

    @Override // defpackage.oym
    public final String toString() {
        return n().toString();
    }
}
