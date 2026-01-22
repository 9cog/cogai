package b3;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import z2.a;
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: a  reason: collision with root package name */
    private final SparseIntArray f5637a = new SparseIntArray();

    /* renamed from: b  reason: collision with root package name */
    private y2.e f5638b;

    public j0(y2.e eVar) {
        r.k(eVar);
        this.f5638b = eVar;
    }

    public final int a(Context context, int i10) {
        return this.f5637a.get(i10, -1);
    }

    @ResultIgnorabilityUnspecified
    public final int b(Context context, a.f fVar) {
        r.k(context);
        r.k(fVar);
        int i10 = 0;
        if (fVar.j()) {
            int k10 = fVar.k();
            int a10 = a(context, k10);
            if (a10 == -1) {
                int i11 = 0;
                while (true) {
                    if (i11 >= this.f5637a.size()) {
                        i10 = -1;
                        break;
                    }
                    int keyAt = this.f5637a.keyAt(i11);
                    if (keyAt > k10 && this.f5637a.get(keyAt) == 0) {
                        break;
                    }
                    i11++;
                }
                a10 = i10 == -1 ? this.f5638b.h(context, k10) : i10;
                this.f5637a.put(k10, a10);
            }
            return a10;
        }
        return 0;
    }

    public final void c() {
        this.f5637a.clear();
    }
}
