package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import j$.util.concurrent.ConcurrentLinkedQueue;
import java.io.File;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: iyh  reason: default package */
/* loaded from: classes.dex */
public final class iyh {
    public static final String a = "iyh";
    private static final kzr d = new iyb(1);
    private static final kzr e = new iyb(0);
    private static final kzr f = new iyb(2);
    public final jju c;
    private final Context g;
    private final Executor h;
    private final iyi i;
    private final ConnectivityManager j;
    private final Map k = new HashMap();
    private final Map l = new HashMap();
    private final Queue m = new ConcurrentLinkedQueue();
    protected final List b = new ArrayList();
    private boolean n = false;
    private final BroadcastReceiver o = new iyc(this);

    public iyh(iyi iyiVar, Context context, Executor executor, jju jjuVar) {
        this.g = context;
        this.i = iyiVar;
        this.h = executor;
        this.c = jjuVar;
        this.j = (ConnectivityManager) context.getSystemService("connectivity");
    }

    public static String a(File file, String str) {
        String absolutePath = file.getAbsolutePath();
        return absolutePath + "/" + str;
    }

    public static void j(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (IllegalStateException | NullPointerException unused) {
            }
        }
    }

    private static boolean o(Context context, String str) {
        if (tx.b(context, str) == 0) {
            return true;
        }
        return false;
    }

    private static final void p(List list, kzr kzrVar) {
        lnr listIterator = ((lgq) list).listIterator();
        while (listIterator.hasNext()) {
            kzrVar.a((iye) listIterator.next());
        }
    }

    public final synchronized HttpURLConnection b(String str, String str2) {
        HttpURLConnection a2;
        if (this.i.d() && !o(this.g, "android.permission.INTERNET")) {
            throw new IllegalStateException("Missing INTERNET permission, can't start download");
        }
        hgz.am(!((iya) this.k.get(str)).f());
        a2 = this.i.a(str2);
        Object obj = this.c.b;
        if (obj != null) {
            a2.setRequestProperty("User-Agent", (String) obj);
        }
        this.l.put(str, a2);
        return a2;
    }

    protected final synchronized List c() {
        lgl lglVar;
        int i = lgq.d;
        lglVar = new lgl();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            iye iyeVar = (iye) ((WeakReference) it.next()).get();
            if (iyeVar == null) {
                it.remove();
            } else {
                lglVar.h(iyeVar);
            }
        }
        return lglVar.f();
    }

    public final synchronized void d(File file, String str) {
        Map map = this.k;
        String a2 = a(file, str);
        iya iyaVar = (iya) map.get(a2);
        if (iyaVar != null) {
            iyaVar.d();
        }
        j((HttpURLConnection) this.l.get(a2));
        if (iyaVar != null) {
            g();
        }
    }

    public final synchronized void e() {
        this.i.b();
        this.i.c();
    }

    public final void f(iya iyaVar) {
        List list;
        iyaVar.c();
        synchronized (this) {
            boolean isEmpty = this.m.isEmpty();
            this.m.add(iyaVar);
            if (isEmpty) {
                this.g.registerReceiver(this.o, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.n = true;
                g();
            }
            if (this.m.containsAll(this.k.values())) {
                list = c();
            } else {
                list = null;
            }
        }
        if (list != null) {
            p(list, d);
        }
    }

    public final synchronized void g() {
        this.m.size();
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            iya iyaVar = (iya) it.next();
            if (iyaVar.f() || k(iyaVar.a())) {
                it.remove();
                iyaVar.b();
                i(iyaVar);
            }
        }
        if (this.m.isEmpty() && this.n) {
            this.g.unregisterReceiver(this.o);
            this.n = false;
        }
    }

    public final synchronized void h(iye iyeVar) {
        this.b.add(new WeakReference(iyeVar));
    }

    public final void i(iya iyaVar) {
        p(c(), e);
        this.h.execute(new iyd(this, iyaVar));
    }

    public final synchronized boolean k(ixz ixzVar) {
        if (ixzVar == ixz.NONE) {
            return true;
        }
        if (o(this.g, "android.permission.ACCESS_NETWORK_STATE")) {
            NetworkInfo activeNetworkInfo = this.j.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                if (this.i.d() && !activeNetworkInfo.isConnected()) {
                    return false;
                }
                int ordinal = ixzVar.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        Log.e(a, "Unknown connectivity type checked: ".concat(String.valueOf(ixzVar.name())));
                        return true;
                    } else if (activeNetworkInfo.getType() == 0 || activeNetworkInfo.getType() == 4 || activeNetworkInfo.getType() == 6 || activeNetworkInfo.getType() == 7 || activeNetworkInfo.getType() == 1 || activeNetworkInfo.getType() == 9 || activeNetworkInfo.getType() == 16 || activeNetworkInfo.getType() == 17) {
                        return true;
                    } else {
                        return false;
                    }
                } else if (!this.j.isActiveNetworkMetered() || activeNetworkInfo.getType() == 1 || activeNetworkInfo.getType() == 9 || activeNetworkInfo.getType() == 17) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        throw new IllegalStateException("Attempting to determine connectivity without the ACCESS_NETWORK_STATE permission.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized boolean l(iya iyaVar) {
        File file = iyaVar.b;
        String str = iyaVar.c;
        Map map = this.k;
        String a2 = a(file, str);
        if (map.containsKey(a2)) {
            Log.i(a, "Request is already being executed for key: ".concat(a2));
            return false;
        }
        this.k.put(a2, iyaVar);
        i(iyaVar);
        return true;
    }

    public final void m(File file, String str, ixx ixxVar, ixw ixwVar, File file2) {
        List list;
        List list2;
        String a2 = a(file, str);
        synchronized (this) {
            this.k.remove(a2);
            this.l.remove(a2);
            list = null;
            if (this.k.isEmpty()) {
                list = c();
                list2 = null;
            } else if (this.m.containsAll(this.k.values())) {
                list2 = c();
            } else {
                list2 = null;
            }
        }
        if (ixwVar == null) {
            ixxVar.b(file2);
        } else {
            ixxVar.a(file2, ixwVar);
        }
        if (list != null) {
            p(list, f);
        } else if (list2 != null) {
            p(list2, d);
        }
    }

    public final synchronized void n(int i) {
        if (i != -1) {
            this.i.e(i);
        }
    }
}
