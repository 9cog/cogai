package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
/* compiled from: PG */
/* renamed from: ipe  reason: default package */
/* loaded from: classes.dex */
public final class ipe implements iot {
    public static final /* synthetic */ int c = 0;
    private static final String[] d = {"parent_id", "pack_name", "packing_scheme"};
    public final iod a;
    public final imj b = new iov(this);

    public ipe(iod iodVar) {
        this.a = iodVar;
    }

    @Override // defpackage.iot
    public final Collection a() {
        try {
            return ina.u(this.a.getReadableDatabase(), "pending_packs", d, new kza() { // from class: ipd
                @Override // defpackage.kza
                public final Object a(Object obj) {
                    Cursor cursor = (Cursor) obj;
                    int i = ipe.c;
                    hgz.at(cursor);
                    return cursor.getString(0);
                }
            });
        } catch (SQLiteException e) {
            iod iodVar = this.a;
            IOException iOException = new IOException("SqlitePendingPacks#getParentIds, SQL query failed", e);
            iodVar.a(iOException);
            throw iOException;
        }
    }

    @Override // defpackage.iot
    public final List b(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = this.a.getReadableDatabase().query("pending_packs", d, "parent_id=?", new String[]{str}, null, null, null, null);
                while (cursor != null) {
                    if (!cursor.moveToNext()) {
                        break;
                    }
                    String string = cursor.getString(1);
                    arrayList.add(new ios(ily.d(string), cursor.getString(2)));
                }
                return arrayList;
            } catch (SQLiteException e) {
                iod iodVar = this.a;
                IOException iOException = new IOException(a.aq(str, "SqlitePendingPacks#get, SQL query failed, parentId: "), e);
                iodVar.a(iOException);
                throw iOException;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
}
