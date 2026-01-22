package m5;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a  reason: collision with root package name */
    public static final n f11773a = c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends n {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Method f11774b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object f11775c;

        a(Method method, Object obj) {
            this.f11774b = method;
            this.f11775c = obj;
        }

        @Override // m5.n
        public <T> T d(Class<T> cls) {
            n.b(cls);
            return (T) this.f11774b.invoke(this.f11775c, cls);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends n {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Method f11776b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f11777c;

        b(Method method, int i10) {
            this.f11776b = method;
            this.f11777c = i10;
        }

        @Override // m5.n
        public <T> T d(Class<T> cls) {
            n.b(cls);
            return (T) this.f11776b.invoke(null, cls, Integer.valueOf(this.f11777c));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends n {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Method f11778b;

        c(Method method) {
            this.f11778b = method;
        }

        @Override // m5.n
        public <T> T d(Class<T> cls) {
            n.b(cls);
            return (T) this.f11778b.invoke(null, cls, Object.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends n {
        d() {
        }

        @Override // m5.n
        public <T> T d(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Class<?> cls) {
        String a10 = m5.c.a(cls);
        if (a10 == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + a10);
    }

    private static n c() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int intValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new b(declaredMethod2, intValue);
                } catch (Exception unused2) {
                    return new d();
                }
            } catch (Exception unused3) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                return new c(declaredMethod3);
            }
        }
    }

    public abstract <T> T d(Class<T> cls);
}
