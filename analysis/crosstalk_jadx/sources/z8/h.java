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
public class h extends SQLiteOpenHelper {

    /* renamed from: e  reason: collision with root package name */
    private static final Object f16817e = new Object();
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: f  reason: collision with root package name */
    private static h f16818f;

    private h(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    public static synchronized h c(Context context) {
        h hVar;
        synchronized (h.class) {
            if (f16818f == null) {
                try {
                    f16818f = new h(context, "AwesomeSchedules.db");
                } catch (Exception e10) {
                    b9.b e11 = b9.b.e();
                    e11.h("SQLiteSchedulesDB", "SHARED_PREFERENCES_NOT_AVAILABLE", "SQLiteSchedulesDB could not be correctly initialized: " + e10.getMessage(), "initialization.SQLiteSchedulesDB");
                }
            }
            hVar = f16818f;
        }
        return hVar;
    }

    private SQLiteDatabase g(Context context) {
        try {
            return super.getReadableDatabase();
        } catch (Exception e10) {
            b9.b e11 = b9.b.e();
            e11.h("SQLiteSchedulesDB", "SHARED_PREFERENCES_NOT_AVAILABLE", "Readable database could not be delivered: " + e10.getMessage(), "initialization.SQLiteSchedulesDB");
            return null;
        }
    }

    private SQLiteDatabase n(Context context) {
        try {
            return super.getWritableDatabase();
        } catch (Exception e10) {
            b9.b e11 = b9.b.e();
            e11.h("SQLiteSchedulesDB", "SHARED_PREFERENCES_NOT_AVAILABLE", "Writable database could not be delivered: " + e10.getMessage(), "initialization.SQLiteSchedulesDB");
            return null;
        }
    }

    public synchronized void a(Context context) {
    }

    public Map<Integer, String> b(Context context) {
        synchronized (f16817e) {
            HashMap hashMap = new HashMap();
            SQLiteDatabase g10 = g(context);
            if (g10 == null) {
                if (g10 != null) {
                    g10.close();
                }
                return hashMap;
            }
            Cursor rawQuery = g10.rawQuery("SELECT id, content FROM schedules", null);
            try {
                if (!rawQuery.moveToFirst()) {
                    rawQuery.close();
                    g10.close();
                    return hashMap;
                }
                do {
                    hashMap.put(Integer.valueOf(rawQuery.getInt(0)), rawQuery.getString(1));
                } while (rawQuery.moveToNext());
                rawQuery.close();
                g10.close();
                return hashMap;
            } catch (Throwable th) {
                if (rawQuery != null) {
                    try {
                        rawQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    public Map<Integer, String> h(Context context, Integer num) {
        synchronized (f16817e) {
            HashMap hashMap = new HashMap();
            SQLiteDatabase g10 = g(context);
            if (g10 == null) {
                if (g10 != null) {
                    g10.close();
                }
                return hashMap;
            }
            Cursor rawQuery = g10.rawQuery("SELECT id, content FROM schedules WHERE id = ?", new String[]{String.valueOf(num)});
            if (!rawQuery.moveToFirst()) {
                rawQuery.close();
                g10.close();
                return hashMap;
            }
            do {
                hashMap.put(Integer.valueOf(rawQuery.getInt(0)), rawQuery.getString(1));
            } while (rawQuery.moveToNext());
            rawQuery.close();
            g10.close();
            return hashMap;
        }
    }

    public Map<Integer, String> i(Context context, String str) {
        synchronized (f16817e) {
            HashMap hashMap = new HashMap();
            SQLiteDatabase g10 = g(context);
            if (g10 == null) {
                if (g10 != null) {
                    g10.close();
                }
                return hashMap;
            }
            Cursor rawQuery = g10.rawQuery("SELECT id, content FROM schedules WHERE channel_key = ?", new String[]{str});
            if (!rawQuery.moveToFirst()) {
                rawQuery.close();
                g10.close();
                return hashMap;
            }
            do {
                hashMap.put(Integer.valueOf(rawQuery.getInt(0)), rawQuery.getString(1));
            } while (rawQuery.moveToNext());
            rawQuery.close();
            g10.close();
            return hashMap;
        }
    }

    public Map<Integer, String> l(Context context, String str) {
        synchronized (f16817e) {
            HashMap hashMap = new HashMap();
            SQLiteDatabase g10 = g(context);
            if (g10 == null) {
                if (g10 != null) {
                    g10.close();
                }
                return hashMap;
            }
            Cursor rawQuery = g10.rawQuery("SELECT id, content FROM schedules WHERE group_key = ?", new String[]{str});
            if (!rawQuery.moveToFirst()) {
                rawQuery.close();
                g10.close();
                return hashMap;
            }
            do {
                hashMap.put(Integer.valueOf(rawQuery.getInt(0)), rawQuery.getString(1));
            } while (rawQuery.moveToNext());
            rawQuery.close();
            g10.close();
            return hashMap;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS schedules(id INTEGER PRIMARY KEY,group_key TEXT,channel_key TEXT,content TEXT)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS group_key_index  ON schedules(group_key);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS channel_key_index  ON schedules(channel_key);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    public synchronized void p(Context context) {
        synchronized (f16817e) {
            SQLiteDatabase n10 = n(context);
            if (n10 == null) {
                if (n10 != null) {
                    n10.close();
                }
                return;
            }
            n10.beginTransaction();
            n10.execSQL("DELETE FROM schedules");
            n10.setTransactionSuccessful();
            n10.endTransaction();
            n10.close();
        }
    }

    public synchronized void r(Context context, Integer num) {
        synchronized (f16817e) {
            SQLiteDatabase n10 = n(context);
            if (n10 == null) {
                if (n10 != null) {
                    n10.close();
                }
                return;
            }
            n10.beginTransaction();
            n10.delete("schedules", "id = ?", new String[]{String.valueOf(num)});
            n10.setTransactionSuccessful();
            n10.endTransaction();
            n10.close();
        }
    }

    public synchronized void t(Context context, String str) {
        synchronized (f16817e) {
            SQLiteDatabase n10 = n(context);
            if (n10 == null) {
                if (n10 != null) {
                    n10.close();
                }
                return;
            }
            n10.beginTransaction();
            n10.delete("schedules", "channel_key = ?", new String[]{str});
            n10.setTransactionSuccessful();
            n10.endTransaction();
            n10.close();
        }
    }

    public synchronized void u(Context context, String str) {
        synchronized (f16817e) {
            SQLiteDatabase n10 = n(context);
            if (n10 == null) {
                if (n10 != null) {
                    n10.close();
                }
                return;
            }
            n10.beginTransaction();
            n10.delete("schedules", "group_key = ?", new String[]{str});
            n10.setTransactionSuccessful();
            n10.endTransaction();
            n10.close();
        }
    }

    public synchronized void v(Context context, Integer num, String str, String str2, String str3) {
        synchronized (f16817e) {
            SQLiteDatabase n10 = n(context);
            if (n10 == null) {
                if (n10 != null) {
                    n10.close();
                }
                return;
            }
            n10.beginTransaction();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", num);
            contentValues.put("channel_key", str);
            contentValues.put("group_key", str2);
            contentValues.put("content", str3);
            n10.insertWithOnConflict("schedules", null, contentValues, 5);
            n10.setTransactionSuccessful();
            n10.endTransaction();
            n10.close();
        }
    }
}
