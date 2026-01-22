package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lod  reason: default package */
/* loaded from: classes.dex */
final class lod extends lot {
    public lod(Class cls) {
        super("group_by", cls, true);
    }

    @Override // defpackage.lot
    public final void a(Iterator it, los losVar) {
        if (it.hasNext()) {
            Object next = it.next();
            if (!it.hasNext()) {
                losVar.a(this.a, next);
                return;
            }
            StringBuilder sb = new StringBuilder("[");
            sb.append(next);
            do {
                sb.append(',');
                sb.append(it.next());
            } while (it.hasNext());
            String str = this.a;
            sb.append(']');
            losVar.a(str, sb.toString());
        }
    }
}
