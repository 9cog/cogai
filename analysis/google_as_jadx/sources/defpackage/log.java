package defpackage;

import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: log  reason: default package */
/* loaded from: classes.dex */
public final class log extends lpt {
    public Object[] a = new Object[8];
    public int b = 0;

    public final int a(lot lotVar) {
        for (int i = 0; i < this.b; i++) {
            if (this.a[i + i].equals(lotVar)) {
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.lpt
    public final int b() {
        return this.b;
    }

    @Override // defpackage.lpt
    public final lot c(int i) {
        if (i < this.b) {
            return (lot) this.a[i + i];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // defpackage.lpt
    public final Object d(lot lotVar) {
        int a = a(lotVar);
        if (a != -1) {
            return lotVar.c(this.a[a + a + 1]);
        }
        return null;
    }

    @Override // defpackage.lpt
    public final Object e(int i) {
        if (i < this.b) {
            return this.a[i + i + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f(lot lotVar, Object obj) {
        int a;
        if (!lotVar.b && (a = a(lotVar)) != -1) {
            lre.m(obj, "metadata value");
            this.a[a + a + 1] = obj;
            return;
        }
        int i = this.b + 1;
        Object[] objArr = this.a;
        int length = objArr.length;
        if (i + i > length) {
            this.a = Arrays.copyOf(objArr, length + length);
        }
        Object[] objArr2 = this.a;
        int i2 = this.b;
        lre.m(lotVar, "metadata key");
        objArr2[i2 + i2] = lotVar;
        Object[] objArr3 = this.a;
        int i3 = this.b;
        lre.m(obj, "metadata value");
        objArr3[i3 + i3 + 1] = obj;
        this.b++;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata{");
        for (int i = 0; i < this.b; i++) {
            sb.append(" '");
            sb.append(c(i));
            sb.append("': ");
            sb.append(e(i));
        }
        sb.append(" }");
        return sb.toString();
    }
}
