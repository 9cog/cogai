package h3;

import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import b3.r;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final int f9573a = Process.myUid();

    /* renamed from: b  reason: collision with root package name */
    private static final Method f9574b;

    /* renamed from: c  reason: collision with root package name */
    private static final Method f9575c;

    /* renamed from: d  reason: collision with root package name */
    private static final Method f9576d;

    /* renamed from: e  reason: collision with root package name */
    private static final Method f9577e;

    /* renamed from: f  reason: collision with root package name */
    private static final Method f9578f;

    /* renamed from: g  reason: collision with root package name */
    private static final Method f9579g;

    /* renamed from: h  reason: collision with root package name */
    private static final Method f9580h;

    /* renamed from: i  reason: collision with root package name */
    private static final Method f9581i;

    /* renamed from: j  reason: collision with root package name */
    private static Boolean f9582j;

    /* JADX WARN: Can't wrap try/catch for region: R(26:1|2|3|4|(22:54|55|7|8|9|10|11|12|13|(13:46|47|16|(10:41|42|19|(7:36|37|22|(6:28|29|30|31|25|26)|24|25|26)|21|22|(0)|24|25|26)|18|19|(0)|21|22|(0)|24|25|26)|15|16|(0)|18|19|(0)|21|22|(0)|24|25|26)|6|7|8|9|10|11|12|13|(0)|15|16|(0)|18|19|(0)|21|22|(0)|24|25|26) */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
        r1 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        try {
            method = WorkSource.class.getMethod("add", Integer.TYPE);
        } catch (Exception unused) {
            method = null;
        }
        f9574b = method;
        if (g.b()) {
            try {
                method2 = WorkSource.class.getMethod("add", Integer.TYPE, String.class);
            } catch (Exception unused2) {
            }
            f9575c = method2;
            Method method7 = WorkSource.class.getMethod("size", new Class[0]);
            f9576d = method7;
            Method method8 = WorkSource.class.getMethod("get", Integer.TYPE);
            f9577e = method8;
            if (g.b()) {
                try {
                    method3 = WorkSource.class.getMethod("getName", Integer.TYPE);
                } catch (Exception unused3) {
                }
                f9578f = method3;
                if (g.g()) {
                    try {
                        method4 = WorkSource.class.getMethod("createWorkChain", new Class[0]);
                    } catch (Exception e10) {
                        Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e10);
                    }
                    f9579g = method4;
                    if (g.g()) {
                        try {
                            method5 = Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", Integer.TYPE, String.class);
                        } catch (Exception e11) {
                            Log.w("WorkSourceUtil", "Missing WorkChain class", e11);
                        }
                        f9580h = method5;
                        if (g.g()) {
                            try {
                                method6 = WorkSource.class.getMethod("isEmpty", new Class[0]);
                                try {
                                    method6.setAccessible(true);
                                } catch (Exception unused4) {
                                }
                            } catch (Exception unused5) {
                            }
                            f9581i = method6;
                            f9582j = null;
                        }
                        method6 = null;
                        f9581i = method6;
                        f9582j = null;
                    }
                    method5 = null;
                    f9580h = method5;
                    if (g.g()) {
                    }
                    method6 = null;
                    f9581i = method6;
                    f9582j = null;
                }
                method4 = null;
                f9579g = method4;
                if (g.g()) {
                }
                method5 = null;
                f9580h = method5;
                if (g.g()) {
                }
                method6 = null;
                f9581i = method6;
                f9582j = null;
            }
            method3 = null;
            f9578f = method3;
            if (g.g()) {
            }
            method4 = null;
            f9579g = method4;
            if (g.g()) {
            }
            method5 = null;
            f9580h = method5;
            if (g.g()) {
            }
            method6 = null;
            f9581i = method6;
            f9582j = null;
        }
        method2 = null;
        f9575c = method2;
        Method method72 = WorkSource.class.getMethod("size", new Class[0]);
        f9576d = method72;
        Method method82 = WorkSource.class.getMethod("get", Integer.TYPE);
        f9577e = method82;
        if (g.b()) {
        }
        method3 = null;
        f9578f = method3;
        if (g.g()) {
        }
        method4 = null;
        f9579g = method4;
        if (g.g()) {
        }
        method5 = null;
        f9580h = method5;
        if (g.g()) {
        }
        method6 = null;
        f9581i = method6;
        f9582j = null;
    }

    public static void a(WorkSource workSource, int i10, String str) {
        Method method = f9575c;
        if (method != null) {
            if (str == null) {
                str = "";
            }
            try {
                method.invoke(workSource, Integer.valueOf(i10), str);
                return;
            } catch (Exception e10) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e10);
                return;
            }
        }
        Method method2 = f9574b;
        if (method2 != null) {
            try {
                method2.invoke(workSource, Integer.valueOf(i10));
            } catch (Exception e11) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e11);
            }
        }
    }

    public static boolean b(WorkSource workSource) {
        Method method = f9581i;
        if (method != null) {
            try {
                Object invoke = method.invoke(workSource, new Object[0]);
                r.k(invoke);
                return ((Boolean) invoke).booleanValue();
            } catch (Exception e10) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e10);
            }
        }
        return c(workSource) == 0;
    }

    public static int c(WorkSource workSource) {
        Method method = f9576d;
        if (method != null) {
            try {
                Object invoke = method.invoke(workSource, new Object[0]);
                r.k(invoke);
                return ((Integer) invoke).intValue();
            } catch (Exception e10) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e10);
            }
        }
        return 0;
    }
}
