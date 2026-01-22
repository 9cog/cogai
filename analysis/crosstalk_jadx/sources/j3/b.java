package j3;

import android.content.Context;
import h3.g;
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static Context f10923a;

    /* renamed from: b  reason: collision with root package name */
    private static Boolean f10924b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        boolean isInstantApp;
        Boolean bool2;
        synchronized (b.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = f10923a;
            if (context2 != null && (bool2 = f10924b) != null && context2 == applicationContext) {
                return bool2.booleanValue();
            }
            f10924b = null;
            if (!g.f()) {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    f10924b = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    bool = Boolean.FALSE;
                }
                f10923a = applicationContext;
                return f10924b.booleanValue();
            }
            isInstantApp = applicationContext.getPackageManager().isInstantApp();
            bool = Boolean.valueOf(isInstantApp);
            f10924b = bool;
            f10923a = applicationContext;
            return f10924b.booleanValue();
        }
    }
}
