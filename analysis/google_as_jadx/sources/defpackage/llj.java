package defpackage;

import java.util.Collection;
import java.util.Map;
/* compiled from: PG */
/* renamed from: llj  reason: default package */
/* loaded from: classes.dex */
final class llj extends llo {
    final /* synthetic */ Map.Entry a;

    public llj(Map.Entry entry) {
        this.a = entry;
    }

    @Override // defpackage.llm
    public final int a() {
        return ((Collection) this.a.getValue()).size();
    }

    @Override // defpackage.llm
    public final Object b() {
        return this.a.getKey();
    }
}
