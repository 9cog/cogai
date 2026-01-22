package j$.util.stream;
/* renamed from: j$.util.stream.f0  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0098f0 extends AbstractC0169t2 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0098f0(int i, InterfaceC0199z2 interfaceC0199z2) {
        super(interfaceC0199z2);
        this.b = i;
    }

    @Override // j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final void accept(int i) {
        switch (this.b) {
            case 0:
                this.a.accept(i);
                return;
            default:
                this.a.accept(i);
                return;
        }
    }
}
