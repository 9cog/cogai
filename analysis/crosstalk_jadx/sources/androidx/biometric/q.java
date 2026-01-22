package androidx.biometric;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.c;
import androidx.lifecycle.g0;
/* loaded from: classes.dex */
public class q extends androidx.fragment.app.m {
    private int A0;
    private int B0;
    private ImageView C0;
    TextView D0;

    /* renamed from: x0  reason: collision with root package name */
    final Handler f1518x0 = new Handler(Looper.getMainLooper());

    /* renamed from: y0  reason: collision with root package name */
    final Runnable f1519y0 = new a();

    /* renamed from: z0  reason: collision with root package name */
    k f1520z0;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q.this.v2();
        }
    }

    /* loaded from: classes.dex */
    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            q.this.f1520z0.a0(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements androidx.lifecycle.s<Integer> {
        c() {
        }

        @Override // androidx.lifecycle.s
        /* renamed from: b */
        public void a(Integer num) {
            q qVar = q.this;
            qVar.f1518x0.removeCallbacks(qVar.f1519y0);
            q.this.x2(num.intValue());
            q.this.y2(num.intValue());
            q qVar2 = q.this;
            qVar2.f1518x0.postDelayed(qVar2.f1519y0, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements androidx.lifecycle.s<CharSequence> {
        d() {
        }

        @Override // androidx.lifecycle.s
        /* renamed from: b */
        public void a(CharSequence charSequence) {
            q qVar = q.this;
            qVar.f1518x0.removeCallbacks(qVar.f1519y0);
            q.this.z2(charSequence);
            q qVar2 = q.this;
            qVar2.f1518x0.postDelayed(qVar2.f1519y0, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class e {
        static void a(Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    /* loaded from: classes.dex */
    private static class f {
        static int a() {
            return v.f1525a;
        }
    }

    private void r2() {
        androidx.fragment.app.s L = L();
        if (L == null) {
            return;
        }
        k kVar = (k) new g0(L).a(k.class);
        this.f1520z0 = kVar;
        kVar.s().h(this, new c());
        this.f1520z0.q().h(this, new d());
    }

    private Drawable s2(int i10, int i11) {
        int i12;
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            return null;
        }
        if (i10 != 0 || i11 != 1) {
            if (i10 == 1 && i11 == 2) {
                i12 = x.fingerprint_dialog_error;
                return androidx.core.content.a.d(context, i12);
            } else if ((i10 != 2 || i11 != 1) && (i10 != 1 || i11 != 3)) {
                return null;
            }
        }
        i12 = x.fingerprint_dialog_fp_icon;
        return androidx.core.content.a.d(context, i12);
    }

    private int t2(int i10) {
        Context context = getContext();
        androidx.fragment.app.s L = L();
        if (context == null || L == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        TypedArray obtainStyledAttributes = L.obtainStyledAttributes(typedValue.data, new int[]{i10});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        return color;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q u2() {
        return new q();
    }

    private boolean w2(int i10, int i11) {
        if (i10 == 0 && i11 == 1) {
            return false;
        }
        if (i10 == 1 && i11 == 2) {
            return true;
        }
        return i10 == 2 && i11 == 1;
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.Fragment
    public void L0(Bundle bundle) {
        int b10;
        super.L0(bundle);
        r2();
        if (Build.VERSION.SDK_INT >= 26) {
            b10 = t2(f.a());
        } else {
            Context context = getContext();
            b10 = context != null ? androidx.core.content.a.b(context, w.biometric_error_color) : 0;
        }
        this.A0 = b10;
        this.B0 = t2(16842808);
    }

    @Override // androidx.fragment.app.Fragment
    public void b1() {
        super.b1();
        this.f1518x0.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void g1() {
        super.g1();
        this.f1520z0.X(0);
        this.f1520z0.Y(1);
        this.f1520z0.W(p0(a0.fingerprint_dialog_touch_sensor));
    }

    @Override // androidx.fragment.app.m
    public Dialog j2(Bundle bundle) {
        c.a aVar = new c.a(M1());
        aVar.n(this.f1520z0.x());
        View inflate = LayoutInflater.from(aVar.b()).inflate(z.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(y.fingerprint_subtitle);
        if (textView != null) {
            CharSequence w9 = this.f1520z0.w();
            if (TextUtils.isEmpty(w9)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(w9);
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(y.fingerprint_description);
        if (textView2 != null) {
            CharSequence p10 = this.f1520z0.p();
            if (TextUtils.isEmpty(p10)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(p10);
            }
        }
        this.C0 = (ImageView) inflate.findViewById(y.fingerprint_icon);
        this.D0 = (TextView) inflate.findViewById(y.fingerprint_error);
        aVar.h(androidx.biometric.c.c(this.f1520z0.f()) ? p0(a0.confirm_device_credential_password) : this.f1520z0.v(), new b());
        aVar.o(inflate);
        androidx.appcompat.app.c a10 = aVar.a();
        a10.setCanceledOnTouchOutside(false);
        return a10;
    }

    @Override // androidx.fragment.app.m, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f1520z0.U(true);
    }

    void v2() {
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
            return;
        }
        this.f1520z0.Y(1);
        this.f1520z0.W(context.getString(a0.fingerprint_dialog_touch_sensor));
    }

    void x2(int i10) {
        int r9;
        Drawable s22;
        if (this.C0 == null || Build.VERSION.SDK_INT < 23 || (s22 = s2((r9 = this.f1520z0.r()), i10)) == null) {
            return;
        }
        this.C0.setImageDrawable(s22);
        if (w2(r9, i10)) {
            e.a(s22);
        }
        this.f1520z0.X(i10);
    }

    void y2(int i10) {
        TextView textView = this.D0;
        if (textView != null) {
            textView.setTextColor(i10 == 2 ? this.A0 : this.B0);
        }
    }

    void z2(CharSequence charSequence) {
        TextView textView = this.D0;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
