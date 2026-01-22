package j$.util.stream;

import j$.util.Collection;
import j$.util.List;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes2.dex */
final class W2 extends O2 {
    private ArrayList d;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.d.add(obj);
    }

    @Override // j$.util.stream.AbstractC0179v2, j$.util.stream.InterfaceC0199z2
    public final void k() {
        List.EL.sort(this.d, this.b);
        InterfaceC0199z2 interfaceC0199z2 = this.a;
        interfaceC0199z2.l(this.d.size());
        if (!this.c) {
            ArrayList arrayList = this.d;
            Objects.requireNonNull(interfaceC0199z2);
            Collection.EL.forEach(arrayList, new C0067a(3, interfaceC0199z2));
        } else {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (interfaceC0199z2.n()) {
                    break;
                }
                interfaceC0199z2.accept((InterfaceC0199z2) next);
            }
        }
        interfaceC0199z2.k();
        this.d = null;
    }

    @Override // j$.util.stream.AbstractC0179v2, j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        ArrayList arrayList;
        if (j < 2147483639) {
            if (j >= 0) {
                arrayList = new ArrayList((int) j);
            } else {
                arrayList = new ArrayList();
            }
            this.d = arrayList;
            return;
        }
        throw new IllegalArgumentException("Stream size exceeds max array size");
    }
}
