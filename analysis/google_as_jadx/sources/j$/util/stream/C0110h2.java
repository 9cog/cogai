package j$.util.stream;

import java.util.function.LongConsumer;
/* renamed from: j$.util.stream.h2  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0110h2 extends AbstractC0120j2 implements InterfaceC0194y2 {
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

    @Override // j$.util.stream.AbstractC0120j2, j$.util.stream.InterfaceC0199z2
    public final void accept(long j) {
        this.b++;
    }
}
