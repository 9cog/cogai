package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: hkw  reason: default package */
/* loaded from: classes.dex */
public final class hkw implements Handler.Callback {
    public static final Status a = new Status(4, "Sign-out occurred while this API call was in progress.");
    public static final Status b = new Status(4, "The user must be signed in to make this API call.");
    public static final Object c = new Object();
    private static hkw m;
    public final Context e;
    public final hiy f;
    public final hmg g;
    public final Handler k;
    public volatile boolean l;
    public long d = 10000;
    public final AtomicInteger h = new AtomicInteger(1);
    public final AtomicInteger i = new AtomicInteger(0);
    public final Map j = new ConcurrentHashMap(5, 0.75f, 1);
    private final Set n = new pv();

    private hkw(Context context, Looper looper, hiy hiyVar) {
        this.l = true;
        this.e = context;
        hng hngVar = new hng(looper, this);
        this.k = hngVar;
        this.f = hiyVar;
        this.g = new hmg((hiz) hiyVar);
        PackageManager packageManager = context.getPackageManager();
        if (hnb.b == null) {
            hnb.b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (hnb.b.booleanValue()) {
            this.l = false;
        }
        hngVar.sendMessage(hngVar.obtainMessage(6));
    }

    public static Status a(hki hkiVar, his hisVar) {
        Object obj = hkiVar.a.a;
        String valueOf = String.valueOf(hisVar);
        return new Status(17, "API: " + ((String) obj) + " is not available on this device. Connection failed with: " + valueOf, hisVar.d, hisVar);
    }

    public static hkw b(Context context) {
        hkw hkwVar;
        HandlerThread handlerThread;
        synchronized (c) {
            if (m == null) {
                synchronized (hmb.a) {
                    handlerThread = hmb.b;
                    if (handlerThread == null) {
                        hmb.b = new HandlerThread("GoogleApiHandler", 9);
                        hmb.b.start();
                        handlerThread = hmb.b;
                    }
                }
                m = new hkw(context.getApplicationContext(), handlerThread.getLooper(), hiy.a);
            }
            hkwVar = m;
        }
        return hkwVar;
    }

    private final hks e(hjr hjrVar) {
        Map map = this.j;
        hki hkiVar = hjrVar.d;
        hks hksVar = (hks) map.get(hkiVar);
        if (hksVar == null) {
            hksVar = new hks(this, hjrVar);
            this.j.put(hkiVar, hksVar);
        }
        if (hksVar.p()) {
            this.n.add(hkiVar);
        }
        hksVar.d();
        return hksVar;
    }

    public final void c(his hisVar, int i) {
        if (!d(hisVar, i)) {
            Handler handler = this.k;
            handler.sendMessage(handler.obtainMessage(5, i, 0, hisVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean d(his hisVar, int i) {
        PendingIntent e;
        Context context = this.e;
        if (hnd.M(context)) {
            return false;
        }
        hiy hiyVar = this.f;
        if (hisVar.a()) {
            e = hisVar.d;
        } else {
            e = hiyVar.e(context, hisVar.c, null);
        }
        if (e == null) {
            return false;
        }
        int i2 = hisVar.c;
        Intent intent = new Intent(context, GoogleApiActivity.class);
        intent.putExtra("pending_intent", e);
        intent.putExtra("failing_client_id", i);
        intent.putExtra("notify_manager", true);
        hiyVar.a(context, i2, PendingIntent.getActivity(context, 0, intent, 167772160));
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v39, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v62, types: [java.util.Map, java.lang.Object] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Status status;
        hiv[] b2;
        long j = 300000;
        hks hksVar = null;
        switch (message.what) {
            case 1:
                if (true == ((Boolean) message.obj).booleanValue()) {
                    j = 10000;
                }
                this.d = j;
                this.k.removeMessages(12);
                for (hki hkiVar : this.j.keySet()) {
                    Handler handler = this.k;
                    handler.sendMessageDelayed(handler.obtainMessage(12, hkiVar), this.d);
                }
                break;
            case 2:
                hie hieVar = (hie) message.obj;
                throw null;
            case 3:
                for (hks hksVar2 : this.j.values()) {
                    hksVar2.c();
                    hksVar2.d();
                }
                break;
            case 4:
            case 8:
            case Barcode.BOARDING_PASS /* 13 */:
                hla hlaVar = (hla) message.obj;
                hks hksVar3 = (hks) this.j.get(((hjr) hlaVar.c).d);
                if (hksVar3 == null) {
                    hksVar3 = e((hjr) hlaVar.c);
                }
                if (hksVar3.p() && this.i.get() != hlaVar.a) {
                    ((hkh) hlaVar.b).d(a);
                    hksVar3.n();
                    break;
                } else {
                    hksVar3.e((hkh) hlaVar.b);
                    break;
                }
            case Barcode.PRODUCT /* 5 */:
                int i = message.arg1;
                his hisVar = (his) message.obj;
                Iterator it = this.j.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        hks hksVar4 = (hks) it.next();
                        if (hksVar4.e == i) {
                            hksVar = hksVar4;
                        }
                    }
                }
                if (hksVar != null) {
                    if (hisVar.c == 13) {
                        AtomicBoolean atomicBoolean = hjk.b;
                        hksVar.f(new Status(17, "Error resolution was canceled by the user, original error message: CANCELED: " + hisVar.e));
                        break;
                    } else {
                        hksVar.f(a(hksVar.c, hisVar));
                        break;
                    }
                } else {
                    Log.wtf("GoogleApiManager", a.ar(i, "Could not find API instance ", " while trying to fail enqueued calls."), new Exception());
                    break;
                }
            case Barcode.SMS /* 6 */:
                if (this.e.getApplicationContext() instanceof Application) {
                    Application application = (Application) this.e.getApplicationContext();
                    synchronized (hkj.a) {
                        hkj hkjVar = hkj.a;
                        if (!hkjVar.e) {
                            application.registerActivityLifecycleCallbacks(hkjVar);
                            application.registerComponentCallbacks(hkj.a);
                            hkj.a.e = true;
                        }
                    }
                    hkj hkjVar2 = hkj.a;
                    pac pacVar = new pac(this, null);
                    synchronized (hkjVar2) {
                        hkjVar2.d.add(pacVar);
                    }
                    hkj hkjVar3 = hkj.a;
                    if (!hkjVar3.c.get()) {
                        Boolean bool = hnc.a;
                        if (bool == null) {
                            bool = Boolean.valueOf(Process.isIsolated());
                            hnc.a = bool;
                        }
                        if (!bool.booleanValue()) {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (!hkjVar3.c.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                                hkjVar3.b.set(true);
                            }
                        }
                    }
                    if (!hkjVar3.b.get()) {
                        this.d = 300000L;
                        break;
                    }
                }
                break;
            case Barcode.TEXT /* 7 */:
                e((hjr) message.obj);
                break;
            case Barcode.WIFI /* 9 */:
                if (this.j.containsKey(message.obj)) {
                    hks hksVar5 = (hks) this.j.get(message.obj);
                    grx.k(hksVar5.h.k);
                    if (hksVar5.f) {
                        hksVar5.d();
                        break;
                    }
                }
                break;
            case Barcode.GEO /* 10 */:
                pu puVar = new pu((pv) this.n);
                while (puVar.hasNext()) {
                    hks hksVar6 = (hks) this.j.remove((hki) puVar.next());
                    if (hksVar6 != null) {
                        hksVar6.n();
                    }
                }
                this.n.clear();
                break;
            case Barcode.CALENDAR_EVENT /* 11 */:
                if (this.j.containsKey(message.obj)) {
                    hks hksVar7 = (hks) this.j.get(message.obj);
                    grx.k(hksVar7.h.k);
                    if (hksVar7.f) {
                        hksVar7.o();
                        hkw hkwVar = hksVar7.h;
                        if (hkwVar.f.b(hkwVar.e) == 18) {
                            status = new Status(21, "Connection timed out waiting for Google Play services update to complete.");
                        } else {
                            status = new Status(22, "API failed to connect while resuming due to an unknown error.");
                        }
                        hksVar7.f(status);
                        hksVar7.b.e("Timing out connection while resuming.");
                        break;
                    }
                }
                break;
            case Barcode.DRIVER_LICENSE /* 12 */:
                if (this.j.containsKey(message.obj)) {
                    hks hksVar8 = (hks) this.j.get(message.obj);
                    grx.k(hksVar8.h.k);
                    if (hksVar8.b.f() && hksVar8.d.isEmpty()) {
                        icq icqVar = hksVar8.i;
                        if (icqVar.b.isEmpty() && icqVar.a.isEmpty()) {
                            hksVar8.b.e("Timing out service connection.");
                            break;
                        } else {
                            hksVar8.m();
                            break;
                        }
                    }
                }
                break;
            case 14:
                hjl hjlVar = (hjl) message.obj;
                throw null;
            case 15:
                hkt hktVar = (hkt) message.obj;
                if (this.j.containsKey(hktVar.a)) {
                    hks hksVar9 = (hks) this.j.get(hktVar.a);
                    if (hksVar9.g.contains(hktVar) && !hksVar9.f) {
                        if (!hksVar9.b.f()) {
                            hksVar9.d();
                            break;
                        } else {
                            hksVar9.g();
                            break;
                        }
                    }
                }
                break;
            case 16:
                hkt hktVar2 = (hkt) message.obj;
                if (this.j.containsKey(hktVar2.a)) {
                    hks hksVar10 = (hks) this.j.get(hktVar2.a);
                    if (hksVar10.g.remove(hktVar2)) {
                        hksVar10.h.k.removeMessages(15, hktVar2);
                        hksVar10.h.k.removeMessages(16, hktVar2);
                        hiv hivVar = hktVar2.b;
                        ArrayList arrayList = new ArrayList(hksVar10.a.size());
                        for (hkh hkhVar : hksVar10.a) {
                            if ((hkhVar instanceof hkd) && (b2 = ((hkd) hkhVar).b(hksVar10)) != null) {
                                int i2 = 0;
                                while (true) {
                                    if (i2 > 0) {
                                        break;
                                    } else if (a.m(b2[i2], hivVar)) {
                                        if (i2 >= 0) {
                                            arrayList.add(hkhVar);
                                        }
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            hkh hkhVar2 = (hkh) arrayList.get(i3);
                            hksVar10.a.remove(hkhVar2);
                            hkhVar2.e(new hkc(hivVar));
                        }
                        break;
                    }
                }
                break;
            case 17:
            case 19:
                break;
            case 18:
                hky hkyVar = (hky) message.obj;
                long j2 = hkyVar.c;
                int i4 = hkyVar.b;
                hmn hmnVar = hkyVar.a;
                throw null;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + message.what);
                return false;
        }
        return true;
    }
}
