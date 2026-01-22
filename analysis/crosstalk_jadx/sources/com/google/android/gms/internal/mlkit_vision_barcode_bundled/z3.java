package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class z3 extends p1 implements RandomAccess, a4 {

    /* renamed from: g  reason: collision with root package name */
    private static final z3 f6766g;
    @Deprecated

    /* renamed from: h  reason: collision with root package name */
    public static final a4 f6767h;

    /* renamed from: f  reason: collision with root package name */
    private final List f6768f;

    static {
        z3 z3Var = new z3(false);
        f6766g = z3Var;
        f6767h = z3Var;
    }

    public z3() {
        this(10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(int i10) {
        super(true);
        ArrayList arrayList = new ArrayList(i10);
        this.f6768f = arrayList;
    }

    private z3(ArrayList arrayList) {
        super(true);
        this.f6768f = arrayList;
    }

    private z3(boolean z9) {
        super(false);
        this.f6768f = Collections.emptyList();
    }

    private static String o(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof f2 ? ((f2) obj).I(q3.f6639b) : q3.d((byte[]) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        g();
        this.f6768f.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        g();
        if (collection instanceof a4) {
            collection = ((a4) collection).f();
        }
        boolean addAll = this.f6768f.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a4
    public final a4 b() {
        return a() ? new k6(this) : this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a4
    public final Object c(int i10) {
        return this.f6768f.get(i10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        this.f6768f.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p3
    public final /* bridge */ /* synthetic */ p3 e(int i10) {
        if (i10 >= size()) {
            ArrayList arrayList = new ArrayList(i10);
            arrayList.addAll(this.f6768f);
            return new z3(arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a4
    public final List f() {
        return Collections.unmodifiableList(this.f6768f);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m */
    public final String get(int i10) {
        Object obj = this.f6768f.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof f2) {
            f2 f2Var = (f2) obj;
            String I = f2Var.I(q3.f6639b);
            if (f2Var.C()) {
                this.f6768f.set(i10, I);
            }
            return I;
        }
        byte[] bArr = (byte[]) obj;
        String d10 = q3.d(bArr);
        if (u6.g(bArr)) {
            this.f6768f.set(i10, d10);
        }
        return d10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        g();
        Object remove = this.f6768f.remove(i10);
        ((AbstractList) this).modCount++;
        return o(remove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        g();
        return o(this.f6768f.set(i10, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6768f.size();
    }
}
