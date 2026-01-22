package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import j$.util.Spliterators;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.util.stream.k3  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0126k3 extends AbstractC0085d implements Consumer, Iterable, j$.lang.a {
    protected Object[] e = new Object[1 << 4];
    protected Object[][] f;

    @Override // java.util.function.Consumer
    public void accept(Object obj) {
        long length;
        int i = this.b;
        Object[] objArr = this.e;
        if (i == objArr.length) {
            if (this.f == null) {
                Object[][] objArr2 = new Object[8];
                this.f = objArr2;
                this.d = new long[8];
                objArr2[0] = objArr;
            }
            int i2 = this.c;
            int i3 = i2 + 1;
            Object[][] objArr3 = this.f;
            if (i3 >= objArr3.length || objArr3[i3] == null) {
                if (i2 == 0) {
                    length = objArr.length;
                } else {
                    length = objArr3[i2].length + this.d[i2];
                }
                v(length + 1);
            }
            this.b = 0;
            int i4 = this.c + 1;
            this.c = i4;
            this.e = this.f[i4];
        }
        Object[] objArr4 = this.e;
        int i5 = this.b;
        this.b = i5 + 1;
        objArr4[i5] = obj;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // j$.util.stream.AbstractC0085d
    public final void clear() {
        Object[][] objArr = this.f;
        if (objArr != null) {
            this.e = objArr[0];
            int i = 0;
            while (true) {
                Object[] objArr2 = this.e;
                if (i >= objArr2.length) {
                    break;
                }
                objArr2[i] = null;
                i++;
            }
            this.f = null;
            this.d = null;
        } else {
            for (int i2 = 0; i2 < this.b; i2++) {
                this.e[i2] = null;
            }
        }
        this.b = 0;
        this.c = 0;
    }

    @Override // java.lang.Iterable, j$.lang.a
    public void forEach(Consumer consumer) {
        for (int i = 0; i < this.c; i++) {
            for (Object obj : this.f[i]) {
                consumer.accept(obj);
            }
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            consumer.accept(this.e[i2]);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return Spliterators.i(spliterator());
    }

    @Override // java.lang.Iterable, j$.lang.a
    public Spliterator spliterator() {
        return new C0077b3(this, 0, this.c, 0, this.b);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Objects.requireNonNull(arrayList);
        forEach(new C0067a(11, arrayList));
        String obj = arrayList.toString();
        return "SpinedBuffer:" + obj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void v(long j) {
        long length;
        Object[][] objArr;
        int i;
        int i2 = this.c;
        if (i2 == 0) {
            length = this.e.length;
        } else {
            length = this.d[i2] + this.f[i2].length;
        }
        if (j > length) {
            if (this.f == null) {
                Object[][] objArr2 = new Object[8];
                this.f = objArr2;
                this.d = new long[8];
                objArr2[0] = this.e;
            }
            int i3 = i2 + 1;
            while (j > length) {
                Object[][] objArr3 = this.f;
                if (i3 >= objArr3.length) {
                    int length2 = objArr3.length * 2;
                    this.f = (Object[][]) Arrays.copyOf(objArr3, length2);
                    this.d = Arrays.copyOf(this.d, length2);
                }
                int i4 = this.a;
                if (i3 != 0 && i3 != 1) {
                    i4 = Math.min((i4 + i3) - 1, 30);
                }
                int i5 = 1 << i4;
                this.f[i3] = new Object[i5];
                long[] jArr = this.d;
                jArr[i3] = jArr[i3 - 1] + objArr[i].length;
                length += i5;
                i3++;
            }
        }
    }
}
