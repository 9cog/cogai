package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import java.lang.reflect.Method;
/* compiled from: PG */
/* renamed from: ajv  reason: default package */
/* loaded from: classes.dex */
final class ajv extends ogp implements ofi {
    private final /* synthetic */ int c;
    public static final ajv b = new ajv(1);
    public static final ajv a = new ajv(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajv(int i) {
        super(0);
        this.c = i;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        Class<?> returnType;
        if (this.c != 0) {
            try {
                String[] strArr = ajx.a;
                Method h = wq.h();
                if (h == null || (returnType = h.getReturnType()) == null) {
                    return null;
                }
                return returnType.getDeclaredMethod("beginTransaction", Integer.TYPE, SQLiteTransactionListener.class, Integer.TYPE, CancellationSignal.class);
            } catch (Throwable unused) {
                return null;
            }
        }
        try {
            Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused2) {
            return null;
        }
    }
}
