package androidx.biometric;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.a;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class k extends f0 {
    private androidx.lifecycle.r<CharSequence> A;

    /* renamed from: d  reason: collision with root package name */
    private Executor f1487d;

    /* renamed from: e  reason: collision with root package name */
    private BiometricPrompt.a f1488e;

    /* renamed from: f  reason: collision with root package name */
    private BiometricPrompt.d f1489f;

    /* renamed from: g  reason: collision with root package name */
    private BiometricPrompt.c f1490g;

    /* renamed from: h  reason: collision with root package name */
    private androidx.biometric.a f1491h;

    /* renamed from: i  reason: collision with root package name */
    private l f1492i;

    /* renamed from: j  reason: collision with root package name */
    private DialogInterface.OnClickListener f1493j;

    /* renamed from: k  reason: collision with root package name */
    private CharSequence f1494k;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1496m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f1497n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f1498o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f1499p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f1500q;

    /* renamed from: r  reason: collision with root package name */
    private androidx.lifecycle.r<BiometricPrompt.b> f1501r;

    /* renamed from: s  reason: collision with root package name */
    private androidx.lifecycle.r<androidx.biometric.d> f1502s;

    /* renamed from: t  reason: collision with root package name */
    private androidx.lifecycle.r<CharSequence> f1503t;

    /* renamed from: u  reason: collision with root package name */
    private androidx.lifecycle.r<Boolean> f1504u;

    /* renamed from: v  reason: collision with root package name */
    private androidx.lifecycle.r<Boolean> f1505v;

    /* renamed from: x  reason: collision with root package name */
    private androidx.lifecycle.r<Boolean> f1507x;

    /* renamed from: z  reason: collision with root package name */
    private androidx.lifecycle.r<Integer> f1509z;

    /* renamed from: l  reason: collision with root package name */
    private int f1495l = 0;

    /* renamed from: w  reason: collision with root package name */
    private boolean f1506w = true;

    /* renamed from: y  reason: collision with root package name */
    private int f1508y = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends BiometricPrompt.a {
        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b extends a.d {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<k> f1511a;

        b(k kVar) {
            this.f1511a = new WeakReference<>(kVar);
        }

        @Override // androidx.biometric.a.d
        void a(int i10, CharSequence charSequence) {
            if (this.f1511a.get() == null || this.f1511a.get().B() || !this.f1511a.get().z()) {
                return;
            }
            this.f1511a.get().J(new androidx.biometric.d(i10, charSequence));
        }

        @Override // androidx.biometric.a.d
        void b() {
            if (this.f1511a.get() == null || !this.f1511a.get().z()) {
                return;
            }
            this.f1511a.get().K(true);
        }

        @Override // androidx.biometric.a.d
        void c(CharSequence charSequence) {
            if (this.f1511a.get() != null) {
                this.f1511a.get().L(charSequence);
            }
        }

        @Override // androidx.biometric.a.d
        void d(BiometricPrompt.b bVar) {
            if (this.f1511a.get() == null || !this.f1511a.get().z()) {
                return;
            }
            if (bVar.a() == -1) {
                bVar = new BiometricPrompt.b(bVar.b(), this.f1511a.get().t());
            }
            this.f1511a.get().M(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c implements Executor {

        /* renamed from: e  reason: collision with root package name */
        private final Handler f1512e = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f1512e.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d implements DialogInterface.OnClickListener {

        /* renamed from: e  reason: collision with root package name */
        private final WeakReference<k> f1513e;

        d(k kVar) {
            this.f1513e = new WeakReference<>(kVar);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.f1513e.get() != null) {
                this.f1513e.get().a0(true);
            }
        }
    }

    private static <T> void e0(androidx.lifecycle.r<T> rVar, T t9) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            rVar.o(t9);
        } else {
            rVar.l(t9);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        BiometricPrompt.d dVar = this.f1489f;
        return dVar == null || dVar.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean B() {
        return this.f1498o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean C() {
        return this.f1499p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<Boolean> D() {
        if (this.f1507x == null) {
            this.f1507x = new androidx.lifecycle.r<>();
        }
        return this.f1507x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean E() {
        return this.f1506w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean F() {
        return this.f1500q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<Boolean> G() {
        if (this.f1505v == null) {
            this.f1505v = new androidx.lifecycle.r<>();
        }
        return this.f1505v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean H() {
        return this.f1496m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I() {
        this.f1488e = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J(androidx.biometric.d dVar) {
        if (this.f1502s == null) {
            this.f1502s = new androidx.lifecycle.r<>();
        }
        e0(this.f1502s, dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(boolean z9) {
        if (this.f1504u == null) {
            this.f1504u = new androidx.lifecycle.r<>();
        }
        e0(this.f1504u, Boolean.valueOf(z9));
    }

    void L(CharSequence charSequence) {
        if (this.f1503t == null) {
            this.f1503t = new androidx.lifecycle.r<>();
        }
        e0(this.f1503t, charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void M(BiometricPrompt.b bVar) {
        if (this.f1501r == null) {
            this.f1501r = new androidx.lifecycle.r<>();
        }
        e0(this.f1501r, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N(boolean z9) {
        this.f1497n = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void O(int i10) {
        this.f1495l = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void P(BiometricPrompt.a aVar) {
        this.f1488e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Q(Executor executor) {
        this.f1487d = executor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(boolean z9) {
        this.f1498o = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void S(BiometricPrompt.c cVar) {
        this.f1490g = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T(boolean z9) {
        this.f1499p = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U(boolean z9) {
        if (this.f1507x == null) {
            this.f1507x = new androidx.lifecycle.r<>();
        }
        e0(this.f1507x, Boolean.valueOf(z9));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V(boolean z9) {
        this.f1506w = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W(CharSequence charSequence) {
        if (this.A == null) {
            this.A = new androidx.lifecycle.r<>();
        }
        e0(this.A, charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X(int i10) {
        this.f1508y = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Y(int i10) {
        if (this.f1509z == null) {
            this.f1509z = new androidx.lifecycle.r<>();
        }
        e0(this.f1509z, Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Z(boolean z9) {
        this.f1500q = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a0(boolean z9) {
        if (this.f1505v == null) {
            this.f1505v = new androidx.lifecycle.r<>();
        }
        e0(this.f1505v, Boolean.valueOf(z9));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b0(CharSequence charSequence) {
        this.f1494k = charSequence;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c0(BiometricPrompt.d dVar) {
        this.f1489f = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d0(boolean z9) {
        this.f1496m = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        BiometricPrompt.d dVar = this.f1489f;
        if (dVar != null) {
            return androidx.biometric.c.b(dVar, this.f1490g);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.biometric.a g() {
        if (this.f1491h == null) {
            this.f1491h = new androidx.biometric.a(new b(this));
        }
        return this.f1491h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.lifecycle.r<androidx.biometric.d> h() {
        if (this.f1502s == null) {
            this.f1502s = new androidx.lifecycle.r<>();
        }
        return this.f1502s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<CharSequence> i() {
        if (this.f1503t == null) {
            this.f1503t = new androidx.lifecycle.r<>();
        }
        return this.f1503t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<BiometricPrompt.b> j() {
        if (this.f1501r == null) {
            this.f1501r = new androidx.lifecycle.r<>();
        }
        return this.f1501r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int k() {
        return this.f1495l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l l() {
        if (this.f1492i == null) {
            this.f1492i = new l();
        }
        return this.f1492i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BiometricPrompt.a m() {
        if (this.f1488e == null) {
            this.f1488e = new a();
        }
        return this.f1488e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Executor n() {
        Executor executor = this.f1487d;
        return executor != null ? executor : new c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BiometricPrompt.c o() {
        return this.f1490g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence p() {
        BiometricPrompt.d dVar = this.f1489f;
        if (dVar != null) {
            return dVar.b();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<CharSequence> q() {
        if (this.A == null) {
            this.A = new androidx.lifecycle.r<>();
        }
        return this.A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int r() {
        return this.f1508y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<Integer> s() {
        if (this.f1509z == null) {
            this.f1509z = new androidx.lifecycle.r<>();
        }
        return this.f1509z;
    }

    int t() {
        int f10 = f();
        return (!androidx.biometric.c.d(f10) || androidx.biometric.c.c(f10)) ? -1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface.OnClickListener u() {
        if (this.f1493j == null) {
            this.f1493j = new d(this);
        }
        return this.f1493j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence v() {
        CharSequence charSequence = this.f1494k;
        if (charSequence != null) {
            return charSequence;
        }
        BiometricPrompt.d dVar = this.f1489f;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence w() {
        BiometricPrompt.d dVar = this.f1489f;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence x() {
        BiometricPrompt.d dVar = this.f1489f;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<Boolean> y() {
        if (this.f1504u == null) {
            this.f1504u = new androidx.lifecycle.r<>();
        }
        return this.f1504u;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean z() {
        return this.f1497n;
    }
}
