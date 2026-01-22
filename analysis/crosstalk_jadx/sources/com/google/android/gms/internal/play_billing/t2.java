package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class t2 extends p0 implements RandomAccess, u2 {

    /* renamed from: g  reason: collision with root package name */
    private static final t2 f6933g;
    @Deprecated

    /* renamed from: h  reason: collision with root package name */
    public static final u2 f6934h;

    /* renamed from: f  reason: collision with root package name */
    private final List f6935f;

    static {
        t2 t2Var = new t2(false);
        f6933g = t2Var;
        f6934h = t2Var;
    }

    public t2() {
        this(10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(int i10) {
        super(true);
        ArrayList arrayList = new ArrayList(i10);
        this.f6935f = arrayList;
    }

    private t2(ArrayList arrayList) {
        super(true);
        this.f6935f = arrayList;
    }

    private t2(boolean z9) {
        super(false);
        this.f6935f = Collections.emptyList();
    }

    private static String o(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof f1 ? ((f1) obj).B(o2.f6863b) : o2.d((byte[]) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        g();
        this.f6935f.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        g();
        if (collection instanceof u2) {
            collection = ((u2) collection).f();
        }
        boolean addAll = this.f6935f.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.android.gms.internal.play_billing.u2
    public final u2 b() {
        return a() ? new t4(this) : this;
    }

    @Override // com.google.android.gms.internal.play_billing.u2
    public final Object c(int i10) {
        return this.f6935f.get(i10);
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        this.f6935f.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.n2
    public final /* bridge */ /* synthetic */ n2 e(int i10) {
        if (i10 >= size()) {
            ArrayList arrayList = new ArrayList(i10);
            arrayList.addAll(this.f6935f);
            return new t2(arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.u2
    public final List f() {
        return Collections.unmodifiableList(this.f6935f);
    }

    @Override // com.google.android.gms.internal.play_billing.u2
    public final void l(f1 f1Var) {
        g();
        this.f6935f.add(f1Var);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m */
    public final String get(int i10) {
        Object obj = this.f6935f.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof f1) {
            f1 f1Var = (f1) obj;
            String B = f1Var.B(o2.f6863b);
            if (f1Var.x()) {
                this.f6935f.set(i10, B);
            }
            return B;
        }
        byte[] bArr = (byte[]) obj;
        String d10 = o2.d(bArr);
        if (e5.d(bArr)) {
            this.f6935f.set(i10, d10);
        }
        return d10;
    }

    @Override // com.google.android.gms.internal.play_billing.p0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        g();
        Object remove = this.f6935f.remove(i10);
        ((AbstractList) this).modCount++;
        return o(remove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        g();
        return o(this.f6935f.set(i10, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6935f.size();
    }
}
