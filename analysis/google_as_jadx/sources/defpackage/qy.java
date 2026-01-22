package defpackage;

import java.util.ArrayList;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: qy  reason: default package */
/* loaded from: classes.dex */
public class qy {
    rd a = null;
    public float b = 0.0f;
    final ArrayList c = new ArrayList();
    boolean d = false;
    public qx e;

    public qy() {
    }

    public static final boolean l(rd rdVar) {
        if (rdVar.l <= 1) {
            return true;
        }
        return false;
    }

    public final rd a(boolean[] zArr, rd rdVar) {
        int i;
        int i2 = this.e.a;
        rd rdVar2 = null;
        float f = 0.0f;
        for (int i3 = 0; i3 < i2; i3++) {
            float b = this.e.b(i3);
            if (b < 0.0f) {
                rd d = this.e.d(i3);
                if ((zArr == null || !zArr[d.c]) && d != rdVar && (((i = d.n) == 3 || i == 4) && b < f)) {
                    f = b;
                    rdVar2 = d;
                }
            }
        }
        return rdVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(rd rdVar) {
        rd rdVar2 = this.a;
        if (rdVar2 != null) {
            this.e.g(rdVar2, -1.0f);
            this.a.d = -1;
            this.a = null;
        }
        float f = -this.e.c(rdVar, true);
        this.a = rdVar;
        if (f != 1.0f) {
            this.b /= f;
            qx qxVar = this.e;
            int i = qxVar.e;
            for (int i2 = 0; i != -1 && i2 < qxVar.a; i2++) {
                float[] fArr = qxVar.d;
                fArr[i] = fArr[i] / f;
                i = qxVar.c[i];
            }
        }
    }

    public final void c(qz qzVar, rd rdVar, boolean z) {
        if (rdVar != null && rdVar.g) {
            this.b += rdVar.f * this.e.a(rdVar);
            this.e.c(rdVar, z);
            if (z) {
                rdVar.b(this);
            }
            if (this.e.a == 0) {
                this.d = true;
                qzVar.c = true;
            }
        }
    }

    public void d(qz qzVar, qy qyVar, boolean z) {
        qx qxVar = this.e;
        float a = qxVar.a(qyVar.a);
        qxVar.c(qyVar.a, z);
        qx qxVar2 = qyVar.e;
        int i = qxVar2.a;
        for (int i2 = 0; i2 < i; i2++) {
            rd d = qxVar2.d(i2);
            qxVar.e(d, qxVar2.a(d) * a, z);
        }
        this.b += qyVar.b * a;
        if (z) {
            qyVar.a.b(this);
        }
        if (this.a != null && this.e.a == 0) {
            this.d = true;
            qzVar.c = true;
        }
    }

    public boolean e() {
        if (this.a == null && this.b == 0.0f && this.e.a == 0) {
            return true;
        }
        return false;
    }

    public final void f(qz qzVar, int i) {
        this.e.g(qzVar.p(i), 1.0f);
        this.e.g(qzVar.p(i), -1.0f);
    }

    public final void g(rd rdVar, rd rdVar2, rd rdVar3, rd rdVar4, float f) {
        this.e.g(rdVar, -1.0f);
        this.e.g(rdVar2, 1.0f);
        this.e.g(rdVar3, f);
        this.e.g(rdVar4, -f);
    }

    public final void h(rd rdVar, rd rdVar2, rd rdVar3, int i) {
        boolean z;
        if (i != 0) {
            if (i < 0) {
                i = -i;
                z = true;
            } else {
                z = false;
            }
            this.b = i;
            if (z) {
                this.e.g(rdVar, 1.0f);
                this.e.g(rdVar2, -1.0f);
                this.e.g(rdVar3, -1.0f);
                return;
            }
        }
        this.e.g(rdVar, -1.0f);
        this.e.g(rdVar2, 1.0f);
        this.e.g(rdVar3, 1.0f);
    }

    public final void i(rd rdVar, rd rdVar2, rd rdVar3, int i) {
        boolean z;
        if (i != 0) {
            if (i < 0) {
                i = -i;
                z = true;
            } else {
                z = false;
            }
            this.b = i;
            if (z) {
                this.e.g(rdVar, 1.0f);
                this.e.g(rdVar2, -1.0f);
                this.e.g(rdVar3, 1.0f);
                return;
            }
        }
        this.e.g(rdVar, -1.0f);
        this.e.g(rdVar2, 1.0f);
        this.e.g(rdVar3, -1.0f);
    }

    public final void j(rd rdVar, rd rdVar2, rd rdVar3, rd rdVar4, float f) {
        this.e.g(rdVar3, 0.5f);
        this.e.g(rdVar4, 0.5f);
        this.e.g(rdVar, -0.5f);
        this.e.g(rdVar2, -0.5f);
        this.b = -f;
    }

    public rd k(boolean[] zArr) {
        return a(zArr, null);
    }

    public String toString() {
        String concat;
        boolean z;
        float b;
        int i;
        String str;
        if (this.a == null) {
            concat = "0";
        } else {
            rd rdVar = this.a;
            Objects.toString(rdVar);
            concat = "".concat(String.valueOf(rdVar));
        }
        int i2 = (this.b > 0.0f ? 1 : (this.b == 0.0f ? 0 : -1));
        String concat2 = concat.concat(" = ");
        if (i2 != 0) {
            concat2 = concat2 + this.b;
            z = true;
        } else {
            z = false;
        }
        int i3 = this.e.a;
        for (int i4 = 0; i4 < i3; i4++) {
            rd d = this.e.d(i4);
            if (d != null && (this.e.b(i4)) != 0.0f) {
                String rdVar2 = d.toString();
                if (!z) {
                    if (b < 0.0f) {
                        b = -b;
                        concat2 = concat2.concat("- ");
                    }
                } else {
                    if (i > 0) {
                        str = " + ";
                    } else {
                        b = -b;
                        str = " - ";
                    }
                    concat2 = concat2.concat(str);
                }
                if (b == 1.0f) {
                    concat2 = concat2.concat(rdVar2);
                } else {
                    concat2 = concat2 + b + " " + rdVar2;
                }
                z = true;
            }
        }
        if (!z) {
            return concat2.concat("0.0");
        }
        return concat2;
    }

    public qy(iru iruVar) {
        this.e = new qx(this, iruVar);
    }
}
