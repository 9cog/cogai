package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: avs  reason: default package */
/* loaded from: classes.dex */
public final class avs implements avq {
    public final agp a;
    public final afs b;

    public avs(agp agpVar) {
        this.a = agpVar;
        this.b = new avr(agpVar);
    }

    @Override // defpackage.avq
    public final List a(String str) {
        agx a = agx.a("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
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
