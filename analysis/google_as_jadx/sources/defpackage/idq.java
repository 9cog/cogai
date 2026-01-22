package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: idq  reason: default package */
/* loaded from: classes.dex */
public final class idq {
    public final Object a;
    public final Object b;

    public idq(iod iodVar) {
        this.a = iodVar;
        this.b = new ioq(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Object, iod] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, iod] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final iom a(String str) {
        Cursor cursor;
        SQLiteException e;
        Cursor cursor2 = null;
        try {
            cursor = this.a.getReadableDatabase().query("pending_downloads", iom.a, "download_id=?", new String[]{str}, null, null, null, null);
            if (cursor != null) {
                try {
                    try {
                        if (cursor.moveToNext()) {
                            iom h = iom.h(cursor);
                            cursor.close();
                            return h;
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                        ?? r12 = this.a;
                        IOException iOException = new IOException(a.aq(str, "SqlitePendingDownloadQueue#get, SQL query failed, download: "), e);
                        r12.a(iOException);
                        throw iOException;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } catch (SQLiteException e3) {
            cursor = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, iod] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, iod] */
    public final List b(boolean z) {
        String str;
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.a.getReadableDatabase();
                String[] strArr = iom.a;
                if (true != z) {
                    str = "completed=0";
                } else {
                    str = null;
                }
                cursor = readableDatabase.query("pending_downloads", strArr, str, null, null, null, "start_timestamp_millis ASC", null);
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        arrayList.add(iom.h(cursor));
                    }
                }
                return arrayList;
            } catch (SQLiteException e) {
                ?? r12 = this.a;
                IOException iOException = new IOException("SqlitePendingDownloadQueue#getAll, SQL query failed, includeCompleted: " + z, e);
                r12.a(iOException);
                throw iOException;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, iod] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, iod] */
    public final void c(String str) {
        try {
            this.a.getWritableDatabase().delete("pending_downloads", "download_id=?", new String[]{str});
        } catch (SQLiteException e) {
            ?? r4 = this.a;
            IOException iOException = new IOException("SqlitePendingDownloadQueue#remove, SQL delete failed, download: ".concat(String.valueOf(str)), e);
            r4.a(iOException);
            throw iOException;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, iod] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, iod] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, iod] */
    public final void d(iom iomVar) {
        try {
            int update = this.a.getWritableDatabase().update("pending_downloads", iomVar.e(), "download_id=?", new String[]{iomVar.l()});
            if (update == 1) {
                return;
            }
            ?? r1 = this.a;
            IOException iOException = new IOException(String.format(Locale.US, "SqlitePendingDownloadQueue#update, SQL update failed, download: %s, updated %d.", iomVar.l(), Integer.valueOf(update)));
            r1.a(iOException);
            throw iOException;
        } catch (SQLiteException e) {
            ?? r6 = this.a;
            IOException iOException2 = new IOException("SqlitePendingDownloadQueue#update, SQL update failed, download: ".concat(iomVar.l()), e);
            r6.a(iOException2);
            throw iOException2;
        }
    }

    public idq(maq maqVar, jzm jzmVar) {
        this.a = maqVar;
        this.b = jzmVar;
    }
}
