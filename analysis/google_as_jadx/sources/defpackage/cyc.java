package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import j$.util.Objects;
import j$.util.function.Consumer$CC;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cyc  reason: default package */
/* loaded from: classes.dex */
public final class cyc implements cxo {
    public static final lph a = flc.a;
    public final Context b;
    public final Intent c;
    public final cha f;
    public final Consumer g;
    public volatile boolean h;
    public final pac i;
    private final ExecutorService k;
    private final ihp j = ihp.a(cxi.class);
    public final mbc d = new mbc();
    public final ServiceConnection e = new cyb(this);

    public cyc(Intent intent, pac pacVar, ExecutorService executorService, Context context) {
        this.b = context;
        this.c = intent;
        this.i = pacVar;
        this.k = executorService;
        this.f = new cha(executorService);
        Objects.requireNonNull(pacVar);
        this.g = new Consumer() { // from class: cya
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Throwable th = (Throwable) obj;
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        };
    }

    public final man a(final cia ciaVar) {
        man b;
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl", "bindInternal", 137, "SessionServiceBindingImpl.java")).K("SessionServiceBinding::bindInternal(): isDone: %s. isCancelled: %s. bindingActive: %s", Boolean.valueOf(this.d.isDone()), Boolean.valueOf(this.d.isCancelled()), Boolean.valueOf(this.h));
        if (this.d.isDone() && !this.h) {
            b = mgb.H(new IllegalStateException("The binding was released or failed and can't be reused."));
        } else {
            b = this.j.b(new lab() { // from class: cxz
                @Override // defpackage.lab
                public final Object a() {
                    ((lpe) ((lpe) cyc.a.f()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl", "bindInternal", 148, "SessionServiceBindingImpl.java")).s("SessionServiceBinding::bindInternal(): Binding service...");
                    cyc cycVar = cyc.this;
                    if (cycVar.d.isDone()) {
                        return mgb.H(new IllegalStateException("The binding was released or failed and can't be reused."));
                    }
                    if (!cycVar.b.bindService(cycVar.c, cycVar.e, 1)) {
                        cycVar.c();
                        return mgb.H(new cxp("SessionServiceBinding::bindInternal(): Failed to bind to the service."));
                    }
                    cycVar.h = true;
                    return cycVar.d;
                }
            });
        }
        return lys.h(maf.q(b), new lzc() { // from class: cxw
            @Override // defpackage.lzc
            public final man a(Object obj) {
                lph lphVar = cyc.a;
                cia.this.a((cxi) obj);
                return mai.a;
            }
        }, this.k);
    }

    public final void b() {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl", "releaseInternal", 180, "SessionServiceBindingImpl.java")).s("SessionServiceBinding::releaseInternal()");
        this.d.cancel(true);
        this.h = false;
    }

    public final void c() {
        try {
            this.b.unbindService(this.e);
        } catch (Throwable th) {
            ((lpe) ((lpe) ((lpe) a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/sessionservice/impl/SessionServiceBindingImpl", "unbindService", (char) 130, "SessionServiceBindingImpl.java")).s("SessionServiceBinding::release(): Error unbinding service.");
        }
    }
}
