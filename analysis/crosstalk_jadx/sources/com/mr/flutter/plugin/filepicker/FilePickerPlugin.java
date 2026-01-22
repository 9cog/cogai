package com.mr.flutter.plugin.filepicker;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.g;
import androidx.lifecycle.l;
import f7.d;
import f7.j;
import f7.k;
import java.util.ArrayList;
import java.util.HashMap;
import x6.a;
/* loaded from: classes.dex */
public class FilePickerPlugin implements k.c, x6.a, y6.a {

    /* renamed from: m  reason: collision with root package name */
    private static String f8231m = null;

    /* renamed from: n  reason: collision with root package name */
    private static boolean f8232n = false;

    /* renamed from: o  reason: collision with root package name */
    private static boolean f8233o = false;

    /* renamed from: p  reason: collision with root package name */
    private static int f8234p;

    /* renamed from: e  reason: collision with root package name */
    private y6.c f8235e;

    /* renamed from: f  reason: collision with root package name */
    private com.mr.flutter.plugin.filepicker.b f8236f;

    /* renamed from: g  reason: collision with root package name */
    private Application f8237g;

    /* renamed from: h  reason: collision with root package name */
    private a.b f8238h;

    /* renamed from: i  reason: collision with root package name */
    private g f8239i;

    /* renamed from: j  reason: collision with root package name */
    private LifeCycleObserver f8240j;

    /* renamed from: k  reason: collision with root package name */
    private Activity f8241k;

    /* renamed from: l  reason: collision with root package name */
    private k f8242l;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class LifeCycleObserver implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

        /* renamed from: e  reason: collision with root package name */
        private final Activity f8243e;

        LifeCycleObserver(Activity activity) {
            this.f8243e = activity;
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void b(l lVar) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f8243e != activity || activity.getApplicationContext() == null) {
                return;
            }
            ((Application) activity.getApplicationContext()).unregisterActivityLifecycleCallbacks(this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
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
        public void onDestroy(l lVar) {
            onActivityDestroyed(this.f8243e);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onPause(l lVar) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onResume(l lVar) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStart(l lVar) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStop(l lVar) {
            onActivityStopped(this.f8243e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements d.InterfaceC0126d {
        a() {
        }

        @Override // f7.d.InterfaceC0126d
        public void a(Object obj) {
            FilePickerPlugin.this.f8236f.p(null);
        }

        @Override // f7.d.InterfaceC0126d
        public void b(Object obj, d.b bVar) {
            FilePickerPlugin.this.f8236f.p(bVar);
        }
    }

    /* loaded from: classes.dex */
    private static class b implements k.d {

        /* renamed from: a  reason: collision with root package name */
        private final k.d f8246a;

        /* renamed from: b  reason: collision with root package name */
        private final Handler f8247b = new Handler(Looper.getMainLooper());

        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Object f8248e;

            a(Object obj) {
                this.f8248e = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f8246a.success(this.f8248e);
            }
        }

        /* renamed from: com.mr.flutter.plugin.filepicker.FilePickerPlugin$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0099b implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ String f8250e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ String f8251f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ Object f8252g;

            RunnableC0099b(String str, String str2, Object obj) {
                this.f8250e = str;
                this.f8251f = str2;
                this.f8252g = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f8246a.error(this.f8250e, this.f8251f, this.f8252g);
            }
        }

        /* loaded from: classes.dex */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f8246a.notImplemented();
            }
        }

        b(k.d dVar) {
            this.f8246a = dVar;
        }

        @Override // f7.k.d
        public void error(String str, String str2, Object obj) {
            this.f8247b.post(new RunnableC0099b(str, str2, obj));
        }

        @Override // f7.k.d
        public void notImplemented() {
            this.f8247b.post(new c());
        }

        @Override // f7.k.d
        public void success(Object obj) {
            this.f8247b.post(new a(obj));
        }
    }

    private static String b(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1349088399:
                if (str.equals("custom")) {
                    c10 = 0;
                    break;
                }
                break;
            case 96748:
                if (str.equals("any")) {
                    c10 = 1;
                    break;
                }
                break;
            case 99469:
                if (str.equals("dir")) {
                    c10 = 2;
                    break;
                }
                break;
            case 93166550:
                if (str.equals("audio")) {
                    c10 = 3;
                    break;
                }
                break;
            case 100313435:
                if (str.equals("image")) {
                    c10 = 4;
                    break;
                }
                break;
            case 103772132:
                if (str.equals("media")) {
                    c10 = 5;
                    break;
                }
                break;
            case 112202875:
                if (str.equals("video")) {
                    c10 = 6;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 1:
                return "*/*";
            case 2:
                return "dir";
            case 3:
                return "audio/*";
            case 4:
                return "image/*";
            case 5:
                return "image/*,video/*";
            case 6:
                return "video/*";
            default:
                return null;
        }
    }

    private void c(f7.c cVar, Application application, Activity activity, y6.c cVar2) {
        this.f8241k = activity;
        this.f8237g = application;
        this.f8236f = new com.mr.flutter.plugin.filepicker.b(activity);
        k kVar = new k(cVar, "miguelruivo.flutter.plugins.filepicker");
        this.f8242l = kVar;
        kVar.e(this);
        new d(cVar, "miguelruivo.flutter.plugins.filepickerevent").d(new a());
        this.f8240j = new LifeCycleObserver(activity);
        cVar2.a(this.f8236f);
        cVar2.e(this.f8236f);
        g a10 = b7.a.a(cVar2);
        this.f8239i = a10;
        a10.a(this.f8240j);
    }

    private void d() {
        this.f8235e.b(this.f8236f);
        this.f8235e.c(this.f8236f);
        this.f8235e = null;
        LifeCycleObserver lifeCycleObserver = this.f8240j;
        if (lifeCycleObserver != null) {
            this.f8239i.c(lifeCycleObserver);
            this.f8237g.unregisterActivityLifecycleCallbacks(this.f8240j);
        }
        this.f8239i = null;
        this.f8236f.p(null);
        this.f8236f = null;
        this.f8242l.e(null);
        this.f8242l = null;
        this.f8237g = null;
    }

    @Override // y6.a
    public void onAttachedToActivity(y6.c cVar) {
        this.f8235e = cVar;
        c(this.f8238h.b(), (Application) this.f8238h.a(), this.f8235e.getActivity(), this.f8235e);
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b bVar) {
        this.f8238h = bVar;
    }

    @Override // y6.a
    public void onDetachedFromActivity() {
        d();
    }

    @Override // y6.a
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b bVar) {
        this.f8238h = null;
    }

