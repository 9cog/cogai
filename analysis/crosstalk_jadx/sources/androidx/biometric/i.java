package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private final d f1483a;

    /* renamed from: b  reason: collision with root package name */
    private final BiometricManager f1484b;

    /* renamed from: c  reason: collision with root package name */
    private final androidx.core.hardware.fingerprint.a f1485c;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {
        static int a(BiometricManager biometricManager) {
            return biometricManager.canAuthenticate();
        }

        static BiometricManager b(Context context) {
            Object systemService;
            systemService = context.getSystemService(BiometricManager.class);
            return (BiometricManager) systemService;
        }

        static Method c() {
            try {
                return BiometricManager.class.getMethod("canAuthenticate", BiometricPrompt.CryptoObject.class);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        static int a(BiometricManager biometricManager, int i10) {
            int canAuthenticate;
            canAuthenticate = biometricManager.canAuthenticate(i10);
            return canAuthenticate;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c implements d {

        /* renamed from: a  reason: collision with root package name */
        private final Context f1486a;

        c(Context context) {
            this.f1486a = context.getApplicationContext();
        }

        @Override // androidx.biometric.i.d
        public BiometricManager a() {
            return a.b(this.f1486a);
        }

        @Override // androidx.biometric.i.d
        public boolean b() {
            return r.a(this.f1486a) != null;
        }

        @Override // androidx.biometric.i.d
        public boolean c() {
            return t.a(this.f1486a);
        }

        @Override // androidx.biometric.i.d
        public boolean d() {
            return r.b(this.f1486a);
        }

        @Override // androidx.biometric.i.d
        public boolean e() {
            return o.a(this.f1486a, Build.MODEL);
        }

        @Override // androidx.biometric.i.d
        public androidx.core.hardware.fingerprint.a f() {
            return androidx.core.hardware.fingerprint.a.c(this.f1486a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface d {
        BiometricManager a();

        boolean b();

        boolean c();

        boolean d();

        boolean e();

        androidx.core.hardware.fingerprint.a f();
    }

    i(d dVar) {
        this.f1483a = dVar;
        int i10 = Build.VERSION.SDK_INT;
        this.f1484b = i10 >= 29 ? dVar.a() : null;
        this.f1485c = i10 <= 29 ? dVar.f() : null;
    }

    private int b(int i10) {
        if (androidx.biometric.c.e(i10)) {
            if (i10 != 0 && this.f1483a.b()) {
                if (androidx.biometric.c.c(i10)) {
                    return this.f1483a.d() ? 0 : 11;
                }
                int i11 = Build.VERSION.SDK_INT;
                if (i11 == 29) {
                    return androidx.biometric.c.f(i10) ? f() : e();
                } else if (i11 == 28) {
                    if (this.f1483a.c()) {
                        return d();
                    }
                    return 12;
                } else {
                    return c();
                }
            }
            return 12;
        }
        return -2;
    }

    private int c() {
        androidx.core.hardware.fingerprint.a aVar = this.f1485c;
        if (aVar == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        } else if (aVar.f()) {
            return !this.f1485c.e() ? 11 : 0;
        } else {
            return 12;
        }
    }

    private int d() {
        return !this.f1483a.d() ? c() : c() == 0 ? 0 : -1;
    }

    private int e() {
        BiometricPrompt.CryptoObject d10;
        Method c10 = a.c();
        if (c10 != null && (d10 = m.d(m.a())) != null) {
            try {
                Object invoke = c10.invoke(this.f1484b, d10);
                if (invoke instanceof Integer) {
                    return ((Integer) invoke).intValue();
                }
                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e10);
            }
        }
        int f10 = f();
        return (this.f1483a.e() || f10 != 0) ? f10 : d();
    }

    private int f() {
        BiometricManager biometricManager = this.f1484b;
        if (biometricManager == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        return a.a(biometricManager);
    }

    public static i g(Context context) {
        return new i(new c(context));
    }

    public int a(int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            BiometricManager biometricManager = this.f1484b;
            if (biometricManager == null) {
                Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                return 1;
            }
            return b.a(biometricManager, i10);
        }
        return b(i10);
    }
}
