package defpackage;

import android.database.sqlite.SQLiteStatement;
/* compiled from: PG */
/* renamed from: akg  reason: default package */
/* loaded from: classes.dex */
public final class akg extends akf implements ajs {
    public final SQLiteStatement a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akg(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        ogo.e(sQLiteStatement, "delegate");
        this.a = sQLiteStatement;
    }

    public final void a() {
        this.a.executeUpdateDelete();
    }
}
