package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.HashMap;
@Deprecated
/* loaded from: classes.dex */
public abstract class p extends Service {

    /* renamed from: l  reason: collision with root package name */
    static final Object f3167l = new Object();

    /* renamed from: m  reason: collision with root package name */
    static final HashMap<ComponentName, h> f3168m = new HashMap<>();

    /* renamed from: e  reason: collision with root package name */
    b f3169e;

    /* renamed from: f  reason: collision with root package name */
    h f3170f;

    /* renamed from: g  reason: collision with root package name */
    a f3171g;

    /* renamed from: h  reason: collision with root package name */
    boolean f3172h = false;

    /* renamed from: i  reason: collision with root package name */
    boolean f3173i = false;

    /* renamed from: j  reason: collision with root package name */
    boolean f3174j = false;

    /* renamed from: k  reason: collision with root package name */
    final ArrayList<d> f3175k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class a extends AsyncTask<Void, Void, Void> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                e a10 = p.this.a();
                if (a10 == null) {
                    return null;
                }
                p.this.g(a10.getIntent());
                a10.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b */
        public void onCancelled(Void r12) {
            p.this.i();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: c */
        public void onPostExecute(Void r12) {
            p.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        IBinder a();

        e b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c extends h {

        /* renamed from: d  reason: collision with root package name */
        private final Context f3177d;

        /* renamed from: e  reason: collision with root package name */
        private final PowerManager.WakeLock f3178e;

        /* renamed from: f  reason: collision with root package name */
        private final PowerManager.WakeLock f3179f;

        /* renamed from: g  reason: collision with root package name */
        boolean f3180g;

        /* renamed from: h  reason: collision with root package name */
        boolean f3181h;

        c(Context context, ComponentName componentName) {
            super(componentName);
            this.f3177d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f3178e = newWakeLock;
            newWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock newWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f3179f = newWakeLock2;
            newWakeLock2.setReferenceCounted(false);
        }

        @Override // androidx.core.app.p.h
        void a(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.f3192a);
            if (this.f3177d.startService(intent2) != null) {
                synchronized (this) {
                    if (!this.f3180g) {
                        this.f3180g = true;
                        if (!this.f3181h) {
                            this.f3178e.acquire(60000L);
                        }
                    }
                }
            }
        }

        @Override // androidx.core.app.p.h
        public void c() {
            synchronized (this) {
                if (this.f3181h) {
                    if (this.f3180g) {
                        this.f3178e.acquire(60000L);
                    }
                    this.f3181h = false;
                    this.f3179f.release();
                }
            }
        }

        @Override // androidx.core.app.p.h
        public void d() {
            synchronized (this) {
                if (!this.f3181h) {
                    this.f3181h = true;
                    this.f3179f.acquire(600000L);
                    this.f3178e.release();
                }
            }
        }

        @Override // androidx.core.app.p.h
        public void e() {
            synchronized (this) {
                this.f3180g = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class d implements e {

        /* renamed from: a  reason: collision with root package name */
        final Intent f3182a;

        /* renamed from: b  reason: collision with root package name */
        final int f3183b;

        d(Intent intent, int i10) {
            this.f3182a = intent;
            this.f3183b = i10;
        }

        @Override // androidx.core.app.p.e
        public void a() {
            p.this.stopSelf(this.f3183b);
        }

        @Override // androidx.core.app.p.e
        public Intent getIntent() {
            return this.f3182a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface e {
        void a();

        Intent getIntent();
    }

    /* loaded from: classes.dex */
    static final class f extends JobServiceEngine implements b {

        /* renamed from: a  reason: collision with root package name */
        final p f3185a;

        /* renamed from: b  reason: collision with root package name */
        final Object f3186b;

        /* renamed from: c  reason: collision with root package name */
        JobParameters f3187c;

        /* loaded from: classes.dex */
        final class a implements e {

            /* renamed from: a  reason: collision with root package name */
            final JobWorkItem f3188a;

            a(JobWorkItem jobWorkItem) {
                this.f3188a = jobWorkItem;
            }

            @Override // androidx.core.app.p.e
            public void a() {
                synchronized (f.this.f3186b) {
                    JobParameters jobParameters = f.this.f3187c;
                    if (jobParameters != null) {
                        jobParameters.completeWork(this.f3188a);
                    }
                }
            }

            @Override // androidx.core.app.p.e
            public Intent getIntent() {
                return this.f3188a.getIntent();
            }
        }

        f(p pVar) {
            super(pVar);
            this.f3186b = new Object();
            this.f3185a = pVar;
        }

        @Override // androidx.core.app.p.b
        public IBinder a() {
            return getBinder();
        }

        @Override // androidx.core.app.p.b
        public e b() {
            JobWorkItem dequeueWork;
            synchronized (this.f3186b) {
                JobParameters jobParameters = this.f3187c;
                if (jobParameters == null) {
                    return null;
                }
                dequeueWork = jobParameters.dequeueWork();
                if (dequeueWork != null) {
                    dequeueWork.getIntent().setExtrasClassLoader(this.f3185a.getClassLoader());
                    return new a(dequeueWork);
                }
                return null;
            }
        }

        public boolean onStartJob(JobParameters jobParameters) {
            this.f3187c = jobParameters;
            this.f3185a.e(false);
            return true;
        }

        public boolean onStopJob(JobParameters jobParameters) {
            boolean b10 = this.f3185a.b();
            synchronized (this.f3186b) {
                this.f3187c = null;
            }
            return b10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class g extends h {

        /* renamed from: d  reason: collision with root package name */
        private final JobInfo f3190d;

        /* renamed from: e  reason: collision with root package name */
        private final JobScheduler f3191e;

        g(Context context, ComponentName componentName, int i10) {
            super(componentName);
            b(i10);
            this.f3190d = new JobInfo.Builder(i10, this.f3192a).setOverrideDeadline(0L).build();
            this.f3191e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // androidx.core.app.p.h
        void a(Intent intent) {
            this.f3191e.enqueue(this.f3190d, new JobWorkItem(intent));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class h {

        /* renamed from: a  reason: collision with root package name */
        final ComponentName f3192a;

        /* renamed from: b  reason: collision with root package name */
        boolean f3193b;

        /* renamed from: c  reason: collision with root package name */
        int f3194c;

        h(ComponentName componentName) {
            this.f3192a = componentName;
        }

        abstract void a(Intent intent);

        void b(int i10) {
            if (!this.f3193b) {
                this.f3193b = true;
                this.f3194c = i10;
            } else if (this.f3194c == i10) {
            } else {
                throw new IllegalArgumentException("Given job ID " + i10 + " is different than previous " + this.f3194c);
            }
        }

        public void c() {
        }

        public void d() {
        }

        public void e() {
        }
    }

    public p() {
        this.f3175k = Build.VERSION.SDK_INT >= 26 ? null : new ArrayList<>();
    }

    public static void c(Context context, ComponentName componentName, int i10, Intent intent) {
        if (intent == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (f3167l) {
            h f10 = f(context, componentName, true, i10);
            f10.b(i10);
            f10.a(intent);
        }
    }

    public static void d(Context context, Class<?> cls, int i10, Intent intent) {
        c(context, new ComponentName(context, cls), i10, intent);
    }

    static h f(Context context, ComponentName componentName, boolean z9, int i10) {
        h cVar;
        HashMap<ComponentName, h> hashMap = f3168m;
        h hVar = hashMap.get(componentName);
        if (hVar == null) {
            if (Build.VERSION.SDK_INT < 26) {
                cVar = new c(context, componentName);
            } else if (!z9) {
                throw new IllegalArgumentException("Can't be here without a job id");
            } else {
                cVar = new g(context, componentName, i10);
            }
            h hVar2 = cVar;
            hashMap.put(componentName, hVar2);
            return hVar2;
        }
        return hVar;
    }

    e a() {
        b bVar = this.f3169e;
        if (bVar != null) {
            return bVar.b();
        }
        synchronized (this.f3175k) {
            if (this.f3175k.size() > 0) {
                return this.f3175k.remove(0);
            }
            return null;
        }
    }

    boolean b() {
        a aVar = this.f3171g;
        if (aVar != null) {
            aVar.cancel(this.f3172h);
        }
        this.f3173i = true;
        return h();
    }

    void e(boolean z9) {
        if (this.f3171g == null) {
            this.f3171g = new a();
            h hVar = this.f3170f;
            if (hVar != null && z9) {
                hVar.d();
            }
            this.f3171g.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    protected abstract void g(Intent intent);

    public boolean h() {
        return true;
    }

    void i() {
        ArrayList<d> arrayList = this.f3175k;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f3171g = null;
                ArrayList<d> arrayList2 = this.f3175k;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    e(false);
                } else if (!this.f3174j) {
                    this.f3170f.c();
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        b bVar = this.f3169e;
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3169e = new f(this);
            this.f3170f = null;
            return;
        }
        this.f3169e = null;
        this.f3170f = f(this, new ComponentName(this, getClass()), false, 0);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<d> arrayList = this.f3175k;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f3174j = true;
                this.f3170f.c();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        if (this.f3175k != null) {
            this.f3170f.e();
            synchronized (this.f3175k) {
                ArrayList<d> arrayList = this.f3175k;
                if (intent == null) {
                    intent = new Intent();
                }
                arrayList.add(new d(intent, i11));
                e(true);
            }
            return 3;
        }
        return 2;
    }
}
