package j$.util;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
/* renamed from: j$.util.x  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0205x implements DoubleConsumer {
    public final /* synthetic */ Consumer a;

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d) {
        this.a.accept(Double.valueOf(d));
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.nio.channels.c.a(this, doubleConsumer);
    }
}
