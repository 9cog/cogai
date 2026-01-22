package j$.util.stream;

import java.util.function.LongConsumer;
/* loaded from: classes2.dex */
public final /* synthetic */ class O0 implements LongConsumer {
    public final /* synthetic */ int a;

    public /* synthetic */ O0(int i) {
        this.a = i;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j) {
        int i = this.a;
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        switch (this.a) {
            case 0:
                return j$.nio.channels.c.b(this, longConsumer);
            default:
                return j$.nio.channels.c.b(this, longConsumer);
        }
    }

    private final void accept$j$$util$stream$Node$OfLong$$ExternalSyntheticLambda0(long j) {
    }

    private final void accept$j$$util$stream$StreamSpliterators$SliceSpliterator$OfLong$$ExternalSyntheticLambda0(long j) {
    }
}
