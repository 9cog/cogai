package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: lne  reason: default package */
/* loaded from: classes.dex */
final class lne extends lfu {
    final /* synthetic */ Map.Entry a;

    public lne(Map.Entry entry) {
        this.a = entry;
    }

    @Override // defpackage.lfu
    protected final Map.Entry a() {
        return this.a;
    }

    @Override // defpackage.lfu, java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (a.m(getKey(), entry.getKey()) && a.m(getValue(), entry.getValue())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // defpackage.lfv
    protected final /* synthetic */ Object i() {
        return this.a;
    }

    @Override // defpackage.lfu, java.util.Map.Entry
    public final Object setValue(Object obj) {
        hgz.at(obj);
        return this.a.setValue(obj);
    }
}
