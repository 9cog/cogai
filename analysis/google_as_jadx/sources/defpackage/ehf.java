package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.util.Map;
import java.util.HashMap;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: ehf  reason: default package */
/* loaded from: classes.dex */
public final class ehf extends SQLiteOpenHelper {
    public static final lph a = fmc.a;

    public ehf(Context context) {
        super(context, "active_users_logger.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    private final void d(ehc ehcVar, LocalDate localDate, ehe eheVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("feature_id", Integer.valueOf(ehcVar.P));
        contentValues.put("feature_event_type", eheVar.toString());
        contentValues.put("feature_date", localDate.toString());
        contentValues.put("timestamp", Long.valueOf(Instant.now().toEpochMilli()));
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            writableDatabase.insert("active_users_logger", null, contentValues);
            if (writableDatabase != null) {
                writableDatabase.close();
            }
        } catch (SQLiteException e) {
            ((lpe) ((lpe) ((lpe) a.h()).i(e)).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/databasehelper/ActiveUsersLoggerDbHelper", "insertValues", 155, "ActiveUsersLoggerDbHelper.java")).v("Unable to get writable database: %s", e);
        }
    }

    public final HashMap a(ehe eheVar, LocalDate localDate) {
        HashMap hashMap = new HashMap();
        String format = String.format(Locale.US, "SELECT DISTINCT %s, %s FROM %s WHERE %s = '%s' ORDER BY date(%s) DESC", "feature_id", "feature_date", "active_users_logger", "feature_event_type", eheVar, "feature_date");
        SQLiteDatabase readableDatabase = getReadableDatabase();
        try {
            Cursor rawQuery = readableDatabase.rawQuery(format, null);
            while (rawQuery.moveToNext()) {
                ehc ehcVar = (ehc) ehc.O.getOrDefault(Integer.valueOf(rawQuery.getInt(rawQuery.getColumnIndex("feature_id"))), ehc.UNSPECIFIED);
                LocalDate parse = LocalDate.parse(rawQuery.getString(rawQuery.getColumnIndex("feature_date")));
                if (!parse.isAfter(localDate)) {
                    Map.EL.putIfAbsent(hashMap, ehcVar, parse);
                }
            }
            if (rawQuery != null) {
                rawQuery.close();
            }
            if (readableDatabase != null) {
                readableDatabase.close();
            }
            return hashMap;
        } catch (Throwable th) {
            if (readableDatabase != null) {
                try {
                    readableDatabase.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final synchronized void b(ehc ehcVar, LocalDate localDate) {
        d(ehcVar, localDate, ehe.ENABLED);
    }

    public final synchronized void c(ehc ehcVar, LocalDate localDate) {
        d(ehcVar, localDate, ehe.USED);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final synchronized void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS active_users_logger (id INTEGER PRIMARY KEY AUTOINCREMENT,feature_id INTEGER NOT NULL,feature_event_type TEXT,feature_date TEXT,timestamp INTEGER)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
