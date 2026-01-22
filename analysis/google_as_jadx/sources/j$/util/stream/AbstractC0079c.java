package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.c  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0079c extends AbstractC0091e {
    protected final AtomicReference h;
    protected volatile boolean i;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC0079c(AbstractC0073b abstractC0073b, Spliterator spliterator) {
        super(abstractC0073b, spliterator);
        this.h = new AtomicReference(null);
    }

    @Override // j$.util.stream.AbstractC0091e
    public final Object c() {
        if (d()) {
            Object obj = this.h.get();
            if (obj == null) {
                return j();
            }
            return obj;
        }
        return super.c();
    }

    @Override // j$.util.stream.AbstractC0091e, java.util.concurrent.CountedCompleter
    public final void compute() {
        Object obj;
        Spliterator trySplit;
        CountedCompleter completer;
        Spliterator spliterator = this.b;
        long estimateSize = spliterator.estimateSize();
        long j = this.c;
        if (j == 0) {
            j = AbstractC0091e.g(estimateSize);
            this.c = j;
        }
        AtomicReference atomicReference = this.h;
        boolean z = false;
        AbstractC0079c abstractC0079c = this;
        while (true) {
            obj = atomicReference.get();
            if (obj != null) {
                break;
            }
            boolean z2 = abstractC0079c.i;
            if (!z2) {
                completer = abstractC0079c.getCompleter();
                while (true) {
                    AbstractC0079c abstractC0079c2 = (AbstractC0079c) ((AbstractC0091e) completer);
                    if (z2 || abstractC0079c2 == null) {
                        break;
                    }
                    z2 = abstractC0079c2.i;
                    completer = abstractC0079c2.getCompleter();
                }
            }
            if (z2) {
                obj = abstractC0079c.j();
                break;
            } else if (estimateSize <= j || (trySplit = spliterator.trySplit()) == null) {
                break;
            } else {
                AbstractC0079c abstractC0079c3 = (AbstractC0079c) abstractC0079c.e(trySplit);
                abstractC0079c.d = abstractC0079c3;
                AbstractC0079c abstractC0079c4 = (AbstractC0079c) abstractC0079c.e(spliterator);
                abstractC0079c.e = abstractC0079c4;
                abstractC0079c.setPendingCount(1);
                if (z) {
                    spliterator = trySplit;
                    abstractC0079c = abstractC0079c3;
                    abstractC0079c3 = abstractC0079c4;
                } else {
                    abstractC0079c = abstractC0079c4;
                }
                z = !z;
                abstractC0079c3.fork();
                estimateSize = spliterator.estimateSize();
            }
        }
        obj = abstractC0079c.a();
        abstractC0079c.f(obj);
        abstractC0079c.tryComplete();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final void f(Object obj) {
        if (d()) {
            if (obj != null) {
                j$.util.concurrent.n.a(this.h, null, obj);
                return;
            }
            return;
        }
        super.f(obj);
    }

    @Override // j$.util.stream.AbstractC0091e, java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public final Object getRawResult() {
        return c();
    }

    protected void h() {
        this.i = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void i() {
        CountedCompleter completer;
        CountedCompleter completer2;
        completer = getCompleter();
        AbstractC0079c abstractC0079c = (AbstractC0079c) ((AbstractC0091e) completer);
        AbstractC0079c abstractC0079c2 = this;
        while (abstractC0079c != null) {
            if (abstractC0079c.d == abstractC0079c2) {
                AbstractC0079c abstractC0079c3 = (AbstractC0079c) abstractC0079c.e;
                if (!abstractC0079c3.i) {
                    abstractC0079c3.h();
                }
            }
            completer2 = abstractC0079c.getCompleter();
            AbstractC0079c abstractC0079c4 = (AbstractC0079c) ((AbstractC0091e) completer2);
            abstractC0079c2 = abstractC0079c;
            abstractC0079c = abstractC0079c4;
        }
    }

    protected abstract Object j();

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC0079c(AbstractC0079c abstractC0079c, Spliterator spliterator) {
        super(abstractC0079c, spliterator);
        this.h = abstractC0079c.h;
    }
}
