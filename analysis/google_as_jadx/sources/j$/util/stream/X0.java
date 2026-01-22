package j$.util.stream;

import j$.util.C0053e;
import j$.util.stream.IntStream;
import java.util.function.IntFunction;
import java.util.function.LongFunction;
/* loaded from: classes2.dex */
public final /* synthetic */ class X0 implements LongFunction, IntFunction {
    public IntFunction a;

    @Override // java.util.function.IntFunction
    public Object apply(int i) {
        Object apply = this.a.apply(i);
        if (apply == null) {
            return null;
        }
        if (apply instanceof IntStream) {
            return C0128l0.j((IntStream) apply);
        }
        if (AbstractC0097f.w(apply)) {
            return IntStream.VivifiedWrapper.convert(AbstractC0097f.r(apply));
        }
        C0053e.a("java.util.stream.IntStream", apply.getClass());
        throw null;
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j) {
        return F0.A(j, this.a);
    }
}
