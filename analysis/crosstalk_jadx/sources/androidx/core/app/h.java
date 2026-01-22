package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    protected static final Class<?> f3136a;

    /* renamed from: b  reason: collision with root package name */
    protected static final Field f3137b;

    /* renamed from: c  reason: collision with root package name */
    protected static final Field f3138c;

    /* renamed from: d  reason: collision with root package name */
    protected static final Method f3139d;

    /* renamed from: e  reason: collision with root package name */
    protected static final Method f3140e;

    /* renamed from: f  reason: collision with root package name */
    protected static final Method f3141f;

    /* renamed from: g  reason: collision with root package name */
    private static final Handler f3142g = new Handler(Looper.getMainLooper());

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ d f3143e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Object f3144f;

        a(d dVar, Object obj) {
            this.f3143e = dVar;
            this.f3144f = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3143e.f3149e = this.f3144f;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Application f3145e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ d f3146f;

        b(Application application, d dVar) {
            this.f3145e = application;
            this.f3146f = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3145e.unregisterActivityLifecycleCallbacks(this.f3146f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Object f3147e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Object f3148f;

        c(Object obj, Object obj2) {
            this.f3147e = obj;
            this.f3148f = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = h.f3139d;
                if (method != null) {
                    method.invoke(this.f3147e, this.f3148f, Boolean.FALSE, "AppCompat recreation");
                } else {
                    h.f3140e.invoke(this.f3147e, this.f3148f, Boolean.FALSE);
                }
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: e  reason: collision with root package name */
        Object f3149e;

        /* renamed from: f  reason: collision with root package name */
        private Activity f3150f;

        /* renamed from: g  reason: collision with root package name */
        private final int f3151g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f3152h = false;

        /* renamed from: i  reason: collision with root package name */
        private boolean f3153i = false;

        /* renamed from: j  reason: collision with root package name */
        private boolean f3154j = false;

        d(Activity activity) {
            this.f3150f = activity;
            this.f3151g = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f3150f == activity) {
                this.f3150f = null;
                this.f3153i = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f3153i || this.f3154j || this.f3152h || !h.h(this.f3149e, this.f3151g, activity)) {
                return;
            }
            this.f3154j = true;
            this.f3149e = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f3150f == activity) {
                this.f3152h = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> a10 = a();
        f3136a = a10;
        f3137b = b();
        f3138c = f();
        f3139d = d(a10);
        f3140e = c(a10);
        f3141f = e(a10);
    }

    private static Class<?> a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class<?> cls) {
        if (g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 == 26 || i10 == 27;
    }

    protected static boolean h(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = f3138c.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                f3142g.postAtFrontOfQueue(new c(f3137b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        } else if (g() && f3141f == null) {
            return false;
        } else {
            if (f3140e == null && f3139d == null) {
                return false;
            }
            try {
                Object obj2 = f3138c.get(activity);
                if (obj2 == null || (obj = f3137b.get(activity)) == null) {
                    return false;
                }
                Application application = activity.getApplication();
                d dVar = new d(activity);
                application.registerActivityLifecycleCallbacks(dVar);
                Handler handler = f3142g;
                handler.post(new a(dVar, obj2));
                if (g()) {
                    Method method = f3141f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, dVar));
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }
}
