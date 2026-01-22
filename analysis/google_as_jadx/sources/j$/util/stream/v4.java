package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class v4 extends AbstractC0091e {
    private final AbstractC0073b h;
    private final IntFunction i;
    private final boolean j;
    private long k;
    private long l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v4(AbstractC0073b abstractC0073b, AbstractC0073b abstractC0073b2, Spliterator spliterator, IntFunction intFunction) {
        super(abstractC0073b2, spliterator);
        this.h = abstractC0073b;
        this.i = intFunction;
        this.j = EnumC0165s3.ORDERED.w(abstractC0073b2.G());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final Object a() {
        long j;
        boolean z;
        boolean d = d();
        if (!d && this.j && EnumC0165s3.SIZED.A(this.h.c)) {
            j = this.h.C(this.b);
        } else {
            j = -1;
        }
        J0 J = this.a.J(j, this.i);
        t4 t4Var = (t4) this.h;
        if (this.j && !d) {
            z = true;
        } else {
            z = false;
        }
        u4 j2 = t4Var.j(J, z);
        this.a.R(this.b, j2);
        R0 a = J.a();
        this.k = a.count();
        this.l = j2.f();
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final AbstractC0091e e(Spliterator spliterator) {
        return new v4(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC0091e, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        R0 F;
        AbstractC0091e abstractC0091e = this.d;
        if (abstractC0091e != null) {
            if (this.j) {
                v4 v4Var = (v4) abstractC0091e;
                long j = v4Var.l;
                this.l = j;
                if (j == v4Var.k) {
                    this.l = j + ((v4) this.e).l;
                }
            }
            v4 v4Var2 = (v4) abstractC0091e;
            long j2 = v4Var2.k;
            v4 v4Var3 = (v4) this.e;
            this.k = j2 + v4Var3.k;
            if (v4Var2.k == 0) {
                F = (R0) v4Var3.c();
            } else if (v4Var3.k == 0) {
                F = (R0) v4Var2.c();
            } else {
                F = F0.F(this.h.E(), (R0) ((v4) this.d).c(), (R0) ((v4) this.e).c());
            }
            R0 r0 = F;
            if (d() && this.j) {
                r0 = r0.h(this.l, r0.count(), this.i);
            }
            f(r0);
        }
        super.onCompletion(countedCompleter);
    }

    v4(v4 v4Var, Spliterator spliterator) {
        super(v4Var, spliterator);
        this.h = v4Var.h;
        this.i = v4Var.i;
        this.j = v4Var.j;
    }
}
