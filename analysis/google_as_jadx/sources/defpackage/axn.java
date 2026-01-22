package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: axn  reason: default package */
/* loaded from: classes.dex */
public final class axn implements axk {
    public final agp a;
    public final afs b;
    public final agz c;

    public axn(agp agpVar) {
        this.a = agpVar;
        this.b = new axl(agpVar);
        this.c = new axm(agpVar);
    }

    @Override // defpackage.axk
    public final List a(String str) {
        agx a = agx.a("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        a.g(1, str);
        this.a.o();
        Cursor p = wl.p(this.a, a, false);
        try {
            ArrayList arrayList = new ArrayList(p.getCount());
            while (p.moveToNext()) {
                arrayList.add(p.getString(0));
            }
            return arrayList;
        } finally {
            p.close();
            a.j();
        }
    }
}
