package j$.util.stream;

import java.util.concurrent.CountedCompleter;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public abstract class I1 extends CountedCompleter {
    protected final R0 a;
    protected final int b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public I1(R0 r0) {
        this.a = r0;
        this.b = 0;
    }

    abstract void a();

    abstract I1 b(int i, int i2);

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        I1 i1 = this;
        while (i1.a.r() != 0) {
            AbstractC0162s0.q(i1, i1.a.r() - 1);
            int i = 0;
            int i2 = 0;
            while (i < i1.a.r() - 1) {
                I1 b = i1.b(i, i1.b + i2);
                i2 = (int) (i2 + b.a.count());
                b.fork();
                i++;
            }
            i1 = i1.b(i, i1.b + i2);
        }
        i1.a();
        AbstractC0162s0.p(i1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public I1(I1 i1, R0 r0, int i) {
        super(i1);
        this.a = r0;
        this.b = i;
    }
}
