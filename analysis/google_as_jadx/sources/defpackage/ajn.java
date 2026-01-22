package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
/* compiled from: PG */
/* renamed from: ajn  reason: default package */
/* loaded from: classes.dex */
public abstract class ajn {
    public final int b;

    public ajn(int i) {
        this.b = i;
    }

    public static final void f(String str) {
        int i;
        if (!ogy.A(str, ":memory:")) {
            int length = str.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                if (true != z) {
                    i = i2;
                } else {
                    i = length;
                }
                int a = ogo.a(str.charAt(i), 32);
                if (!z) {
                    if (a > 0) {
                        z = true;
                    } else {
                        i2++;
                    }
                } else if (a > 0) {
                    break;
                } else {
                    length--;
                }
            }
            if (str.subSequence(i2, length + 1).toString().length() != 0) {
                Log.w("SupportSQLite", "deleting the database file: ".concat(String.valueOf(str)));
                try {
                    SQLiteDatabase.deleteDatabase(new File(str));
                } catch (Exception e) {
                    Log.w("SupportSQLite", "delete failed: ", e);
                }
            }
        }
    }

    public abstract void a(ajm ajmVar);

    public void b(ajm ajmVar, int i, int i2) {
        throw null;
    }

    public void c(ajm ajmVar) {
        throw null;
    }

    public abstract void d(ajm ajmVar, int i, int i2);

    public void e() {
    }
}
