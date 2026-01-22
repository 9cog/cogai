package q3;

import java.util.Arrays;
import java.util.Collection;
/* loaded from: classes.dex */
class d1 extends e1 {

    /* renamed from: a  reason: collision with root package name */
    Object[] f12919a = new Object[4];

    /* renamed from: b  reason: collision with root package name */
    int f12920b = 0;

    /* renamed from: c  reason: collision with root package name */
    boolean f12921c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d1(int i10) {
    }

    private final void d(int i10) {
        Object[] objArr = this.f12919a;
        int length = objArr.length;
        if (length < i10) {
            int i11 = length + (length >> 1) + 1;
            if (i11 < i10) {
                int highestOneBit = Integer.highestOneBit(i10 - 1);
                i11 = highestOneBit + highestOneBit;
            }
            if (i11 < 0) {
                i11 = Integer.MAX_VALUE;
            }
            this.f12919a = Arrays.copyOf(objArr, i11);
        } else if (!this.f12921c) {
            return;
        } else {
            this.f12919a = (Object[]) objArr.clone();
        }
        this.f12921c = false;
    }

    public final d1 b(Object obj) {
        obj.getClass();
        d(this.f12920b + 1);
        Object[] objArr = this.f12919a;
        int i10 = this.f12920b;
        this.f12920b = i10 + 1;
        objArr[i10] = obj;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e1 c(Iterable iterable) {
        if (iterable instanceof Collection) {
            d(this.f12920b + iterable.size());
            if (iterable instanceof f1) {
                this.f12920b = ((f1) iterable).g(this.f12919a, this.f12920b);
                return this;
            }
        }
        for (Object obj : iterable) {
            a(obj);
        }
        return this;
    }
}
