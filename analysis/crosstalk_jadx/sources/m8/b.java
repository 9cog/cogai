package m8;

import java.util.Arrays;
import m8.d;
import o7.k;
import o7.r;
/* loaded from: classes.dex */
public abstract class b<S extends d<?>> {

    /* renamed from: e  reason: collision with root package name */
    private S[] f11794e;

    /* renamed from: f  reason: collision with root package name */
    private int f11795f;

    /* renamed from: g  reason: collision with root package name */
    private int f11796g;

    /* JADX INFO: Access modifiers changed from: protected */
    public final S b() {
        S s9;
        synchronized (this) {
            S[] sArr = this.f11794e;
            if (sArr == null) {
                sArr = d(2);
                this.f11794e = sArr;
            } else if (this.f11795f >= sArr.length) {
                Object[] copyOf = Arrays.copyOf(sArr, sArr.length * 2);
                kotlin.jvm.internal.k.d(copyOf, "copyOf(this, newSize)");
                this.f11794e = (S[]) ((d[]) copyOf);
                sArr = (S[]) ((d[]) copyOf);
            }
            int i10 = this.f11796g;
            do {
                s9 = sArr[i10];
                if (s9 == null) {
                    s9 = c();
                    sArr[i10] = s9;
                }
                i10++;
                if (i10 >= sArr.length) {
                    i10 = 0;
                }
                kotlin.jvm.internal.k.c(s9, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
            } while (!s9.a(this));
            this.f11796g = i10;
            this.f11795f++;
        }
        return s9;
    }

    protected abstract S c();

    protected abstract S[] d(int i10);

    /* JADX INFO: Access modifiers changed from: protected */
    public final void e(S s9) {
        int i10;
        q7.d<r>[] b10;
        synchronized (this) {
            int i11 = this.f11795f - 1;
            this.f11795f = i11;
            if (i11 == 0) {
                this.f11796g = 0;
            }
            kotlin.jvm.internal.k.c(s9, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
            b10 = s9.b(this);
        }
        for (q7.d<r> dVar : b10) {
            if (dVar != null) {
                k.a aVar = o7.k.f12370e;
                dVar.resumeWith(o7.k.a(r.f12379a));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final S[] f() {
        return this.f11794e;
    }
}
