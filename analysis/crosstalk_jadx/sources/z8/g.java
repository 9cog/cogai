package z8;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class g extends SQLiteOpenHelper {

    /* renamed from: e  reason: collision with root package name */
    private static final Object f16815e = new Object();
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: f  reason: collision with root package name */
    private static g f16816f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface a<T> {
        T a(Cursor cursor, int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface b<T> {
        T a(Cursor cursor, int i10);
    }

    private g(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    private boolean B(Context context, String str, String str2, String str3) {
        SQLiteDatabase y9 = y(context);
        if (y9 == null) {
            if (y9 != null) {
                y9.close();
            }
            return false;
        }
        try {
            y9.delete(str, "tag = ? AND key = ?", new String[]{str2, str3});
            y9.close();
            return true;
        } catch (Throwable th) {
            try {
                y9.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private boolean D(Context context, String str, String str2) {
        SQLiteDatabase y9 = y(context);
        if (y9 == null) {
            if (y9 != null) {
                y9.close();
            }
            return false;
        }
        try {
            y9.delete(str, "tag = ?", new String[]{str2});
            y9.close();
            return true;
        } catch (Throwable th) {
            try {
                y9.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private int c(Context context, String str, String str2) {
        String str3 = "SELECT count(*) FROM " + str2 + " WHERE tag = ?";
        SQLiteDatabase t9 = t(context);
        if (t9 == null) {
            if (t9 != null) {
                t9.close();
            }
            return 0;
        }
        try {
            Cursor rawQuery = t9.rawQuery(str3, new String[]{str});
            int i10 = rawQuery.moveToNext() ? rawQuery.getInt(0) : 0;
            rawQuery.close();
            t9.close();
            return i10;
        } catch (Throwable th) {
            try {
                t9.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private <T> Map<String, T> g(Context context, String str, String str2, a<T> aVar) {
        HashMap hashMap = new HashMap();
        String str3 = "SELECT key, value FROM " + str2 + " WHERE tag = ?";
        SQLiteDatabase t9 = t(context);
        if (t9 == null) {
            if (t9 != null) {
                t9.close();
            }
            return hashMap;
        }
        try {
            Cursor rawQuery = t9.rawQuery(str3, new String[]{str});
            if (!rawQuery.moveToFirst()) {
                rawQuery.close();
                t9.close();
                return hashMap;
            }
            do {
                hashMap.put(rawQuery.getString(0), aVar.a(rawQuery, 1));
            } while (rawQuery.moveToNext());
            rawQuery.close();
            t9.close();
            return hashMap;
        } catch (Throwable th) {
            try {
                t9.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static g n(Context context) {
        if (f16816f == null) {
            try {
                f16816f = new g(context, "AwesomePrimitivesDB.db");
            } catch (Exception e10) {
                b9.b e11 = b9.b.e();
                e11.h("SQLitePrimitivesDB", "SHARED_PREFERENCES_NOT_AVAILABLE", "SQLitePrimitivesDB could not be correctly initialized: " + e10.getMessage(), "initialization.SQLitePrimitivesDB");
            }
        }
        return f16816f;
    }

    private SQLiteDatabase t(Context context) {
        try {
            return super.getReadableDatabase();
        } catch (Exception e10) {
            b9.b e11 = b9.b.e();
            e11.h("SQLitePrimitivesDB", "SHARED_PREFERENCES_NOT_AVAILABLE", "Could not delivery readable database: " + e10.getMessage(), "initialization.SQLitePrimitivesDB");
            return null;
        }
    }

    private <T> T u(Context context, String str, String str2, String str3, T t9, b<T> bVar) {
        String str4 = "SELECT value FROM " + str + " WHERE tag = ? AND key = ?";
        SQLiteDatabase t10 = t(context);
        if (t10 == null) {
            if (t10 != null) {
                t10.close();
            }
            return t9;
        }
        try {
            Cursor rawQuery = t10.rawQuery(str4, new String[]{str2, str3});
            if (rawQuery.moveToNext()) {
                t9 = bVar.a(rawQuery, 0);
            }
            rawQuery.close();
            t10.close();
            return t9;
        } catch (Throwable th) {
            try {
                t10.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private SQLiteDatabase y(Context context) {
        try {
            return super.getWritableDatabase();
        } catch (Exception e10) {
            b9.b e11 = b9.b.e();
            e11.h("SQLitePrimitivesDB", "SHARED_PREFERENCES_NOT_AVAILABLE", "Could not delivery writable database: " + e10.getMessage(), "initialization.SQLitePrimitivesDB");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean z(Cursor cursor, int i10) {
        return Boolean.valueOf(cursor.getInt(i10) == 1);
    }

    public void F(Context context, String str) {
        synchronized (f16815e) {
            D(context, "string_prefs", str);
        }
    }

    public void G(Context context, String str, String str2) {
        synchronized (f16815e) {
            B(context, "int_prefs", str, str2);
        }
    }

    public void I(Context context, String str, String str2) {
        synchronized (f16815e) {
            B(context, "string_prefs", str, str2);
        }
    }

    public boolean J(Context context, String str, String str2, boolean z9) {
        synchronized (f16815e) {
            SQLiteDatabase y9 = y(context);
            if (y9 == null) {
                if (y9 != null) {
                    y9.close();
                }
                return false;
            }
            y9.beginTransaction();
            ContentValues contentValues = new ContentValues();
            contentValues.put("tag", str);
            contentValues.put("key", str2);
            contentValues.put("value", Integer.valueOf(z9 ? 1 : 0));
            y9.insertWithOnConflict("boolean_prefs", null, contentValues, 5);
            y9.setTransactionSuccessful();
            y9.endTransaction();
            y9.close();
            return true;
        }
    }

    public boolean K(Context context, String str, String str2, int i10) {
        synchronized (f16815e) {
            SQLiteDatabase y9 = y(context);
            if (y9 == null) {
                if (y9 != null) {
                    y9.close();
                }
                return false;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("tag", str);
            contentValues.put("key", str2);
            contentValues.put("value", Integer.valueOf(i10));
            y9.insertWithOnConflict("int_prefs", null, contentValues, 5);
            y9.setTransactionSuccessful();
            y9.endTransaction();
            y9.close();
            return true;
        }
    }

    public boolean N(Context context, String str, String str2, long j10) {
        synchronized (f16815e) {
            SQLiteDatabase y9 = y(context);
            if (y9 == null) {
                if (y9 != null) {
                    y9.close();
                }
                return false;
            }
            y9.beginTransaction();
            ContentValues contentValues = new ContentValues();
            contentValues.put("tag", str);
            contentValues.put("key", str2);
            contentValues.put("value", Long.valueOf(j10));
            y9.insertWithOnConflict("long_prefs", null, contentValues, 5);
            y9.setTransactionSuccessful();
            y9.endTransaction();
            y9.close();
            return true;
        }
    }

    public boolean O(Context context, String str, String str2, String str3) {
        synchronized (f16815e) {
            SQLiteDatabase y9 = y(context);
            if (y9 == null) {
                if (y9 != null) {
                    y9.close();
                }
                return false;
            }
            y9.beginTransaction();
            ContentValues contentValues = new ContentValues();
            contentValues.put("tag", str);
            contentValues.put("key", str2);
            contentValues.put("value", str3);
            y9.insertWithOnConflict("string_prefs", null, contentValues, 5);
            y9.setTransactionSuccessful();
            y9.endTransaction();
            y9.close();
            return true;
        }
    }

    public int P(Context context, String str) {
        int c10;
        synchronized (f16815e) {
            c10 = c(context, str, "string_prefs");
        }
        return c10;
    }

    public void b(Context context) {
    }

    public Map<String, Integer> h(Context context, String str) {
        Map<String, Integer> g10;
        synchronized (f16815e) {
            g10 = g(context, str, "int_prefs", new a() { // from class: z8.f
                @Override // z8.g.a
                public final Object a(Cursor cursor, int i10) {
                    return Integer.valueOf(cursor.getInt(i10));
                }
            });
        }
        return g10;
    }

    public Map<String, String> i(Context context, String str) {
        Map<String, String> g10;
        synchronized (f16815e) {
            g10 = g(context, str, "string_prefs", new a() { // from class: z8.a
                @Override // z8.g.a
                public final Object a(Cursor cursor, int i10) {
                    return cursor.getString(i10);
                }
            });
        }
        return g10;
    }

    public boolean l(Context context, String str, String str2, boolean z9) {
        boolean booleanValue;
        synchronized (f16815e) {
            booleanValue = ((Boolean) u(context, "boolean_prefs", str, str2, Boolean.valueOf(z9), new b() { // from class: z8.d
                @Override // z8.g.b
                public final Object a(Cursor cursor, int i10) {
                    Boolean z10;
                    z10 = g.z(cursor, i10);
                    return z10;
                }
            })).booleanValue();
        }
        return booleanValue;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS string_prefs(tag TEXT, key TEXT, value TEXT,  PRIMARY KEY (tag, key));");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS int_prefs(tag TEXT, key TEXT, value INTEGER,  PRIMARY KEY (tag, key));");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS float_prefs(tag TEXT, key TEXT, value REAL,  PRIMARY KEY (tag, key));");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS boolean_prefs(tag TEXT, key TEXT, value INTEGER,  PRIMARY KEY (tag, key));");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS long_prefs(tag TEXT, key TEXT, value LONG,  PRIMARY KEY (tag, key));");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    public int p(Context context, String str, String str2, int i10) {
        int intValue;
        synchronized (f16815e) {
            intValue = ((Integer) u(context, "int_prefs", str, str2, Integer.valueOf(i10), new b() { // from class: z8.e
                @Override // z8.g.b
                public final Object a(Cursor cursor, int i11) {
                    return Integer.valueOf(cursor.getInt(i11));
                }
            })).intValue();
        }
        return intValue;
    }

    public long r(Context context, String str, String str2, long j10) {
        long longValue;
        synchronized (f16815e) {
            longValue = ((Long) u(context, "long_prefs", str, str2, Long.valueOf(j10), new b() { // from class: z8.c
                @Override // z8.g.b
                public final Object a(Cursor cursor, int i10) {
                    return Long.valueOf(cursor.getLong(i10));
                }
            })).longValue();
        }
        return longValue;
    }

    public String v(Context context, String str, String str2, String str3) {
        String str4;
        synchronized (f16815e) {
            str4 = (String) u(context, "string_prefs", str, str2, str3, new b() { // from class: z8.b
                @Override // z8.g.b
                public final Object a(Cursor cursor, int i10) {
                    return cursor.getString(i10);
                }
            });
        }
        return str4;
    }
}
