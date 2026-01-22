package androidx.webkit.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class w0 {

    /* renamed from: c  reason: collision with root package name */
    private static final Set<w0> f5429c = new HashSet();

    /* renamed from: a  reason: collision with root package name */
    private final String f5430a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5431b;

    /* loaded from: classes.dex */
    public static class a extends w0 {
        /* JADX INFO: Access modifiers changed from: package-private */
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.w0
        public final boolean e() {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class b extends w0 {
        /* JADX INFO: Access modifiers changed from: package-private */
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.w0
        public final boolean e() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    w0(String str, String str2) {
        this.f5430a = str;
        this.f5431b = str2;
        f5429c.add(this);
    }

    private static Bundle a(Context context) {
        PackageInfo f10 = b2.s.f(context);
        if (f10 == null) {
            return null;
        }
        ComponentName componentName = new ComponentName(f10.packageName, "org.chromium.android_webview.services.StartupFeatureMetadataHolder");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            try {
                return i0.a(context.getPackageManager(), componentName, i0.b(640L)).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
        int i11 = RecognitionOptions.ITF;
        if (i10 >= 24) {
            i11 = 640;
        }
        try {
            return c(context, componentName, i11).metaData;
        } catch (PackageManager.NameNotFoundException unused2) {
            return null;
        }
    }

    private static ServiceInfo c(Context context, ComponentName componentName, int i10) {
        return context.getPackageManager().getServiceInfo(componentName, i10);
    }

    public static Set<w0> g() {
        return Collections.unmodifiableSet(f5429c);
    }

    public String b() {
        return this.f5430a;
    }

    public boolean d(Context context) {
        return e() || f(context);
    }

    public abstract boolean e();

    public boolean f(Context context) {
        Bundle a10 = a(context);
        if (a10 == null) {
            return false;
        }
        return a10.containsKey(this.f5431b);
    }
}
