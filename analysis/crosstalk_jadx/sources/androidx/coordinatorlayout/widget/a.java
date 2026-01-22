package androidx.coordinatorlayout.widget;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import l0.g;
import w0.e;
import w0.f;
/* loaded from: classes.dex */
public final class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final e<ArrayList<T>> f3084a = new f(10);

    /* renamed from: b  reason: collision with root package name */
    private final g<T, ArrayList<T>> f3085b = new g<>();

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<T> f3086c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private final HashSet<T> f3087d = new HashSet<>();

    private void e(T t9, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t9)) {
            return;
        }
        if (hashSet.contains(t9)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t9);
        ArrayList<T> arrayList2 = this.f3085b.get(t9);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                e(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(t9);
        arrayList.add(t9);
    }

    private ArrayList<T> f() {
        ArrayList<T> b10 = this.f3084a.b();
        return b10 == null ? new ArrayList<>() : b10;
    }

    private void k(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f3084a.a(arrayList);
    }

    public void a(T t9, T t10) {
        if (!this.f3085b.containsKey(t9) || !this.f3085b.containsKey(t10)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayList = this.f3085b.get(t9);
        if (arrayList == null) {
            arrayList = f();
            this.f3085b.put(t9, arrayList);
        }
        arrayList.add(t10);
    }

    public void b(T t9) {
        if (this.f3085b.containsKey(t9)) {
            return;
        }
        this.f3085b.put(t9, null);
    }

    public void c() {
        int size = this.f3085b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> m10 = this.f3085b.m(i10);
            if (m10 != null) {
                k(m10);
            }
        }
        this.f3085b.clear();
    }

    public boolean d(T t9) {
        return this.f3085b.containsKey(t9);
    }

    public List g(T t9) {
        return this.f3085b.get(t9);
    }

    public List<T> h(T t9) {
        int size = this.f3085b.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> m10 = this.f3085b.m(i10);
            if (m10 != null && m10.contains(t9)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f3085b.i(i10));
            }
        }
        return arrayList;
    }

    public ArrayList<T> i() {
        this.f3086c.clear();
        this.f3087d.clear();
        int size = this.f3085b.size();
        for (int i10 = 0; i10 < size; i10++) {
            e(this.f3085b.i(i10), this.f3086c, this.f3087d);
        }
        return this.f3086c;
    }

    public boolean j(T t9) {
        int size = this.f3085b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<T> m10 = this.f3085b.m(i10);
            if (m10 != null && m10.contains(t9)) {
                return true;
            }
        }
        return false;
    }
}
