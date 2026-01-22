package androidx.biometric;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.f0;
import androidx.lifecycle.g;
import androidx.lifecycle.g0;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;
/* loaded from: classes.dex */
public class BiometricPrompt {

    /* renamed from: a  reason: collision with root package name */
    private f0 f1432a;

    /* loaded from: classes.dex */
    private static class ResetCallbackObserver implements androidx.lifecycle.k {

        /* renamed from: e  reason: collision with root package name */
        private final WeakReference<k> f1433e;

        @androidx.lifecycle.t(g.a.ON_DESTROY)
        public void resetCallback() {
            if (this.f1433e.get() != null) {
                this.f1433e.get().I();
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class a {
        public void a(int i10, CharSequence charSequence) {
        }

        public void c() {
        }

        public void d(b bVar) {
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final c f1434a;

        /* renamed from: b  reason: collision with root package name */
        private final int f1435b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(c cVar, int i10) {
            this.f1434a = cVar;
            this.f1435b = i10;
        }

        public int a() {
            return this.f1435b;
        }

        public c b() {
            return this.f1434a;
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final Signature f1436a;

        /* renamed from: b  reason: collision with root package name */
        private final Cipher f1437b;

        /* renamed from: c  reason: collision with root package name */
        private final Mac f1438c;

        /* renamed from: d  reason: collision with root package name */
        private final IdentityCredential f1439d;

        public c(IdentityCredential identityCredential) {
            this.f1436a = null;
            this.f1437b = null;
            this.f1438c = null;
            this.f1439d = identityCredential;
        }

        public c(Signature signature) {
            this.f1436a = signature;
            this.f1437b = null;
            this.f1438c = null;
            this.f1439d = null;
        }

        public c(Cipher cipher) {
            this.f1436a = null;
            this.f1437b = cipher;
            this.f1438c = null;
            this.f1439d = null;
        }

        public c(Mac mac) {
            this.f1436a = null;
            this.f1437b = null;
            this.f1438c = mac;
            this.f1439d = null;
        }

        public Cipher a() {
            return this.f1437b;
        }

        public IdentityCredential b() {
            return this.f1439d;
        }

        public Mac c() {
            return this.f1438c;
        }

        public Signature d() {
            return this.f1436a;
        }
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f1440a;

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f1441b;

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f1442c;

        /* renamed from: d  reason: collision with root package name */
        private final CharSequence f1443d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f1444e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f1445f;

        /* renamed from: g  reason: collision with root package name */
        private final int f1446g;

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private CharSequence f1447a = null;

            /* renamed from: b  reason: collision with root package name */
            private CharSequence f1448b = null;

            /* renamed from: c  reason: collision with root package name */
            private CharSequence f1449c = null;

            /* renamed from: d  reason: collision with root package name */
            private CharSequence f1450d = null;

            /* renamed from: e  reason: collision with root package name */
            private boolean f1451e = true;

            /* renamed from: f  reason: collision with root package name */
            private boolean f1452f = false;

            /* renamed from: g  reason: collision with root package name */
            private int f1453g = 0;

            public d a() {
                if (TextUtils.isEmpty(this.f1447a)) {
                    throw new IllegalArgumentException("Title must be set and non-empty.");
                }
                if (!androidx.biometric.c.e(this.f1453g)) {
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + androidx.biometric.c.a(this.f1453g));
                }
                int i10 = this.f1453g;
                boolean c10 = i10 != 0 ? androidx.biometric.c.c(i10) : this.f1452f;
                if (!TextUtils.isEmpty(this.f1450d) || c10) {
                    if (TextUtils.isEmpty(this.f1450d) || !c10) {
                        return new d(this.f1447a, this.f1448b, this.f1449c, this.f1450d, this.f1451e, this.f1452f, this.f1453g);
                    }
                    throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
                }
                throw new IllegalArgumentException("Negative text must be set and non-empty.");
            }

            public a b(int i10) {
                this.f1453g = i10;
                return this;
            }

            public a c(boolean z9) {
                this.f1451e = z9;
                return this;
            }

            public a d(CharSequence charSequence) {
                this.f1449c = charSequence;
                return this;
            }

            public a e(CharSequence charSequence) {
                this.f1450d = charSequence;
                return this;
            }

            public a f(CharSequence charSequence) {
                this.f1448b = charSequence;
                return this;
            }

            public a g(CharSequence charSequence) {
                this.f1447a = charSequence;
                return this;
            }
        }

        d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z9, boolean z10, int i10) {
            this.f1440a = charSequence;
            this.f1441b = charSequence2;
            this.f1442c = charSequence3;
            this.f1443d = charSequence4;
            this.f1444e = z9;
            this.f1445f = z10;
            this.f1446g = i10;
        }

        public int a() {
            return this.f1446g;
        }

        public CharSequence b() {
            return this.f1442c;
        }

        public CharSequence c() {
            CharSequence charSequence = this.f1443d;
            return charSequence != null ? charSequence : "";
        }

        public CharSequence d() {
            return this.f1441b;
        }

        public CharSequence e() {
            return this.f1440a;
        }

        public boolean f() {
            return this.f1444e;
        }

        @Deprecated
        public boolean g() {
            return this.f1445f;
        }
    }

    @SuppressLint({"LambdaLast"})
    public BiometricPrompt(androidx.fragment.app.s sVar, Executor executor, a aVar) {
        if (sVar == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        }
        if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        g(sVar.getSupportFragmentManager(), f(sVar), executor, aVar);
    }

    private void b(d dVar, c cVar) {
        f0 f0Var = this.f1432a;
        if (f0Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (f0Var.Q0()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            e(this.f1432a).b2(dVar, cVar);
        }
    }

    private static e d(f0 f0Var) {
        return (e) f0Var.j0("androidx.biometric.BiometricFragment");
    }

    private static e e(f0 f0Var) {
        e d10 = d(f0Var);
        if (d10 == null) {
            e r22 = e.r2();
            f0Var.o().d(r22, "androidx.biometric.BiometricFragment").g();
            f0Var.f0();
            return r22;
        }
        return d10;
    }

    private static k f(androidx.fragment.app.s sVar) {
        if (sVar != null) {
            return (k) new g0(sVar).a(k.class);
        }
        return null;
    }

    private void g(f0 f0Var, k kVar, Executor executor, a aVar) {
        this.f1432a = f0Var;
        if (kVar != null) {
            if (executor != null) {
                kVar.Q(executor);
            }
            kVar.P(aVar);
        }
    }

    public void a(d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        }
        b(dVar, null);
    }

    public void c() {
        f0 f0Var = this.f1432a;
        if (f0Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        e d10 = d(f0Var);
        if (d10 == null) {
            Log.e("BiometricPromptCompat", "Unable to cancel authentication. BiometricFragment not found.");
        } else {
            d10.e2(3);
        }
    }
}
