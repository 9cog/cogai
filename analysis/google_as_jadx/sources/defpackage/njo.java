package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: njo  reason: default package */
/* loaded from: classes.dex */
final class njo implements njq {
    final int a;
    final njq[] b;
    private final int c;

    private njo(int i, njq[] njqVarArr, int i2) {
        this.a = i;
        this.b = njqVarArr;
        this.c = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static njq b(njq njqVar, int i, njq njqVar2, int i2, int i3) {
        njq njqVar3;
        int d = d(i, i3);
        int d2 = d(i2, i3);
        if (d == d2) {
            njq b = b(njqVar, i, njqVar2, i2, i3 + 5);
            return new njo(d, new njq[]{b}, ((njo) b).c);
        }
        int e = e(i, i3);
        int e2 = e(i2, i3);
        if (e > e2) {
            njqVar3 = njqVar;
        } else {
            njqVar3 = njqVar2;
        }
        if (e > e2) {
            njqVar = njqVar2;
        }
        return new njo(d | d2, new njq[]{njqVar, njqVar3}, njqVar.a() + njqVar3.a());
    }

    private static int d(int i, int i2) {
        return 1 << e(i, i2);
    }

    private static int e(int i, int i2) {
        return (i >>> i2) & 31;
    }

    @Override // defpackage.njq
    public final int a() {
        return this.c;
    }

    @Override // defpackage.njq
    public final njq c(Object obj, Object obj2, int i, int i2) {
        int i3 = this.a;
        int d = d(i, i2);
        int bitCount = Integer.bitCount((d - 1) & i3);
        if ((i3 & d) == 0) {
            int i4 = i3 | d;
            njq[] njqVarArr = this.b;
            njq[] njqVarArr2 = new njq[njqVarArr.length + 1];
            System.arraycopy(njqVarArr, 0, njqVarArr2, 0, bitCount);
            njqVarArr2[bitCount] = new njp(obj, obj2, 0);
            njq[] njqVarArr3 = this.b;
            System.arraycopy(njqVarArr3, bitCount, njqVarArr2, bitCount + 1, njqVarArr3.length - bitCount);
            return new njo(i4, njqVarArr2, this.c + 1);
        }
        njq[] njqVarArr4 = this.b;
        njq[] njqVarArr5 = (njq[]) Arrays.copyOf(njqVarArr4, njqVarArr4.length);
        njq c = this.b[bitCount].c(obj, obj2, i, i2 + 5);
        njqVarArr5[bitCount] = c;
        return new njo(this.a, njqVarArr5, (this.c + c.a()) - this.b[bitCount].a());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompressedIndex(");
        sb.append(String.format("bitmap=%s ", Integer.toBinaryString(this.a)));
        for (njq njqVar : this.b) {
            sb.append(njqVar);
            sb.append(" ");
        }
        sb.append(")");
        return sb.toString();
    }
}
