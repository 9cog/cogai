package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.Consumer;
/* loaded from: classes2.dex */
final class W3 extends AbstractC0175u3 {
    @Override // j$.util.stream.AbstractC0175u3
    final void d() {
        C0126k3 c0126k3 = new C0126k3();
        this.h = c0126k3;
        Objects.requireNonNull(c0126k3);
        this.e = this.b.S(new V3(c0126k3, 0));
        this.f = new C0067a(7, this);
    }

    @Override // j$.util.stream.AbstractC0175u3
    final AbstractC0175u3 e(Spliterator spliterator) {
        return new AbstractC0175u3(this.b, spliterator, this.a);
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        if (this.h == null && !this.i) {
            Objects.requireNonNull(consumer);
            c();
            Objects.requireNonNull(consumer);
            V3 v3 = new V3(consumer, 1);
            this.b.R(this.d, v3);
            this.i = true;
            return;
        }
        do {
        } while (tryAdvance(consumer));
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Object obj;
        Objects.requireNonNull(consumer);
        boolean a = a();
        if (a) {
            C0126k3 c0126k3 = (C0126k3) this.h;
            long j = this.g;
            if (c0126k3.c == 0) {
                if (j < c0126k3.b) {
                    obj = c0126k3.e[(int) j];
                } else {
                    throw new IndexOutOfBoundsException(Long.toString(j));
                }
            } else if (j < c0126k3.count()) {
                for (int i = 0; i <= c0126k3.c; i++) {
                    long j2 = c0126k3.d[i];
                    Object[] objArr = c0126k3.f[i];
                    if (j < objArr.length + j2) {
                        obj = objArr[(int) (j - j2)];
                    }
                }
                throw new IndexOutOfBoundsException(Long.toString(j));
            } else {
                throw new IndexOutOfBoundsException(Long.toString(j));
            }
            consumer.accept(obj);
        }
        return a;
    }
}
