package j$.util.stream;

import j$.util.function.IntConsumer$CC;
import java.util.function.IntConsumer;
/* renamed from: j$.util.stream.b0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0074b0 implements IntConsumer {
    public final /* synthetic */ InterfaceC0199z2 a;

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        this.a.accept(i);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$CC.$default$andThen(this, intConsumer);
    }
}
