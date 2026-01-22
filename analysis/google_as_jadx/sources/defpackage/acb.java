package defpackage;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: acb  reason: default package */
/* loaded from: classes.dex */
public final class acb {
    public static final List a = obr.P(Application.class, abs.class);
    public static final List b = obr.N(abs.class);

    public static final ace a(Class cls, Constructor constructor, Object... objArr) {
        ogo.e(cls, "modelClass");
        try {
            return (ace) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            Objects.toString(cls);
            throw new RuntimeException("Failed to access ".concat(String.valueOf(cls)), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(a.al(cls, "A ", " cannot be instantiated."), e2);
        } catch (InvocationTargetException e3) {
            Objects.toString(cls);
            throw new RuntimeException("An exception happened in constructor of ".concat(String.valueOf(cls)), e3.getCause());
        }
    }

    public static final Constructor b(Class cls, List list) {
        ogo.e(cls, "modelClass");
        ogo.e(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        ogo.d(constructors, "getConstructors(...)");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            ogo.d(parameterTypes, "getParameterTypes(...)");
            List aU = obr.aU(parameterTypes);
            if (ogo.i(list, aU)) {
                ogo.c(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactory_androidKt.findMatchingConstructor>");
                return constructor;
            } else if (list.size() == aU.size() && aU.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }
}
