package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class BasePendingResult extends hjl {
    public static final /* synthetic */ int c = 0;
    public hjy b;
    private final Object d = new Object();
    private final CountDownLatch e = new CountDownLatch(1);
    private final ArrayList f = new ArrayList();
    private volatile boolean g;
    private boolean h;
    private hkm resultGuardian;

    static {
        new hkk();
    }

    @Deprecated
    BasePendingResult() {
        new AtomicReference();
        new hkl(Looper.getMainLooper());
        new WeakReference(null);
    }

    public static void A(hjy hjyVar) {
        if (hjyVar instanceof hjw) {
            try {
                ((hjw) hjyVar).a();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(String.valueOf(hjyVar))), e);
            }
        }
    }

    public final boolean B() {
        if (this.e.getCount() == 0) {
            return true;
        }
        return false;
    }

    protected abstract hjy C();

    @Deprecated
    public final void D() {
        synchronized (this.d) {
            if (!B()) {
                hjy C = C();
                synchronized (this.d) {
                    if (!this.h) {
                        if (!B()) {
                            grx.l(!B(), "Results have already been set");
                            grx.l(true, "Result has already been consumed");
                            this.b = C;
                            C.a();
                            this.e.countDown();
                            if (this.b instanceof hjw) {
                                this.resultGuardian = new hkm(this);
                            }
                            ArrayList arrayList = this.f;
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                ((hjv) arrayList.get(i)).a();
                            }
                            this.f.clear();
                        } else {
                            throw null;
                        }
                    } else {
                        A(C);
                    }
                }
                this.h = true;
            }
        }
    }
}
