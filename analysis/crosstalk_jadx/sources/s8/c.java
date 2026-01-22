package s8;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Handler;
import android.os.Looper;
import f7.j;
import f7.k;
import io.flutter.view.FlutterCallbackInformation;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import me.carda.awesome_notifications.core.managers.LifeCycleManager;
import t6.a;
/* loaded from: classes.dex */
public class c extends u8.a implements k.c {

    /* renamed from: m  reason: collision with root package name */
    private static final BlockingQueue<Intent> f15425m = new LinkedBlockingDeque();

    /* renamed from: n  reason: collision with root package name */
    public static Context f15426n;

    /* renamed from: j  reason: collision with root package name */
    private k f15428j;

    /* renamed from: k  reason: collision with root package name */
    private io.flutter.embedding.engine.a f15429k;

    /* renamed from: i  reason: collision with root package name */
    private AtomicBoolean f15427i = null;

    /* renamed from: l  reason: collision with root package name */
    private final k.d f15430l = new C0212c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Handler f15431e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Long f15432f;

        /* renamed from: s8.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0211a implements Runnable {
            RunnableC0211a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String j10 = r6.a.e().c().j();
                AssetManager assets = c.f15426n.getApplicationContext().getAssets();
                e9.a.d("DartBackgroundExec", "Creating background FlutterEngine instance.");
                c.this.f15429k = new io.flutter.embedding.engine.a(c.f15426n.getApplicationContext());
                FlutterCallbackInformation lookupCallbackInformation = FlutterCallbackInformation.lookupCallbackInformation(a.this.f15432f.longValue());
                if (lookupCallbackInformation == null) {
                    b9.b.e().h("DartBackgroundExec", "MISSING_ARGUMENTS", "The flutter background reference for dart background action is invalid", "arguments.required.FlutterCallbackInformation");
                    return;
                }
                t6.a j11 = c.this.f15429k.j();
                c.this.n(j11);
                e9.a.d("DartBackgroundExec", "Executing background FlutterEngine instance.");
                j11.j(new a.b(assets, j10, lookupCallbackInformation));
            }
        }

        a(Handler handler, Long l10) {
            this.f15431e = handler;
            this.f15432f = l10;
        }

        @Override // java.lang.Runnable
        public void run() {
            e9.a.d("DartBackgroundExec", "Initializing Flutter global instance.");
            r6.a.e().c().r(c.f15426n.getApplicationContext());
            r6.a.e().c().i(c.f15426n.getApplicationContext(), null, this.f15431e, new RunnableC0211a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e9.a.d("DartBackgroundExec", "Shutting down background FlutterEngine instance.");
            if (c.this.f15429k != null) {
                c.this.f15429k.g();
                c.this.f15429k = null;
            }
            e9.a.d("DartBackgroundExec", "FlutterEngine instance terminated.");
        }
    }

    /* renamed from: s8.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0212c implements k.d {
        C0212c() {
        }

        @Override // f7.k.d
        public void error(String str, String str2, Object obj) {
            c.this.m();
        }

        @Override // f7.k.d
        public void notImplemented() {
            c.this.m();
        }

        @Override // f7.k.d
        public void success(Object obj) {
            c.this.m();
        }
    }

    private static void i(Intent intent) {
        f15425m.add(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        BlockingQueue<Intent> blockingQueue = f15425m;
        if (blockingQueue.isEmpty()) {
            if (t8.a.f15586h.booleanValue()) {
                e9.a.d("DartBackgroundExec", "All silent data fetched.");
            }
            j();
            return;
        }
        if (t8.a.f15586h.booleanValue()) {
            e9.a.d("DartBackgroundExec", "Remaining " + blockingQueue.size() + " silents to finish");
        }
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(f7.c cVar) {
        k kVar = new k(cVar, "awesome_notifications_reverse");
        this.f15428j = kVar;
        kVar.e(this);
    }

    @Override // u8.a
    public boolean a() {
        AtomicBoolean atomicBoolean = this.f15427i;
        return (atomicBoolean == null || atomicBoolean.get()) ? false : true;
    }

    @Override // u8.a
    public boolean b(Context context, Intent intent) {
        if (this.f15676e.longValue() == 0) {
            return false;
        }
        f15426n = context;
        i(intent);
        if (this.f15427i == null) {
            this.f15427i = new AtomicBoolean(true);
            o(this.f15676e);
        }
        return true;
    }

    public void j() {
        if (a()) {
            return;
        }
        this.f15427i.set(false);
        new Handler(Looper.getMainLooper()).post(new b());
    }

    public void k() {
        BlockingQueue<Intent> blockingQueue = f15425m;
        if (blockingQueue.isEmpty()) {
            j();
            return;
        }
        try {
            l(blockingQueue.take());
        } catch (Exception e10) {
            b9.b.e().g("DartBackgroundExec", "BACKGROUND_EXECUTION_EXCEPTION", "unexpectedError.background.silentExecution", e10);
        }
    }

    public void l(Intent intent) {
        if (this.f15429k == null) {
            e9.a.d("DartBackgroundExec", "A background message could not be handled since dart callback handler has not been registered.");
            return;
        }
        h9.a a10 = x8.d.n().a(f15426n, intent, LifeCycleManager.a());
        if (a10 == null) {
            e9.a.b("DartBackgroundExec", "Silent data model not found inside Intent content.");
            m();
            return;
        }
        Map<String, Object> P = a10.P();
        P.put("actionHandle", this.f15677f);
        this.f15428j.d("silentCallbackReference", P, this.f15430l);
    }

    public void o(Long l10) {
        if (this.f15429k != null) {
            e9.a.b("DartBackgroundExec", "Background isolate already started.");
            return;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new a(handler, l10));
    }

    @Override // f7.k.c
    public void onMethodCall(j jVar, k.d dVar) {
        try {
            if (jVar.f8863a.equals("pushNext")) {
                k();
                dVar.success(Boolean.TRUE);
            } else {
                dVar.notImplemented();
            }
        } catch (Exception unused) {
            b9.a c10 = b9.b.e().c("DartBackgroundExec", "UNKNOWN_EXCEPTION", "An unexpected exception was found in a silent background execution", "unexpectedError");
            dVar.error(c10.a(), c10.getMessage(), c10.b());
        }
    }
}
