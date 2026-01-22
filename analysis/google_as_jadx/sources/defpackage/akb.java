package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
/* compiled from: PG */
/* renamed from: akb  reason: default package */
/* loaded from: classes.dex */
final class akb extends SQLiteOpenHelper {
    private final Context a;
    private final ajn b;
    private final boolean c;
    private boolean d;
    private final akh e;
    private boolean f;
    private final ndp g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akb(Context context, String str, final ndp ndpVar, ajn ajnVar, boolean z) {
        super(context, str, null, ajnVar.b, new DatabaseErrorHandler() { // from class: ajy
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                ogo.d(sQLiteDatabase, "dbObj");
                ajx p = wq.p(ndp.this, sQLiteDatabase);
                Log.e("SupportSQLite", a.al(p, "Corruption reported by sqlite on database: ", ".path"));
                if (!p.j()) {
                    String c = p.c();
                    if (c != null) {
                        ajn.f(c);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> list = null;
                try {
                    try {
                        list = p.d.getAttachedDbs();
                    } catch (Throwable th) {
                        if (list != null) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                ogo.d(obj, "p.second");
                                ajn.f((String) obj);
                            }
                        } else {
                            String c2 = p.c();
                            if (c2 != null) {
                                ajn.f(c2);
                            }
                        }
                        throw th;
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    p.close();
                } catch (IOException unused2) {
                    if (list != null) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            Object obj2 = ((Pair) it2.next()).second;
                            ogo.d(obj2, "p.second");
                            ajn.f((String) obj2);
                        }
                        return;
                    }
                    String c3 = p.c();
                    if (c3 != null) {
                        ajn.f(c3);
                    }
                }
            }
        });
        ogo.e(context, "context");
        this.a = context;
        this.g = ndpVar;
        this.b = ajnVar;
        this.c = z;
        if (str == null) {
            str = UUID.randomUUID().toString();
            ogo.d(str, "randomUUID().toString()");
        }
        this.e = new akh(str, context.getCacheDir());
    }

    private final SQLiteDatabase c() {
        SQLiteDatabase writableDatabase = super.getWritableDatabase();
        ogo.d(writableDatabase, "{\n                super.…eDatabase()\n            }");
        return writableDatabase;
    }

    public final ajx a(SQLiteDatabase sQLiteDatabase) {
        ogo.e(sQLiteDatabase, "sqLiteDatabase");
        return wq.p(this.g, sQLiteDatabase);
    }

    public final ajm b() {
        boolean z;
        ajm a;
        File parentFile;
        try {
            akh akhVar = this.e;
            if (!this.f && getDatabaseName() != null) {
                z = true;
            } else {
                z = false;
            }
            akhVar.a(z);
            this.d = false;
            String databaseName = getDatabaseName();
            boolean z2 = this.f;
            if (databaseName != null && !z2 && (parentFile = this.a.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    Objects.toString(parentFile);
                    Log.w("SupportSQLite", "Invalid database parent file, not a directory: ".concat(parentFile.toString()));
                }
            }
            SQLiteDatabase c = c();
            if (this.d) {
                close();
                a = b();
            } else {
                a = a(c);
            }
            return a;
        } finally {
            this.e.b();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        try {
            akh akhVar = this.e;
            Map map = akh.a;
            boolean z = akhVar.b;
            akhVar.a(false);
            super.close();
            this.g.a = null;
            this.f = false;
        } finally {
            this.e.b();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        ogo.e(sQLiteDatabase, "db");
        if (!this.d && this.b.b != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            ajn ajnVar = this.b;
            a(sQLiteDatabase);
            ajnVar.e();
        } catch (Throwable th) {
            throw new ajz(aka.ON_CONFIGURE, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        ogo.e(sQLiteDatabase, "sqLiteDatabase");
        try {
            this.b.a(a(sQLiteDatabase));
        } catch (Throwable th) {
            throw new ajz(aka.ON_CREATE, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        ogo.e(sQLiteDatabase, "db");
        this.d = true;
        try {
            this.b.b(a(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new ajz(aka.ON_DOWNGRADE, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        ogo.e(sQLiteDatabase, "db");
        if (!this.d) {
            try {
                this.b.c(a(sQLiteDatabase));
            } catch (Throwable th) {
                throw new ajz(aka.ON_OPEN, th);
            }
        }
        this.f = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        ogo.e(sQLiteDatabase, "sqLiteDatabase");
        this.d = true;
        try {
            this.b.d(a(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new ajz(aka.ON_UPGRADE, th);
        }
    }
}
