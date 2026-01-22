package defpackage;

import java.lang.reflect.Method;
/* compiled from: PG */
/* renamed from: ofe  reason: default package */
/* loaded from: classes.dex */
public final class ofe {
    public static final Method a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        ogo.b(methods);
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                break;
            }
            Method method2 = methods[i];
            if (ogo.i(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                ogo.d(parameterTypes, "getParameterTypes(...)");
                ogo.e(parameterTypes, "<this>");
                if (parameterTypes.length == 1) {
                    method = parameterTypes[0];
                }
                if (ogo.i(method, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i++;
        }
        a = method;
        int length2 = methods.length;
        for (int i2 = 0; i2 < length2 && !ogo.i(methods[i2].getName(), "getSuppressed"); i2++) {
        }
    }
}
