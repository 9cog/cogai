package defpackage;

import java.util.Arrays;
import java.util.Collection;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lgf  reason: default package */
/* loaded from: classes.dex */
public abstract class lgf extends lgg {
    Object[] a;
    int b;
    boolean c;

    public lgf(int i) {
        hgz.S(i, "initialCapacity");
        this.a = new Object[i];
        this.b = 0;
    }

    private final void g(int i) {
        int length = this.a.length;
        int e = e(length, this.b + i);
        if (e <= length && !this.c) {
            return;
        }
        this.a = Arrays.copyOf(this.a, e);
        this.c = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(Object[] objArr, int i) {
        hie.D(objArr, i);
        g(i);
        System.arraycopy(objArr, 0, this.a, this.b, i);
        this.b += i;
    }

    public final void b(Object obj) {
        hgz.at(obj);
        g(1);
        Object[] objArr = this.a;
        int i = this.b;
        this.b = i + 1;
        objArr[i] = obj;
    }

    @Override // defpackage.lgg
    public /* bridge */ /* synthetic */ void c(Object obj) {
        throw null;
    }

    public final void d(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            g(collection.size());
            if (collection instanceof lgh) {
                this.b = ((lgh) collection).y(this.a, this.b);
                return;
            }
        }
        for (Object obj : iterable) {
            c(obj);
        }
    }
}
