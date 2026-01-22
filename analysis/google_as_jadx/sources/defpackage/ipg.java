package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
/* compiled from: PG */
/* renamed from: ipg  reason: default package */
/* loaded from: classes.dex */
public final class ipg implements iox {
    public static final /* synthetic */ int c = 0;
    private static final String[] d = {"superpack_name", "superpack_version", "pack_list", "sync_metadata"};
    private static final String[] e = {"superpack_name", "superpack_version", "pack_list"};
    private static final String[] f = {"superpack_name"};
    public final iod a;
    public final imj b = new ioz(this);

    public ipg(iod iodVar) {
        this.a = iodVar;
    }

    @Override // defpackage.iox
    public final iow a(String str, boolean z) {
        String[] strArr;
        int i;
        ikr ikrVar;
        Object obj;
        Object obj2;
        Cursor cursor = null;
        byte[] bArr = null;
        cursor = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.a.getReadableDatabase();
                if (z) {
                    strArr = d;
                } else {
                    strArr = e;
                }
                Cursor query = readableDatabase.query("selected_packs", strArr, "superpack_name=?", new String[]{str}, null, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToNext()) {
                            int i2 = query.getInt(1);
                            if (z) {
                                bArr = query.getBlob(3);
                            }
                            String string = query.getString(2);
                            List c2 = iol.b.c(string);
                            int size = c2.size();
                            if (size != 1) {
                                if (size == 2) {
                                    try {
                                        int parseInt = Integer.parseInt((String) c2.get(0));
                                        if (parseInt == 1) {
                                            string = (String) c2.get(1);
                                            i = parseInt;
                                        } else {
                                            throw new ils("Unsupported serializer version found: " + parseInt);
                                        }
                                    } catch (NumberFormatException e2) {
                                        throw new ils("Failed to parse version number: ".concat(String.valueOf(obj2)), e2);
                                    }
                                } else {
                                    throw new ils("Invalid serialized pack list: ".concat(String.valueOf(string)));
                                }
                            } else {
                                i = 0;
                            }
                            List<String> c3 = iol.a.c(string);
                            int i3 = lgq.d;
                            lgl lglVar = new lgl();
                            for (String str2 : c3) {
                                if (i != 0) {
                                    if (i == 1) {
                                        List c4 = ilz.a.c(str2);
                                        if (c4.size() == 2) {
                                            try {
                                                ikrVar = new ikr(ily.d((String) c4.get(0)), Integer.parseInt((String) c4.get(1)));
                                            } catch (NumberFormatException e3) {
                                                throw new ils("Failed to parse version number: ".concat(String.valueOf(obj)), e3);
                                            }
                                        } else {
                                            throw new ils("Invalid input: ".concat(String.valueOf(str2)));
                                        }
                                    } else {
                                        throw new IllegalStateException("Found invalid serializer version: " + i);
                                    }
                                } else {
                                    ily d2 = ily.d(str2);
                                    mjx mjxVar = ilz.a;
                                    ikrVar = new ikr(d2, i2);
                                }
                                lglVar.h(ikrVar);
                            }
                            iow iowVar = new iow(str, lglVar.f(), bArr);
                            query.close();
                            return iowVar;
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        cursor = query;
                        iod iodVar = this.a;
                        IOException iOException = new IOException(a.aq(str, "SqliteSelectedPacks#get, SQL query failed, superpackName: "), e);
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
                if (query != null) {
                    query.close();
                }
                return null;
            } catch (SQLiteException e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // defpackage.iox
    public final Collection b() {
        try {
            return ina.u(this.a.getReadableDatabase(), "selected_packs", f, new kza() { // from class: ipf
                @Override // defpackage.kza
                public final Object a(Object obj) {
                    Cursor cursor = (Cursor) obj;
                    int i = ipg.c;
                    hgz.at(cursor);
                    return cursor.getString(0);
                }
            });
        } catch (SQLiteException e2) {
            iod iodVar = this.a;
            IOException iOException = new IOException("SqliteSelectedPacks#getAll, SQL query failed", e2);
            iodVar.a(iOException);
            throw iOException;
        }
    }

    @Override // defpackage.iox
    public final List c(String str) {
        iow a = a(str, false);
        if (a == null) {
            int i = lgq.d;
            return lmc.a;
        }
        return a.a;
    }
}
