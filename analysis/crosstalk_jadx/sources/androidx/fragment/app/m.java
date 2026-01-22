package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
/* loaded from: classes.dex */
public class m extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: h0  reason: collision with root package name */
    private Handler f4399h0;

    /* renamed from: q0  reason: collision with root package name */
    private boolean f4408q0;

    /* renamed from: s0  reason: collision with root package name */
    private Dialog f4410s0;

    /* renamed from: t0  reason: collision with root package name */
    private boolean f4411t0;

    /* renamed from: u0  reason: collision with root package name */
    private boolean f4412u0;

    /* renamed from: v0  reason: collision with root package name */
    private boolean f4413v0;

    /* renamed from: i0  reason: collision with root package name */
    private Runnable f4400i0 = new a();

    /* renamed from: j0  reason: collision with root package name */
    private DialogInterface.OnCancelListener f4401j0 = new b();

    /* renamed from: k0  reason: collision with root package name */
    private DialogInterface.OnDismissListener f4402k0 = new c();

    /* renamed from: l0  reason: collision with root package name */
    private int f4403l0 = 0;

    /* renamed from: m0  reason: collision with root package name */
    private int f4404m0 = 0;

    /* renamed from: n0  reason: collision with root package name */
    private boolean f4405n0 = true;

    /* renamed from: o0  reason: collision with root package name */
    private boolean f4406o0 = true;

    /* renamed from: p0  reason: collision with root package name */
    private int f4407p0 = -1;

    /* renamed from: r0  reason: collision with root package name */
    private androidx.lifecycle.s<androidx.lifecycle.l> f4409r0 = new d();

    /* renamed from: w0  reason: collision with root package name */
    private boolean f4414w0 = false;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            m.this.f4402k0.onDismiss(m.this.f4410s0);
        }
    }

    /* loaded from: classes.dex */
    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            if (m.this.f4410s0 != null) {
                m mVar = m.this;
                mVar.onCancel(mVar.f4410s0);
            }
        }
    }

    /* loaded from: classes.dex */
    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            if (m.this.f4410s0 != null) {
                m mVar = m.this;
                mVar.onDismiss(mVar.f4410s0);
            }
        }
    }

    /* loaded from: classes.dex */
    class d implements androidx.lifecycle.s<androidx.lifecycle.l> {
        d() {
        }

        @Override // androidx.lifecycle.s
        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: b */
        public void a(androidx.lifecycle.l lVar) {
            if (lVar == null || !m.this.f4406o0) {
                return;
            }
            View N1 = m.this.N1();
            if (N1.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (m.this.f4410s0 != null) {
                if (f0.J0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + m.this.f4410s0);
                }
                m.this.f4410s0.setContentView(N1);
            }
        }
    }

    /* loaded from: classes.dex */
    class e extends u {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ u f4419e;

        e(u uVar) {
            this.f4419e = uVar;
        }

        @Override // androidx.fragment.app.u
        public View c(int i10) {
            return this.f4419e.d() ? this.f4419e.c(i10) : m.this.k2(i10);
        }

        @Override // androidx.fragment.app.u
        public boolean d() {
            return this.f4419e.d() || m.this.l2();
        }
    }

    private void g2(boolean z9, boolean z10, boolean z11) {
        if (this.f4412u0) {
            return;
        }
        this.f4412u0 = true;
        this.f4413v0 = false;
        Dialog dialog = this.f4410s0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f4410s0.dismiss();
            if (!z10) {
                if (Looper.myLooper() == this.f4399h0.getLooper()) {
                    onDismiss(this.f4410s0);
                } else {
                    this.f4399h0.post(this.f4400i0);
                }
            }
        }
        this.f4411t0 = true;
        if (this.f4407p0 >= 0) {
            if (z11) {
                d0().e1(this.f4407p0, 1);
            } else {
                d0().c1(this.f4407p0, 1, z9);
            }
            this.f4407p0 = -1;
            return;
        }
        o0 o10 = d0().o();
        o10.o(true);
        o10.l(this);
        if (z11) {
            o10.h();
        } else if (z9) {
            o10.g();
        } else {
            o10.f();
        }
    }

    private void m2(Bundle bundle) {
        if (this.f4406o0 && !this.f4414w0) {
            try {
                this.f4408q0 = true;
                Dialog j22 = j2(bundle);
                this.f4410s0 = j22;
                if (this.f4406o0) {
                    p2(j22, this.f4403l0);
                    Context context = getContext();
                    if (context instanceof Activity) {
                        this.f4410s0.setOwnerActivity((Activity) context);
                    }
                    this.f4410s0.setCancelable(this.f4405n0);
                    this.f4410s0.setOnCancelListener(this.f4401j0);
                    this.f4410s0.setOnDismissListener(this.f4402k0);
                    this.f4414w0 = true;
                } else {
                    this.f4410s0 = null;
                }
            } finally {
                this.f4408q0 = false;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated
    public void F0(Bundle bundle) {
        super.F0(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.fragment.app.Fragment
    public u H() {
        return new e(super.H());
    }

    @Override // androidx.fragment.app.Fragment
    public void I0(Context context) {
        super.I0(context);
        s0().i(this.f4409r0);
        if (this.f4413v0) {
            return;
        }
        this.f4412u0 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void L0(Bundle bundle) {
        super.L0(bundle);
        this.f4399h0 = new Handler();
        this.f4406o0 = this.C == 0;
        if (bundle != null) {
            this.f4403l0 = bundle.getInt("android:style", 0);
            this.f4404m0 = bundle.getInt("android:theme", 0);
            this.f4405n0 = bundle.getBoolean("android:cancelable", true);
            this.f4406o0 = bundle.getBoolean("android:showsDialog", this.f4406o0);
            this.f4407p0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void S0() {
        super.S0();
        Dialog dialog = this.f4410s0;
        if (dialog != null) {
            this.f4411t0 = true;
            dialog.setOnDismissListener(null);
            this.f4410s0.dismiss();
            if (!this.f4412u0) {
                onDismiss(this.f4410s0);
            }
            this.f4410s0 = null;
            this.f4414w0 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void T0() {
        super.T0();
        if (!this.f4413v0 && !this.f4412u0) {
            this.f4412u0 = true;
        }
        s0().m(this.f4409r0);
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater U0(Bundle bundle) {
        StringBuilder sb;
        String str;
        LayoutInflater U0 = super.U0(bundle);
        if (this.f4406o0 && !this.f4408q0) {
            m2(bundle);
            if (f0.J0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f4410s0;
            return dialog != null ? U0.cloneInContext(dialog.getContext()) : U0;
        }
        if (f0.J0(2)) {
            String str2 = "getting layout inflater for DialogFragment " + this;
            if (this.f4406o0) {
                sb = new StringBuilder();
                str = "mCreatingDialog = true: ";
            } else {
                sb = new StringBuilder();
                str = "mShowsDialog = false: ";
            }
            sb.append(str);
            sb.append(str2);
            Log.d("FragmentManager", sb.toString());
        }
        return U0;
    }

    public void e2() {
        g2(false, false, false);
    }

    public void f2() {
        g2(true, false, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void h1(Bundle bundle) {
        super.h1(bundle);
        Dialog dialog = this.f4410s0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i10 = this.f4403l0;
        if (i10 != 0) {
            bundle.putInt("android:style", i10);
        }
        int i11 = this.f4404m0;
        if (i11 != 0) {
            bundle.putInt("android:theme", i11);
        }
        boolean z9 = this.f4405n0;
        if (!z9) {
            bundle.putBoolean("android:cancelable", z9);
        }
        boolean z10 = this.f4406o0;
        if (!z10) {
            bundle.putBoolean("android:showsDialog", z10);
        }
        int i12 = this.f4407p0;
        if (i12 != -1) {
            bundle.putInt("android:backStackId", i12);
        }
    }

    public Dialog h2() {
        return this.f4410s0;
    }

    @Override // androidx.fragment.app.Fragment
    public void i1() {
        super.i1();
        Dialog dialog = this.f4410s0;
        if (dialog != null) {
            this.f4411t0 = false;
            dialog.show();
            View decorView = this.f4410s0.getWindow().getDecorView();
            androidx.lifecycle.l0.a(decorView, this);
            androidx.lifecycle.m0.a(decorView, this);
            v1.e.a(decorView, this);
        }
    }

    public int i2() {
        return this.f4404m0;
    }

    @Override // androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        Dialog dialog = this.f4410s0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public Dialog j2(Bundle bundle) {
        if (f0.J0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new androidx.activity.p(M1(), i2());
    }

    View k2(int i10) {
        Dialog dialog = this.f4410s0;
        if (dialog != null) {
            return dialog.findViewById(i10);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void l1(Bundle bundle) {
        Bundle bundle2;
        super.l1(bundle);
        if (this.f4410s0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f4410s0.onRestoreInstanceState(bundle2);
    }

    boolean l2() {
        return this.f4414w0;
    }

    public final Dialog n2() {
        Dialog h22 = h2();
        if (h22 != null) {
            return h22;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void o2(boolean z9) {
        this.f4406o0 = z9;
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f4411t0) {
            return;
        }
        if (f0.J0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        g2(true, true, false);
    }

    public void p2(Dialog dialog, int i10) {
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void q2(f0 f0Var, String str) {
        this.f4412u0 = false;
        this.f4413v0 = true;
        o0 o10 = f0Var.o();
        o10.o(true);
        o10.d(this, str);
        o10.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.fragment.app.Fragment
    public void s1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.s1(layoutInflater, viewGroup, bundle);
        if (this.M != null || this.f4410s0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f4410s0.onRestoreInstanceState(bundle2);
    }
}
