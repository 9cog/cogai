package defpackage;

import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLibImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
/* compiled from: PG */
/* renamed from: mjp  reason: default package */
/* loaded from: classes.dex */
public final class mjp {
    public maq a;
    public final boolean b;
    public List c = new ArrayList();
    public List d = new ArrayList();
    private final pac e;

    public mjp(pac pacVar, kzi kziVar) {
        this.e = pacVar;
        this.a = (maq) kziVar.d();
        this.b = kziVar.e();
    }

    public final man a() {
        mbc mbcVar = new mbc();
        synchronized (this) {
            if (this.d.isEmpty()) {
                this.d.add(mbcVar);
                if (!this.b) {
                    this.a = mgb.B(Executors.newSingleThreadExecutor());
                }
                b();
                return mbcVar;
            }
            this.c.add(mbcVar);
            return mbcVar;
        }
    }

    public final void b() {
        final man m = ((TextClassifierLibImpl) this.e.a).m(this.a);
        m.c(new Runnable() { // from class: mjo
            @Override // java.lang.Runnable
            public final void run() {
                List<mbc> list;
                maq maqVar;
                boolean z;
                mjp mjpVar = mjp.this;
                man manVar = m;
                synchronized (mjpVar) {
                    list = mjpVar.d;
                    mjpVar.d = mjpVar.c;
                    mjpVar.c = new ArrayList();
                    maqVar = null;
                    if (!mjpVar.d.isEmpty()) {
                        z = true;
                    } else {
                        if (!mjpVar.b) {
                            maq maqVar2 = mjpVar.a;
                            mjpVar.a = null;
                            maqVar = maqVar2;
                        }
                        z = false;
                    }
                }
                for (mbc mbcVar : list) {
                    try {
                        mbcVar.d(manVar.get());
                    } catch (Throwable th) {
                        mbcVar.n(th);
                    }
                }
                if (z) {
                    mjpVar.b();
                }
                if (maqVar != null) {
                    maqVar.shutdown();
                }
            }
        }, this.a);
    }
}
