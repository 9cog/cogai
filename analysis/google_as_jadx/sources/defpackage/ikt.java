package defpackage;
/* compiled from: PG */
/* renamed from: ikt  reason: default package */
/* loaded from: classes.dex */
public final class ikt extends imf {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    private volatile transient String e;

    public ikt(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override // defpackage.imf
    public final boolean a() {
        return this.d;
    }

    @Override // defpackage.imf
    public final boolean b() {
        return this.b;
    }

    @Override // defpackage.imf
    public final boolean c() {
        return this.c;
    }

    @Override // defpackage.imf
    public final boolean d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof imf) {
            imf imfVar = (imf) obj;
            if (this.a == imfVar.d() && this.b == imfVar.b() && this.c == imfVar.c() && this.d == imfVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = 1237;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        if (true != this.b) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i5 = i ^ 1000003;
        if (true != this.c) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i6 = ((((i5 * 1000003) ^ i2) * 1000003) ^ i3) * 1000003;
        if (true == this.d) {
            i4 = 1231;
        }
        return i6 ^ i4;
    }

    @Override // defpackage.imf
    public final String toString() {
        if (this.e == null) {
            synchronized (this) {
                if (this.e == null) {
                    this.e = ina.c(this.a, this.b, this.c, this.d);
                    if (this.e == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.e;
    }
}
