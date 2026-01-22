package defpackage;

import android.content.Context;
import com.google.android.libraries.sense.im2intent.NativeIntentWrapper;
import java.util.ArrayDeque;
import java.util.concurrent.Future;
/* compiled from: PG */
/* renamed from: nvp  reason: default package */
/* loaded from: classes.dex */
public final class nvp {
    public final Object a;
    public boolean b;
    public Object c;

    public nvp() {
        this.a = new Object();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.Future, java.lang.Object] */
    public final Future a() {
        this.b = true;
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(Future future) {
        boolean z;
        synchronized (this.a) {
            z = this.b;
            if (!z) {
                this.c = future;
            }
        }
        if (z) {
            future.cancel(false);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Queue] */
    public final void c(hpe hpeVar) {
        synchronized (this.a) {
            if (this.c == null) {
                this.c = new ArrayDeque();
            }
            this.c.add(hpeVar);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Queue] */
    public final void d(hpd hpdVar) {
        hpe hpeVar;
        synchronized (this.a) {
            if (this.c != null && !this.b) {
                this.b = true;
                while (true) {
                    synchronized (this.a) {
                        hpeVar = (hpe) this.c.poll();
                        if (hpeVar == null) {
                            this.b = false;
                            return;
                        }
                    }
                    hpeVar.a(hpdVar);
                }
            }
        }
    }

    public final synchronized mhd e(mhc mhcVar) {
        int i;
        if (!this.b) {
            mns createBuilder = mhd.a.createBuilder();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mhd mhdVar = (mhd) createBuilder.b;
            mhdVar.b |= 1;
            mhdVar.d = "libim2intent_jni.so is not loaded.";
            return (mhd) createBuilder.m();
        }
        Object obj = this.c;
        if (obj == null) {
            mns createBuilder2 = mhb.a.createBuilder();
            Object obj2 = this.a;
            int identifier = ((Context) obj2).getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = ((Context) obj2).getResources().getDimensionPixelSize(identifier);
            } else {
                i = 0;
            }
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            mhb mhbVar = (mhb) createBuilder2.b;
            mhbVar.b |= 1;
            mhbVar.c = i;
            obj = (mhb) createBuilder2.m();
            this.c = obj;
        }
        int i2 = NativeIntentWrapper.a;
        try {
            return (mhd) mnz.parseFrom(mhd.a, NativeIntentWrapper.nativeFigureIntents(((mmh) obj).toByteArray(), mhcVar.toByteArray()), mnl.a());
        } catch (mor e) {
            throw new IllegalStateException("Call to nativeFigureIntents failed.", e);
        }
    }

    public final synchronized void f() {
        if (!this.b) {
            this.b = NativeIntentWrapper.a();
        }
    }

    public nvp(Context context) {
        this.a = context;
    }

    public nvp(Object obj) {
        this.a = obj;
    }

    public nvp(byte[] bArr) {
        this.b = false;
        this.c = null;
        this.a = null;
    }
}
