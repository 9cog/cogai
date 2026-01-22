package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import java.io.FileDescriptor;
import java.io.PrintWriter;
/* loaded from: classes.dex */
public class LifecycleCallback {

    /* renamed from: e  reason: collision with root package name */
    protected final a3.f f6341e;

    /* JADX INFO: Access modifiers changed from: protected */
    public LifecycleCallback(a3.f fVar) {
        this.f6341e = fVar;
    }

    protected static a3.f c(a3.e eVar) {
        if (eVar.d()) {
            return a3.j0.d2(eVar.b());
        }
        if (eVar.c()) {
            return a3.h0.c(eVar.a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    public static a3.f d(Activity activity) {
        return c(new a3.e(activity));
    }

    @Keep
    private static a3.f getChimeraLifecycleFragmentImpl(a3.e eVar) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public Activity b() {
        Activity r9 = this.f6341e.r();
        b3.r.k(r9);
        return r9;
    }

    public void e(int i10, int i11, Intent intent) {
    }

    public void f(Bundle bundle) {
    }

    public void g() {
    }

    public void h() {
    }

    public void i(Bundle bundle) {
    }

    public void j() {
    }

    public void k() {
    }
}
