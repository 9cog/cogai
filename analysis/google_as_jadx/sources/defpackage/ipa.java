package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: ipa  reason: default package */
/* loaded from: classes.dex */
public final class ipa implements ioh {
    static final String[] a = {"namespace", "name", "reserved_size", "reservation_state", "gc_priority", "last_access_millis", "source", "superpack_name", "superpack_version", "validation_count"};
    private static final iog d;
    public final iod b;
    public final imj c;

    static {
        iof i = iog.i();
        int i2 = ily.c;
        i.d(new ikq("default", "default"));
        d = i.a();
    }

    public ipa(iod iodVar, pac pacVar) {
        this.b = iodVar;
        this.c = new ioi(this, pacVar);
    }

    @Override // defpackage.ioh
    public final iog a(ily ilyVar) {
        Throwable th;
        Cursor cursor;
        try {
            try {
                cursor = this.b.getReadableDatabase().query("file_metadata", a, "namespace=? AND name=?", new String[]{ilyVar.b(), ilyVar.a()}, null, null, null, null);
                if (cursor != null) {
                    try {
                        if (cursor.moveToNext()) {
                            iof i = iog.i();
                            i.d(new ikq(cursor.getString(0), cursor.getString(1)));
                            i.f(cursor.getLong(2));
                            i.c(cursor.getLong(5));
                            int i2 = cursor.getInt(4);
                            ikz.d(i2);
                            i.b(i2);
                            int i3 = cursor.getInt(3);
                            ina.v(i3);
                            i.e(i3);
                            i.b = cursor.getString(6);
                            i.g(cursor.getInt(9));
                            String string = cursor.getString(7);
                            if (string != null) {
                                i.a = inc.c(string, cursor.getInt(8));
                            }
                            iog a2 = i.a();
                            cursor.close();
                            return a2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                iof i4 = iog.i();
                i4.d(ilyVar);
                iog a3 = i4.a();
                if (cursor != null) {
                    cursor.close();
                }
                return a3;
            } catch (SQLiteException e) {
                iod iodVar = this.b;
                IOException iOException = new IOException("SqliteFileMetadataTable#get, SQL query failed, name: ".concat(String.valueOf(String.valueOf(ilyVar))), e);
                iodVar.a(iOException);
                throw iOException;
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    @Override // defpackage.ioh
    public final void b(ily ilyVar) {
        try {
            this.b.getWritableDatabase().delete("file_metadata", "namespace=? AND name=?", new String[]{ilyVar.b(), ilyVar.a()});
        } catch (SQLiteException e) {
            iod iodVar = this.b;
            IOException iOException = new IOException("SqliteFileMetadataTable#remove, SQL delete failed, name: ".concat(String.valueOf(String.valueOf(ilyVar))), e);
            iodVar.a(iOException);
            throw iOException;
        }
    }

    @Override // defpackage.ioh
    public final void c(ily ilyVar, int i) {
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("reservation_state", Integer.valueOf(i));
        e(ilyVar, contentValues);
    }

    public final List d(String str) {
        SQLiteException e;
        String str2;
        String[] strArr;
        int i;
        int i2;
        inc incVar;
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.b.getReadableDatabase();
                if (str != null) {
                    strArr = new String[]{str};
                    str2 = "namespace=?";
                } else {
                    str2 = null;
                    strArr = null;
                }
                Cursor query = readableDatabase.query("file_metadata", a, str2, strArr, null, null, null, null);
                if (query != null) {
                    while (query.moveToNext()) {
                        try {
                            try {
                                i = query.getInt(4);
                                ikz.d(i);
                            } catch (IllegalArgumentException e2) {
                                ((lpe) ((lpe) ilj.a.h()).i(e2)).s("Invalid gc priority value found in the table, ignoring row...");
                                i = 0;
                            }
                            try {
                                i2 = query.getInt(3);
                                ina.v(i2);
                            } catch (IllegalArgumentException e3) {
                                ((lpe) ((lpe) ilj.a.h()).i(e3)).s("Invalid reservation state value found in the table, ignoring row...");
                                i2 = 0;
                            }
                            String string = query.getString(7);
                            if (string != null) {
                                incVar = inc.c(string, query.getInt(8));
                            } else {
                                incVar = null;
                            }
                            iof i3 = iog.i();
                            String string2 = query.getString(0);
                            String string3 = query.getString(1);
                            int i4 = ily.c;
                            i3.d(new ikq(string2, string3));
                            i3.b(i);
                            i3.e(i2);
                            i3.c(query.getLong(5));
                            i3.f(query.getLong(2));
                            i3.b = query.getString(6);
                            i3.a = incVar;
                            i3.g(query.getInt(9));
                            arrayList.add(i3.a());
                        } catch (SQLiteException e4) {
                            e = e4;
                            iod iodVar = this.b;
                            IOException iOException = new IOException("SqliteFileMetadataTable#getAll, SQL query failed", e);
                            iodVar.a(iOException);
                            throw iOException;
                        } catch (Throwable th) {
                            th = th;
                            cursor = query;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    query.close();
                    return arrayList;
                }
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (SQLiteException e5) {
            e = e5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [ipa] */
    /* JADX WARN: Type inference failed for: r1v3, types: [ipa] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.content.ContentValues] */
    public final void e(ily ilyVar, ContentValues contentValues) {
        inc incVar;
        int i;
        int i2;
        String str;
        long j;
        String str2;
        String str3;
        long j2;
        String str4;
        String str5;
        int i3;
        ipa ipaVar = this;
        try {
            if (ipaVar.b.getWritableDatabase().update("file_metadata", contentValues, "namespace=? AND name=?", new String[]{ilyVar.b(), ilyVar.a()}) <= 0) {
                if (contentValues.containsKey("superpack_name") && contentValues.containsKey("superpack_version")) {
                    incVar = inc.c(contentValues.getAsString("superpack_name"), contentValues.getAsInteger("superpack_version").intValue());
                } else {
                    incVar = null;
                }
                if (contentValues.containsKey("gc_priority")) {
                    i = contentValues.getAsInteger("gc_priority").intValue();
                    ikz.d(i);
                } else {
                    i = ((inz) d).c;
                }
                if (contentValues.containsKey("reservation_state")) {
                    i2 = contentValues.getAsInteger("reservation_state").intValue();
                    ina.v(i2);
                } else {
                    i2 = ((inz) d).d;
                }
                if (contentValues.containsKey("last_access_millis")) {
                    str = "superpack_version";
                    j = contentValues.getAsLong("last_access_millis").longValue();
                } else {
                    str = "superpack_version";
                    j = ((inz) d).e;
                }
                if (!contentValues.containsKey("reserved_size")) {
                    str2 = "Update failed for ";
                    str3 = "superpack_name";
                    j2 = ((inz) d).b;
                } else {
                    str3 = "superpack_name";
                    str2 = "Update failed for ";
                    j2 = contentValues.getAsLong("reserved_size").longValue();
                }
                if (contentValues.containsKey("source")) {
                    str4 = "file_metadata";
                    str5 = contentValues.getAsString("source");
                } else {
                    str4 = "file_metadata";
                    str5 = ((inz) d).f;
                }
                if (contentValues.containsKey("validation_count")) {
                    i3 = contentValues.getAsInteger("validation_count").intValue();
                } else {
                    i3 = ((inz) d).g;
                }
                try {
                    SQLiteDatabase writableDatabase = ipaVar.b.getWritableDatabase();
                    ipaVar = new ContentValues(8);
                    int i4 = i3;
                    ipaVar.put("namespace", ilyVar.b());
                    ipaVar.put("name", ilyVar.a());
                    ipaVar.put("gc_priority", Integer.valueOf(i));
                    ipaVar.put("last_access_millis", Long.valueOf(j));
                    ipaVar.put("reservation_state", Integer.valueOf(i2));
                    ipaVar.put("reserved_size", Long.valueOf(j2));
                    ipaVar.put("source", str5);
                    if (incVar != null) {
                        ipaVar.put(str3, ((ikw) incVar).a);
                        ipaVar.put(str, Integer.valueOf(((ikw) incVar).b));
                    } else {
                        ipaVar.putNull(str3);
                        ipaVar.put(str, 0);
                    }
                    ipaVar.put("validation_count", Integer.valueOf(i4));
                    long replace = writableDatabase.replace(str4, null, ipaVar);
                    if (replace >= 0) {
                        return;
                    }
                    String valueOf = String.valueOf(ilyVar);
                    throw new IOException(str2 + valueOf + ", rowId: " + replace);
                } catch (SQLiteException e) {
                    ipaVar = this;
                    iod iodVar = ipaVar.b;
                    IOException iOException = new IOException("SqliteFileMetadataTable#insertOrUpdate, SQL replace failed, name: ".concat(String.valueOf(String.valueOf(ilyVar))), e);
                    iodVar.a(iOException);
                    throw iOException;
                }
            }
        } catch (SQLiteException e2) {
            iod iodVar2 = ipaVar.b;
            IOException iOException2 = new IOException("SqliteFileMetadataTable#updateColumns, SQL update failed, name: ".concat(String.valueOf(String.valueOf(ilyVar))), e2);
            iodVar2.a(iOException2);
            throw iOException2;
        }
    }
}
