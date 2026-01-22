package j$.util.stream;

import java.util.function.LongConsumer;
/* renamed from: j$.util.stream.m0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0133m0 implements LongConsumer {
    public final /* synthetic */ InterfaceC0199z2 a;

    @Override // java.util.function.LongConsumer
    public final void accept(long j) {
        this.a.accept(j);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.nio.channels.c.b(this, longConsumer);
    }
}
