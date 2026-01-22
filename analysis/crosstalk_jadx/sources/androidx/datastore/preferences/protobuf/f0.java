package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public class f0 extends c<String> implements g0, RandomAccess {

    /* renamed from: g  reason: collision with root package name */
    private static final f0 f3815g;

    /* renamed from: h  reason: collision with root package name */
    public static final g0 f3816h;

    /* renamed from: f  reason: collision with root package name */
    private final List<Object> f3817f;

    static {
        f0 f0Var = new f0();
        f3815g = f0Var;
        f0Var.h();
        f3816h = f0Var;
    }

    public f0() {
        this(10);
    }

    public f0(int i10) {
        this(new ArrayList(i10));
    }

    private f0(ArrayList<Object> arrayList) {
        this.f3817f = arrayList;
    }

    private static String o(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof h ? ((h) obj).K() : a0.j((byte[]) obj);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends String> collection) {
        g();
        if (collection instanceof g0) {
            collection = ((g0) collection).k();
        }
        boolean addAll = this.f3817f.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        g();
        this.f3817f.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public void j(h hVar) {
        g();
        this.f3817f.add(hVar);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public List<?> k() {
        return Collections.unmodifiableList(this.f3817f);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m */
    public void add(int i10, String str) {
        g();
        this.f3817f.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public g0 n() {
        return t() ? new q1(this) : this;
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public Object r(int i10) {
        return this.f3817f.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: s */
    public String get(int i10) {
        Object obj = this.f3817f.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            String K = hVar.K();
            if (hVar.z()) {
                this.f3817f.set(i10, K);
            }
            return K;
        }
        byte[] bArr = (byte[]) obj;
        String j10 = a0.j(bArr);
        if (a0.g(bArr)) {
            this.f3817f.set(i10, j10);
        }
        return j10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f3817f.size();
    }

    @Override // androidx.datastore.preferences.protobuf.c, androidx.datastore.preferences.protobuf.a0.i
    public /* bridge */ /* synthetic */ boolean t() {
        return super.t();
    }

    @Override // androidx.datastore.preferences.protobuf.a0.i
    /* renamed from: u */
    public f0 i(int i10) {
        if (i10 >= size()) {
            ArrayList arrayList = new ArrayList(i10);
            arrayList.addAll(this.f3817f);
            return new f0(arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: v */
    public String remove(int i10) {
        g();
        Object remove = this.f3817f.remove(i10);
        ((AbstractList) this).modCount++;
        return o(remove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: w */
    public String set(int i10, String str) {
        g();
        return o(this.f3817f.set(i10, str));
    }
}
