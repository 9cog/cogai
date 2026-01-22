package j$.util.stream;

import j$.util.Spliterator;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public abstract class X implements InterfaceC0072a4, InterfaceC0078b4 {
    private final boolean a;

    /* JADX INFO: Access modifiers changed from: protected */
    public X(boolean z) {
        this.a = z;
    }

    public /* synthetic */ void accept(double d) {
        F0.a();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.InterfaceC0072a4
    public final Object b(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        abstractC0073b.R(spliterator, this);
        return null;
    }

    @Override // j$.util.stream.InterfaceC0072a4
    public final Object c(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        if (this.a) {
            new Z(abstractC0073b, spliterator, this).invoke();
            return null;
        }
        new C0068a0(abstractC0073b, spliterator, abstractC0073b.S(this)).invoke();
        return null;
    }

    @Override // j$.util.stream.InterfaceC0072a4
    public final int d() {
        if (this.a) {
            return 0;
        }
        return EnumC0165s3.r;
    }

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return null;
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void k() {
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void l(long j) {
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ boolean n() {
        return false;
    }

    public /* synthetic */ void accept(int i) {
        F0.k();
        throw null;
    }

    public /* synthetic */ void accept(long j) {
        F0.l();
        throw null;
    }
}
