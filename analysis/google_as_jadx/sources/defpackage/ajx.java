package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
/* compiled from: PG */
/* renamed from: ajx  reason: default package */
/* loaded from: classes.dex */
public final class ajx implements ajm {
    public final SQLiteDatabase d;
    public static final String[] a = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    private static final String[] e = new String[0];
    public static final obx b = obr.l(oby.c, ajv.a);
    public static final obx c = obr.l(oby.c, ajv.b);

    public ajx(SQLiteDatabase sQLiteDatabase) {
        ogo.e(sQLiteDatabase, "delegate");
        this.d = sQLiteDatabase;
    }

    @Override // defpackage.ajm
    public final Cursor a(ajt ajtVar) {
        ogo.e(ajtVar, "query");
        final ajw ajwVar = new ajw(ajtVar);
        Cursor rawQueryWithFactory = this.d.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: aju
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                String[] strArr = ajx.a;
                ogo.b(sQLiteQuery);
                ((ajw) ofz.this).a.h(new akf(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, ajtVar.b(), e, null);
        ogo.d(rawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return rawQueryWithFactory;
    }

    @Override // defpackage.ajm
    public final Cursor b(String str) {
        ogo.e(str, "query");
        return a(new ajl(str));
    }

    @Override // defpackage.ajm
    public final String c() {
        return this.d.getPath();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.close();
    }

    @Override // defpackage.ajm
    public final void d() {
        this.d.beginTransaction();
    }

    @Override // defpackage.ajm
    public final void e() {
        this.d.beginTransactionNonExclusive();
    }

    @Override // defpackage.ajm
    public final void f() {
        this.d.endTransaction();
    }

    @Override // defpackage.ajm
    public final void g(String str) {
        this.d.execSQL(str);
    }

    @Override // defpackage.ajm
    public final void h() {
        this.d.setTransactionSuccessful();
    }

    @Override // defpackage.ajm
    public final boolean i() {
        return this.d.inTransaction();
    }

    @Override // defpackage.ajm
    public final boolean j() {
        return this.d.isOpen();
    }

    @Override // defpackage.ajm
    public final akg k(String str) {
        SQLiteStatement compileStatement = this.d.compileStatement(str);
        ogo.d(compileStatement, "delegate.compileStatement(sql)");
        return new akg(compileStatement);
    }

    @Override // defpackage.ajm
    public final void l(Object[] objArr) {
        this.d.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }
}
