package defpackage;

import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: loe  reason: default package */
/* loaded from: classes.dex */
final class loe extends lot {
    public loe(Class cls) {
        super("tags", cls, false);
    }

    @Override // defpackage.lot
    public final /* bridge */ /* synthetic */ void b(Object obj, los losVar) {
        lri lriVar = new lri((lrj) ((lrm) obj).c.d);
        while (lriVar.hasNext()) {
            Map.Entry entry = (Map.Entry) lriVar.next();
            if (!((Set) entry.getValue()).isEmpty()) {
                for (Object obj2 : (Set) entry.getValue()) {
                    losVar.a((String) entry.getKey(), obj2);
                }
            } else {
                losVar.a((String) entry.getKey(), null);
            }
        }
    }
}
