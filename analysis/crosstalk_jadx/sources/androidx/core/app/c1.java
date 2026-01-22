package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import c.a;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class c1 {

    /* renamed from: d  reason: collision with root package name */
    private static String f3103d;

    /* renamed from: g  reason: collision with root package name */
    private static e f3106g;

    /* renamed from: a  reason: collision with root package name */
    private final Context f3107a;

    /* renamed from: b  reason: collision with root package name */
    private final NotificationManager f3108b;

    /* renamed from: c  reason: collision with root package name */
    private static final Object f3102c = new Object();

    /* renamed from: e  reason: collision with root package name */
    private static Set<String> f3104e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    private static final Object f3105f = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static boolean a(NotificationManager notificationManager) {
            boolean areNotificationsEnabled;
            areNotificationsEnabled = notificationManager.areNotificationsEnabled();
            return areNotificationsEnabled;
        }

        static int b(NotificationManager notificationManager) {
            int importance;
            importance = notificationManager.getImportance();
            return importance;
        }
    }

    /* loaded from: classes.dex */
    static class b {
        static void a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        static void b(NotificationManager notificationManager, NotificationChannelGroup notificationChannelGroup) {
            notificationManager.createNotificationChannelGroup(notificationChannelGroup);
        }

        static void c(NotificationManager notificationManager, List<NotificationChannelGroup> list) {
            notificationManager.createNotificationChannelGroups(list);
        }

        static void d(NotificationManager notificationManager, List<NotificationChannel> list) {
            notificationManager.createNotificationChannels(list);
        }

        static void e(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannel(str);
        }

        static void f(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannelGroup(str);
        }

        static String g(NotificationChannel notificationChannel) {
            return notificationChannel.getId();
        }

        static String h(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        static NotificationChannel i(NotificationManager notificationManager, String str) {
            NotificationChannel notificationChannel;
            notificationChannel = notificationManager.getNotificationChannel(str);
            return notificationChannel;
        }

        static List<NotificationChannelGroup> j(NotificationManager notificationManager) {
            List<NotificationChannelGroup> notificationChannelGroups;
            notificationChannelGroups = notificationManager.getNotificationChannelGroups();
            return notificationChannelGroups;
        }

        static List<NotificationChannel> k(NotificationManager notificationManager) {
            List<NotificationChannel> notificationChannels;
            notificationChannels = notificationManager.getNotificationChannels();
            return notificationChannels;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c implements f {

        /* renamed from: a  reason: collision with root package name */
        final String f3109a;

        /* renamed from: b  reason: collision with root package name */
        final int f3110b;

        /* renamed from: c  reason: collision with root package name */
        final String f3111c;

        /* renamed from: d  reason: collision with root package name */
        final Notification f3112d;

        c(String str, int i10, String str2, Notification notification) {
            this.f3109a = str;
            this.f3110b = i10;
            this.f3111c = str2;
            this.f3112d = notification;
        }

        @Override // androidx.core.app.c1.f
        public void a(c.a aVar) {
            aVar.z1(this.f3109a, this.f3110b, this.f3111c, this.f3112d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f3109a + ", id:" + this.f3110b + ", tag:" + this.f3111c + "]";
        }
    }

    /* loaded from: classes.dex */
    private static class d {

        /* renamed from: a  reason: collision with root package name */
        final ComponentName f3113a;

        /* renamed from: b  reason: collision with root package name */
        final IBinder f3114b;

        d(ComponentName componentName, IBinder iBinder) {
            this.f3113a = componentName;
            this.f3114b = iBinder;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class e implements Handler.Callback, ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        private final Context f3115a;

        /* renamed from: b  reason: collision with root package name */
        private final HandlerThread f3116b;

        /* renamed from: c  reason: collision with root package name */
        private final Handler f3117c;

        /* renamed from: d  reason: collision with root package name */
        private final Map<ComponentName, a> f3118d = new HashMap();

        /* renamed from: e  reason: collision with root package name */
        private Set<String> f3119e = new HashSet();

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            final ComponentName f3120a;

            /* renamed from: c  reason: collision with root package name */
            c.a f3122c;

            /* renamed from: b  reason: collision with root package name */
            boolean f3121b = false;

            /* renamed from: d  reason: collision with root package name */
            ArrayDeque<f> f3123d = new ArrayDeque<>();

            /* renamed from: e  reason: collision with root package name */
            int f3124e = 0;

            a(ComponentName componentName) {
                this.f3120a = componentName;
            }
        }

        e(Context context) {
            this.f3115a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f3116b = handlerThread;
            handlerThread.start();
            this.f3117c = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f3121b) {
                return true;
            }
            boolean bindService = this.f3115a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f3120a), this, 33);
            aVar.f3121b = bindService;
            if (bindService) {
                aVar.f3124e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f3120a);
                this.f3115a.unbindService(this);
            }
            return aVar.f3121b;
        }

        private void b(a aVar) {
            if (aVar.f3121b) {
                this.f3115a.unbindService(this);
                aVar.f3121b = false;
            }
            aVar.f3122c = null;
        }

        private void c(f fVar) {
            j();
            for (a aVar : this.f3118d.values()) {
                aVar.f3123d.add(fVar);
                g(aVar);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = this.f3118d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = this.f3118d.get(componentName);
            if (aVar != null) {
                aVar.f3122c = a.AbstractBinderC0078a.g(iBinder);
                aVar.f3124e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = this.f3118d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + aVar.f3120a + ", " + aVar.f3123d.size() + " queued tasks");
            }
            if (aVar.f3123d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.f3122c == null) {
                i(aVar);
                return;
            }
            while (true) {
                f peek = aVar.f3123d.peek();
                if (peek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + peek);
                    }
                    peek.a(aVar.f3122c);
                    aVar.f3123d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + aVar.f3120a);
                    }
                } catch (RemoteException e10) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f3120a, e10);
                }
            }
            if (aVar.f3123d.isEmpty()) {
                return;
            }
            i(aVar);
        }

        private void i(a aVar) {
            if (this.f3117c.hasMessages(3, aVar.f3120a)) {
                return;
            }
            int i10 = aVar.f3124e + 1;
            aVar.f3124e = i10;
            if (i10 <= 6) {
                int i11 = (1 << (i10 - 1)) * 1000;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i11 + " ms");
                }
                this.f3117c.sendMessageDelayed(this.f3117c.obtainMessage(3, aVar.f3120a), i11);
                return;
            }
            Log.w("NotifManCompat", "Giving up on delivering " + aVar.f3123d.size() + " tasks to " + aVar.f3120a + " after " + aVar.f3124e + " retries");
            aVar.f3123d.clear();
        }

        private void j() {
            Set<String> g10 = c1.g(this.f3115a);
            if (g10.equals(this.f3119e)) {
                return;
            }
            this.f3119e = g10;
            List<ResolveInfo> queryIntentServices = this.f3115a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : queryIntentServices) {
                if (g10.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f3118d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                    }
                    this.f3118d.put(componentName2, new a(componentName2));
                }
            }
            Iterator<Map.Entry<ComponentName, a>> it = this.f3118d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<ComponentName, a> next = it.next();
                if (!hashSet.contains(next.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + next.getKey());
                    }
                    b(next.getValue());
                    it.remove();
                }
            }
        }

        public void h(f fVar) {
            this.f3117c.obtainMessage(0, fVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                c((f) message.obj);
                return true;
            } else if (i10 == 1) {
                d dVar = (d) message.obj;
                e(dVar.f3113a, dVar.f3114b);
                return true;
            } else if (i10 == 2) {
                f((ComponentName) message.obj);
                return true;
            } else if (i10 != 3) {
                return false;
            } else {
                d((ComponentName) message.obj);
                return true;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f3117c.obtainMessage(1, new d(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f3117c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface f {
        void a(c.a aVar);
    }

    private c1(Context context) {
        this.f3107a = context;
        this.f3108b = (NotificationManager) context.getSystemService("notification");
    }

    public static c1 f(Context context) {
        return new c1(context);
    }

    public static Set<String> g(Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f3102c) {
            if (string != null) {
                if (!string.equals(f3103d)) {
                    String[] split = string.split(":", -1);
                    HashSet hashSet = new HashSet(split.length);
                    for (String str : split) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                        if (unflattenFromString != null) {
                            hashSet.add(unflattenFromString.getPackageName());
                        }
                    }
                    f3104e = hashSet;
                    f3103d = string;
                }
            }
            set = f3104e;
        }
        return set;
    }

    private void j(f fVar) {
        synchronized (f3105f) {
            if (f3106g == null) {
                f3106g = new e(this.f3107a.getApplicationContext());
            }
            f3106g.h(fVar);
        }
    }

    private static boolean k(Notification notification) {
        Bundle a10 = w.a(notification);
        return a10 != null && a10.getBoolean("android.support.useSideChannel");
    }

    public boolean a() {
        if (Build.VERSION.SDK_INT >= 24) {
            return a.a(this.f3108b);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f3107a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f3107a.getApplicationInfo();
        String packageName = this.f3107a.getApplicationContext().getPackageName();
        int i10 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            return ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i10), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public void b(int i10) {
        c(null, i10);
    }

    public void c(String str, int i10) {
        this.f3108b.cancel(str, i10);
    }

    public void d() {
        this.f3108b.cancelAll();
    }

    public void e(NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            b.a(this.f3108b, notificationChannel);
        }
    }

    public void h(int i10, Notification notification) {
        i(null, i10, notification);
    }

    public void i(String str, int i10, Notification notification) {
        if (!k(notification)) {
            this.f3108b.notify(str, i10, notification);
            return;
        }
        j(new c(this.f3107a.getPackageName(), i10, str, notification));
        this.f3108b.cancel(str, i10);
    }
}
