package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class D2 extends AbstractC0113i0 {
    final /* synthetic */ long m;
    final /* synthetic */ long n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D2(AbstractC0118j0 abstractC0118j0, int i, long j, long j2) {
        super(abstractC0118j0, i, 0);
        this.m = j;
        this.n = j2;
    }

    /* JADX WARN: Type inference failed for: r13v5, types: [j$.util.stream.U3, j$.util.Spliterator] */
    @Override // j$.util.stream.AbstractC0073b
    final R0 K(AbstractC0073b abstractC0073b, Spliterator spliterator, IntFunction intFunction) {
        Object invoke;
        long j;
        long j2;
        long j3;
        long C = abstractC0073b.C(spliterator);
        if (C > 0 && spliterator.hasCharacteristics(16384)) {
            return F0.D(abstractC0073b, K2.c(abstractC0073b.F(), spliterator, this.m, this.n), true);
        }
        if (EnumC0165s3.ORDERED.w(abstractC0073b.G())) {
            invoke = new J2(this, abstractC0073b, spliterator, intFunction, this.m, this.n).invoke();
            return (R0) invoke;
        }
        Spliterator.OfInt ofInt = (Spliterator.OfInt) abstractC0073b.T(spliterator);
        long j4 = this.m;
        long j5 = this.n;
        if (j4 <= C) {
            if (j5 >= 0) {
                j3 = Math.min(j5, C - j4);
            } else {
                j3 = C - j4;
            }
            j = j3;
            j2 = 0;
        } else {
            j = j5;
            j2 = j4;
        }
        return F0.D(this, new U3(ofInt, j2, j), true);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [j$.util.stream.U3, j$.util.Spliterator] */
    @Override // j$.util.stream.AbstractC0073b
    final Spliterator L(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        Object invoke;
        long j;
        long j2;
        long C = abstractC0073b.C(spliterator);
        long j3 = this.n;
        if (C > 0 && spliterator.hasCharacteristics(16384)) {
            long j4 = this.m;
            return new L3((Spliterator.OfInt) abstractC0073b.T(spliterator), j4, K2.b(j4, j3));
        }
        if (EnumC0165s3.ORDERED.w(abstractC0073b.G())) {
            invoke = new J2(this, abstractC0073b, spliterator, new C0080c0(17), this.m, this.n).invoke();
            return ((R0) invoke).spliterator();
        }
        Spliterator.OfInt ofInt = (Spliterator.OfInt) abstractC0073b.T(spliterator);
        long j5 = this.m;
        if (j5 <= C) {
            long j6 = C - j5;
            if (j3 >= 0) {
                j6 = Math.min(j3, j6);
            }
            j = j6;
            j2 = 0;
        } else {
            j = j3;
            j2 = j5;
        }
        return new U3(ofInt, j2, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        return new C2(this, interfaceC0199z2);
    }
}
