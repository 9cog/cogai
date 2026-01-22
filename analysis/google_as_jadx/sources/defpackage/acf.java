package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: acf  reason: default package */
/* loaded from: classes.dex */
public final class acf extends ach {
    public static acf a;
    public static final acn b = new ncu();
    private final Application d;

    public acf(Application application) {
        this.d = application;
    }

    private final ace d(Class cls, Application application) {
        if (aal.class.isAssignableFrom(cls)) {
            try {
                ace aceVar = (ace) cls.getConstructor(Application.class).newInstance(application);
                ogo.d(aceVar, "{\n                try {\n…          }\n            }");
                return aceVar;
            } catch (IllegalAccessException e) {
                Objects.toString(cls);
                throw new RuntimeException("Cannot create an instance of ".concat(String.valueOf(cls)), e);
            } catch (InstantiationException e2) {
                Objects.toString(cls);
                throw new RuntimeException("Cannot create an instance of ".concat(String.valueOf(cls)), e2);
            } catch (NoSuchMethodException e3) {
                Objects.toString(cls);
                throw new RuntimeException("Cannot create an instance of ".concat(String.valueOf(cls)), e3);
            } catch (InvocationTargetException e4) {
                Objects.toString(cls);
                throw new RuntimeException("Cannot create an instance of ".concat(String.valueOf(cls)), e4);
            }
        }
        return super.a(cls);
    }

    @Override // defpackage.ach, defpackage.acg
    public final ace a(Class cls) {
        ogo.e(cls, "modelClass");
        Application application = this.d;
        if (application != null) {
            return d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // defpackage.ach, defpackage.acg
    public final ace b(Class cls, aco acoVar) {
        ogo.e(cls, "modelClass");
        if (this.d != null) {
            return a(cls);
        }
        Application application = (Application) acoVar.a(b);
        if (application != null) {
            return d(cls, application);
        }
        if (!aal.class.isAssignableFrom(cls)) {
            return super.a(cls);
        }
        throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
    }

    public acf() {
        this(null);
    }
}
