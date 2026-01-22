package t7;

import java.lang.reflect.Method;
import kotlin.jvm.internal.k;
import p7.f;
/* loaded from: classes.dex */
public class a {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t7.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0216a {

        /* renamed from: a  reason: collision with root package name */
        public static final C0216a f15582a = new C0216a();

        /* renamed from: b  reason: collision with root package name */
        public static final Method f15583b;

        /* renamed from: c  reason: collision with root package name */
        public static final Method f15584c;

        /* JADX WARN: Removed duplicated region for block: B:13:0x003f A[LOOP:0: B:3:0x0015->B:13:0x003f, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0043 A[EDGE_INSN: B:24:0x0043->B:15:0x0043 ?: BREAK  , SYNTHETIC] */
        static {
            Method method;
            Method method2;
            boolean z9;
            Method[] throwableMethods = Throwable.class.getMethods();
            k.d(throwableMethods, "throwableMethods");
            int length = throwableMethods.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                method = null;
                if (i11 >= length) {
                    method2 = null;
                    break;
                }
                method2 = throwableMethods[i11];
                if (k.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    k.d(parameterTypes, "it.parameterTypes");
                    if (k.a(f.q(parameterTypes), Throwable.class)) {
                        z9 = true;
                        if (!z9) {
                            break;
                        }
                        i11++;
                    }
                }
                z9 = false;
                if (!z9) {
                }
            }
            f15583b = method2;
            int length2 = throwableMethods.length;
            while (true) {
                if (i10 >= length2) {
                    break;
                }
                Method method3 = throwableMethods[i10];
                if (k.a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i10++;
            }
            f15584c = method;
        }

        private C0216a() {
        }
    }

    public void a(Throwable cause, Throwable exception) {
        k.e(cause, "cause");
        k.e(exception, "exception");
        Method method = C0216a.f15583b;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    public c8.c b() {
        return new c8.b();
    }
}
