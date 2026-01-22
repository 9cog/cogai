package j$.util.stream;

import java.util.function.LongConsumer;
import java.util.function.LongPredicate;
/* renamed from: j$.util.stream.z0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0197z0 extends B0 implements InterfaceC0194y2 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        j((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.nio.channels.c.b(this, longConsumer);
    }

    @Override // j$.util.stream.InterfaceC0194y2
    public final /* synthetic */ void j(Long l) {
        F0.i(this, l);
    }

    @Override // j$.util.stream.B0, j$.util.stream.InterfaceC0199z2
    public final void accept(long j) {
        if (this.a) {
            return;
        }
        LongPredicate longPredicate = null;
        longPredicate.test(j);
        throw null;
    }
}
