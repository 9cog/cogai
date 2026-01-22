package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.BinaryOperator;
import java.util.function.LongFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class Y0 extends AbstractC0091e {
    protected final AbstractC0073b h;
    protected final LongFunction i;
    protected final BinaryOperator j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Y0(AbstractC0073b abstractC0073b, Spliterator spliterator, LongFunction longFunction, BinaryOperator binaryOperator) {
        super(abstractC0073b, spliterator);
        this.h = abstractC0073b;
        this.i = longFunction;
        this.j = binaryOperator;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final Object a() {
        J0 j0 = (J0) this.i.apply(this.h.C(this.b));
        this.h.R(this.b, j0);
        return j0.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final AbstractC0091e e(Spliterator spliterator) {
        return new Y0(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC0091e, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC0091e abstractC0091e = this.d;
        if (abstractC0091e != null) {
            f((R0) this.j.apply((R0) ((Y0) abstractC0091e).c(), (R0) ((Y0) this.e).c()));
        }
        super.onCompletion(countedCompleter);
    }

    Y0(Y0 y0, Spliterator spliterator) {
        super(y0, spliterator);
        this.h = y0.h;
        this.i = y0.i;
        this.j = y0.j;
    }
}
