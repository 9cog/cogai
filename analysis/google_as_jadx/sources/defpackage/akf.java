package defpackage;

import android.database.sqlite.SQLiteProgram;
/* compiled from: PG */
/* renamed from: akf  reason: default package */
/* loaded from: classes.dex */
public class akf implements ajs {
    private final SQLiteProgram a;

    public akf(SQLiteProgram sQLiteProgram) {
        ogo.e(sQLiteProgram, "delegate");
        this.a = sQLiteProgram;
    }

    @Override // defpackage.ajs
    public final void c(int i, byte[] bArr) {
        ogo.e(bArr, "value");
        this.a.bindBlob(i, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.ajs
    public final void d(int i, double d) {
        this.a.bindDouble(i, d);
    }

    @Override // defpackage.ajs
    public final void e(int i, long j) {
        this.a.bindLong(i, j);
    }

    @Override // defpackage.ajs
    public final void f(int i) {
        this.a.bindNull(i);
    }

    @Override // defpackage.ajs
    public final void g(int i, String str) {
        ogo.e(str, "value");
        this.a.bindString(i, str);
    }
}
