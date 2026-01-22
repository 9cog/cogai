package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class w3 implements Iterator {

    /* renamed from: e  reason: collision with root package name */
    private final Iterator f6719e;

    public w3(Iterator it) {
        this.f6719e = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6719e.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f6719e.next();
        return entry.getValue() instanceof x3 ? new v3(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f6719e.remove();
    }
}
