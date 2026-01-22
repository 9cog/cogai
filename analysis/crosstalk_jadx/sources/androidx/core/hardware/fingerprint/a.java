package androidx.core.hardware.fingerprint;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
@Deprecated
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Context f3417a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.hardware.fingerprint.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0033a extends FingerprintManager.AuthenticationCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f3418a;

        C0033a(c cVar) {
            this.f3418a = cVar;
        }

        public void onAuthenticationError(int i10, CharSequence charSequence) {
            this.f3418a.a(i10, charSequence);
        }

        public void onAuthenticationFailed() {
            this.f3418a.b();
        }

        public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            this.f3418a.c(i10, charSequence);
        }

        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.f3418a.d(new d(a.g(b.b(authenticationResult))));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        static void a(Object obj, Object obj2, CancellationSignal cancellationSignal, int i10, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i10, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        static FingerprintManager.CryptoObject b(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        public static FingerprintManager c(Context context) {
            Object systemService;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 == 23) {
                systemService = context.getSystemService(FingerprintManager.class);
            } else if (i10 <= 23 || !context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return null;
            } else {
                systemService = context.getSystemService(FingerprintManager.class);
            }
            return (FingerprintManager) systemService;
        }

        static boolean d(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        static boolean e(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        public static e f(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new e(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new e(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new e(cryptoObject.getMac());
            }
            return null;
        }

        public static FingerprintManager.CryptoObject g(e eVar) {
            if (eVar == null) {
                return null;
            }
            if (eVar.a() != null) {
                return new FingerprintManager.CryptoObject(eVar.a());
            }
            if (eVar.c() != null) {
                return new FingerprintManager.CryptoObject(eVar.c());
            }
            if (eVar.b() != null) {
                return new FingerprintManager.CryptoObject(eVar.b());
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c {
        public abstract void a(int i10, CharSequence charSequence);

        public abstract void b();

        public abstract void c(int i10, CharSequence charSequence);

        public abstract void d(d dVar);
    }

    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final e f3419a;

        public d(e eVar) {
            this.f3419a = eVar;
        }

        public e a() {
            return this.f3419a;
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final Signature f3420a;

        /* renamed from: b  reason: collision with root package name */
        private final Cipher f3421b;

        /* renamed from: c  reason: collision with root package name */
        private final Mac f3422c;

        public e(Signature signature) {
            this.f3420a = signature;
            this.f3421b = null;
            this.f3422c = null;
        }

        public e(Cipher cipher) {
            this.f3421b = cipher;
            this.f3420a = null;
            this.f3422c = null;
        }

        public e(Mac mac) {
            this.f3422c = mac;
            this.f3421b = null;
            this.f3420a = null;
        }

        public Cipher a() {
            return this.f3421b;
        }

        public Mac b() {
            return this.f3422c;
        }

        public Signature c() {
            return this.f3420a;
        }
    }

    private a(Context context) {
        this.f3417a = context;
    }

    public static a c(Context context) {
        return new a(context);
    }

    private static FingerprintManager d(Context context) {
        return b.c(context);
    }

    static e g(FingerprintManager.CryptoObject cryptoObject) {
        return b.f(cryptoObject);
    }

    private static FingerprintManager.AuthenticationCallback h(c cVar) {
        return new C0033a(cVar);
    }

    private static FingerprintManager.CryptoObject i(e eVar) {
        return b.g(eVar);
    }

    public void a(e eVar, int i10, CancellationSignal cancellationSignal, c cVar, Handler handler) {
        FingerprintManager d10;
        if (Build.VERSION.SDK_INT < 23 || (d10 = d(this.f3417a)) == null) {
            return;
        }
        b.a(d10, i(eVar), cancellationSignal, i10, h(cVar), handler);
    }

    @Deprecated
    public void b(e eVar, int i10, androidx.core.os.e eVar2, c cVar, Handler handler) {
        a(eVar, i10, eVar2 != null ? (CancellationSignal) eVar2.b() : null, cVar, handler);
    }

    public boolean e() {
        FingerprintManager d10;
        return Build.VERSION.SDK_INT >= 23 && (d10 = d(this.f3417a)) != null && b.d(d10);
    }

    public boolean f() {
        FingerprintManager d10;
        return Build.VERSION.SDK_INT >= 23 && (d10 = d(this.f3417a)) != null && b.e(d10);
    }
}
