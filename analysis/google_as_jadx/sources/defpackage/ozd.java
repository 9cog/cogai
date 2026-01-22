package defpackage;
/* compiled from: PG */
/* renamed from: ozd  reason: default package */
/* loaded from: classes.dex */
public final class ozd {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public ozd f;
    public ozd g;

    public ozd() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public final ozd a() {
        ozd ozdVar = this.f;
        if (ozdVar == this) {
            ozdVar = null;
        }
        ozd ozdVar2 = this.g;
        ogo.b(ozdVar2);
        ozdVar2.f = this.f;
        ozd ozdVar3 = this.f;
        ogo.b(ozdVar3);
        ozdVar3.g = this.g;
        this.f = null;
        this.g = null;
        return ozdVar;
    }

    public final ozd b() {
        this.d = true;
        return new ozd(this.a, this.b, this.c, true);
    }

    public final void c(ozd ozdVar, int i) {
        ogo.e(ozdVar, "sink");
        if (ozdVar.e) {
            int i2 = ozdVar.c;
            int i3 = i2 + i;
            if (i3 > 8192) {
                if (!ozdVar.d) {
                    int i4 = ozdVar.b;
                    if (i3 - i4 <= 8192) {
                        byte[] bArr = ozdVar.a;
                        obr.aY(bArr, bArr, 0, i4, i2);
                        i2 = ozdVar.c - ozdVar.b;
                        ozdVar.c = i2;
                        ozdVar.b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            byte[] bArr2 = this.a;
            byte[] bArr3 = ozdVar.a;
            int i5 = this.b;
            obr.aY(bArr2, bArr3, i2, i5, i5 + i);
            ozdVar.c += i;
            this.b += i;
            return;
        }
        throw new IllegalStateException("only owner can write");
    }

    public final void d(ozd ozdVar) {
        ogo.e(ozdVar, "segment");
        ozdVar.g = this;
        ozdVar.f = this.f;
        ozd ozdVar2 = this.f;
        ogo.b(ozdVar2);
        ozdVar2.g = ozdVar;
        this.f = ozdVar;
    }

    public ozd(byte[] bArr, int i, int i2, boolean z) {
        ogo.e(bArr, "data");
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = false;
    }
}
