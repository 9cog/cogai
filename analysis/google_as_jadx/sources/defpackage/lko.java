package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: lko  reason: default package */
/* loaded from: classes.dex */
final class lko extends ldl {
    final Object a;
    Object b;
    final /* synthetic */ lkp c;

    public lko(lkp lkpVar, Object obj, Object obj2) {
        this.c = lkpVar;
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.ldl, java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (this.a.equals(entry.getKey()) && this.b.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ldl, java.util.Map.Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // defpackage.ldl, java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // defpackage.ldl, java.util.Map.Entry
    public final int hashCode() {
        return this.b.hashCode() ^ this.a.hashCode();
    }

    @Override // defpackage.ldl, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object put = this.c.put(this.a, obj);
        this.b = obj;
        return put;
    }
}
