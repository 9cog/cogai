package defpackage;

import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: npa  reason: default package */
/* loaded from: classes.dex */
public final class npa extends nfz {
    public static final double a;
    private static final Logger k = Logger.getLogger(npa.class.getName());
    public final njc b;
    public final Executor c;
    public final noq d;
    public final ngt e;
    public nou f;
    public nfw g;
    public npb h;
    public final ScheduledExecutorService i;
    public ngx j = ngx.b;
    private final boolean l;
    private final boolean m;
    private boolean n;
    private boolean o;
    private final nsq p;

    static {
        "gzip".getBytes(Charset.forName("US-ASCII"));
        a = TimeUnit.SECONDS.toNanos(1L);
    }

    public npa(njc njcVar, Executor executor, nfw nfwVar, nsq nsqVar, ScheduledExecutorService scheduledExecutorService, noq noqVar) {
        ngg nggVar = ngg.a;
        this.b = njcVar;
        String str = njcVar.b;
        System.identityHashCode(this);
        int i = obq.a;
        boolean z = false;
        if (executor == lzj.a) {
            this.c = new nwe();
            this.l = true;
        } else {
            this.c = new nwi(executor);
            this.l = false;
        }
        this.d = noqVar;
        this.e = ngt.k();
        njb njbVar = njcVar.a;
        this.m = (njbVar == njb.UNARY || njbVar == njb.SERVER_STREAMING) ? true : z;
        this.g = nfwVar;
        this.p = nsqVar;
        this.i = scheduledExecutorService;
    }

