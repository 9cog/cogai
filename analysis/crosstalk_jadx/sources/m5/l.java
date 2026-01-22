package m5;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.List;
import k5.t;
/* loaded from: classes.dex */
public class l {

    /* loaded from: classes.dex */
    private static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        public static final b f11767a;

        /* loaded from: classes.dex */
        class a extends b {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Method f11768b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Method method) {
                super();
                this.f11768b = method;
            }

            @Override // m5.l.b
            public boolean a(AccessibleObject accessibleObject, Object obj) {
                try {
                    return ((Boolean) this.f11768b.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e10) {
                    throw new RuntimeException("Failed invoking canAccess", e10);
                }
            }
        }

        /* renamed from: m5.l$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0182b extends b {
            C0182b() {
                super();
            }

            @Override // m5.l.b
            public boolean a(AccessibleObject accessibleObject, Object obj) {
                return true;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
        static {
            b aVar;
            if (e.d()) {
                try {
                    aVar = new a(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
                } catch (NoSuchMethodException unused) {
                }
                if (aVar == null) {
                    aVar = new C0182b();
                }
                f11767a = aVar;
            }
            aVar = null;
            if (aVar == null) {
            }
            f11767a = aVar;
        }

        private b() {
        }

        public abstract boolean a(AccessibleObject accessibleObject, Object obj);
    }

    public static boolean a(AccessibleObject accessibleObject, Object obj) {
        return b.f11767a.a(accessibleObject, obj);
    }

    public static t.a b(List<t> list, Class<?> cls) {
        for (t tVar : list) {
            t.a a10 = tVar.a(cls);
            if (a10 != t.a.INDECISIVE) {
                return a10;
            }
        }
        return t.a.ALLOW;
    }
}
