package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import z2.h;
import z2.l;
@KeepName
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends z2.l> extends z2.h<R> {

    /* renamed from: o */
    static final ThreadLocal f6326o = new l0();

    /* renamed from: f */
    private z2.m f6332f;

    /* renamed from: h */
    private z2.l f6334h;

    /* renamed from: i */
    private Status f6335i;

    /* renamed from: j */
    private volatile boolean f6336j;

    /* renamed from: k */
    private boolean f6337k;

    /* renamed from: l */
    private boolean f6338l;

    /* renamed from: m */
    private b3.l f6339m;
    @KeepName
    private m0 resultGuardian;

    /* renamed from: a */
    private final Object f6327a = new Object();

    /* renamed from: d */
    private final CountDownLatch f6330d = new CountDownLatch(1);

    /* renamed from: e */
    private final ArrayList f6331e = new ArrayList();

    /* renamed from: g */
    private final AtomicReference f6333g = new AtomicReference();

    /* renamed from: n */
    private boolean f6340n = false;

    /* renamed from: b */
    protected final a f6328b = new a(Looper.getMainLooper());

    /* renamed from: c */
    protected final WeakReference f6329c = new WeakReference(null);

    /* loaded from: classes.dex */
    public static class a<R extends z2.l> extends m3.j {
        public a(Looper looper) {
            super(looper);
        }

        public final void a(z2.m mVar, z2.l lVar) {
            ThreadLocal threadLocal = BasePendingResult.f6326o;
            sendMessage(obtainMessage(1, new Pair((z2.m) b3.r.k(mVar), lVar)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 == 2) {
                    ((BasePendingResult) message.obj).b(Status.f6318m);
                    return;
                }
                Log.wtf("BasePendingResult", "Don't know how to handle message: " + i10, new Exception());
                return;
            }
            Pair pair = (Pair) message.obj;
            z2.m mVar = (z2.m) pair.first;
            z2.l lVar = (z2.l) pair.second;
            try {
                mVar.a(lVar);
            } catch (RuntimeException e10) {
                BasePendingResult.h(lVar);
                throw e10;
            }
        }
    }

    @Deprecated
    BasePendingResult() {
    }

    private final z2.l e() {
        z2.l lVar;
        synchronized (this.f6327a) {
            b3.r.o(!this.f6336j, "Result has already been consumed.");
            b3.r.o(c(), "Result is not ready.");
            lVar = this.f6334h;
            this.f6334h = null;
            this.f6332f = null;
            this.f6336j = true;
        }
        if (((c0) this.f6333g.getAndSet(null)) == null) {
            return (z2.l) b3.r.k(lVar);
        }
        throw null;
    }

    private final void f(z2.l lVar) {
        this.f6334h = lVar;
        this.f6335i = lVar.a();
        this.f6339m = null;
        this.f6330d.countDown();
        if (this.f6337k) {
            this.f6332f = null;
        } else {
            z2.m mVar = this.f6332f;
            if (mVar != null) {
                this.f6328b.removeMessages(2);
                this.f6328b.a(mVar, e());
            } else if (this.f6334h instanceof z2.i) {
                this.resultGuardian = new m0(this, null);
            }
        }
        ArrayList arrayList = this.f6331e;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((h.a) arrayList.get(i10)).a(this.f6335i);
        }
        this.f6331e.clear();
    }

    public static void h(z2.l lVar) {
        if (lVar instanceof z2.i) {
            try {
                ((z2.i) lVar).release();
            } catch (RuntimeException e10) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(lVar)), e10);
            }
        }
    }

    protected abstract R a(Status status);

    @Deprecated
    public final void b(Status status) {
        synchronized (this.f6327a) {
            if (!c()) {
                d(a(status));
                this.f6338l = true;
            }
        }
    }

    public final boolean c() {
        return this.f6330d.getCount() == 0;
    }

    public final void d(R r9) {
        synchronized (this.f6327a) {
            if (this.f6338l || this.f6337k) {
                h(r9);
                return;
            }
            c();
            b3.r.o(!c(), "Results have already been set");
            b3.r.o(!this.f6336j, "Result has already been consumed");
            f(r9);
        }
    }
}
