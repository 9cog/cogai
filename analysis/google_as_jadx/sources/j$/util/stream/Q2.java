package j$.util.stream;

import java.util.Arrays;
/* loaded from: classes2.dex */
final class Q2 extends M2 {
    private C0101f3 c;

    @Override // j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final void accept(int i) {
        this.c.accept(i);
    }

    @Override // j$.util.stream.AbstractC0169t2, j$.util.stream.InterfaceC0199z2
    public final void k() {
        int[] iArr = (int[]) this.c.d();
        Arrays.sort(iArr);
        InterfaceC0199z2 interfaceC0199z2 = this.a;
        interfaceC0199z2.l(iArr.length);
        int i = 0;
        if (!this.b) {
            int length = iArr.length;
            while (i < length) {
                interfaceC0199z2.accept(iArr[i]);
                i++;
            }
        } else {
            int length2 = iArr.length;
            while (i < length2) {
                int i2 = iArr[i];
                if (interfaceC0199z2.n()) {
                    break;
                }
                interfaceC0199z2.accept(i2);
                i++;
            }
        }
        interfaceC0199z2.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [j$.util.stream.f3] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // j$.util.stream.AbstractC0169t2, j$.util.stream.InterfaceC0199z2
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
