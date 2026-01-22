package defpackage;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import java.io.File;
import java.util.Collections;
/* compiled from: PG */
/* renamed from: abo  reason: default package */
/* loaded from: classes.dex */
public final class abo {
    public abo() {
    }

    public static final void a(Activity activity) {
        ogo.e(activity, "activity");
        activity.registerActivityLifecycleCallbacks(new abp());
    }

    public static final abs b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            return new abs();
        }
        ClassLoader classLoader = abs.class.getClassLoader();
        ogo.b(classLoader);
        bundle.setClassLoader(classLoader);
        odt odtVar = new odt(bundle.size());
        for (String str : bundle.keySet()) {
            ogo.b(str);
            odtVar.put(str, bundle.get(str));
        }
        return new abs(odtVar.e());
    }

    public static final int c(Cursor cursor, String str) {
        ogo.e(cursor, "c");
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex("`" + str + '`');
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        return -1;
    }

    public static final int d(Cursor cursor, String str) {
        String str2;
        ogo.e(cursor, "c");
        int c = c(cursor, str);
        if (c >= 0) {
            return c;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            ogo.d(columnNames, "c.columnNames");
            str2 = obr.bg(columnNames);
        } catch (Exception unused) {
            str2 = "unknown";
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + str2);
    }

    public static final File e(Context context) {
        ogo.e(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        ogo.d(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        return databasePath;
    }

    public static final arn f(boolean z) {
        aro aroVar = new aro();
        if (z) {
            return new arp(aroVar);
        }
        return aroVar;
    }

    public static arn g() {
        return f(true);
    }

    public static bdx h(arn arnVar, awp awpVar) {
        ogo.e(awpVar, "spec");
        return arnVar.d(wn.P(awpVar));
    }

    public abo(byte[] bArr) {
        Collections.emptyList();
        Collections.emptyList();
    }
}
