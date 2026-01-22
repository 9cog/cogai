package io.flutter.plugins.localauth;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.s;
import androidx.lifecycle.DefaultLifecycleObserver;
import io.flutter.plugins.localauth.f;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class AuthenticationHelper extends BiometricPrompt.a implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

    /* renamed from: e  reason: collision with root package name */
    private final androidx.lifecycle.g f10548e;

    /* renamed from: f  reason: collision with root package name */
    private final s f10549f;

    /* renamed from: g  reason: collision with root package name */
    private final a f10550g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f10551h;

    /* renamed from: i  reason: collision with root package name */
    private final f.e f10552i;

    /* renamed from: j  reason: collision with root package name */
    private final BiometricPrompt.d f10553j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f10554k;

    /* renamed from: n  reason: collision with root package name */
    private BiometricPrompt f10557n;

    /* renamed from: m  reason: collision with root package name */
    private boolean f10556m = false;

    /* renamed from: l  reason: collision with root package name */
    private final b f10555l = new b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        void a(f.d dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b implements Executor {

        /* renamed from: e  reason: collision with root package name */
        final Handler f10558e = new Handler(Looper.getMainLooper());

        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f10558e.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AuthenticationHelper(androidx.lifecycle.g gVar, s sVar, f.c cVar, f.e eVar, a aVar, boolean z9) {
        int i10;
        this.f10548e = gVar;
        this.f10549f = sVar;
        this.f10550g = aVar;
        this.f10552i = eVar;
        this.f10554k = cVar.d().booleanValue();
        this.f10551h = cVar.e().booleanValue();
        BiometricPrompt.d.a c10 = new BiometricPrompt.d.a().d(eVar.i()).g(eVar.j()).f(eVar.b()).c(cVar.c().booleanValue());
        if (z9) {
            i10 = 33023;
        } else {
            c10.e(eVar.d());
            i10 = 255;
        }
        c10.b(i10);
        this.f10553j = c10.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(BiometricPrompt biometricPrompt) {
        biometricPrompt.a(this.f10553j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(DialogInterface dialogInterface, int i10) {
        this.f10550g.a(f.d.FAILURE);
        n();
        this.f10549f.startActivity(new Intent("android.settings.SECURITY_SETTINGS"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(DialogInterface dialogInterface, int i10) {
        this.f10550g.a(f.d.FAILURE);
        n();
    }

    @SuppressLint({"InflateParams"})
    private void m(String str, String str2) {
        View inflate = LayoutInflater.from(this.f10549f).inflate(n.go_to_setting, (ViewGroup) null, false);
        ((TextView) inflate.findViewById(m.fingerprint_required)).setText(str);
        ((TextView) inflate.findViewById(m.go_to_setting_description)).setText(str2);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.f10549f, o.AlertDialogCustom);
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: io.flutter.plugins.localauth.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                AuthenticationHelper.this.k(dialogInterface, i10);
            }
        };
        new AlertDialog.Builder(contextThemeWrapper).setView(inflate).setPositiveButton(this.f10552i.g(), onClickListener).setNegativeButton(this.f10552i.d(), new DialogInterface.OnClickListener() { // from class: io.flutter.plugins.localauth.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                AuthenticationHelper.this.l(dialogInterface, i10);
            }
        }).setCancelable(false).show();
    }

    private void n() {
        androidx.lifecycle.g gVar = this.f10548e;
        if (gVar != null) {
            gVar.c(this);
        } else {
            this.f10549f.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x001a, code lost:
        if (r1 != 12) goto L17;
     */
    @Override // androidx.biometric.BiometricPrompt.a
    @SuppressLint({"SwitchIntDef"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(int i10, CharSequence charSequence) {
        a aVar;
        f.d dVar;
        String e10;
        String f10;
        if (i10 != 1) {
            if (i10 == 7) {
                aVar = this.f10550g;
                dVar = f.d.ERROR_LOCKED_OUT_TEMPORARILY;
            } else if (i10 == 9) {
                aVar = this.f10550g;
                dVar = f.d.ERROR_LOCKED_OUT_PERMANENTLY;
            } else if (i10 != 14) {
                if (i10 != 4) {
                    if (i10 != 5) {
                        if (i10 != 11) {
                        }
                    } else if (this.f10556m && this.f10554k) {
                        return;
                    }
                    aVar = this.f10550g;
                    dVar = f.d.FAILURE;
                }
                if (this.f10551h) {
                    e10 = this.f10552i.c();
                    f10 = this.f10552i.h();
                    m(e10, f10);
                    return;
                }
                aVar = this.f10550g;
                dVar = f.d.ERROR_NOT_ENROLLED;
            } else if (this.f10551h) {
                e10 = this.f10552i.e();
                f10 = this.f10552i.f();
                m(e10, f10);
                return;
            }
            aVar.a(dVar);
            n();
        }
        aVar = this.f10550g;
        dVar = f.d.ERROR_NOT_AVAILABLE;
        aVar.a(dVar);
        n();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void b(androidx.lifecycle.l lVar) {
    }

    @Override // androidx.biometric.BiometricPrompt.a
    public void c() {
    }

    @Override // androidx.biometric.BiometricPrompt.a
    public void d(BiometricPrompt.b bVar) {
        this.f10550g.a(f.d.SUCCESS);
        n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        androidx.lifecycle.g gVar = this.f10548e;
        if (gVar != null) {
            gVar.a(this);
        } else {
            this.f10549f.getApplication().registerActivityLifecycleCallbacks(this);
        }
        BiometricPrompt biometricPrompt = new BiometricPrompt(this.f10549f, this.f10555l, this);
        this.f10557n = biometricPrompt;
        biometricPrompt.a(this.f10553j);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (this.f10554k) {
            this.f10556m = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (this.f10554k) {
            this.f10556m = false;
            final BiometricPrompt biometricPrompt = new BiometricPrompt(this.f10549f, this.f10555l, this);
            this.f10555l.f10558e.post(new Runnable() { // from class: io.flutter.plugins.localauth.a
                @Override // java.lang.Runnable
                public final void run() {
                    AuthenticationHelper.this.j(biometricPrompt);
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(androidx.lifecycle.l lVar) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(androidx.lifecycle.l lVar) {
        onActivityPaused(null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(androidx.lifecycle.l lVar) {
        onActivityResumed(null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(androidx.lifecycle.l lVar) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(androidx.lifecycle.l lVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p() {
        BiometricPrompt biometricPrompt = this.f10557n;
        if (biometricPrompt != null) {
            biometricPrompt.c();
            this.f10557n = null;
        }
    }
}
