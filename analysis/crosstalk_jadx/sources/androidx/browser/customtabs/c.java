package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import b.a;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final b.b f1536a;

    /* renamed from: b  reason: collision with root package name */
    private final ComponentName f1537b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f1538c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends a.AbstractBinderC0072a {

        /* renamed from: f  reason: collision with root package name */
        private Handler f1539f = new Handler(Looper.getMainLooper());

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ androidx.browser.customtabs.b f1540g;

        /* renamed from: androidx.browser.customtabs.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0017a implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Bundle f1542e;

            RunnableC0017a(Bundle bundle) {
                this.f1542e = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1540g.onUnminimized(this.f1542e);
            }
        }

        /* loaded from: classes.dex */
        class b implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ int f1544e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ Bundle f1545f;

            b(int i10, Bundle bundle) {
                this.f1544e = i10;
                this.f1545f = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1540g.onNavigationEvent(this.f1544e, this.f1545f);
            }
        }

        /* renamed from: androidx.browser.customtabs.c$a$c  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0018c implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ String f1547e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ Bundle f1548f;

            RunnableC0018c(String str, Bundle bundle) {
                this.f1547e = str;
                this.f1548f = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1540g.extraCallback(this.f1547e, this.f1548f);
            }
        }

        /* loaded from: classes.dex */
        class d implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Bundle f1550e;

            d(Bundle bundle) {
                this.f1550e = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1540g.onMessageChannelReady(this.f1550e);
            }
        }

        /* loaded from: classes.dex */
        class e implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ String f1552e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ Bundle f1553f;

            e(String str, Bundle bundle) {
                this.f1552e = str;
                this.f1553f = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1540g.onPostMessage(this.f1552e, this.f1553f);
            }
        }

        /* loaded from: classes.dex */
        class f implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ int f1555e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ Uri f1556f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ boolean f1557g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ Bundle f1558h;

            f(int i10, Uri uri, boolean z9, Bundle bundle) {
                this.f1555e = i10;
                this.f1556f = uri;
                this.f1557g = z9;
                this.f1558h = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1540g.onRelationshipValidationResult(this.f1555e, this.f1556f, this.f1557g, this.f1558h);
            }
        }

        /* loaded from: classes.dex */
        class g implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ int f1560e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ int f1561f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ Bundle f1562g;

            g(int i10, int i11, Bundle bundle) {
                this.f1560e = i10;
                this.f1561f = i11;
                this.f1562g = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1540g.onActivityResized(this.f1560e, this.f1561f, this.f1562g);
            }
        }

        /* loaded from: classes.dex */
        class h implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Bundle f1564e;

            h(Bundle bundle) {
                this.f1564e = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1540g.onWarmupCompleted(this.f1564e);
            }
        }

        /* loaded from: classes.dex */
        class i implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ int f1566e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ int f1567f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ int f1568g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ int f1569h;

            /* renamed from: i  reason: collision with root package name */
            final /* synthetic */ int f1570i;

            /* renamed from: j  reason: collision with root package name */
            final /* synthetic */ Bundle f1571j;

            i(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
                this.f1566e = i10;
                this.f1567f = i11;
                this.f1568g = i12;
                this.f1569h = i13;
                this.f1570i = i14;
                this.f1571j = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1540g.onActivityLayout(this.f1566e, this.f1567f, this.f1568g, this.f1569h, this.f1570i, this.f1571j);
            }
        }

        /* loaded from: classes.dex */
        class j implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Bundle f1573e;

            j(Bundle bundle) {
                this.f1573e = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1540g.onMinimized(this.f1573e);
            }
        }

        a(androidx.browser.customtabs.b bVar) {
            this.f1540g = bVar;
        }

        @Override // b.a
        public void A1(int i10, Uri uri, boolean z9, Bundle bundle) {
            if (this.f1540g == null) {
                return;
            }
            this.f1539f.post(new f(i10, uri, z9, bundle));
        }

        @Override // b.a
        public void E0(int i10, int i11, Bundle bundle) {
            if (this.f1540g == null) {
                return;
            }
            this.f1539f.post(new g(i10, i11, bundle));
        }

        @Override // b.a
        public void H(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
            if (this.f1540g == null) {
                return;
            }
            this.f1539f.post(new i(i10, i11, i12, i13, i14, bundle));
        }

        @Override // b.a
        public void Q0(String str, Bundle bundle) {
            if (this.f1540g == null) {
                return;
            }
            this.f1539f.post(new RunnableC0018c(str, bundle));
        }

        @Override // b.a
        public void Y0(Bundle bundle) {
            if (this.f1540g == null) {
                return;
            }
            this.f1539f.post(new h(bundle));
        }

        @Override // b.a
        public Bundle Z(String str, Bundle bundle) {
            androidx.browser.customtabs.b bVar = this.f1540g;
            if (bVar == null) {
                return null;
            }
            return bVar.extraCallbackWithResult(str, bundle);
        }

        @Override // b.a
        public void e1(int i10, Bundle bundle) {
            if (this.f1540g == null) {
                return;
            }
            this.f1539f.post(new b(i10, bundle));
        }

        @Override // b.a
        public void t0(Bundle bundle) {
            if (this.f1540g == null) {
                return;
            }
            this.f1539f.post(new j(bundle));
        }

        @Override // b.a
        public void u1(String str, Bundle bundle) {
            if (this.f1540g == null) {
                return;
            }
            this.f1539f.post(new e(str, bundle));
        }

        @Override // b.a
        public void w0(Bundle bundle) {
            if (this.f1540g == null) {
                return;
            }
            this.f1539f.post(new RunnableC0017a(bundle));
        }

        @Override // b.a
        public void y1(Bundle bundle) {
            if (this.f1540g == null) {
                return;
            }
            this.f1539f.post(new d(bundle));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b.b bVar, ComponentName componentName, Context context) {
        this.f1536a = bVar;
        this.f1537b = componentName;
        this.f1538c = context;
    }

    public static boolean a(Context context, String str, f fVar) {
        fVar.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, fVar, 33);
    }

    private a.AbstractBinderC0072a b(b bVar) {
        return new a(bVar);
    }

    public static String c(Context context, List<String> list) {
        return d(context, list, false);
    }

    public static String d(Context context, List<String> list, boolean z9) {
        ResolveInfo resolveActivity;
        PackageManager packageManager = context.getPackageManager();
        ArrayList arrayList = list == null ? new ArrayList() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (!z9 && (resolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
            return null;
        }
        return null;
    }

    private j f(b bVar, PendingIntent pendingIntent) {
        boolean u02;
        a.AbstractBinderC0072a b10 = b(bVar);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                u02 = this.f1536a.X0(b10, bundle);
            } else {
                u02 = this.f1536a.u0(b10);
            }
            if (u02) {
                return new j(this.f1536a, b10, this.f1537b, pendingIntent);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    public j e(b bVar) {
        return f(bVar, null);
    }

    public boolean g(long j10) {
        try {
            return this.f1536a.s0(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
