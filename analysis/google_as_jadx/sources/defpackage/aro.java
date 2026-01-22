package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: aro  reason: default package */
/* loaded from: classes.dex */
public final class aro implements arn {
    private final Map a = new LinkedHashMap();

    @Override // defpackage.arn
    public final List a(String str) {
        ogo.e(str, "workSpecId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.a.entrySet()) {
            if (ogo.i(((awe) entry.getKey()).a, str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (awe aweVar : linkedHashMap.keySet()) {
            this.a.remove(aweVar);
        }
        return obr.as(linkedHashMap.values());
    }

    @Override // defpackage.arn
    public final boolean b(awe aweVar) {
        return this.a.containsKey(aweVar);
    }

    @Override // defpackage.arn
    public final bdx c(awe aweVar) {
        ogo.e(aweVar, "id");
        return (bdx) this.a.remove(aweVar);
    }

    @Override // defpackage.arn
    public final bdx d(awe aweVar) {
        Map map = this.a;
        Object obj = map.get(aweVar);
        if (obj == null) {
            obj = new bdx(aweVar);
            map.put(aweVar, obj);
        }
        return (bdx) obj;
    }

    @Override // defpackage.arn
    public final /* synthetic */ bdx e(awp awpVar) {
        return abo.h(this, awpVar);
    }
}
