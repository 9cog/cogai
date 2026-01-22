package j$.util.stream;

import java.util.function.Consumer;
/* loaded from: classes2.dex */
final class W extends X {
    final Consumer b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public W(Consumer consumer, boolean z) {
        super(z);
        this.b = consumer;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.b.accept(obj);
    }
}
