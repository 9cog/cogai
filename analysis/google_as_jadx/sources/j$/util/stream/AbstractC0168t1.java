package j$.util.stream;

import j$.util.Spliterator;
import java.util.ArrayDeque;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
/* renamed from: j$.util.stream.t1  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
abstract class AbstractC0168t1 extends AbstractC0178v1 implements j$.util.Z {
    @Override // j$.util.Z
    public final void forEachRemaining(Object obj) {
        if (this.a == null) {
            return;
        }
        if (this.d == null) {
            Spliterator spliterator = this.c;
            if (spliterator == null) {
                ArrayDeque b = b();
                while (true) {
                    Q0 q0 = (Q0) AbstractC0178v1.a(b);
                    if (q0 != null) {
                        q0.e(obj);
                    } else {
                        this.a = null;
                        return;
                    }
                }
            } else {
                ((j$.util.Z) spliterator).forEachRemaining(obj);
            }
        } else {
            do {
            } while (tryAdvance(obj));
        }
    }

    @Override // j$.util.Z
    public final boolean tryAdvance(Object obj) {
        Q0 q0;
        if (c()) {
            boolean tryAdvance = ((j$.util.Z) this.d).tryAdvance(obj);
            if (!tryAdvance) {
                if (this.c == null && (q0 = (Q0) AbstractC0178v1.a(this.e)) != null) {
                    j$.util.Z spliterator = q0.spliterator();
                    this.d = spliterator;
                    return spliterator.tryAdvance(obj);
                }
                this.a = null;
            }
            return tryAdvance;
        }
        return false;
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }
}
