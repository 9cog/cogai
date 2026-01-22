package j$.util.stream;

import j$.util.Spliterator;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.y1  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0193y1 extends C0111h3 implements P0, I0 {
    @Override // j$.util.stream.I0, j$.util.stream.J0
    public final P0 a() {
        return this;
    }

    @Override // j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0184w2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d) {
        F0.a();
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
        return (long[]) super.d();
    }

    @Override // j$.util.stream.AbstractC0121j3, j$.util.stream.Q0
    public final void e(Object obj) {
        super.e((LongConsumer) obj);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ R0 h(long j, long j2, IntFunction intFunction) {
        return F0.v(this, j, j2);
    }

    @Override // j$.util.stream.R0
    public final /* synthetic */ void i(Object[] objArr, int i) {
        F0.p(this, (Long[]) objArr, i);
    }

    @Override // j$.util.stream.InterfaceC0194y2
    public final /* synthetic */ void j(Long l) {
        F0.i(this, l);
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

    @Override // j$.util.stream.R0
    public final /* synthetic */ int r() {
        return 0;
    }

    @Override // j$.util.stream.AbstractC0121j3, j$.util.stream.Q0
    public final void s(int i, Object obj) {
        super.s(i, (long[]) obj);
    }

    @Override // j$.util.stream.C0111h3, java.lang.Iterable, j$.lang.a
    public final j$.util.Z spliterator() {
        return super.spliterator();
    }

    @Override // j$.util.stream.J0
    public final R0 a() {
        return this;
    }

    @Override // j$.util.stream.InterfaceC0199z2, j$.util.stream.InterfaceC0189x2, java.util.function.IntConsumer
    public final /* synthetic */ void accept(int i) {
        F0.k();
        throw null;
    }

    @Override // j$.util.stream.Q0, j$.util.stream.R0
    public final Q0 b(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // j$.util.stream.C0111h3, java.lang.Iterable, j$.lang.a
    public final Spliterator spliterator() {
        return super.spliterator();
    }

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        j((Long) obj);
    }
}
