package defpackage;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mdv  reason: default package */
/* loaded from: classes.dex */
public final class mdv extends mdp {
    final /* synthetic */ mei c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mdv(mei meiVar) {
        super(meiVar);
        this.c = meiVar;
    }

    @Override // defpackage.mdp, defpackage.mdl
    public final /* synthetic */ mdl a() {
        njc njcVar;
        super.j();
        this.c.d.b.d();
        mdt mdtVar = new mdt(this);
        meu meuVar = this.c.f;
        String str = meuVar.b;
        if (str.hashCode() == 111001 && str.equals("pir")) {
            nym nymVar = new nym(nrh.d(meuVar.c, meuVar.d));
            hgz.ab(true, "negative max");
            nymVar.i = 16777216;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            hgz.ab(true, "keepalive time must be positive");
            long nanos = timeUnit.toNanos(60L);
            nymVar.g = nanos;
            long max = Math.max(nanos, nsi.a);
            nymVar.g = max;
            if (max >= nym.b) {
                nymVar.g = Long.MAX_VALUE;
            }
            nim a = nymVar.a();
            try {
                String str2 = this.c.e;
                ArrayList arrayList = new ArrayList();
                niy niyVar = new niy();
                nir nirVar = niy.b;
                int i = niu.d;
                niyVar.f(new niq("X-Goog-Api-Key", nirVar), str2);
                arrayList.add(new oaz(niyVar));
                oap c = oap.c(new mga(), ogl.S(a, arrayList));
                nfx nfxVar = c.a;
                njc njcVar2 = mgb.b;
                if (njcVar2 == null) {
                    synchronized (mgb.class) {
                        njcVar = mgb.b;
                        if (njcVar == null) {
                            niz a2 = njc.a();
                            a2.c = njb.BIDI_STREAMING;
                            a2.d = njc.c("google.internal.privateinformationretrieval.v1.PirService", "Session");
                            a2.b();
                            mfz mfzVar = mfz.a;
                            mnl mnlVar = oam.a;
                            a2.a = new oal(mfzVar);
                            a2.b = new oal(mgu.a);
                            njcVar = a2.a();
                            mgb.b = njcVar;
                        }
                    }
                    njcVar2 = njcVar;
                }
                nfz a3 = nfxVar.a(njcVar2, c.b);
                int i2 = oax.b;
                oar oarVar = new oar(a3);
                oax.c(a3, new oau(mdtVar, oarVar));
                return new mea(this.c, a, new mdu(this, oarVar));
            } catch (Exception e) {
                a.d();
                throw e;
            }
        }
        nqj nqjVar = new nqj();
        nqjVar.a = "Unsupported PIR scheme: ".concat(str);
        throw new mel(nqjVar);
    }

    @Override // defpackage.mdl
    public final String c() {
        return "Connecting";
    }

    @Override // defpackage.mdp
    public final lwb e() {
        return lwb.CONNECTING;
    }
}
