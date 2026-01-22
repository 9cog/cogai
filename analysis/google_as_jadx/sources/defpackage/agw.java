package defpackage;

import android.database.Cursor;
import java.util.List;
/* compiled from: PG */
/* renamed from: agw  reason: default package */
/* loaded from: classes.dex */
public final class agw extends ajn {
    private afn a;
    private final List c;
    private final agv d;
    private final String e;
    private final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agw(afn afnVar, agv agvVar) {
        super(23);
        ogo.e(afnVar, "configuration");
        this.c = afnVar.d;
        this.a = afnVar;
        this.d = agvVar;
        this.e = "86254750241babac4b8d52996a675549";
        this.f = "1cbd3130fa23b59692c061c594c16cc0";
    }

    private final void g(ajm ajmVar) {
        ajmVar.g("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        ajmVar.g(yf.f(this.e));
    }

    @Override // defpackage.ajn
    public final void a(ajm ajmVar) {
        Cursor b = ajmVar.b("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (b.moveToFirst()) {
                if (b.getInt(0) == 0) {
                    z = true;
                }
            }
            ogl.B(b, null);
            this.d.a(ajmVar);
            if (!z) {
                ngw b2 = this.d.b(ajmVar);
                if (!b2.a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: ".concat(String.valueOf(b2.b)));
                }
            }
            g(ajmVar);
            for (xm xmVar : this.c) {
            }
        } finally {
        }
    }

    @Override // defpackage.ajn
    public final void b(ajm ajmVar, int i, int i2) {
        d(ajmVar, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009c A[LOOP:0: B:33:0x0096->B:35:0x009c, LOOP_END] */
    @Override // defpackage.ajn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(ajm ajmVar) {
        boolean z;
        String str;
        Cursor b = ajmVar.b("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            if (b.moveToFirst()) {
                if (b.getInt(0) != 0) {
                    z = true;
                    ogl.B(b, null);
                    if (!z) {
                        Cursor a = ajmVar.a(new ajl("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                        try {
                            if (a.moveToFirst()) {
                                str = a.getString(0);
                            } else {
                                str = null;
                            }
                            ogl.B(a, null);
                            if (!ogo.i(this.e, str) && !ogo.i(this.f, str)) {
                                throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.e + ", found: " + str);
                            }
                        } finally {
                        }
                    } else {
                        ngw b2 = this.d.b(ajmVar);
                        if (b2.a) {
                            g(ajmVar);
                        } else {
                            throw new IllegalStateException("Pre-packaged database has an invalid schema: ".concat(String.valueOf(b2.b)));
                        }
                    }
                    ash ashVar = (ash) this.d;
                    ashVar.a.a = ajmVar;
                    ajmVar.g("PRAGMA foreign_keys = ON");
                    ashVar.a.y(new bdx(ajmVar, (byte[]) null));
                    for (xm xmVar : this.c) {
                        xmVar.c(ajmVar);
                    }
                    this.a = null;
                }
            }
            z = false;
            ogl.B(b, null);
            if (!z) {
            }
            ash ashVar2 = (ash) this.d;
            ashVar2.a.a = ajmVar;
            ajmVar.g("PRAGMA foreign_keys = ON");
            ashVar2.a.y(new bdx(ajmVar, (byte[]) null));
            while (r0.hasNext()) {
            }
            this.a = null;
        } finally {
        }
    }

    @Override // defpackage.ajn
    public final void d(ajm ajmVar, int i, int i2) {
        List<aij> S;
        afn afnVar = this.a;
        if (afnVar != null && (S = wn.S(afnVar.n, i, i2)) != null) {
            wl.A(new bdx(ajmVar, (byte[]) null));
            for (aij aijVar : S) {
                aijVar.b(new bdx(ajmVar, (byte[]) null));
            }
            ngw b = this.d.b(ajmVar);
            if (b.a) {
                g(ajmVar);
                return;
            }
            throw new IllegalStateException("Migration didn't properly handle: ".concat(String.valueOf(b.b)));
        }
        afn afnVar2 = this.a;
        if (afnVar2 != null && !wn.y(afnVar2, i, i2)) {
            ajmVar.g("DROP TABLE IF EXISTS `Dependency`");
            ajmVar.g("DROP TABLE IF EXISTS `WorkSpec`");
            ajmVar.g("DROP TABLE IF EXISTS `WorkTag`");
            ajmVar.g("DROP TABLE IF EXISTS `SystemIdInfo`");
            ajmVar.g("DROP TABLE IF EXISTS `WorkName`");
            ajmVar.g("DROP TABLE IF EXISTS `WorkProgress`");
            ajmVar.g("DROP TABLE IF EXISTS `Preference`");
            for (xm xmVar : this.c) {
            }
            this.d.a(ajmVar);
            return;
        }
        throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }

    @Override // defpackage.ajn
    public final void e() {
    }
}
