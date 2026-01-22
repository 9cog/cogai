package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocketFactory;
/* compiled from: PG */
/* renamed from: nnx  reason: default package */
/* loaded from: classes.dex */
public abstract class nnx extends nob implements npb, nua {
    public static final Logger a = Logger.getLogger(nnx.class.getName());
    public final nxx b;
    public final boolean c;
    private niy d;
    private volatile boolean e;
    private final nub f;

    /* JADX INFO: Access modifiers changed from: protected */
    public nnx(nxr nxrVar, nxx nxxVar, niy niyVar, nfw nfwVar) {
        a.x(niyVar, "headers");
        a.x(nxxVar, "transportTracer");
        this.b = nxxVar;
        this.c = nrh.h(nfwVar);
        this.f = new nub(this, nxrVar);
        this.d = niyVar;
    }

    @Override // defpackage.npb
    public final void b(nrp nrpVar) {
        nrpVar.b("remote_addr", a().a(nhe.a));
    }

    @Override // defpackage.npb
    public final void c(nkf nkfVar) {
        hgz.ab(!nkfVar.h(), "Should not cancel with OK status");
        this.e = true;
        pac t = t();
        int i = obq.a;
        nrk nrkVar = ((nyn) t.a).j;
        niu niuVar = nrk.q;
        synchronized (nrkVar.v) {
            ((nyn) t.a).j.m(nkfVar, true, null);
        }
    }

    @Override // defpackage.npb
    public final void e() {
        if (!r().m) {
            r().m = true;
            nub s = s();
            if (!s.f) {
                s.f = true;
                nza nzaVar = s.j;
                if (nzaVar != null && nzaVar.c == 0) {
                    s.j = null;
                }
                s.b(true, true);
            }
        }
    }

    @Override // defpackage.npb
    public final void i(ngu nguVar) {
        this.d.d(nrh.b);
        this.d.f(nrh.b, Long.valueOf(Math.max(0L, nguVar.b(TimeUnit.NANOSECONDS))));
    }

    @Override // defpackage.npb
    public final void j(ngx ngxVar) {
        boolean z;
        noa r = r();
        if (r.i == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Already called start");
        a.x(ngxVar, "decompressorRegistry");
        r.j = ngxVar;
    }

    @Override // defpackage.npb
    public final void k(int i) {
        r().p.b = i;
    }

    @Override // defpackage.npb
    public final void l(int i) {
        boolean z;
        nub nubVar = this.f;
        if (nubVar.a == -1) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "max size already set");
        nubVar.a = i;
    }

