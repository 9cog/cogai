package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import androidx.lifecycle.g0;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class e extends Fragment {

    /* renamed from: h0  reason: collision with root package name */
    Handler f1461h0 = new Handler(Looper.getMainLooper());

    /* renamed from: i0  reason: collision with root package name */
    androidx.biometric.k f1462i0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f1463e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ CharSequence f1464f;

        a(int i10, CharSequence charSequence) {
            this.f1463e = i10;
            this.f1464f = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f1462i0.m().a(this.f1463e, this.f1464f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f1462i0.m().c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements androidx.lifecycle.s<BiometricPrompt.b> {
        c() {
        }

        @Override // androidx.lifecycle.s
        /* renamed from: b */
        public void a(BiometricPrompt.b bVar) {
            if (bVar != null) {
                e.this.v2(bVar);
                e.this.f1462i0.M(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements androidx.lifecycle.s<androidx.biometric.d> {
        d() {
        }

        @Override // androidx.lifecycle.s
        /* renamed from: b */
        public void a(androidx.biometric.d dVar) {
            if (dVar != null) {
                e.this.s2(dVar.b(), dVar.c());
                e.this.f1462i0.J(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.biometric.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0015e implements androidx.lifecycle.s<CharSequence> {
        C0015e() {
        }

        @Override // androidx.lifecycle.s
        /* renamed from: b */
        public void a(CharSequence charSequence) {
            if (charSequence != null) {
                e.this.u2(charSequence);
                e.this.f1462i0.J(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements androidx.lifecycle.s<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.s
        /* renamed from: b */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                e.this.t2();
                e.this.f1462i0.K(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g implements androidx.lifecycle.s<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.s
        /* renamed from: b */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                if (e.this.o2()) {
                    e.this.x2();
                } else {
                    e.this.w2();
                }
                e.this.f1462i0.a0(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h implements androidx.lifecycle.s<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.s
        /* renamed from: b */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                e.this.e2(1);
                e.this.h2();
                e.this.f1462i0.U(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f1462i0.V(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f1474e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ CharSequence f1475f;

        j(int i10, CharSequence charSequence) {
            this.f1474e = i10;
            this.f1475f = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.y2(this.f1474e, this.f1475f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class k implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ BiometricPrompt.b f1477e;

        k(BiometricPrompt.b bVar) {
            this.f1477e = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f1462i0.m().d(this.f1477e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class l {
        static Intent a(KeyguardManager keyguardManager, CharSequence charSequence, CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class m {
        static void a(android.hardware.biometrics.BiometricPrompt biometricPrompt, BiometricPrompt.CryptoObject cryptoObject, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, authenticationCallback);
        }

        static void b(android.hardware.biometrics.BiometricPrompt biometricPrompt, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, authenticationCallback);
        }

        static android.hardware.biometrics.BiometricPrompt c(BiometricPrompt.Builder builder) {
            return builder.build();
        }

        static BiometricPrompt.Builder d(Context context) {
            return new BiometricPrompt.Builder(context);
        }

        static void e(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void f(BiometricPrompt.Builder builder, CharSequence charSequence, Executor executor, DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        static void g(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void h(BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class n {
        static void a(BiometricPrompt.Builder builder, boolean z9) {
            builder.setConfirmationRequired(z9);
        }

        static void b(BiometricPrompt.Builder builder, boolean z9) {
            builder.setDeviceCredentialAllowed(z9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class o {
        static void a(BiometricPrompt.Builder builder, int i10) {
            builder.setAllowedAuthenticators(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class p implements Executor {

        /* renamed from: e  reason: collision with root package name */
        private final Handler f1479e = new Handler(Looper.getMainLooper());

        p() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f1479e.post(runnable);
        }
    }

    /* loaded from: classes.dex */
    private static class q implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        private final WeakReference<e> f1480e;

        q(e eVar) {
            this.f1480e = new WeakReference<>(eVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1480e.get() != null) {
                this.f1480e.get().G2();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class r implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        private final WeakReference<androidx.biometric.k> f1481e;

        r(androidx.biometric.k kVar) {
            this.f1481e = new WeakReference<>(kVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1481e.get() != null) {
                this.f1481e.get().T(false);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class s implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        private final WeakReference<androidx.biometric.k> f1482e;

        s(androidx.biometric.k kVar) {
            this.f1482e = new WeakReference<>(kVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1482e.get() != null) {
                this.f1482e.get().Z(false);
            }
        }
    }

    private void A2() {
        if (this.f1462i0.z()) {
            this.f1462i0.n().execute(new b());
        } else {
            Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
        }
    }

    private void B2(BiometricPrompt.b bVar) {
        C2(bVar);
        h2();
    }

    private void C2(BiometricPrompt.b bVar) {
        if (!this.f1462i0.z()) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
            return;
        }
        this.f1462i0.N(false);
        this.f1462i0.n().execute(new k(bVar));
    }

    private void D2() {
        BiometricPrompt.Builder d10 = m.d(M1().getApplicationContext());
        CharSequence x9 = this.f1462i0.x();
        CharSequence w9 = this.f1462i0.w();
        CharSequence p10 = this.f1462i0.p();
        if (x9 != null) {
            m.h(d10, x9);
        }
        if (w9 != null) {
            m.g(d10, w9);
        }
        if (p10 != null) {
            m.e(d10, p10);
        }
        CharSequence v9 = this.f1462i0.v();
        if (!TextUtils.isEmpty(v9)) {
            m.f(d10, v9, this.f1462i0.n(), this.f1462i0.u());
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            n.a(d10, this.f1462i0.A());
        }
        int f10 = this.f1462i0.f();
        if (i10 >= 30) {
            o.a(d10, f10);
        } else if (i10 >= 29) {
            n.b(d10, androidx.biometric.c.c(f10));
        }
        c2(m.c(d10), getContext());
    }

    private void E2() {
        Context applicationContext = M1().getApplicationContext();
        androidx.core.hardware.fingerprint.a c10 = androidx.core.hardware.fingerprint.a.c(applicationContext);
        int f22 = f2(c10);
        if (f22 != 0) {
            y2(f22, androidx.biometric.p.a(applicationContext, f22));
        } else if (w0()) {
            this.f1462i0.V(true);
            if (!androidx.biometric.o.f(applicationContext, Build.MODEL)) {
                this.f1461h0.postDelayed(new i(), 500L);
                androidx.biometric.q.u2().q2(d0(), "androidx.biometric.FingerprintDialogFragment");
            }
            this.f1462i0.O(0);
            d2(c10, applicationContext);
        }
    }

    private void F2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = p0(a0.default_error_msg);
        }
        this.f1462i0.Y(2);
        this.f1462i0.W(charSequence);
    }

    private static int f2(androidx.core.hardware.fingerprint.a aVar) {
        if (aVar.f()) {
            return !aVar.e() ? 11 : 0;
        }
        return 12;
    }

    private void g2() {
        if (L() == null) {
            return;
        }
        androidx.biometric.k kVar = (androidx.biometric.k) new g0(L()).a(androidx.biometric.k.class);
        this.f1462i0 = kVar;
        kVar.j().h(this, new c());
        this.f1462i0.h().h(this, new d());
        this.f1462i0.i().h(this, new C0015e());
        this.f1462i0.y().h(this, new f());
        this.f1462i0.G().h(this, new g());
        this.f1462i0.D().h(this, new h());
    }

    private void i2() {
        this.f1462i0.d0(false);
        if (w0()) {
            f0 d02 = d0();
            androidx.biometric.q qVar = (androidx.biometric.q) d02.j0("androidx.biometric.FingerprintDialogFragment");
            if (qVar != null) {
                if (qVar.w0()) {
                    qVar.f2();
                } else {
                    d02.o().l(qVar).g();
                }
            }
        }
    }

    private int j2() {
        Context context = getContext();
        return (context == null || !androidx.biometric.o.f(context, Build.MODEL)) ? 2000 : 0;
    }

    private void k2(int i10) {
        if (i10 == -1) {
            B2(new BiometricPrompt.b(null, 1));
        } else {
            y2(10, p0(a0.generic_error_user_canceled));
        }
    }

    private boolean l2() {
        androidx.fragment.app.s L = L();
        return L != null && L.isChangingConfigurations();
    }

    private boolean m2() {
        androidx.fragment.app.s L = L();
        return (L == null || this.f1462i0.o() == null || !androidx.biometric.o.g(L, Build.MANUFACTURER, Build.MODEL)) ? false : true;
    }

    private boolean n2() {
        return Build.VERSION.SDK_INT == 28 && !t.a(getContext());
    }

    private boolean p2() {
        return Build.VERSION.SDK_INT < 28 || m2() || n2();
    }

    private void q2() {
        androidx.fragment.app.s L = L();
        if (L == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a10 = androidx.biometric.r.a(L);
        if (a10 == null) {
            y2(12, p0(a0.generic_error_no_keyguard));
            return;
        }
        CharSequence x9 = this.f1462i0.x();
        CharSequence w9 = this.f1462i0.w();
        CharSequence p10 = this.f1462i0.p();
        if (w9 == null) {
            w9 = p10;
        }
        Intent a11 = l.a(a10, x9, w9);
        if (a11 == null) {
            y2(14, p0(a0.generic_error_no_device_credential));
            return;
        }
        this.f1462i0.R(true);
        if (p2()) {
            i2();
        }
        a11.setFlags(134742016);
        startActivityForResult(a11, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e r2() {
        return new e();
    }

    private void z2(int i10, CharSequence charSequence) {
        if (this.f1462i0.B()) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!this.f1462i0.z()) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            this.f1462i0.N(false);
            this.f1462i0.n().execute(new a(i10, charSequence));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void G0(int i10, int i11, Intent intent) {
        super.G0(i10, i11, intent);
        if (i10 == 1) {
            this.f1462i0.R(false);
            k2(i11);
        }
    }

    void G2() {
        if (this.f1462i0.H()) {
            return;
        }
        if (getContext() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        this.f1462i0.d0(true);
        this.f1462i0.N(true);
        if (p2()) {
            E2();
        } else {
            D2();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void L0(Bundle bundle) {
        super.L0(bundle);
        g2();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b2(BiometricPrompt.d dVar, BiometricPrompt.c cVar) {
        androidx.biometric.k kVar;
        androidx.biometric.k kVar2;
        String str;
        androidx.fragment.app.s L = L();
        if (L == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        this.f1462i0.c0(dVar);
        int b10 = androidx.biometric.c.b(dVar, cVar);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 23 || i10 >= 30 || b10 != 15 || cVar != null) {
            kVar = this.f1462i0;
        } else {
            kVar = this.f1462i0;
            cVar = androidx.biometric.m.a();
        }
        kVar.S(cVar);
        if (o2()) {
            kVar2 = this.f1462i0;
            str = p0(a0.confirm_device_credential_password);
        } else {
            kVar2 = this.f1462i0;
            str = null;
        }
        kVar2.b0(str);
        if (o2() && androidx.biometric.i.g(L).a(255) != 0) {
            this.f1462i0.N(true);
            q2();
        } else if (this.f1462i0.C()) {
            this.f1461h0.postDelayed(new q(this), 600L);
        } else {
            G2();
        }
    }

    void c2(android.hardware.biometrics.BiometricPrompt biometricPrompt, Context context) {
        BiometricPrompt.CryptoObject d10 = androidx.biometric.m.d(this.f1462i0.o());
        CancellationSignal b10 = this.f1462i0.l().b();
        p pVar = new p();
        BiometricPrompt.AuthenticationCallback a10 = this.f1462i0.g().a();
        try {
            if (d10 == null) {
                m.b(biometricPrompt, b10, pVar, a10);
            } else {
                m.a(biometricPrompt, d10, b10, pVar, a10);
            }
        } catch (NullPointerException e10) {
            Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e10);
            y2(1, context != null ? context.getString(a0.default_error_msg) : "");
        }
    }

    void d2(androidx.core.hardware.fingerprint.a aVar, Context context) {
        try {
            aVar.b(androidx.biometric.m.e(this.f1462i0.o()), 0, this.f1462i0.l().c(), this.f1462i0.g().b(), null);
        } catch (NullPointerException e10) {
            Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e10);
            y2(1, androidx.biometric.p.a(context, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e2(int i10) {
        if (i10 == 3 || !this.f1462i0.F()) {
            if (p2()) {
                this.f1462i0.O(i10);
                if (i10 == 1) {
                    z2(10, androidx.biometric.p.a(getContext(), 10));
                }
            }
            this.f1462i0.l().a();
        }
    }

    void h2() {
        this.f1462i0.d0(false);
        i2();
        if (!this.f1462i0.B() && w0()) {
            d0().o().l(this).g();
        }
        Context context = getContext();
        if (context == null || !androidx.biometric.o.e(context, Build.MODEL)) {
            return;
        }
        this.f1462i0.T(true);
        this.f1461h0.postDelayed(new r(this.f1462i0), 600L);
    }

    @Override // androidx.fragment.app.Fragment
    public void i1() {
        super.i1();
        if (Build.VERSION.SDK_INT == 29 && androidx.biometric.c.c(this.f1462i0.f())) {
            this.f1462i0.Z(true);
            this.f1461h0.postDelayed(new s(this.f1462i0), 250L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        if (Build.VERSION.SDK_INT >= 29 || this.f1462i0.B() || l2()) {
            return;
        }
        e2(0);
    }

    boolean o2() {
        return Build.VERSION.SDK_INT <= 28 && androidx.biometric.c.c(this.f1462i0.f());
    }

    void s2(int i10, CharSequence charSequence) {
        if (!androidx.biometric.p.b(i10)) {
            i10 = 8;
        }
        Context context = getContext();
        if (Build.VERSION.SDK_INT < 29 && androidx.biometric.p.c(i10) && context != null && androidx.biometric.r.b(context) && androidx.biometric.c.c(this.f1462i0.f())) {
            q2();
        } else if (!p2()) {
            if (charSequence == null) {
                charSequence = p0(a0.default_error_msg) + " " + i10;
            }
            y2(i10, charSequence);
        } else {
            if (charSequence == null) {
                charSequence = androidx.biometric.p.a(getContext(), i10);
            }
            if (i10 == 5) {
                int k10 = this.f1462i0.k();
                if (k10 == 0 || k10 == 3) {
                    z2(i10, charSequence);
                }
                h2();
                return;
            }
            if (this.f1462i0.E()) {
                y2(i10, charSequence);
            } else {
                F2(charSequence);
                this.f1461h0.postDelayed(new j(i10, charSequence), j2());
            }
            this.f1462i0.V(true);
        }
    }

    void t2() {
        if (p2()) {
            F2(p0(a0.fingerprint_not_recognized));
        }
        A2();
    }

    void u2(CharSequence charSequence) {
        if (p2()) {
            F2(charSequence);
        }
    }

    void v2(BiometricPrompt.b bVar) {
        B2(bVar);
    }

    void w2() {
        CharSequence v9 = this.f1462i0.v();
        if (v9 == null) {
            v9 = p0(a0.default_error_msg);
        }
        y2(13, v9);
        e2(2);
    }

    void x2() {
        q2();
    }

    void y2(int i10, CharSequence charSequence) {
        z2(i10, charSequence);
        h2();
    }
}