    private final void g(Object obj) {
        boolean z;
        if (this.h != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Not started");
        hgz.an(!this.n, "call was cancelled");
        hgz.an(!this.o, "call was half-closed");
        try {
            npb npbVar = this.h;
            if (npbVar instanceof nvy) {
                nvy nvyVar = (nvy) npbVar;
                nvs nvsVar = nvyVar.q;
                if (nvsVar.a) {
                    nvsVar.f.a.n(nvyVar.e.b(obj));
                } else {
                    nvyVar.s(new nvj(nvyVar, obj));
                }
            } else {
                npbVar.n(this.b.b(obj));
            }
            if (!this.m) {
                this.h.d();
            }
        } catch (Error e) {
            this.h.c(nkf.c.f("Client sendMessage() failed with Error"));
            throw e;
        } catch (RuntimeException e2) {
            this.h.c(nkf.c.e(e2).f("Failed to stream message"));
        }
    }

    @Override // defpackage.nfz
    public final void a(String str, Throwable th) {
        nkf f;
        int i = obq.a;
        if (str == null && th == null) {
            th = new CancellationException("Cancelled without a message or cause");
            k.logp(Level.WARNING, "io.grpc.internal.ClientCallImpl", "cancelInternal", "Cancelling without a message or cause is suboptimal", th);
        }
        if (!this.n) {
            this.n = true;
            try {
                if (this.h != null) {
                    nkf nkfVar = nkf.c;
                    if (str != null) {
                        f = nkfVar.f(str);
                    } else {
                        f = nkfVar.f("Call cancelled without message");
                    }
                    if (th != null) {
                        f = f.e(th);
                    }
                    this.h.c(f);
                }
                nou nouVar = this.f;
                if (nouVar != null) {
                    nouVar.c();
                }
            } catch (Throwable th2) {
                nou nouVar2 = this.f;
                if (nouVar2 != null) {
                    nouVar2.c();
                }
                throw th2;
            }
        }
    }

    @Override // defpackage.nfz
    public final void b() {
        boolean z;
        int i = obq.a;
        if (this.h != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Not started");
        hgz.an(!this.n, "call was cancelled");
        hgz.an(!this.o, "call already half-closed");
        this.o = true;
        this.h.e();
    }

    @Override // defpackage.nfz
    public final void c(int i) {
        boolean z;
        int i2 = obq.a;
        if (this.h != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Not started");
        hgz.ab(true, "Number requested must be non-negative");
        this.h.g(i);
    }

    @Override // defpackage.nfz
    public final void d(Object obj) {
        int i = obq.a;
        g(obj);
    }

    @Override // defpackage.nfz
    public final void e(ogl oglVar, niy niyVar) {
        boolean z;
        boolean z2;
        nvz nvzVar;
        nri nriVar;
        npb nvyVar;
        ScheduledExecutorService scheduledExecutorService;
        double longValue;
        nfw nfwVar;
        int i = obq.a;
        if (this.h == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Already started");
        hgz.an(!this.n, "call was cancelled");
        if (!this.e.i()) {
            ntp ntpVar = (ntp) this.g.e(ntp.a);
            if (ntpVar != null) {
                Long l = ntpVar.b;
                if (l != null) {
                    ngu f = ngu.f(l.longValue(), TimeUnit.NANOSECONDS, ngu.c);
                    ngu nguVar = this.g.b;
                    if (nguVar == null || f.compareTo(nguVar) < 0) {
                        nfu a2 = nfw.a(this.g);
                        a2.a = f;
                        this.g = new nfw(a2);
                    }
                }
                Boolean bool = ntpVar.c;
                if (bool != null) {
                    if (bool.booleanValue()) {
                        nfu a3 = nfw.a(this.g);
                        a3.e = Boolean.TRUE;
                        nfwVar = new nfw(a3);
                    } else {
                        nfu a4 = nfw.a(this.g);
                        a4.e = Boolean.FALSE;
                        nfwVar = new nfw(a4);
                    }
                    this.g = nfwVar;
                }
                Integer num = ntpVar.d;
                if (num != null) {
                    nfw nfwVar2 = this.g;
                    Integer num2 = nfwVar2.e;
                    if (num2 != null) {
                        this.g = nfwVar2.b(Math.min(num2.intValue(), ntpVar.d.intValue()));
                    } else {
                        this.g = nfwVar2.b(num.intValue());
                    }
                }
                Integer num3 = ntpVar.e;
                if (num3 != null) {
                    nfw nfwVar3 = this.g;
                    Integer num4 = nfwVar3.f;
                    if (num4 != null) {
                        this.g = nfwVar3.c(Math.min(num4.intValue(), ntpVar.e.intValue()));
                    } else {
                        this.g = nfwVar3.c(num3.intValue());
                    }
                }
            }
            nge ngeVar = ngd.a;
            ngx ngxVar = this.j;
            niyVar.d(nrh.g);
            niyVar.d(nrh.c);
            if (ngeVar != ngd.a) {
                niyVar.f(nrh.c, "identity");
            }
            niyVar.d(nrh.d);
            byte[] bArr = ngxVar.c;
            if (bArr.length != 0) {
                niyVar.f(nrh.d, bArr);
            }
            niyVar.d(nrh.e);
            niyVar.d(nrh.f);
            ngu f2 = f();
            if (f2 != null && f2.equals(this.e.b())) {
                z2 = true;
            } else {
                z2 = false;
            }
            nou nouVar = new nou(this, f2, z2);
            this.f = nouVar;
            if (f2 != null && nouVar.c <= 0) {
                ngc[] l2 = nrh.l(this.g, 0, false);
                String str = "Context";
                if (true != z2) {
                    str = "CallOptions";
                }
                Long l3 = (Long) this.g.e(ngc.a);
                double d = a;
                Double valueOf = Double.valueOf(this.f.c / d);
                if (l3 == null) {
                    longValue = 0.0d;
                } else {
                    longValue = l3.longValue() / d;
                }
                this.h = new nqs(nkf.e.f(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", str, valueOf, Double.valueOf(longValue))), l2);
            } else {
                nsq nsqVar = this.p;
                njc njcVar = this.b;
                nfw nfwVar4 = this.g;
                ngt ngtVar = this.e;
                if (!nsqVar.b.N) {
                    ngc[] l4 = nrh.l(nfwVar4, 0, false);
                    ngt a5 = ngtVar.a();
                    try {
                        nvyVar = nsqVar.b.x.b(njcVar, niyVar, nfwVar4, l4);
                    } finally {
                        ngtVar.f(a5);
                    }
                } else {
                    ntp ntpVar2 = (ntp) nfwVar4.e(ntp.a);
                    if (ntpVar2 == null) {
                        nvzVar = null;
                    } else {
                        nvzVar = ntpVar2.f;
                    }
                    if (ntpVar2 == null) {
                        nriVar = null;
                    } else {
                        nriVar = ntpVar2.g;
                    }
                    nvyVar = new nvy(nsqVar, njcVar, niyVar, nfwVar4, nvzVar, nriVar, ngtVar);
                }
                this.h = nvyVar;
            }
            if (this.l) {
                this.h.f();
            }
            Integer num5 = this.g.e;
            if (num5 != null) {
                this.h.k(num5.intValue());
            }
            Integer num6 = this.g.f;
            if (num6 != null) {
                this.h.l(num6.intValue());
            }
            if (f2 != null) {
                this.h.i(f2);
            }
            this.h.h(ngeVar);
            this.h.j(this.j);
            this.d.b();
            this.h.m(new noz(this, oglVar));
            nou nouVar2 = this.f;
            if (!nouVar2.e) {
                if (nouVar2.b && !nouVar2.a && (scheduledExecutorService = nouVar2.f.i) != null) {
                    nouVar2.d = scheduledExecutorService.schedule(new nsj(nouVar2), nouVar2.c, TimeUnit.NANOSECONDS);
                }
                nouVar2.f.e.d(nouVar2, lzj.a);
                if (nouVar2.e) {
                    nouVar2.c();
                    return;
                }
                return;
            }
            return;
        }
        this.h = nuc.c;
        this.c.execute(new not(this, oglVar));
    }

    public final ngu f() {
        ngu nguVar = this.g.b;
        ngu b = this.e.b();
        if (nguVar == null) {
            return b;
        }
        if (b == null) {
            return nguVar;
        }
        nguVar.c(b);
        if (true != nguVar.d(b)) {
            return b;
        }
        return nguVar;
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("method", this.b);
        return aA.toString();
    }
}
