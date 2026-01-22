package defpackage;

import android.database.Cursor;
/* compiled from: PG */
/* renamed from: avw  reason: default package */
/* loaded from: classes.dex */
public final class avw implements avu {
    private final agp a;
    private final afs b;

    public avw(agp agpVar) {
        this.a = agpVar;
        this.b = new avv(agpVar);
    }

    @Override // defpackage.avu
    public final Long a(String str) {
        agx a = agx.a("SELECT long_value FROM Preference where `key`=?", 1);
        a.g(1, str);
        this.a.o();
        Cursor p = wl.p(this.a, a, false);
        try {
            Long l = null;
            if (p.moveToFirst() && !p.isNull(0)) {
                l = Long.valueOf(p.getLong(0));
            }
            return l;
        } finally {
            p.close();
            a.j();
        }
    }

    @Override // defpackage.avu
    public final void b(avt avtVar) {
        this.a.o();
        this.a.p();
        try {
            this.b.b(avtVar);
            this.a.s();
        } finally {
            this.a.q();
        }
    }
}
