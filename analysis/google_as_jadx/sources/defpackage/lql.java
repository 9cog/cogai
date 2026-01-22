package defpackage;

import java.lang.reflect.InvocationTargetException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lql  reason: default package */
/* loaded from: classes.dex */
public final class lql {
    public static final lqn a;

    static {
        String[] strArr;
        strArr = lqn.d;
        a = a(strArr);
    }

    private static lqn a(String[] strArr) {
        lqw lqwVar;
        try {
            lqwVar = lqx.a;
        } catch (NoClassDefFoundError unused) {
            lqwVar = null;
        }
        if (lqwVar != null) {
            return lqwVar;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            try {
                return (lqn) Class.forName(str).getConstructor(null).newInstance(null);
            } catch (Throwable th) {
                th = th;
                sb.append('\n');
                sb.append(str);
                sb.append(": ");
                if (th instanceof InvocationTargetException) {
                    th = th.getCause();
                }
                sb.append(th);
            }
        }
        throw new IllegalStateException(sb.insert(0, "No logging platforms found:").toString());
    }
}
