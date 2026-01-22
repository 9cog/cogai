package j$.util.stream;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
/* loaded from: classes2.dex */
public final /* synthetic */ class C3 implements InterfaceC0184w2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DoubleConsumer b;

    public /* synthetic */ C3(DoubleConsumer doubleConsumer, int i) {
        this.a = i;
        this.b = doubleConsumer;
    }

    @Override // j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public final void accept(double d) {
        switch (this.a) {
            case 0:
                ((C0089d3) this.b).accept(d);
                return;
            default:
                this.b.accept(d);
                return;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.a) {
            case 0:
                return Consumer$CC.$default$andThen(this, consumer);
            default:
                return Consumer$CC.$default$andThen(this, consumer);
        }
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void k() {
        int i = this.a;
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void l(long j) {
        int i = this.a;
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ boolean n() {
        switch (this.a) {
            case 0:
                return false;
            default:
                return false;
        }
    }

    @Override // j$.util.stream.InterfaceC0184w2
    public final /* synthetic */ void q(Double d) {
        switch (this.a) {
            case 0:
                F0.e(this, d);
                return;
            default:
                F0.e(this, d);
                return;
        }
    }

    @Override // j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final /* synthetic */ void accept(int i) {
        switch (this.a) {
            case 0:
                F0.k();
                throw null;
            default:
                F0.k();
                throw null;
        }
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        switch (this.a) {
            case 0:
                return j$.nio.channels.c.a(this, doubleConsumer);
            default:
                return j$.nio.channels.c.a(this, doubleConsumer);
        }
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void accept(long j) {
        switch (this.a) {
            case 0:
                F0.l();
                throw null;
            default:
                F0.l();
                throw null;
        }
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        switch (this.a) {
            case 0:
                q((Double) obj);
                return;
            default:
                q((Double) obj);
                return;
        }
    }

    private final /* synthetic */ void b(long j) {
    }

    private final /* synthetic */ void c(long j) {
    }

    private final /* synthetic */ void d() {
    }

    private final /* synthetic */ void e() {
    }
}
