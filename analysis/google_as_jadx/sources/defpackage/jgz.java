package defpackage;

import android.content.Context;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: jgz  reason: default package */
/* loaded from: classes.dex */
public final class jgz {
    private static volatile jgz d;
    private static volatile jgz e;
    public final Context b;
    private final lab f;
    private final lab g;
    private final lab h;
    private static final Object c = new Object();
    public static final lab a = hgz.W(new jgw(1));

    public jgz(Context context, lab labVar, lab labVar2, lab labVar3, lab labVar4, lab labVar5) {
        new AtomicBoolean(false);
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        Context applicationContext = context.getApplicationContext();
        hgz.at(applicationContext);
        hgz.at(labVar);
        hgz.at(labVar2);
        hgz.at(labVar3);
        hgz.at(labVar4);
        hgz.at(labVar5);
        lab W = hgz.W(labVar);
        lab W2 = hgz.W(labVar2);
        hgz.W(new jgu(labVar3, 3));
        lab W3 = hgz.W(labVar4);
        hgz.W(labVar5);
        this.b = applicationContext;
        this.f = W;
        this.g = W2;
        this.h = W3;
        new jim(applicationContext, W, W3, W2);
        new ConcurrentHashMap();
    }

    public static jgz a(Context context) {
        boolean z;
        Context applicationContext;
        jgz jgzVar = d;
        if (jgzVar != null) {
            return jgzVar;
        }
        Context applicationContext2 = context.getApplicationContext();
        try {
            applicationContext = applicationContext2.getApplicationContext();
        } catch (IllegalStateException unused) {
            z = false;
        }
        if (applicationContext instanceof ndx) {
            try {
                ((jgy) jgy.class.cast(((ndx) applicationContext).bh())).cj();
                z = true;
                synchronized (c) {
                    if (d != null) {
                        return d;
                    }
                    boolean z2 = applicationContext2 instanceof jgy;
                    if (z2) {
                        ((jgy) applicationContext2).cj();
                    }
                    Object a2 = new jgu(applicationContext2, 1).a();
                    d = (jgz) a2;
                    if (!z && !z2) {
                        hnd.O(Level.CONFIG, ((jgz) a2).b(), null, "Application doesn't implement PhenotypeApplication interface, falling back to globally set context. See go/phenotype-flag#process-stable-init for more info.", new Object[0]);
                    }
                    return (jgz) a2;
                }
            } catch (ClassCastException e2) {
                throw new IllegalStateException("Failed to get an entry point. Did you mark your interface with @SingletonEntryPoint?", e2);
            }
        }
        throw new IllegalStateException("Given application context does not implement GeneratedComponentManager: ".concat(String.valueOf(String.valueOf(applicationContext.getClass()))));
    }

    public static void c() {
        synchronized (jhb.a) {
        }
        if (jhb.b == null) {
            jhb.b = new jha();
        }
    }

    public final mar b() {
        return (mar) this.f.a();
    }

    public final ico d() {
        return (ico) this.g.a();
    }

    public final nzn e() {
        return (nzn) this.h.a();
    }
}
