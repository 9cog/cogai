package defpackage;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ts  reason: default package */
/* loaded from: classes.dex */
public final class ts implements Handler.Callback, ServiceConnection {
    public final Handler a;
    private final Context b;
    private final HandlerThread c;
    private final Map d = new HashMap();
    private Set e = new HashSet();

    public ts(Context context) {
        this.b = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        this.c = handlerThread;
        handlerThread.start();
        this.a = new Handler(handlerThread.getLooper(), this);
    }

    private final void a(tr trVar) {
        if (trVar.b) {
            this.b.unbindService(this);
            trVar.b = false;
        }
        trVar.c = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
        if (r6.b != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b(tr trVar) {
        if (!trVar.d.isEmpty()) {
            if (!trVar.b) {
                boolean bindService = this.b.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(trVar.a), this, 33);
                trVar.b = bindService;
                if (bindService) {
                    trVar.e = 0;
                } else {
                    ComponentName componentName = trVar.a;
                    Objects.toString(componentName);
                    Log.w("NotifManCompat", "Unable to bind to listener ".concat(String.valueOf(componentName)));
                    this.b.unbindService(this);
                }
            }
            if (trVar.c != null) {
                while (true) {
                    tq tqVar = (tq) trVar.d.peek();
                    if (tqVar != null) {
                        try {
                            bv bvVar = trVar.c;
                            Notification notification = tqVar.c;
                            bvVar.a(tqVar.a, tqVar.b, notification);
                            trVar.d.remove();
                        } catch (DeadObjectException unused) {
                        } catch (RemoteException e) {
                            ComponentName componentName2 = trVar.a;
                            Objects.toString(componentName2);
                            Log.w("NotifManCompat", "RemoteException communicating with ".concat(String.valueOf(componentName2)), e);
                        }
                    }
                    if (!trVar.d.isEmpty()) {
                        c(trVar);
                        return;
                    }
                    return;
                }
            }
            c(trVar);
        }
    }

    private final void c(tr trVar) {
        if (this.a.hasMessages(3, trVar.a)) {
            return;
        }
        int i = trVar.e;
        int i2 = i + 1;
        trVar.e = i2;
        if (i2 > 6) {
            Log.w("NotifManCompat", "Giving up on delivering " + trVar.d.size() + " tasks to " + trVar.a + " after " + trVar.e + " retries");
            trVar.d.clear();
            return;
        }
        this.a.sendMessageDelayed(this.a.obtainMessage(3, trVar.a), (1 << i) * 1000);
    }

    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object, android.os.IBinder] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Set set;
        bv btVar;
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return false;
                    }
                    tr trVar = (tr) this.d.get((ComponentName) message.obj);
                    if (trVar != null) {
                        b(trVar);
                    }
                    return true;
                }
                tr trVar2 = (tr) this.d.get((ComponentName) message.obj);
                if (trVar2 != null) {
                    a(trVar2);
                }
                return true;
            }
            csx csxVar = (csx) message.obj;
            Object obj = csxVar.b;
            ?? r10 = csxVar.a;
            tr trVar3 = (tr) this.d.get(obj);
            if (trVar3 != null) {
                int i2 = bu.a;
                if (r10 == 0) {
                    btVar = null;
                } else {
                    IInterface queryLocalInterface = r10.queryLocalInterface(bu.b);
                    if (queryLocalInterface != null && (queryLocalInterface instanceof bv)) {
                        btVar = (bv) queryLocalInterface;
                    } else {
                        btVar = new bt(r10);
                    }
                }
                trVar3.c = btVar;
                trVar3.e = 0;
                b(trVar3);
            }
            return true;
        }
        tq tqVar = (tq) message.obj;
        Context context = this.b;
        Object obj2 = tt.a;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (tt.a) {
            if (string != null) {
                if (!string.equals(tt.b)) {
                    String[] split = string.split(":", -1);
                    HashSet hashSet = new HashSet(split.length);
                    for (String str : split) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                        if (unflattenFromString != null) {
                            hashSet.add(unflattenFromString.getPackageName());
                        }
                    }
                    tt.c = hashSet;
                    tt.b = string;
                }
            }
            set = tt.c;
        }
        if (!set.equals(this.e)) {
            this.e = set;
            List<ResolveInfo> queryIntentServices = this.b.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet2 = new HashSet();
            for (ResolveInfo resolveInfo : queryIntentServices) {
                if (set.contains(resolveInfo.serviceInfo.packageName)) {
                    ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", a.al(componentName, "Permission present on component ", ", not adding listener record."));
                    } else {
                        hashSet2.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet2) {
                if (!this.d.containsKey(componentName2)) {
                    this.d.put(componentName2, new tr(componentName2));
                }
            }
            Iterator it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet2.contains(entry.getKey())) {
                    a((tr) entry.getValue());
                    it.remove();
                }
            }
        }
        for (tr trVar4 : this.d.values()) {
            trVar4.d.add(tqVar);
            b(trVar4);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.a.obtainMessage(1, new csx(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a.obtainMessage(2, componentName).sendToTarget();
    }
}
