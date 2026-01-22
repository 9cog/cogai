package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: PG */
/* renamed from: agp  reason: default package */
/* loaded from: classes.dex */
public abstract class agp {
    public volatile ajm a;
    public okh b;
    public oeo c;
    public Executor d;
    public Executor e;
    public agc f;
    public boolean g;
    public jbg j;
    public abo k;
    public final csx l = new csx();
    public final ThreadLocal h = new ThreadLocal();
    public final Map i = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract agc a();

    public final agc b() {
        agc agcVar = this.f;
        if (agcVar == null) {
            ogo.h("internalTracker");
            return null;
        }
        return agcVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public agu c() {
        throw new oca((char[]) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ajr d(afn afnVar) {
        ogo.e(afnVar, "config");
        throw new oca((char[]) null);
    }

    public final ajr e() {
        jbg jbgVar = this.j;
        if (jbgVar == null) {
            ogo.h("connectionManager");
            jbgVar = null;
        }
        ajr a = jbgVar.a();
        if (a != null) {
            return a;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    public final Object f(Callable callable) {
        p();
        try {
            Object call = callable.call();
            s();
            return call;
        } finally {
            q();
        }
    }

    public List g(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(obr.B(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(ogl.y((ohn) entry.getKey()), entry.getValue());
        }
        return w();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map h() {
        Set<Map.Entry> entrySet = i().entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(ogl.i(obr.B(obr.aC(entrySet)), 16));
        for (Map.Entry entry : entrySet) {
            List<Class> list = (List) entry.getValue();
            ohn A = ogl.A((Class) entry.getKey());
            ArrayList arrayList = new ArrayList(obr.aC(list));
            for (Class cls : list) {
                arrayList.add(ogl.A(cls));
            }
            ocb ocbVar = new ocb(A, arrayList);
            linkedHashMap.put(ocbVar.a, ocbVar.b);
        }
        return linkedHashMap;
    }

    protected Map i() {
        return odd.a;
    }

    public Set j() {
        Set<Class> k = k();
        ArrayList arrayList = new ArrayList(obr.aC(k));
        for (Class cls : k) {
            arrayList.add(ogl.A(cls));
        }
        return obr.ax(arrayList);
    }

    public Set k() {
        return ode.a;
    }

    public final oeo l() {
        okh okhVar = this.b;
        if (okhVar == null) {
            ogo.h("coroutineScope");
            okhVar = null;
        }
        return ((oqt) okhVar).a;
    }

    public final okh m() {
        okh okhVar = this.b;
        if (okhVar == null) {
            ogo.h("coroutineScope");
            return null;
        }
        return okhVar;
    }

    public final void n() {
        if (this.g || Looper.getMainLooper().getThread() != Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
    }

    public final void o() {
        if (t() && !u() && this.h.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public final void p() {
        n();
        n();
        ajm b = e().b();
        if (!b.i()) {
            ogo.v(oep.a, new agb(b(), null));
        }
        if (((ajx) b).d.isWriteAheadLoggingEnabled()) {
            b.e();
        } else {
            b.d();
        }
    }

    public final void q() {
        e().b().f();
        if (!u()) {
            agc b = b();
            b.b.f(b.e, b.f);
        }
    }

    public final void r(Runnable runnable) {
        p();
        try {
            runnable.run();
            s();
        } finally {
            q();
        }
    }

    public final void s() {
        e().b().h();
    }

    public final boolean t() {
        jbg jbgVar = this.j;
        if (jbgVar == null) {
            ogo.h("connectionManager");
            jbgVar = null;
        }
        if (jbgVar.a() != null) {
            return true;
        }
        return false;
    }

    public final boolean u() {
        return e().b().i();
    }

    public final boolean v() {
        jbg jbgVar = this.j;
        if (jbgVar == null) {
            ogo.h("connectionManager");
            jbgVar = null;
        }
        return jbgVar.b();
    }

    public List w() {
        return odc.a;
    }

    public final Object x(ofx ofxVar, oei oeiVar) {
        jbg jbgVar = this.j;
        if (jbgVar == null) {
            ogo.h("connectionManager");
            jbgVar = null;
        }
        return ofxVar.a((aid) ((aia) jbgVar.b).a.a(), oeiVar);
    }

    public final void y(bdx bdxVar) {
        agc b = b();
        aht ahtVar = b.b;
        aih l = bdxVar.l("PRAGMA query_only");
        try {
            l.m();
            if (!l.q()) {
                wp.x(bdxVar, "PRAGMA temp_store = MEMORY");
                wp.x(bdxVar, "PRAGMA recursive_triggers = 1");
                wp.x(bdxVar, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                agf agfVar = ahtVar.d;
                ReentrantLock reentrantLock = agfVar.a;
                reentrantLock.lock();
                try {
                    agfVar.d = true;
                } finally {
                    reentrantLock.unlock();
                }
            }
            synchronized (b.g) {
                ws wsVar = b.h;
            }
        } finally {
            l.j();
        }
    }
}
