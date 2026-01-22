package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
/* loaded from: classes.dex */
public abstract class x<E> extends u {

    /* renamed from: e  reason: collision with root package name */
    private final Activity f4530e;

    /* renamed from: f  reason: collision with root package name */
    private final Context f4531f;

    /* renamed from: g  reason: collision with root package name */
    private final Handler f4532g;

    /* renamed from: h  reason: collision with root package name */
    private final int f4533h;

    /* renamed from: i  reason: collision with root package name */
    final f0 f4534i;

    x(Activity activity, Context context, Handler handler, int i10) {
        this.f4534i = new g0();
        this.f4530e = activity;
        this.f4531f = (Context) w0.h.l(context, "context == null");
        this.f4532g = (Handler) w0.h.l(handler, "handler == null");
        this.f4533h = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(s sVar) {
        this(sVar, sVar, new Handler(), 0);
    }

    @Override // androidx.fragment.app.u
    public View c(int i10) {
        return null;
    }

    @Override // androidx.fragment.app.u
    public boolean d() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Activity e() {
        return this.f4530e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context f() {
        return this.f4531f;
    }

    public Handler g() {
        return this.f4532g;
    }

    public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public abstract E i();

    public LayoutInflater j() {
        return LayoutInflater.from(this.f4531f);
    }

    public void k(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (i10 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        androidx.core.content.a.n(this.f4531f, intent, bundle);
    }

    @Deprecated
    public void l(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        if (i10 != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        androidx.core.app.b.z(this.f4530e, intentSender, i10, intent, i11, i12, i13, bundle);
    }

    public void m() {
    }
}
