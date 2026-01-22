package j$.util.stream;

import java.util.Arrays;
/* loaded from: classes2.dex */
final class P2 extends L2 {
    private C0089d3 c;

    @Override // j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public final void accept(double d) {
        this.c.accept(d);
    }

    @Override // j$.util.stream.AbstractC0164s2, j$.util.stream.InterfaceC0199z2
    public final void k() {
        double[] dArr = (double[]) this.c.d();
        Arrays.sort(dArr);
        InterfaceC0199z2 interfaceC0199z2 = this.a;
        interfaceC0199z2.l(dArr.length);
        int i = 0;
        if (!this.b) {
            int length = dArr.length;
            while (i < length) {
                interfaceC0199z2.accept(dArr[i]);
                i++;
            }
        } else {
            int length2 = dArr.length;
            while (i < length2) {
                double d = dArr[i];
                if (interfaceC0199z2.n()) {
                    break;
                }
                interfaceC0199z2.accept(d);
                i++;
            }
        }
        interfaceC0199z2.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [j$.util.stream.d3] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // j$.util.stream.AbstractC0164s2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        ?? r0;
        if (j < 2147483639) {
            if (j > 0) {
                r0 = new AbstractC0121j3((int) j);
            } else {
                r0 = new AbstractC0121j3();
            }
            this.c = r0;
            return;
        }
        throw new IllegalArgumentException("Stream size exceeds max array size");
    }
}
