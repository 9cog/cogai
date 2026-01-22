package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: iob  reason: default package */
/* loaded from: classes.dex */
public final class iob implements ioj {
    private final ipc b;
    private final Map c = new HashMap();
    public final iok a = new iok(this);

    public iob(ipc ipcVar) {
        this.b = ipcVar;
    }

    @Override // defpackage.ioj
    public final synchronized int a(String str) {
        ipc ipcVar;
        int i;
        Integer num = (Integer) this.c.get(str);
        if (num != null) {
            return num.intValue();
        }
        try {
            Cursor query = this.b.b.getReadableDatabase().query("manifest_table", ipc.a, "name=?", new String[]{str}, null, null, null, null);
            if (query != null && query.moveToNext()) {
                i = query.getInt(1);
            } else {
                i = -1;
                if (query != null) {
                }
                Map map = this.c;
                Integer valueOf = Integer.valueOf(i);
                map.put(str, valueOf);
                valueOf.getClass();
                return i;
            }
            query.close();
            Map map2 = this.c;
            Integer valueOf2 = Integer.valueOf(i);
            map2.put(str, valueOf2);
            valueOf2.getClass();
            return i;
        } catch (SQLiteException e) {
            iod iodVar = ipcVar.b;
            IOException iOException = new IOException(a.aq(str, "SqliteManifestTable#getSyncVersion, SQL query failed, superpackName: "), e);
            iodVar.a(iOException);
            throw iOException;
        }
    }

    @Override // defpackage.ioj
    public final synchronized Collection b() {
        ipc ipcVar;
        try {
        } catch (SQLiteException e) {
            iod iodVar = ipcVar.b;
            IOException iOException = new IOException("SqliteManifestTable#getAll, SQL query failed.", e);
            iodVar.a(iOException);
            throw iOException;
        }
        return ina.u(this.b.b.getReadableDatabase(), "manifest_table", ipc.a, new kza() { // from class: ipb
            @Override // defpackage.kza
            public final Object a(Object obj) {
                Cursor cursor = (Cursor) obj;
                String[] strArr = ipc.a;
                hgz.at(cursor);
                String string = cursor.getString(0);
                if (string == null) {
                    ((lpe) ilj.a.h()).v("Invalid versioned name found in %s, ignoring row...", "manifest_table");
                    return null;
                }
                return inc.c(string, cursor.getInt(1));
            }
        });
    }

    @Override // defpackage.ioj
    public final synchronized void c(String str) {
        ipc ipcVar = this.b;
        try {
            ipcVar.b.getWritableDatabase().delete("manifest_table", "name=?", new String[]{str});
            this.c.remove(str);
        } catch (SQLiteException e) {
            iod iodVar = ipcVar.b;
            IOException iOException = new IOException("SqliteManifestTable#remove, SQL delete failed, superpackName: ".concat(String.valueOf(str)), e);
            iodVar.a(iOException);
            throw iOException;
        }
    }

    @Override // defpackage.ioj
    public final synchronized void d(inc incVar) {
        ipc ipcVar = this.b;
        try {
            SQLiteDatabase writableDatabase = ipcVar.b.getWritableDatabase();
            ContentValues contentValues = new ContentValues(2);
            contentValues.put("name", incVar.b());
            contentValues.put("version", Integer.valueOf(incVar.a()));
            long replaceOrThrow = writableDatabase.replaceOrThrow("manifest_table", null, contentValues);
            if (replaceOrThrow >= 0) {
                this.c.put(incVar.b(), Integer.valueOf(incVar.a()));
            } else {
                iod iodVar = ipcVar.b;
                String valueOf = String.valueOf(incVar);
                IOException iOException = new IOException("SqliteManifestTable#setSyncVersion, SQL replaceOrThrow returned < 0, versionedName: " + valueOf + ", rowId: " + replaceOrThrow);
                iodVar.a(iOException);
                throw iOException;
            }
        } catch (SQLiteException e) {
            iod iodVar2 = ipcVar.b;
            IOException iOException2 = new IOException("SqliteManifestTable#setSyncVersion, SQL replaceOrThrow failed, versionedName: ".concat(String.valueOf(String.valueOf(incVar))), e);
            iodVar2.a(iOException2);
            throw iOException2;
        }
    }
}
