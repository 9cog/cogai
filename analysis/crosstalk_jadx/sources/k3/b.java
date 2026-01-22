package k3;

import android.os.IBinder;
import b3.r;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.lang.reflect.Field;
import k3.a;
/* loaded from: classes.dex */
public final class b<T> extends a.AbstractBinderC0158a {

    /* renamed from: f  reason: collision with root package name */
    private final Object f11176f;

    private b(Object obj) {
        this.f11176f = obj;
    }

    public static <T> a G1(T t9) {
        return new b(t9);
    }

    @ResultIgnorabilityUnspecified
    public static <T> T l(a aVar) {
        if (aVar instanceof b) {
            return (T) ((b) aVar).f11176f;
        }
        IBinder asBinder = aVar.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i10 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i10++;
                field = field2;
            }
        }
        if (i10 != 1) {
            throw new IllegalArgumentException("Unexpected number of IObjectWrapper declared fields: " + declaredFields.length);
        }
        r.k(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return (T) field.get(asBinder);
        } catch (IllegalAccessException e10) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e10);
        } catch (NullPointerException e11) {
            throw new IllegalArgumentException("Binder object is null.", e11);
        }
    }
}
