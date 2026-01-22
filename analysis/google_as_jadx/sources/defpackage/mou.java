package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: mou  reason: default package */
/* loaded from: classes.dex */
final class mou implements Map.Entry {
    public final Map.Entry a;

    public mou(Map.Entry entry) {
        this.a = entry;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((mow) this.a.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof mpk) {
            mow mowVar = (mow) this.a.getValue();
            mpk mpkVar = mowVar.a;
            mowVar.b = null;
            mowVar.a = (mpk) obj;
            return mpkVar;
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
