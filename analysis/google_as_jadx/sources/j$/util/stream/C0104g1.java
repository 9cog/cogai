package j$.util.stream;

import j$.util.Spliterator;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.g1  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0104g1 extends C0089d3 implements L0, G0 {
    @Override // j$.util.stream.G0, j$.util.stream.J0
    public final L0 a() {
        return this;
    }

    @Override // j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final /* synthetic */ void accept(int i) {
        F0.k();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.R0
    public final /* bridge */ /* synthetic */ R0 b(int i) {
        b(i);
        throw null;
    }

    @Override // j$.util.stream.AbstractC0121j3, j$.util.stream.Q0
    public final Object d() {
        return (double[]) super.d();
    }

    @Override // j$.util.stream.AbstractC0121j3, j$.util.stream.Q0
    public final void e(Object obj) {
        super.e((DoubleConsumer) obj);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ R0 h(long j, long j2, IntFunction intFunction) {
        return F0.t(this, j, j2);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void i(Object[] objArr, int i) {
        F0.n(this, (Double[]) objArr, i);
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final void k() {
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final void l(long j) {
        clear();
        z(j);
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ boolean n() {
        return false;
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ Object[] o(IntFunction intFunction) {
        return F0.m(this, intFunction);
    }

    @Override // j$.util.stream.InterfaceC0184w2
    public final /* synthetic */ void q(Double d) {
        F0.e(this, d);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ int r() {
        return 0;
    }

    @Override // j$.util.stream.AbstractC0121j3, j$.util.stream.Q0
    public final void s(int i, Object obj) {
        super.s(i, (double[]) obj);
    }

    @Override // j$.util.stream.C0089d3, java.lang.Iterable, j$.lang.a
    public final j$.util.Z spliterator() {
        return super.spliterator();
    }

    @Override // j$.util.stream.J0
    public final R0 a() {
        return this;
    }

    @Override // j$.util.stream.InterfaceC0199z2
    public final /* synthetic */ void accept(long j) {
        F0.l();
        throw null;
    }

    @Override // j$.util.stream.Q0, j$.util.stream.R0
    public final Q0 b(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.C0089d3, java.lang.Iterable, j$.lang.a
    public final Spliterator spliterator() {
        return super.spliterator();
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        q((Double) obj);
    }
}
