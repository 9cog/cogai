package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: lkq  reason: default package */
/* loaded from: classes.dex */
final class lkq extends ldl {
    final /* synthetic */ Map.Entry a;
    final /* synthetic */ pac b;

    public lkq(Map.Entry entry, pac pacVar) {
        this.a = entry;
        this.b = pacVar;
    }

    @Override // defpackage.ldl, java.util.Map.Entry
    public final Object getKey() {
        return this.a.getKey();
    }

    @Override // defpackage.ldl, java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.a;
        entry.getKey();
        return this.b.b(entry.getValue());
    }
}
