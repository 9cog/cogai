package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
final class g4 implements Iterator {

    /* renamed from: e  reason: collision with root package name */
    private int f6805e = -1;

    /* renamed from: f  reason: collision with root package name */
    private boolean f6806f;

    /* renamed from: g  reason: collision with root package name */
    private Iterator f6807g;

    /* renamed from: h  reason: collision with root package name */
    final /* synthetic */ k4 f6808h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ g4(k4 k4Var, f4 f4Var) {
        this.f6808h = k4Var;
    }

    private final Iterator b() {
        Map map;
        if (this.f6807g == null) {
            map = this.f6808h.f6839g;
            this.f6807g = map.entrySet().iterator();
        }
        return this.f6807g;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        Map map;
        int i10 = this.f6805e + 1;
        list = this.f6808h.f6838f;
        if (i10 >= list.size()) {
            map = this.f6808h.f6839g;
            return !map.isEmpty() && b().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        List list;
        Object next;
        List list2;
        this.f6806f = true;
        int i10 = this.f6805e + 1;
        this.f6805e = i10;
        list = this.f6808h.f6838f;
        if (i10 < list.size()) {
            list2 = this.f6808h.f6838f;
            next = list2.get(this.f6805e);
        } else {
            next = b().next();
        }
        return (Map.Entry) next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        List list;
        if (!this.f6806f) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f6806f = false;
        this.f6808h.n();
        int i10 = this.f6805e;
        list = this.f6808h.f6838f;
        if (i10 >= list.size()) {
            b().remove();
            return;
        }
        k4 k4Var = this.f6808h;
        int i11 = this.f6805e;
        this.f6805e = i11 - 1;
        k4Var.l(i11);
    }
}
