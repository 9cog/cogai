package com.google.android.gms.dynamite;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import b3.q;
import b3.r;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
/* loaded from: classes.dex */
public final class DynamiteModule {

    /* renamed from: h  reason: collision with root package name */
    private static Boolean f6468h = null;

    /* renamed from: i  reason: collision with root package name */
    private static String f6469i = null;

    /* renamed from: j  reason: collision with root package name */
    private static boolean f6470j = false;

    /* renamed from: k  reason: collision with root package name */
    private static int f6471k = -1;

    /* renamed from: l  reason: collision with root package name */
    private static Boolean f6472l;

    /* renamed from: q  reason: collision with root package name */
    private static m f6477q;

    /* renamed from: r  reason: collision with root package name */
    private static n f6478r;

    /* renamed from: a  reason: collision with root package name */
    private final Context f6479a;

    /* renamed from: m  reason: collision with root package name */
    private static final ThreadLocal f6473m = new ThreadLocal();

    /* renamed from: n  reason: collision with root package name */
    private static final ThreadLocal f6474n = new com.google.android.gms.dynamite.b();

    /* renamed from: o  reason: collision with root package name */
    private static final b.a f6475o = new c();

    /* renamed from: b  reason: collision with root package name */
    public static final b f6462b = new d();

    /* renamed from: c  reason: collision with root package name */
    public static final b f6463c = new e();

    /* renamed from: d  reason: collision with root package name */
    public static final b f6464d = new f();

    /* renamed from: e  reason: collision with root package name */
    public static final b f6465e = new g();

    /* renamed from: f  reason: collision with root package name */
    public static final b f6466f = new h();

    /* renamed from: g  reason: collision with root package name */
    public static final b f6467g = new i();

    /* renamed from: p  reason: collision with root package name */
    public static final b f6476p = new j();

    @DynamiteApi
    /* loaded from: classes.dex */
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* loaded from: classes.dex */
    public static class a extends Exception {
        /* synthetic */ a(String str, Throwable th, l3.d dVar) {
            super(str, th);
        }

        /* synthetic */ a(String str, l3.d dVar) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public interface b {

        /* loaded from: classes.dex */
        public interface a {
            int a(Context context, String str, boolean z9);

            int b(Context context, String str);
        }

        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0086b {

            /* renamed from: a  reason: collision with root package name */
            public int f6480a = 0;

            /* renamed from: b  reason: collision with root package name */
            public int f6481b = 0;

            /* renamed from: c  reason: collision with root package name */
            public int f6482c = 0;
        }

        C0086b a(Context context, String str, a aVar);
    }

