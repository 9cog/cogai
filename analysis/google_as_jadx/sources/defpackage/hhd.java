package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: hhd  reason: default package */
/* loaded from: classes.dex */
final class hhd implements oay {
    final /* synthetic */ hgw a;
    final /* synthetic */ mbc b;
    final /* synthetic */ qo c;
    final /* synthetic */ pac d;

    public hhd(hgw hgwVar, mbc mbcVar, pac pacVar, qo qoVar) {
        this.a = hgwVar;
        this.b = mbcVar;
        this.d = pacVar;
        this.c = qoVar;
    }

    @Override // defpackage.oay
    public final void a(oar oarVar) {
        ((lnz) ((lnz) hhe.a.c()).j("com/google/android/apps/miphone/astrea/pir/client/AstreaRemotePirDownloadClient$2", "beforeStart", 85, "AstreaRemotePirDownloadClient.java")).v("Client call stream established for url [%s]", this.a.c);
        this.b.d(oarVar);
    }

    @Override // defpackage.obe
    public final void b() {
        hft hftVar;
        ((lnz) ((lnz) hhe.a.f()).j("com/google/android/apps/miphone/astrea/pir/client/AstreaRemotePirDownloadClient$2", "onCompleted", 131, "AstreaRemotePirDownloadClient.java")).v("Download successful for url [%s]", this.a.c);
        this.c.c(null);
        pac pacVar = this.d;
        ((hhi) pacVar.a).j.f("Successfully downloaded URL [%s].", this.a.c);
        hhi hhiVar = (hhi) pacVar.a;
        hhiVar.g.d(hhiVar.f);
        mns createBuilder = hfr.a.createBuilder();
        if (((hhi) pacVar.a).d) {
            hftVar = hft.PCS_PIR_DOWNLOAD_SUCCESS;
        } else {
            hftVar = hft.PCS_INPROCESS_PIR_DOWNLOAD_SUCCESS;
        }
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        Object obj = pacVar.a;
        hfr hfrVar = (hfr) createBuilder.b;
        hfrVar.c = hftVar.H;
        hfrVar.b |= 1;
        ((hhi) obj).c.a((hfr) createBuilder.m());
    }

    @Override // defpackage.obe
    public final void c(Throwable th) {
        ((lnz) ((lnz) ((lnz) hhe.a.h()).i(th)).j("com/google/android/apps/miphone/astrea/pir/client/AstreaRemotePirDownloadClient$2", "onError", 118, "AstreaRemotePirDownloadClient.java")).v("Download failed for url [%s]", this.a.c);
        this.c.d(th);
        this.d.r(this.a.c, (Exception) th);
    }

    @Override // defpackage.obe
    public final /* bridge */ /* synthetic */ void d(Object obj) {
        lwl lwlVar;
        hgv hgvVar;
        hgt hgtVar;
        String str;
        hgx hgxVar = (hgx) obj;
        int i = hgxVar.b;
        int b = hgz.b(i);
        if (b != 0) {
            int i2 = b - 1;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            int b2 = hgz.b(i);
                            if (b2 != 1) {
                                if (b2 != 2) {
                                    if (b2 != 3) {
                                        if (b2 != 4) {
                                            if (b2 != 5) {
                                                str = "null";
                                            } else {
                                                str = "RESPONSE_NOT_SET";
                                            }
                                        } else {
                                            str = "DELETE_PARTIAL_DOWNLOAD_EVENT";
                                        }
                                    } else {
                                        str = "BYTES_DOWNLOADED_EVENT";
                                    }
                                } else {
                                    str = "NUMBER_OF_CHUNKS_DETERMINTED";
                                }
                            } else {
                                str = "PIR_EVENT";
                            }
                            c(new IllegalStateException(String.format("Unknown response case %s", str)));
                            return;
                        }
                        pac pacVar = this.d;
                        ((hhi) pacVar.a).j.a("Received deletion");
                        try {
                            ((hhi) pacVar.a).l.z();
                            return;
                        } catch (IOException e) {
                            pacVar.s(e);
                            return;
                        }
                    }
                    if (i == 3) {
                        hgtVar = (hgt) hgxVar.c;
                    } else {
                        hgtVar = hgt.a;
                    }
                    pac pacVar2 = this.d;
                    iht ihtVar = ((hhi) pacVar2.a).j;
                    long j = hgtVar.b;
                    mmy mmyVar = hgtVar.c;
                    ihtVar.a("Received bytes!");
                    try {
                        ((hhi) pacVar2.a).l.A(mmyVar.v(), j, mmyVar.d());
                        return;
                    } catch (IOException e2) {
                        pacVar2.s(e2);
                        return;
                    }
                }
                pac pacVar3 = this.d;
                if (i == 2) {
                    hgvVar = (hgv) hgxVar.c;
                } else {
                    hgvVar = hgv.a;
                }
                iht ihtVar2 = ((hhi) pacVar3.a).j;
                int i3 = hgvVar.b;
                ihtVar2.a("Received #chunks");
                ((hhi) pacVar3.a).g.b(i3);
                return;
            }
            pac pacVar4 = this.d;
            if (i == 1) {
                lwlVar = (lwl) hgxVar.c;
            } else {
                lwlVar = lwl.a;
            }
            ((hhi) pacVar4.a).j.a("Received PIREvent");
            ((hhi) pacVar4.a).g.c(lwlVar);
            return;
        }
        throw null;
    }
}
