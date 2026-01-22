package defpackage;

import java.util.ArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
/* compiled from: PG */
/* renamed from: mdm  reason: default package */
/* loaded from: classes.dex */
public final class mdm implements Runnable {
    private mdl a;
    private boolean b;
    private final ArrayList c = new ArrayList();
    private final BlockingQueue d = new LinkedBlockingQueue();
    private final iht e;

    public mdm(iht ihtVar, mdl mdlVar) {
        this.e = ihtVar;
        this.a = mdlVar;
    }

    private final void b() {
        this.e.a("Exiting event loop.");
        this.d.clear();
        c();
    }

    private final synchronized void c() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Runnable) arrayList.get(i)).run();
        }
        this.c.clear();
    }

    private final void d() {
        mdl b;
        while (true) {
            synchronized (this) {
                if (this.b) {
                    b();
                    return;
                }
                mdl mdlVar = this.a;
                this.e.b("Entering state: %s", mdlVar.c());
                try {
                    b = mdlVar.a();
                } catch (Exception e) {
                    b = mdlVar.b(e);
                }
                synchronized (this) {
                    if (this.b) {
                        b();
                        return;
                    } else if (b == mdlVar) {
                        return;
                    } else {
                        if (b == null) {
                            e();
                            return;
                        }
                        mdlVar.d();
                        synchronized (this) {
                            this.a = b;
                        }
                    }
                }
            }
        }
    }

    private final synchronized void e() {
        if (this.b) {
            this.e.a("Event loop already terminated; ignoring terminate().");
            return;
        }
        this.e.a("Signaling to exit event loop.");
        this.b = true;
    }

    public final synchronized void a(mdk mdkVar) {
        if (!this.b) {
            this.d.offer(mdkVar);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        mdl b;
        d();
        while (true) {
            synchronized (this) {
                if (this.b) {
                    b();
                    return;
                }
                mdk mdkVar = (mdk) this.d.poll();
                if (mdkVar == null) {
                    c();
                    while (true) {
                        try {
                            mdkVar = (mdk) this.d.take();
                            break;
                        } catch (InterruptedException unused) {
                            synchronized (this) {
                                if (this.b) {
                                    b();
                                    return;
                                }
                                this.e.a("Interrupted waiting for event; retrying.");
                            }
                        }
                    }
                }
                synchronized (this) {
                    if (this.b) {
                        b();
                        return;
                    }
                    mdl mdlVar = this.a;
                    try {
                        hgz.at(mdkVar);
                        b = mdkVar.a(mdlVar);
                    } catch (Exception e) {
                        b = mdlVar.b(e);
                    }
                    synchronized (this) {
                        if (this.b) {
                            b();
                            return;
                        }
                    }
                    if (b != mdlVar) {
                        mdlVar.d();
                        synchronized (this) {
                            this.a = b;
                        }
                        d();
                    }
                }
            }
        }
    }
}
