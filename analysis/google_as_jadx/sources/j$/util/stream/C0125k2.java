package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.k2  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0125k2 extends AbstractC0091e {
    private final F0 h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0125k2(F0 f0, AbstractC0073b abstractC0073b, Spliterator spliterator) {
        super(abstractC0073b, spliterator);
        this.h = f0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final Object a() {
        AbstractC0073b abstractC0073b = this.a;
        InterfaceC0088d2 T = this.h.T();
        abstractC0073b.R(this.b, T);
        return T;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final AbstractC0091e e(Spliterator spliterator) {
        return new C0125k2(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC0091e, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC0091e abstractC0091e = this.d;
        if (abstractC0091e != null) {
            InterfaceC0088d2 interfaceC0088d2 = (InterfaceC0088d2) ((C0125k2) abstractC0091e).c();
            interfaceC0088d2.g((InterfaceC0088d2) ((C0125k2) this.e).c());
            f(interfaceC0088d2);
        }
        super.onCompletion(countedCompleter);
    }

    C0125k2(C0125k2 c0125k2, Spliterator spliterator) {
        super(c0125k2, spliterator);
        this.h = c0125k2.h;
    }
}
