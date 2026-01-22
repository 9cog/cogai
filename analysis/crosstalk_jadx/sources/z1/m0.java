package z1;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
class m0 {

    /* renamed from: a  reason: collision with root package name */
    private static Method f16722a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f16723b;

    /* renamed from: c  reason: collision with root package name */
    private static Field f16724c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f16725d;

    @SuppressLint({"PrivateApi"})
    private void b() {
        if (f16723b) {
            return;
        }
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
            f16722a = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e10) {
            Log.i("ViewUtilsBase", "Failed to retrieve setFrame method", e10);
        }
        f16723b = true;
    }

    public void a(View view) {
        throw null;
    }

    public float c(View view) {
        throw null;
    }

    public void d(View view) {
        throw null;
    }

    public void e(View view, int i10, int i11, int i12, int i13) {
        b();
        Method method = f16722a;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10.getCause());
            }
        }
    }

    public void f(View view, float f10) {
        throw null;
    }

    public void g(View view, int i10) {
        if (!f16725d) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f16724c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f16725d = true;
        }
        Field field = f16724c;
        if (field != null) {
            try {
                f16724c.setInt(view, i10 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public void h(View view, Matrix matrix) {
        throw null;
    }

    public void i(View view, Matrix matrix) {
        throw null;
    }
}
