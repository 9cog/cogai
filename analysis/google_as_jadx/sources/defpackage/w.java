package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
/* compiled from: PG */
/* renamed from: w  reason: default package */
/* loaded from: classes.dex */
public class w extends ac implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    private boolean an;
    private boolean ao;
    private boolean ap;
    public Dialog c;
    private Handler kf;
    private boolean km;
    private final Runnable kg = new r(this);
    private final DialogInterface.OnCancelListener kh = new s(this);
    public final DialogInterface.OnDismissListener a = new t(this);
    private int ki = 0;
    private int kj = 0;
    private boolean kk = true;
    public boolean b = true;
    private int kl = -1;
    private final abm am = new u(this);
    public boolean d = false;

    private final void aw(boolean z, boolean z2) {
        if (this.ao) {
            return;
        }
        this.ao = true;
        this.ap = false;
        Dialog dialog = this.c;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.c.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.kf.getLooper()) {
                    onDismiss(this.c);
                } else {
                    this.kf.post(this.kg);
                }
            }
        }
        this.an = true;
        if (this.kl >= 0) {
            bd F = F();
            int i = this.kl;
            if (i >= 0) {
                F.G(new bb(F, i), z);
                this.kl = -1;
                return;
            }
            throw new IllegalArgumentException(a.ak(i, "Bad id: "));
        }
        d dVar = new d(F());
        dVar.t();
        bd bdVar = this.A;
        if (bdVar != null && bdVar != dVar.a) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
        dVar.m(new bo(3, this));
        if (z) {
            dVar.j();
        } else {
            dVar.i();
        }
    }

    public Dialog a(Bundle bundle) {
        if (bd.V(3)) {
            toString();
        }
        return new nk(v(), this.kj);
    }

    @Override // defpackage.ac
    public final aj aW() {
        return new v(this, new y(this));
    }

    public final Dialog b() {
        Dialog dialog = this.c;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException(a.al(this, "DialogFragment ", " does not have a Dialog."));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041 A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:10:0x0015, B:12:0x0021, B:22:0x0039, B:24:0x0041, B:25:0x0048, B:18:0x002b, B:20:0x0031, B:21:0x0036, B:26:0x0060), top: B:42:0x0015 }] */
    @Override // defpackage.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LayoutInflater d(Bundle bundle) {
        Context u;
        LayoutInflater am = am();
        if (this.b && !this.km) {
            if (!this.d) {
                try {
                    this.km = true;
                    Dialog a = a(bundle);
                    this.c = a;
                    if (this.b) {
                        int i = this.ki;
                        if (i != 1 && i != 2) {
                            if (i == 3) {
                                Window window = a.getWindow();
                                if (window != null) {
                                    window.addFlags(24);
                                }
                            } else {
                                u = u();
                                if (u instanceof Activity) {
                                    this.c.setOwnerActivity((Activity) u);
                                }
                                this.c.setCancelable(this.kk);
                                this.c.setOnCancelListener(this.kh);
                                this.c.setOnDismissListener(this.a);
                                this.d = true;
                            }
                        }
                        a.requestWindowFeature(1);
                        u = u();
                        if (u instanceof Activity) {
                        }
                        this.c.setCancelable(this.kk);
                        this.c.setOnCancelListener(this.kh);
                        this.c.setOnDismissListener(this.a);
                        this.d = true;
                    } else {
                        this.c = null;
                    }
                } finally {
                    this.km = false;
                }
            }
            if (bd.V(2)) {
                toString();
            }
            Dialog dialog = this.c;
            if (dialog != null) {
                return am.cloneInContext(dialog.getContext());
            }
        } else if (bd.V(2)) {
            toString();
        }
        return am;
    }

    public final void dismissAllowingStateLoss() {
        aw(true, false);
    }

    public final void e() {
        aw(false, false);
    }

    @Override // defpackage.ac
    public void f(Context context) {
        super.f(context);
        abl ablVar = this.Z;
        abk.b("observeForever");
        abm abmVar = this.am;
        abh abhVar = new abh(ablVar, abmVar);
        abj abjVar = (abj) ablVar.c.f(abmVar, abhVar);
        if (!(abjVar instanceof abi)) {
            if (abjVar == null) {
                abhVar.d(true);
            }
            if (!this.ap) {
                this.ao = false;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    @Override // defpackage.ac
    public void g(Bundle bundle) {
        boolean z;
        super.g(bundle);
        this.kf = new Handler();
        if (this.F == 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (bundle != null) {
            this.ki = bundle.getInt("android:style", 0);
            this.kj = bundle.getInt("android:theme", 0);
            this.kk = bundle.getBoolean("android:cancelable", true);
            this.b = bundle.getBoolean("android:showsDialog", this.b);
            this.kl = bundle.getInt("android:backStackId", -1);
        }
    }

    public final Dialog getDialog() {
        return this.c;
    }

    public final boolean getShowsDialog() {
        return this.b;
    }

    @Override // defpackage.ac
    public final void h() {
        super.h();
        Dialog dialog = this.c;
        if (dialog != null) {
            this.an = true;
            dialog.setOnDismissListener(null);
            this.c.dismiss();
            if (!this.ao) {
                onDismiss(this.c);
            }
            this.c = null;
            this.d = false;
        }
    }

    @Override // defpackage.ac
    public final void i() {
        super.i();
        if (!this.ap && !this.ao) {
            this.ao = true;
        }
        this.Z.g(this.am);
    }

    @Override // defpackage.ac
    public void j(Bundle bundle) {
        Dialog dialog = this.c;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i = this.ki;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.kj;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        if (!this.kk) {
            bundle.putBoolean("android:cancelable", false);
        }
        if (!this.b) {
            bundle.putBoolean("android:showsDialog", false);
        }
        int i3 = this.kl;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // defpackage.ac
    public final void k() {
        super.k();
        Dialog dialog = this.c;
        if (dialog != null) {
            this.an = false;
            dialog.show();
            View decorView = this.c.getWindow().getDecorView();
            wo.d(decorView, this);
            wp.d(decorView, this);
            wp.f(decorView, this);
        }
    }

    @Override // defpackage.ac
    public final void l() {
        super.l();
        Dialog dialog = this.c;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // defpackage.ac
    public final void m(Bundle bundle) {
        Bundle bundle2;
        super.m(bundle);
        if (this.c != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.c.onRestoreInstanceState(bundle2);
        }
    }

    @Override // defpackage.ac
    public final void n(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.n(layoutInflater, viewGroup, bundle);
        if (this.P == null && this.c != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.c.onRestoreInstanceState(bundle2);
        }
    }

    public final void o(bd bdVar, String str) {
        this.ao = false;
        this.ap = true;
        d dVar = new d(bdVar);
        dVar.t();
        dVar.p(this, str);
        dVar.i();
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.an) {
            if (bd.V(3)) {
                toString();
            }
            aw(true, true);
        }
    }

    public final void p(bd bdVar, String str) {
        this.ao = false;
        this.ap = true;
        d dVar = new d(bdVar);
        dVar.t();
        dVar.p(this, str);
        dVar.c();
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
