package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
final class w5 implements Iterator {

    /* renamed from: e  reason: collision with root package name */
    private int f6737e = -1;

    /* renamed from: f  reason: collision with root package name */
    private boolean f6738f;

    /* renamed from: g  reason: collision with root package name */
    private Iterator f6739g;

    /* renamed from: h  reason: collision with root package name */
    final /* synthetic */ a6 f6740h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ w5(a6 a6Var, v5 v5Var) {
        this.f6740h = a6Var;
    }

    private final Iterator b() {
        Map map;
        if (this.f6739g == null) {
            map = this.f6740h.f6494g;
            this.f6739g = map.entrySet().iterator();
        }
        return this.f6739g;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        Map map;
        int i10 = this.f6737e + 1;
        list = this.f6740h.f6493f;
        if (i10 >= list.size()) {
            map = this.f6740h.f6494g;
            return !map.isEmpty() && b().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        List list;
        Object next;
        List list2;
        this.f6738f = true;
        int i10 = this.f6737e + 1;
        this.f6737e = i10;
        list = this.f6740h.f6493f;
        if (i10 < list.size()) {
            list2 = this.f6740h.f6493f;
            next = list2.get(this.f6737e);
        } else {
            next = b().next();
        }
        return (Map.Entry) next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        List list;
        if (!this.f6738f) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f6738f = false;
        this.f6740h.n();
        int i10 = this.f6737e;
        list = this.f6740h.f6493f;
        if (i10 >= list.size()) {
            b().remove();
            return;
        }
        a6 a6Var = this.f6740h;
        int i11 = this.f6737e;
        this.f6737e = i11 - 1;
        a6Var.l(i11);
    }
}
