package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.w  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0181w extends AbstractC0155q2 {
    static V0 U(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        C0152q c0152q = new C0152q(5);
        C0152q c0152q2 = new C0152q(6);
        C0152q c0152q3 = new C0152q(7);
        Objects.requireNonNull(c0152q);
        Objects.requireNonNull(c0152q2);
        Objects.requireNonNull(c0152q3);
        return new V0((Collection) new N1(EnumC0170t3.REFERENCE, c0152q3, c0152q2, c0152q, 3).c(abstractC0073b, spliterator));
    }

    @Override // j$.util.stream.AbstractC0073b
    final R0 K(AbstractC0073b abstractC0073b, Spliterator spliterator, IntFunction intFunction) {
        if (EnumC0165s3.DISTINCT.w(abstractC0073b.G())) {
            return abstractC0073b.u(spliterator, false, intFunction);
        }
        if (EnumC0165s3.ORDERED.w(abstractC0073b.G())) {
            return U(abstractC0073b, spliterator);
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        C0127l c0127l = new C0127l(5, atomicBoolean, concurrentHashMap);
        Objects.requireNonNull(c0127l);
        new W(c0127l, false).c(abstractC0073b, spliterator);
        Collection keySet = concurrentHashMap.keySet();
        if (atomicBoolean.get()) {
            HashSet hashSet = new HashSet(keySet);
            hashSet.add(null);
            keySet = hashSet;
        }
        return new V0(keySet);
    }

    @Override // j$.util.stream.AbstractC0073b
    final Spliterator L(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        if (EnumC0165s3.DISTINCT.w(abstractC0073b.G())) {
            return abstractC0073b.T(spliterator);
        }
        if (EnumC0165s3.ORDERED.w(abstractC0073b.G())) {
            return U(abstractC0073b, spliterator).spliterator();
        }
        return new B3(abstractC0073b.T(spliterator));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        Objects.requireNonNull(interfaceC0199z2);
        if (EnumC0165s3.DISTINCT.w(i)) {
            return interfaceC0199z2;
        }
        if (EnumC0165s3.SORTED.w(i)) {
            return new C0171u(interfaceC0199z2);
        }
        return new C0176v(interfaceC0199z2);
    }
}