    private DynamiteModule(Context context) {
        r.k(context);
        this.f6479a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (q.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String valueOf = String.valueOf(declaredField.get(null));
            Log.e("DynamiteModule", "Module descriptor id '" + valueOf + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e10) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e10.getMessage())));
            return 0;
        }
    }

    public static int b(Context context, String str) {
        return e(context, str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0247  */
    @ResultIgnorabilityUnspecified
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DynamiteModule d(Context context, b bVar, String str) {
        int i10;
        Boolean bool;
        k3.a I1;
        DynamiteModule dynamiteModule;
        DynamiteModule dynamiteModule2;
        n nVar;
        Boolean valueOf;
        k3.a l10;
        int i11;
        Cursor cursor;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            ThreadLocal threadLocal = f6473m;
            k kVar = (k) threadLocal.get();
            k kVar2 = new k(null);
            threadLocal.set(kVar2);
            ThreadLocal threadLocal2 = f6474n;
            long longValue = ((Long) threadLocal2.get()).longValue();
            try {
                threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
                b.C0086b a10 = bVar.a(context, str, f6475o);
                int i12 = a10.f6480a;
                int i13 = a10.f6481b;
                Log.i("DynamiteModule", "Considering local module " + str + ":" + i12 + " and remote module " + str + ":" + i13);
                int i14 = a10.f6482c;
                if (i14 != 0) {
                    if (i14 == -1) {
                        if (a10.f6480a != 0) {
                            i14 = -1;
                        }
                    }
                    if (i14 != 1 || a10.f6481b != 0) {
                        if (i14 != -1) {
                            if (i14 != 1) {
                                throw new a("VersionPolicy returned invalid code:" + i14, null);
                            }
                            try {
                                i10 = a10.f6481b;
                            } catch (a e10) {
                                String message = e10.getMessage();
                                Log.w("DynamiteModule", "Failed to load remote module: " + message);
                                int i15 = a10.f6480a;
                                if (i15 == 0 || bVar.a(context, str, new l(i15, 0)).f6482c != -1) {
                                    throw new a("Remote load failed. No local fallback found.", e10, null);
                                }
                            }
                            try {
                                synchronized (DynamiteModule.class) {
                                    if (!j(context)) {
                                        throw new a("Remote loading disabled", null);
                                    }
                                    bool = f6468h;
                                }
                                if (bool != null) {
                                    if (bool.booleanValue()) {
                                        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i10);
                                        synchronized (DynamiteModule.class) {
                                            nVar = f6478r;
                                        }
                                        if (nVar == null) {
                                            throw new a("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        k kVar3 = (k) threadLocal.get();
                                        if (kVar3 == null || kVar3.f6483a == null) {
                                            throw new a("No result cursor", null);
                                        }
                                        Context applicationContext2 = context.getApplicationContext();
                                        Cursor cursor2 = kVar3.f6483a;
                                        k3.b.G1(null);
                                        synchronized (DynamiteModule.class) {
                                            valueOf = Boolean.valueOf(f6471k >= 2);
                                        }
                                        if (valueOf.booleanValue()) {
                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                            l10 = nVar.G1(k3.b.G1(applicationContext2), str, i10, k3.b.G1(cursor2));
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                            l10 = nVar.l(k3.b.G1(applicationContext2), str, i10, k3.b.G1(cursor2));
                                        }
                                        Context context2 = (Context) k3.b.l(l10);
                                        if (context2 == null) {
                                            throw new a("Failed to get module context", null);
                                        }
                                        dynamiteModule = new DynamiteModule(context2);
                                    } else {
                                        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i10);
                                        m k10 = k(context);
                                        if (k10 == null) {
                                            throw new a("Failed to create IDynamiteLoader.", null);
                                        }
                                        int l11 = k10.l();
                                        if (l11 >= 3) {
                                            k kVar4 = (k) threadLocal.get();
                                            if (kVar4 == null) {
                                                throw new a("No cached result cursor holder", null);
                                            }
                                            I1 = k10.J1(k3.b.G1(context), str, i10, k3.b.G1(kVar4.f6483a));
                                        } else if (l11 == 2) {
                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                            I1 = k10.K1(k3.b.G1(context), str, i10);
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                            I1 = k10.I1(k3.b.G1(context), str, i10);
                                        }
                                        Object l12 = k3.b.l(I1);
                                        if (l12 == null) {
                                            throw new a("Failed to load remote module.", null);
                                        }
                                        dynamiteModule = new DynamiteModule((Context) l12);
                                    }
                                    dynamiteModule2 = dynamiteModule;
                                    i11 = (longValue > 0L ? 1 : (longValue == 0L ? 0 : -1));
                                    ThreadLocal threadLocal3 = f6474n;
                                    if (i11 != 0) {
                                        threadLocal3.remove();
                                    } else {
                                        threadLocal3.set(Long.valueOf(longValue));
                                    }
                                    cursor = kVar2.f6483a;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    f6473m.set(kVar);
                                    return dynamiteModule2;
                                }
                                throw new a("Failed to determine which loading route to use.", null);
                            } catch (RemoteException e11) {
                                throw new a("Failed to load remote module.", e11, null);
                            } catch (a e12) {
                                throw e12;
                            } catch (Throwable th) {
                                h3.c.a(context, th);
                                throw new a("Failed to load remote module.", th, null);
                            }
                        }
                        dynamiteModule2 = g(applicationContext, str);
                        i11 = (longValue > 0L ? 1 : (longValue == 0L ? 0 : -1));
                        ThreadLocal threadLocal32 = f6474n;
                        if (i11 != 0) {
                        }
                        cursor = kVar2.f6483a;
                        if (cursor != null) {
                        }
                        f6473m.set(kVar);
                        return dynamiteModule2;
                    }
                }
                int i16 = a10.f6480a;
                int i17 = a10.f6481b;
                throw new a("No acceptable module " + str + " found. Local version is " + i16 + " and remote version is " + i17 + ".", null);
            } catch (Throwable th2) {
                int i18 = (longValue > 0L ? 1 : (longValue == 0L ? 0 : -1));
                ThreadLocal threadLocal4 = f6474n;
                if (i18 == 0) {
                    threadLocal4.remove();
                } else {
                    threadLocal4.set(Long.valueOf(longValue));
                }
                Cursor cursor3 = kVar2.f6483a;
                if (cursor3 != null) {
                    cursor3.close();
                }
                f6473m.set(kVar);
                throw th2;
            }
        }
        throw new a("null application Context", null);
    }

    public static int e(Context context, String str, boolean z9) {
        Field declaredField;
        Throwable th;
        RemoteException e10;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f6468h;
                Cursor cursor2 = null;
                int i10 = 0;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e11) {
                        String obj = e11.toString();
                        Log.w("DynamiteModule", "Failed to load module via V2: " + obj);
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader != ClassLoader.getSystemClassLoader()) {
                            if (classLoader != null) {
                                try {
                                    h(classLoader);
                                } catch (a unused) {
                                }
                                bool = Boolean.TRUE;
                                f6468h = bool;
                            } else if (!j(context)) {
                                return 0;
                            } else {
                                if (!f6470j) {
                                    Boolean bool2 = Boolean.TRUE;
                                    if (!bool2.equals(null)) {
                                        try {
                                            int f10 = f(context, str, z9, true);
                                            String str2 = f6469i;
                                            if (str2 != null && !str2.isEmpty()) {
                                                ClassLoader a10 = l3.b.a();
                                                if (a10 == null) {
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        final String str3 = f6469i;
                                                        r.k(str3);
                                                        final ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
                                                        a10 = new PathClassLoader(str3, systemClassLoader) { // from class: dalvik.system.DelegateLastClassLoader
                                                            static {
                                                                throw new NoClassDefFoundError();
                                                            }
                                                        };
                                                    } else {
                                                        String str4 = f6469i;
                                                        r.k(str4);
                                                        a10 = new com.google.android.gms.dynamite.a(str4, ClassLoader.getSystemClassLoader());
                                                    }
                                                }
                                                h(a10);
                                                declaredField.set(null, a10);
                                                f6468h = bool2;
                                                return f10;
                                            }
                                            return f10;
                                        } catch (a unused2) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        }
                                    }
                                }
                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                            }
                        }
                        bool = Boolean.FALSE;
                        f6468h = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z9, false);
                    } catch (a e12) {
                        String message = e12.getMessage();
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + message);
                        return 0;
                    }
                }
                m k10 = k(context);
                if (k10 != null) {
                    try {
                        try {
                            int l10 = k10.l();
                            if (l10 >= 3) {
                                k kVar = (k) f6473m.get();
                                if (kVar == null || (cursor = kVar.f6483a) == null) {
                                    Cursor cursor3 = (Cursor) k3.b.l(k10.L1(k3.b.G1(context), str, z9, ((Long) f6474n.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i11 = cursor3.getInt(0);
                                                if (i11 <= 0 || !i(cursor3)) {
                                                    cursor2 = cursor3;
                                                }
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                i10 = i11;
                                            }
                                        } catch (RemoteException e13) {
                                            e10 = e13;
                                            cursor2 = cursor3;
                                            String message2 = e10.getMessage();
                                            Log.w("DynamiteModule", "Failed to retrieve remote module version: " + message2);
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            return i10;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor2 = cursor3;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            throw th;
                                        }
                                    }
                                    Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                    if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                } else {
                                    i10 = cursor.getInt(0);
                                }
                            } else if (l10 == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                i10 = k10.H1(k3.b.G1(context), str, z9);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                i10 = k10.G1(k3.b.G1(context), str, z9);
                            }
                        } catch (RemoteException e14) {
                            e10 = e14;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return i10;
            }
        } catch (Throwable th4) {
            h3.c.a(context, th4);
            throw th4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x009f, code lost:
        r8.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00dc  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int f(Context context, String str, boolean z9, boolean z10) {
        Throwable th;
        Exception e10;
        ?? r02 = 0;
        try {
            try {
                boolean z11 = true;
                Cursor query = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z9 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) f6474n.get()).longValue())).build(), null, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            boolean z12 = false;
                            int i10 = query.getInt(0);
                            if (i10 > 0) {
                                synchronized (DynamiteModule.class) {
                                    f6469i = query.getString(2);
                                    int columnIndex = query.getColumnIndex("loaderVersion");
                                    if (columnIndex >= 0) {
                                        f6471k = query.getInt(columnIndex);
                                    }
                                    int columnIndex2 = query.getColumnIndex("disableStandaloneDynamiteLoader2");
                                    if (columnIndex2 >= 0) {
                                        if (query.getInt(columnIndex2) == 0) {
                                            z11 = false;
                                        }
                                        f6470j = z11;
                                        z12 = z11;
                                    }
                                }
                                if (i(query)) {
                                    query = null;
                                }
                            }
                            if (z10 && z12) {
                                throw new a("forcing fallback to container DynamiteLoader impl", null);
                            }
                            return i10;
                        }
                    } catch (Exception e11) {
                        e10 = e11;
                        if (e10 instanceof a) {
                            throw e10;
                        }
                        throw new a("V2 version check failed: " + e10.getMessage(), e10, null);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new a("Failed to connect to dynamite module ContentResolver.", null);
            } catch (Throwable th2) {
                th = th2;
                r02 = context;
                if (r02 != 0) {
                    r02.close();
                }
                throw th;
            }
        } catch (Exception e12) {
            e10 = e12;
        } catch (Throwable th3) {
            th = th3;
            if (r02 != 0) {
            }
            throw th;
        }
    }

    private static DynamiteModule g(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    private static void h(ClassLoader classLoader) {
        n nVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                nVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                nVar = queryLocalInterface instanceof n ? (n) queryLocalInterface : new n(iBinder);
            }
            f6478r = nVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            throw new a("Failed to instantiate dynamite loader", e10, null);
        }
    }

    private static boolean i(Cursor cursor) {
        k kVar = (k) f6473m.get();
        if (kVar == null || kVar.f6483a != null) {
            return false;
        }
        kVar.f6483a = cursor;
        return true;
    }

    private static boolean j(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f6472l)) {
            return true;
        }
        boolean z9 = false;
        if (f6472l == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (y2.e.f().h(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z9 = true;
            }
            Boolean valueOf = Boolean.valueOf(z9);
            f6472l = valueOf;
            z9 = valueOf.booleanValue();
            if (z9 && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f6470j = true;
            }
        }
        if (!z9) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z9;
    }

    private static m k(Context context) {
        m mVar;
        synchronized (DynamiteModule.class) {
            m mVar2 = f6477q;
            if (mVar2 != null) {
                return mVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    mVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    mVar = queryLocalInterface instanceof m ? (m) queryLocalInterface : new m(iBinder);
                }
                if (mVar != null) {
                    f6477q = mVar;
                    return mVar;
                }
            } catch (Exception e10) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e10.getMessage());
            }
            return null;
        }
    }

    public IBinder c(String str) {
        try {
            return (IBinder) this.f6479a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            throw new a("Failed to instantiate module class: ".concat(String.valueOf(str)), e10, null);
        }
    }
}
