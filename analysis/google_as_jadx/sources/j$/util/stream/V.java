package j$.util.stream;

import java.util.function.LongConsumer;
/* loaded from: classes2.dex */
final class V extends X implements InterfaceC0194y2 {
    final LongConsumer b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public V(LongConsumer longConsumer, boolean z) {
        super(z);
        this.b = longConsumer;
    }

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

    @Override // j$.util.stream.X, j$.util.stream.InterfaceC0199z2
    public final void accept(long j) {
        this.b.accept(j);
    }
}