    @Override // f7.k.c
    public void onMethodCall(j jVar, k.d dVar) {
        String[] h10;
        String str;
        if (this.f8241k == null) {
            dVar.error("no_activity", "file picker plugin requires a foreground activity", null);
            return;
        }
        b bVar = new b(dVar);
        HashMap hashMap = (HashMap) jVar.f8864b;
        String str2 = jVar.f8863a;
        if (str2 != null && str2.equals("clear")) {
            bVar.success(Boolean.valueOf(c.a(this.f8241k.getApplicationContext())));
            return;
        }
        String str3 = jVar.f8863a;
        if (str3 != null && str3.equals("save")) {
            this.f8236f.o((String) hashMap.get("fileName"), b((String) hashMap.get("fileType")), (String) hashMap.get("initialDirectory"), c.h((ArrayList) hashMap.get("allowedExtensions")), (byte[]) hashMap.get("bytes"), bVar);
            return;
        }
        String b10 = b(jVar.f8863a);
        f8231m = b10;
        if (b10 == null) {
            bVar.notImplemented();
        } else if (b10 != "dir") {
            f8232n = ((Boolean) hashMap.get("allowMultipleSelection")).booleanValue();
            f8233o = ((Boolean) hashMap.get("withData")).booleanValue();
            f8234p = ((Integer) hashMap.get("compressionQuality")).intValue();
            h10 = c.h((ArrayList) hashMap.get("allowedExtensions"));
            str = jVar.f8863a;
            if (str == null && str.equals("custom") && (h10 == null || h10.length == 0)) {
                bVar.error("FilePicker", "Unsupported filter. Make sure that you are only using the extension without the dot, (ie., jpg instead of .jpg). This could also have happened because you are using an unsupported file extension.  If the problem persists, you may want to consider using FileType.any instead.", null);
                return;
            } else {
                this.f8236f.s(f8231m, f8232n, f8233o, h10, f8234p, bVar);
            }
        }
        h10 = null;
        str = jVar.f8863a;
        if (str == null) {
        }
        this.f8236f.s(f8231m, f8232n, f8233o, h10, f8234p, bVar);
    }

    @Override // y6.a
    public void onReattachedToActivityForConfigChanges(y6.c cVar) {
        onAttachedToActivity(cVar);
    }
}
