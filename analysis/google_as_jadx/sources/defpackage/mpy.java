package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: mpy  reason: default package */
/* loaded from: classes.dex */
public final class mpy extends mmy {
    public static final int[] a = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    public final int d;
    public final mmy e;
    public final mmy f;
    public final int g;
    private final int h;

    public mpy(mmy mmyVar, mmy mmyVar2) {
        this.e = mmyVar;
        this.f = mmyVar2;
        int d = mmyVar.d();
        this.h = d;
        this.d = d + mmyVar2.d();
        this.g = Math.max(mmyVar.f(), mmyVar2.f()) + 1;
    }

    public static int c(int i) {
        int[] iArr = a;
        int length = iArr.length;
        if (i >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    public static mmy g(mmy mmyVar, mmy mmyVar2) {
        int d = mmyVar.d();
        int d2 = mmyVar2.d();
        byte[] bArr = new byte[d + d2];
        mmyVar.w(bArr, 0, d);
        mmyVar2.w(bArr, d, d2);
        return new mmx(bArr);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // defpackage.mmy
    public final byte a(int i) {
        t(i, this.d);
        return b(i);
    }

    @Override // defpackage.mmy
    public final byte b(int i) {
        int i2 = this.h;
        if (i < i2) {
            return this.e.b(i);
        }
        return this.f.b(i - i2);
    }

    @Override // defpackage.mmy
    public final int d() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.mmy
    public final void e(byte[] bArr, int i, int i2, int i3) {
        int i4 = i + i3;
        int i5 = this.h;
        if (i4 <= i5) {
            this.e.e(bArr, i, i2, i3);
        } else if (i >= i5) {
            this.f.e(bArr, i - i5, i2, i3);
        } else {
            int i6 = i5 - i;
            this.e.e(bArr, i, i2, i6);
            this.f.e(bArr, 0, i2 + i6, i3 - i6);
        }
    }

    @Override // defpackage.mmy
    public final boolean equals(Object obj) {
        boolean g;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mmy)) {
            return false;
        }
        mmy mmyVar = (mmy) obj;
        if (this.d != mmyVar.d()) {
            return false;
        }
        if (this.d == 0) {
            return true;
        }
        int i = this.c;
        int i2 = mmyVar.c;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        mpx mpxVar = new mpx(this);
        mmw next = mpxVar.next();
        mpx mpxVar2 = new mpx(mmyVar);
        mmw next2 = mpxVar2.next();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int d = next.d() - i3;
            int d2 = next2.d() - i4;
            int min = Math.min(d, d2);
            if (i3 == 0) {
                g = next.g(next2, i4, min);
            } else {
                g = next2.g(next, i3, min);
            }
            if (!g) {
                return false;
            }
            i5 += min;
            int i6 = this.d;
            if (i5 >= i6) {
                if (i5 == i6) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (min == d) {
                next = mpxVar.next();
                i3 = 0;
            } else {
                i3 += min;
            }
            if (min == d2) {
                next2 = mpxVar2.next();
                i4 = 0;
            } else {
                i4 += min;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.mmy
    public final int f() {
        return this.g;
    }

    @Override // defpackage.mmy
    public final boolean h() {
        if (this.d >= c(this.g)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.mmy
    public final int i(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.h;
        if (i4 <= i5) {
            return this.e.i(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.f.i(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.f.i(this.e.i(i, i2, i6), 0, i3 - i6);
    }

    @Override // defpackage.mmy, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new mpw(this);
    }

    @Override // defpackage.mmy
    public final mmy j(int i, int i2) {
        int n = n(i, i2, this.d);
        if (n == 0) {
            return mmy.b;
        }
        if (n == this.d) {
            return this;
        }
        int i3 = this.h;
        if (i2 <= i3) {
            return this.e.j(i, i2);
        }
        if (i >= i3) {
            return this.f.j(i - i3, i2 - i3);
        }
        mmy mmyVar = this.e;
        return new mpy(mmyVar.j(i, mmyVar.d()), this.f.j(0, i2 - this.h));
    }

    @Override // defpackage.mmy
    public final mnc k() {
        ArrayList<ByteBuffer> arrayList = new ArrayList();
        mpx mpxVar = new mpx(this);
        while (mpxVar.hasNext()) {
            arrayList.add(mpxVar.next().l());
        }
        int i = mnc.e;
        boolean z = false;
        int i2 = 0;
        for (ByteBuffer byteBuffer : arrayList) {
            i2 += byteBuffer.remaining();
            if (byteBuffer.hasArray()) {
                z |= true;
            } else if (byteBuffer.isDirect()) {
                z |= true;
            } else {
                z |= true;
            }
        }
        if (z) {
            return new mna(arrayList, i2);
        }
        return mnc.H(new mos(arrayList));
    }

    @Override // defpackage.mmy
    public final ByteBuffer l() {
        throw null;
    }

    @Override // defpackage.mmy
    public final void m(mmr mmrVar) {
        this.e.m(mmrVar);
        this.f.m(mmrVar);
    }

    @Override // defpackage.mmy
    public final mmv o() {
        return new mpw(this);
    }

    Object writeReplace() {
        return new mmx(v());
    }
}
