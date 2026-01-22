package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: lfu  reason: default package */
/* loaded from: classes.dex */
public abstract class lfu extends lfv implements Map.Entry {
    protected abstract Map.Entry a();

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        return a().equals(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return a().getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return a().getValue();
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return a().hashCode();
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        return a().setValue(obj);
    }
}
