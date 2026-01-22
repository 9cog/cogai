package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import j$.util.Optional;
import java.util.Locale;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ehi  reason: default package */
/* loaded from: classes.dex */
public final class ehi implements ekd {
    public static final lph a = fmc.a;
    public final ehn b;
    private final Executor c;

    public ehi(ehn ehnVar, Executor executor) {
        this.b = ehnVar;
        this.c = executor;
    }

    @Override // defpackage.ekd
    public final man d(int i) {
        return mgb.N(new lzb() { // from class: ehg
            @Override // defpackage.lzb
            public final man a() {
                ((lpe) ehi.a.l().j("com/google/android/apps/miphone/aiai/common/logging/activeusers/impl/ActiveUsersLoggerClearDataDelegate", "clearAllData", 46, "ActiveUsersLoggerClearDataDelegate.java")).s("Clearing all data for ActiveUsersLogger.");
                ehn ehnVar = ehi.this.b;
                ehnVar.c.clear();
                ehnVar.d.clear();
                try {
                    SQLiteDatabase writableDatabase = ehnVar.e.getWritableDatabase();
                    writableDatabase.delete("active_users_logger", null, null);
                    if (writableDatabase != null) {
                        writableDatabase.close();
                    }
                } catch (SQLiteException e) {
                    ((lpe) ((lpe) ((lpe) ehf.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/databasehelper/ActiveUsersLoggerDbHelper", "deleteAllData", 118, "ActiveUsersLoggerDbHelper.java")).v("Unable to get writable database: %s", e);
                }
                return mgb.I(true);
            }
        }, this.c);
    }

    @Override // defpackage.ekd
    public final man e(int i, final long j, final long j2) {
        return mgb.N(new lzb() { // from class: ehh
            @Override // defpackage.lzb
            public final man a() {
                long j3 = j;
                long j4 = j2;
                ((lpe) ehi.a.l().j("com/google/android/apps/miphone/aiai/common/logging/activeusers/impl/ActiveUsersLoggerClearDataDelegate", "clearDataBetween", 33, "ActiveUsersLoggerClearDataDelegate.java")).C("Clearing ActiveUsersLogger data from %d to %d.", j3, j4);
                ehn ehnVar = ehi.this.b;
                ehnVar.c.clear();
                ehnVar.d.clear();
                try {
                    SQLiteDatabase writableDatabase = ehnVar.e.getWritableDatabase();
                    writableDatabase.delete("active_users_logger", String.format(Locale.US, "%s BETWEEN %d AND %d", "timestamp", Long.valueOf(j3), Long.valueOf(j4)), null);
                    if (writableDatabase != null) {
                        writableDatabase.close();
                    }
                } catch (SQLiteException e) {
                    ((lpe) ((lpe) ((lpe) ehf.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/databasehelper/ActiveUsersLoggerDbHelper", "deleteDataBetween", 130, "ActiveUsersLoggerDbHelper.java")).v("Unable to get writable database: %s", e);
                }
                return mgb.I(true);
            }
        }, this.c);
    }

    @Override // defpackage.ekd
    public final /* synthetic */ Optional f() {
        return Optional.empty();
    }

    @Override // defpackage.ekd
    public final boolean i(int i) {
        return a.j(i);
    }
}