    @Override // defpackage.npb
    public final void m(npd npdVar) {
        boolean z;
        int length;
        int i;
        noa r = r();
        if (r.i == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Already called setListener");
        r.i = npdVar;
        pac t = t();
        niy niyVar = this.d;
        int i2 = obq.a;
        String aq = a.aq(((nyn) t.a).e.b, "/");
        nrk nrkVar = ((nyn) t.a).j;
        niu niuVar = nrk.q;
        synchronized (nrkVar.v) {
            nrk nrkVar2 = ((nyn) t.a).j;
            nyn nynVar = nrkVar2.K;
            String str = nynVar.h;
            String str2 = nynVar.f;
            SSLSocketFactory sSLSocketFactory = nrkVar2.F.t;
            nzy nzyVar = nyg.a;
            a.x(niyVar, "headers");
            a.x(str, "authority");
            niyVar.d(nrh.h);
            niyVar.d(nrh.i);
            niyVar.d(nrh.j);
            Charset charset = nhq.a;
            ArrayList arrayList = new ArrayList(niyVar.d + 7);
            if (sSLSocketFactory == null) {
                arrayList.add(nyg.b);
            } else {
                arrayList.add(nyg.a);
            }
            arrayList.add(nyg.c);
            arrayList.add(new nzy(nzy.e, str));
            arrayList.add(new nzy(nzy.c, aq));
            arrayList.add(new nzy(nrh.j.a, str2));
            arrayList.add(nyg.d);
            arrayList.add(nyg.e);
            Logger logger = nxw.a;
            byte[][] i3 = niyVar.i();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                length = i3.length;
                if (i4 >= length) {
                    break;
                }
                byte[] bArr = i3[i4];
                byte[] bArr2 = i3[i4 + 1];
                if (nxw.a(bArr, nxw.b)) {
                    i = i5 + 2;
                    i3[i5] = bArr;
                    i3[i5 + 1] = nhq.b.i(bArr2).getBytes(StandardCharsets.US_ASCII);
                } else {
                    for (byte b : bArr2) {
                        if (b >= 32 && b <= 126) {
                        }
                        nxw.a.logp(Level.WARNING, "io.grpc.internal.TransportFrameUtil", "toHttp2Headers", "Metadata key=" + new String(bArr, StandardCharsets.US_ASCII) + ", value=" + Arrays.toString(bArr2) + " contains invalid ASCII characters");
                        break;
                    }
                    i = i5 + 2;
                    i3[i5] = bArr;
                    i3[i5 + 1] = bArr2;
                }
                i5 = i;
                i4 += 2;
            }
            if (i5 != length) {
                i3 = (byte[][]) Arrays.copyOfRange(i3, 0, i5);
            }
            for (int i6 = 0; i6 < i3.length; i6 += 2) {
                oym f = oym.f(i3[i6]);
                if (f.b() != 0 && f.a(0) != 58) {
                    arrayList.add(new nzy(f, oym.f(i3[i6 + 1])));
                }
            }
            nrkVar2.w = arrayList;
            nyu nyuVar = nrkVar2.F;
            nyn nynVar2 = nrkVar2.K;
            nkf nkfVar = nyuVar.p;
            if (nkfVar != null) {
                nynVar2.j.g(nkfVar, npc.MISCARRIED, true, new niy());
            } else if (nyuVar.k.size() >= nyuVar.u) {
                nyuVar.v.add(nynVar2);
                nyuVar.k(nynVar2);
            } else {
                nyuVar.m(nynVar2);
            }
        }
        this.d = null;
    }

    @Override // defpackage.nob, defpackage.nxs
    public final boolean o() {
        if (p().c() && !this.e) {
            return true;
        }
        return false;
    }

    @Override // defpackage.nob
    protected /* bridge */ /* synthetic */ noa p() {
        throw null;
    }

    @Override // defpackage.nua
    public final void q(nza nzaVar, boolean z, boolean z2, int i) {
        boolean z3;
        oyj oyjVar;
        boolean z4 = false;
        if (nzaVar == null && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        hgz.ab(z3, "null frame before EOS");
        pac t = t();
        int i2 = obq.a;
        if (nzaVar == null) {
            oyjVar = nyn.d;
        } else {
            oyjVar = nzaVar.a;
            int i3 = (int) oyjVar.b;
            if (i3 > 0) {
                nrk nrkVar = ((nyn) t.a).j;
                synchronized (nrkVar.a) {
                    nrkVar.d += i3;
                }
            }
        }
        nrk nrkVar2 = ((nyn) t.a).j;
        niu niuVar = nrk.q;
        synchronized (nrkVar2.v) {
            nrk nrkVar3 = ((nyn) t.a).j;
            if (!nrkVar3.A) {
                if (nrkVar3.G) {
                    nrkVar3.x.bV(oyjVar, (int) oyjVar.b);
                    nrkVar3.y |= z;
                    nrkVar3.z |= z2;
                } else {
                    if (nrkVar3.J != -1) {
                        z4 = true;
                    }
                    hgz.an(z4, "streamId should be set");
                    nrkVar3.E.a(z, nrkVar3.I, oyjVar, z2);
                }
            }
            nxx nxxVar = ((nnx) t.a).b;
            if (i != 0) {
                nxxVar.f += i;
                nxxVar.a.a();
            }
        }
    }

    protected abstract noa r();

    @Override // defpackage.nob
    protected final nub s() {
        return this.f;
    }

    protected abstract pac t();
}
