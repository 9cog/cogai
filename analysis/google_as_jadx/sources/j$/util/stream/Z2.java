package j$.util.stream;

import java.util.Arrays;
/* loaded from: classes2.dex */
final class Z2 extends N2 {
    private long[] c;
    private int d;

    @Override // j$.util.stream.InterfaceC0194y2, j$.util.stream.InterfaceC0199z2
    public final void accept(long j) {
        long[] jArr = this.c;
        int i = this.d;
        this.d = i + 1;
        jArr[i] = j;
    }

    @Override // j$.util.stream.AbstractC0174u2, j$.util.stream.InterfaceC0199z2
    public final void k() {
        int i = 0;
        Arrays.sort(this.c, 0, this.d);
        InterfaceC0199z2 interfaceC0199z2 = this.a;
        interfaceC0199z2.l(this.d);
        if (!this.b) {
            while (i < this.d) {
                interfaceC0199z2.accept(this.c[i]);
                i++;
            }
        } else {
            while (i < this.d && !interfaceC0199z2.n()) {
                interfaceC0199z2.accept(this.c[i]);
                i++;
            }
        }
        interfaceC0199z2.k();
        this.c = null;
    }

    @Override // j$.util.stream.AbstractC0174u2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        if (j < 2147483639) {
            this.c = new long[(int) j];
            return;
        }
        throw new IllegalArgumentException("Stream size exceeds max array size");
    }
}
