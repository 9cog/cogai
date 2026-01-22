package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lgu  reason: default package */
/* loaded from: classes.dex */
public class lgu {
    Object[] a;
    int b;
    nzn c;

    public lgu() {
        this(4);
    }

    private final lgy a(boolean z) {
        nzn nznVar;
        nzn nznVar2;
        if (z && (nznVar2 = this.c) != null) {
            throw nznVar2.f();
        }
        lmh r = lmh.r(this.b, this.a, this);
        if (z && (nznVar = this.c) != null) {
            throw nznVar.f();
        }
        return r;
    }

    private final void c(int i) {
        Object[] objArr = this.a;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.a = Arrays.copyOf(objArr, lgg.e(length, i2));
        }
    }

    public lgy b() {
        return a(true);
    }

    public final lgy d() {
        return a(false);
    }

    public final void e(Map.Entry entry) {
        h(entry.getKey(), entry.getValue());
    }

    public final void f(Map map) {
        i(((lgy) map).entrySet());
    }

    public final void g(lgu lguVar) {
        hgz.at(lguVar);
        c(this.b + lguVar.b);
        Object[] objArr = lguVar.a;
        Object[] objArr2 = this.a;
        int i = this.b;
        int i2 = lguVar.b;
        System.arraycopy(objArr, 0, objArr2, i + i, i2 + i2);
        this.b += lguVar.b;
    }

    public final void h(Object obj, Object obj2) {
        c(this.b + 1);
        hgz.Q(obj, obj2);
        Object[] objArr = this.a;
        int i = this.b;
        int i2 = i + i;
        objArr[i2] = obj;
        objArr[i2 + 1] = obj2;
        this.b = i + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(Iterable iterable) {
        if (iterable instanceof Collection) {
            c(this.b + iterable.size());
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            e((Map.Entry) it.next());
        }
    }

    public lgu(int i) {
        this.a = new Object[i + i];
        this.b = 0;
    }
}
