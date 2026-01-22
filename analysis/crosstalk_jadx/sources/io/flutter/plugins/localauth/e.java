package io.flutter.plugins.localauth;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.fragment.app.s;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.flutter.plugins.localauth.AuthenticationHelper;
import io.flutter.plugins.localauth.f;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import x6.a;
/* loaded from: classes.dex */
public class e implements x6.a, y6.a, f.g {

    /* renamed from: e  reason: collision with root package name */
    private Activity f10565e;

    /* renamed from: f  reason: collision with root package name */
    private AuthenticationHelper f10566f;

    /* renamed from: h  reason: collision with root package name */
    private androidx.lifecycle.g f10568h;

    /* renamed from: i  reason: collision with root package name */
    private androidx.biometric.i f10569i;

    /* renamed from: j  reason: collision with root package name */
    private KeyguardManager f10570j;

    /* renamed from: k  reason: collision with root package name */
    f.i<f.d> f10571k;

    /* renamed from: g  reason: collision with root package name */
    final AtomicBoolean f10567g = new AtomicBoolean(false);

    /* renamed from: l  reason: collision with root package name */
    private final f7.m f10572l = new a();

    /* loaded from: classes.dex */
    class a implements f7.m {
        a() {
        }

        @Override // f7.m
        public boolean onActivityResult(int i10, int i11, Intent intent) {
            e eVar;
            f.i<f.d> iVar;
            f.d dVar;
            if (i10 == 221) {
                if (i11 != -1 || (iVar = (eVar = e.this).f10571k) == null) {
                    eVar = e.this;
                    iVar = eVar.f10571k;
                    dVar = f.d.FAILURE;
                } else {
                    dVar = f.d.SUCCESS;
                }
                eVar.l(iVar, dVar);
                e.this.f10571k = null;
                return false;
            }
            return false;
        }
    }

    private boolean g() {
        androidx.biometric.i iVar = this.f10569i;
        return iVar != null && iVar.a(255) == 0;
    }

    private boolean j() {
        androidx.biometric.i iVar = this.f10569i;
        return (iVar == null || iVar.a(255) == 12) ? false : true;
    }

    private void o(Activity activity) {
        if (activity == null) {
            return;
        }
        this.f10565e = activity;
        Context baseContext = activity.getBaseContext();
        this.f10569i = androidx.biometric.i.g(activity);
        this.f10570j = (KeyguardManager) baseContext.getSystemService("keyguard");
    }

    private f.b p(f.a aVar) {
        return new f.b.a().b(aVar).a();
    }

    @Override // io.flutter.plugins.localauth.f.g
    public Boolean a() {
        return Boolean.valueOf(j());
    }

    @Override // io.flutter.plugins.localauth.f.g
    public Boolean b() {
        return Boolean.valueOf(k() || g());
    }

    @Override // io.flutter.plugins.localauth.f.g
    public List<f.b> c() {
        ArrayList arrayList = new ArrayList();
        if (this.f10569i.a(255) == 0) {
            arrayList.add(p(f.a.WEAK));
        }
        if (this.f10569i.a(15) == 0) {
            arrayList.add(p(f.a.STRONG));
        }
        return arrayList;
    }

    @Override // io.flutter.plugins.localauth.f.g
    public void d(f.c cVar, f.e eVar, f.i<f.d> iVar) {
        f.d dVar;
        if (this.f10567g.get()) {
            dVar = f.d.ERROR_ALREADY_IN_PROGRESS;
        } else {
            Activity activity = this.f10565e;
            if (activity == null || activity.isFinishing()) {
                dVar = f.d.ERROR_NO_ACTIVITY;
            } else if (!(this.f10565e instanceof s)) {
                dVar = f.d.ERROR_NOT_FRAGMENT_ACTIVITY;
            } else if (b().booleanValue()) {
                boolean z9 = true;
                this.f10567g.set(true);
                n(cVar, eVar, (cVar.b().booleanValue() || !h()) ? false : false, i(iVar));
                return;
            } else {
                dVar = f.d.ERROR_NOT_AVAILABLE;
            }
        }
        iVar.success(dVar);
    }

    @Override // io.flutter.plugins.localauth.f.g
    public Boolean e() {
        try {
            if (this.f10566f != null && this.f10567g.get()) {
                this.f10566f.p();
                this.f10566f = null;
            }
            this.f10567g.set(false);
            return Boolean.TRUE;
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public boolean h() {
        if (Build.VERSION.SDK_INT < 30) {
            return k();
        }
        androidx.biometric.i iVar = this.f10569i;
        return iVar != null && iVar.a(RecognitionOptions.TEZ_CODE) == 0;
    }

    public AuthenticationHelper.a i(final f.i<f.d> iVar) {
        return new AuthenticationHelper.a() { // from class: io.flutter.plugins.localauth.d
            @Override // io.flutter.plugins.localauth.AuthenticationHelper.a
            public final void a(f.d dVar) {
                e.this.l(iVar, dVar);
            }
        };
    }

    public boolean k() {
        boolean isDeviceSecure;
        KeyguardManager keyguardManager = this.f10570j;
        if (keyguardManager != null && Build.VERSION.SDK_INT >= 23) {
            isDeviceSecure = keyguardManager.isDeviceSecure();
            return isDeviceSecure;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public void l(f.i<f.d> iVar, f.d dVar) {
        if (this.f10567g.compareAndSet(true, false)) {
            iVar.success(dVar);
        }
    }

    public void n(f.c cVar, f.e eVar, boolean z9, AuthenticationHelper.a aVar) {
        AuthenticationHelper authenticationHelper = new AuthenticationHelper(this.f10568h, (s) this.f10565e, cVar, eVar, aVar, z9);
        this.f10566f = authenticationHelper;
        authenticationHelper.i();
    }

    @Override // y6.a
    public void onAttachedToActivity(y6.c cVar) {
        cVar.a(this.f10572l);
        o(cVar.getActivity());
        this.f10568h = b7.a.a(cVar);
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b bVar) {
        l.g(bVar.b(), this);
    }

    @Override // y6.a
    public void onDetachedFromActivity() {
        this.f10568h = null;
        this.f10565e = null;
    }

    @Override // y6.a
    public void onDetachedFromActivityForConfigChanges() {
        this.f10568h = null;
        this.f10565e = null;
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b bVar) {
        l.g(bVar.b(), null);
    }

    @Override // y6.a
    public void onReattachedToActivityForConfigChanges(y6.c cVar) {
        cVar.a(this.f10572l);
        o(cVar.getActivity());
        this.f10568h = b7.a.a(cVar);
    }
}
