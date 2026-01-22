package j$.util.stream;

import java.util.function.IntFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.l1  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0129l1 implements R0 {
    @Override // j$.util.stream.R0
    public R0 b(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.R0
    public final long count() {
        return 0L;
    }

    public final void e(Object obj) {
    }

    @Override // j$.util.stream.R0
    public /* synthetic */ R0 h(long j, long j2, IntFunction intFunction) {
        return F0.w(this, j, j2, intFunction);
    }

    @Override // j$.util.stream.R0
    public final Object[] o(IntFunction intFunction) {
        return (Object[]) intFunction.apply(0);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ int r() {
        return 0;
    }

    public final void s(int i, Object obj) {
    }
}
