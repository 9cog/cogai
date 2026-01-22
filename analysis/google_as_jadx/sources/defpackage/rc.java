package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: rc  reason: default package */
/* loaded from: classes.dex */
public final class rc extends qy {
    public int f;
    final rb g;
    private rd[] h;
    private rd[] i;

    public rc(iru iruVar) {
        super(iruVar);
        this.h = new rd[128];
        this.i = new rd[128];
        this.f = 0;
        this.g = new rb(this);
    }

    @Override // defpackage.qy
    public final void d(qz qzVar, qy qyVar, boolean z) {
        rd rdVar = qyVar.a;
        if (rdVar == null) {
            return;
        }
        qx qxVar = qyVar.e;
        int i = qxVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            rd d = qxVar.d(i2);
            float b = qxVar.b(i2);
            rb rbVar = this.g;
            rbVar.a = d;
            if (rbVar.a.b) {
                boolean z2 = true;
                for (int i3 = 0; i3 < 9; i3++) {
                    float[] fArr = rbVar.a.i;
                    float f = fArr[i3] + (rdVar.i[i3] * b);
                    fArr[i3] = f;
                    if (Math.abs(f) < 1.0E-4f) {
                        rbVar.a.i[i3] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    rbVar.b.n(rbVar.a);
                }
            } else {
                for (int i4 = 0; i4 < 9; i4++) {
                    float f2 = rdVar.i[i4];
                    if (f2 != 0.0f) {
                        float f3 = f2 * b;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        rbVar.a.i[i4] = f3;
                    } else {
                        rbVar.a.i[i4] = 0.0f;
                    }
                }
                m(d);
            }
            this.b += qyVar.b * b;
        }
        n(rdVar);
    }

    @Override // defpackage.qy
    public final boolean e() {
        if (this.f == 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.qy
    public final rd k(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.f; i2++) {
            rd[] rdVarArr = this.h;
            rd rdVar = rdVarArr[i2];
            if (!zArr[rdVar.c]) {
                rb rbVar = this.g;
                rbVar.a = rdVar;
                int i3 = 8;
                if (i == -1) {
                    while (i3 >= 0) {
                        float f = rbVar.a.i[i3];
                        if (f <= 0.0f) {
                            if (f < 0.0f) {
                                i = i2;
                                break;
                            } else {
                                i3--;
                            }
                        } else {
                            break;
                        }
                    }
                    i = -1;
                } else {
                    rd rdVar2 = rdVarArr[i];
                    while (true) {
                        if (i3 >= 0) {
                            float f2 = rdVar2.i[i3];
                            float f3 = rbVar.a.i[i3];
                            if (f3 == f2) {
                                i3--;
                            } else if (f3 >= f2) {
                            }
                        }
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.h[i];
    }

    public final void m(rd rdVar) {
        int i;
        int i2 = this.f + 1;
        rd[] rdVarArr = this.h;
        int length = rdVarArr.length;
        if (i2 > length) {
            rd[] rdVarArr2 = (rd[]) Arrays.copyOf(rdVarArr, length + length);
            this.h = rdVarArr2;
            int length2 = rdVarArr2.length;
            this.i = (rd[]) Arrays.copyOf(rdVarArr2, length2 + length2);
        }
        rd[] rdVarArr3 = this.h;
        int i3 = this.f;
        rdVarArr3[i3] = rdVar;
        int i4 = i3 + 1;
        this.f = i4;
        if (i4 > 1 && rdVarArr3[i3].c > rdVar.c) {
            int i5 = 0;
            while (true) {
                i = this.f;
                if (i5 >= i) {
                    break;
                }
                this.i[i5] = this.h[i5];
                i5++;
            }
            Arrays.sort(this.i, 0, i, new ra());
            for (int i6 = 0; i6 < this.f; i6++) {
                this.h[i6] = this.i[i6];
            }
        }
        rdVar.b = true;
        rdVar.a(this);
    }

    public final void n(rd rdVar) {
        int i = 0;
        while (i < this.f) {
            if (this.h[i] == rdVar) {
                while (true) {
                    int i2 = this.f - 1;
                    if (i < i2) {
                        rd[] rdVarArr = this.h;
                        int i3 = i + 1;
                        rdVarArr[i] = rdVarArr[i3];
                        i = i3;
                    } else {
                        this.f = i2;
                        rdVar.b = false;
                        return;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.qy
    public final String toString() {
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.f; i++) {
            this.g.a = this.h[i];
            str = str + this.g + " ";
        }
        return str;
    }
}
