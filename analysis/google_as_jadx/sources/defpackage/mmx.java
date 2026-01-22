package defpackage;

import java.nio.ByteBuffer;
/* compiled from: PG */
/* renamed from: mmx  reason: default package */
/* loaded from: classes.dex */
public class mmx extends mmw {
    private static final long serialVersionUID = 1;
    protected final byte[] a;

    public mmx(byte[] bArr) {
        bArr.getClass();
        this.a = bArr;
    }

    @Override // defpackage.mmy
    public byte a(int i) {
        return this.a[i];
    }

    @Override // defpackage.mmy
    public byte b(int i) {
        return this.a[i];
    }

    protected int c() {
        return 0;
    }

    @Override // defpackage.mmy
    public int d() {
        return this.a.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.mmy
    public void e(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.a, i, bArr, i2, i3);
    }

    @Override // defpackage.mmy
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mmy) || d() != ((mmy) obj).d()) {
            return false;
        }
        if (d() == 0) {
            return true;
        }
        if (obj instanceof mmx) {
            mmx mmxVar = (mmx) obj;
            int i = this.c;
            int i2 = mmxVar.c;
            if (i != 0 && i2 != 0 && i != i2) {
                return false;
            }
            return g(mmxVar, 0, d());
        }
        return obj.equals(this);
    }

    @Override // defpackage.mmw
    public final boolean g(mmy mmyVar, int i, int i2) {
        if (i2 <= mmyVar.d()) {
            int i3 = i + i2;
            if (i3 <= mmyVar.d()) {
                if (mmyVar instanceof mmx) {
                    mmx mmxVar = (mmx) mmyVar;
                    byte[] bArr = this.a;
                    byte[] bArr2 = mmxVar.a;
                    int c = c() + i2;
                    int c2 = c();
                    int c3 = mmxVar.c() + i;
                    while (c2 < c) {
                        if (bArr[c2] != bArr2[c3]) {
                            return false;
                        }
                        c2++;
                        c3++;
                    }
                    return true;
                }
                return mmyVar.j(i, i3).equals(j(0, i2));
            }
            int d = mmyVar.d();
            throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + d);
        }
        int d2 = d();
        throw new IllegalArgumentException("Length too large: " + i2 + d2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.mmy
    public final int i(int i, int i2, int i3) {
        return mop.a(i, this.a, c() + i2, i3);
    }

    @Override // defpackage.mmy
    public final mmy j(int i, int i2) {
        int n = n(i, i2, d());
        if (n == 0) {
            return mmy.b;
        }
        return new mmu(this.a, c() + i, n);
    }

    @Override // defpackage.mmy
    public final mnc k() {
        return mnc.L(this.a, c(), d());
    }

    @Override // defpackage.mmy
    public final ByteBuffer l() {
        return ByteBuffer.wrap(this.a, c(), d()).asReadOnlyBuffer();
    }

    @Override // defpackage.mmy
    public final void m(mmr mmrVar) {
        mmrVar.a(this.a, c(), d());
    }
}
