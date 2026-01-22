package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class B2 extends AbstractC0155q2 {
    final /* synthetic */ long m;
    final /* synthetic */ long n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2(AbstractC0159r2 abstractC0159r2, int i, long j, long j2) {
        super(abstractC0159r2, i, 0);
        this.m = j;
        this.n = j2;
    }

    /* JADX WARN: Type inference failed for: r13v4, types: [j$.util.stream.U3, j$.util.Spliterator] */
    @Override // j$.util.stream.AbstractC0073b
    final R0 K(AbstractC0073b abstractC0073b, Spliterator spliterator, IntFunction intFunction) {
        Object invoke;
        long j;
        long j2;
        long j3;
        long C = abstractC0073b.C(spliterator);
        if (C > 0 && spliterator.hasCharacteristics(16384)) {
            return F0.B(abstractC0073b, K2.c(abstractC0073b.F(), spliterator, this.m, this.n), true, intFunction);
        }
        if (EnumC0165s3.ORDERED.w(abstractC0073b.G())) {
            invoke = new J2(this, abstractC0073b, spliterator, intFunction, this.m, this.n).invoke();
            return (R0) invoke;
        }
        Spliterator T = abstractC0073b.T(spliterator);
        long j4 = this.m;
        long j5 = this.n;
        if (j4 <= C) {
            if (j5 >= 0) {
                j3 = Math.min(j5, C - j4);
            } else {
                j3 = C - j4;
            }
            j2 = j3;
            j = 0;
        } else {
            j = j4;
            j2 = j5;
        }
        return F0.B(this, new U3(T, j, j2), true, intFunction);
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
            Spliterator T = abstractC0073b.T(spliterator);
            long j4 = this.m;
            return new M3(T, j4, K2.b(j4, j3));
        }
        if (EnumC0165s3.ORDERED.w(abstractC0073b.G())) {
            invoke = new J2(this, abstractC0073b, spliterator, new C0080c0(15), this.m, this.n).invoke();
            return ((R0) invoke).spliterator();
        }
        Spliterator T2 = abstractC0073b.T(spliterator);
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
        return new U3(T2, j2, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.util.stream.AbstractC0073b
    public final InterfaceC0199z2 N(int i, InterfaceC0199z2 interfaceC0199z2) {
        return new A2(this, interfaceC0199z2);
    }
}
