package j$.util.stream;

import java.util.Arrays;
/* renamed from: j$.util.stream.a3  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0071a3 extends O2 {
    private Object[] d;
    private int e;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object[] objArr = this.d;
        int i = this.e;
        this.e = i + 1;
        objArr[i] = obj;
    }

    @Override // j$.util.stream.AbstractC0179v2, j$.util.stream.InterfaceC0199z2
    public final void k() {
        int i = 0;
        Arrays.sort(this.d, 0, this.e, this.b);
        InterfaceC0199z2 interfaceC0199z2 = this.a;
        interfaceC0199z2.l(this.e);
        if (!this.c) {
            while (i < this.e) {
                interfaceC0199z2.accept((InterfaceC0199z2) this.d[i]);
                i++;
            }
        } else {
            while (i < this.e && !interfaceC0199z2.n()) {
                interfaceC0199z2.accept((InterfaceC0199z2) this.d[i]);
                i++;
            }
        }
        interfaceC0199z2.k();
        this.d = null;
    }

    @Override // j$.util.stream.AbstractC0179v2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        if (j < 2147483639) {
            this.d = new Object[(int) j];
            return;
        }
        throw new IllegalArgumentException("Stream size exceeds max array size");
    }
}
