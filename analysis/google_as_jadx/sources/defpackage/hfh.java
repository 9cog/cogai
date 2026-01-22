package defpackage;

import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.net.URL;
/* compiled from: PG */
/* renamed from: hfh  reason: default package */
/* loaded from: classes.dex */
final class hfh implements oay {
    final /* synthetic */ hey a;
    final /* synthetic */ mbc b;
    final /* synthetic */ qo c;
    final /* synthetic */ hfi d;
    final /* synthetic */ hfn e;

    public hfh(hfi hfiVar, hey heyVar, mbc mbcVar, hfn hfnVar, qo qoVar) {
        this.a = heyVar;
        this.b = mbcVar;
        this.e = hfnVar;
        this.c = qoVar;
        this.d = hfiVar;
    }

    @Override // defpackage.oay
    public final void a(oar oarVar) {
        ((lnz) ((lnz) hfi.a.c()).j("com/google/android/apps/miphone/astrea/http/client/HttpDownloaderClient$1", "beforeStart", 104, "HttpDownloaderClient.java")).v("Client call stream established for url [%s]", this.a.c);
        this.b.d(oarVar);
    }

    @Override // defpackage.obe
    public final void b() {
        URL url;
        URL url2;
        ((lnz) ((lnz) hfi.a.c()).j("com/google/android/apps/miphone/astrea/http/client/HttpDownloaderClient$1", "onCompleted", 136, "HttpDownloaderClient.java")).v("Download complete from url='%s'", this.a.c);
        hfi hfiVar = this.d;
        if (hfiVar.b()) {
            hfiVar.a(hft.PCS_HTTP_DOWNLOAD_SUCCESS);
        } else {
            hfiVar.a(hft.PCS_INPROCESS_HTTP_DOWNLOAD_SUCCESS);
        }
        this.c.c(null);
        hfn hfnVar = this.e;
        if (hfnVar.b.d == null) {
            url2 = hfnVar.b.url;
            ((lnz) ((lnz) hfp.a.f()).j("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection$1", "onDownloadComplete", 196, "AstreaHttpConnection.java")).v("DOWNLOAD COMPLETE: Downloaded unknown number of bytes from %s.", url2);
        } else {
            long j = hfnVar.a;
            url = hfnVar.b.url;
            ((lnz) ((lnz) hfp.a.f()).j("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection$1", "onDownloadComplete", 199, "AstreaHttpConnection.java")).D("DOWNLOAD COMPLETE: Downloaded %d bytes from %s.", j, url);
        }
        hfnVar.b.g.countDown();
        hfnVar.b.h();
    }

    @Override // defpackage.obe
    public final void c(Throwable th) {
        hfi hfiVar = this.d;
        if (hfiVar.b()) {
            hfiVar.a(hft.PCS_HTTP_DOWNLOAD_FAILURE);
        } else {
            hfiVar.a(hft.PCS_INPROCESS_HTTP_DOWNLOAD_FAILURE);
        }
        this.c.d(th);
        this.e.b(th);
    }

    @Override // defpackage.obe
    public final /* synthetic */ void d(Object obj) {
        hfe hfeVar;
        URL url;
        hfd hfdVar;
        String str;
        hez hezVar = (hez) obj;
        int i = hezVar.b;
        int D = a.D(i);
        if (D != 0) {
            int i2 = D - 1;
            if (i2 != 0) {
                if (i2 != 1) {
                    hfn hfnVar = this.e;
                    int D2 = a.D(i);
                    if (D2 != 1) {
                        if (D2 != 2) {
                            if (D2 != 3) {
                                str = "null";
                            } else {
                                str = "RESPONSE_NOT_SET";
                            }
                        } else {
                            str = "RESPONSE_BODY_CHUNK";
                        }
                    } else {
                        str = "RESPONSE_HEADERS";
                    }
                    hfnVar.b(new IllegalArgumentException("Unexpected response case ".concat(str)));
                    return;
                }
                hfn hfnVar2 = this.e;
                if (i == 2) {
                    hfdVar = (hfd) hezVar.c;
                } else {
                    hfdVar = hfd.a;
                }
                byte[] v = hfdVar.b.v();
                hfnVar2.b.g.countDown();
                if (hfnVar2.b.d == null && hfnVar2.b.e == null) {
                    hfnVar2.a(new IllegalStateException("Invalid state for file download."));
                    return;
                }
                if (hfnVar2.b.d == null && hfnVar2.b.e != null) {
                    ((lnz) ((lnz) hfp.a.h()).j("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection$1", "onDownloadedChunk", 175, "AstreaHttpConnection.java")).s("Using streaming download since service doesn't seem to support direct write to disk.");
                    hfp hfpVar = hfnVar2.b;
                    hfpVar.d = new ParcelFileDescriptor.AutoCloseOutputStream(hfpVar.e[1]);
                }
                try {
                    hfnVar2.b.d.write(v);
                    hfnVar2.b.d.flush();
                    long j = hfnVar2.a;
                    int length = v.length;
                    hfnVar2.a = j + length;
                    ((lnz) ((lnz) hfp.a.c()).j("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection$1", "onDownloadedChunk", 185, "AstreaHttpConnection.java")).y("HTTP client received chunk of download [%d bytes, Total so far: %d bytes].", length, hfnVar2.a);
                    return;
                } catch (IOException e) {
                    hfnVar2.a(e);
                    return;
                }
            }
            hfn hfnVar3 = this.e;
            if (i == 1) {
                hfeVar = (hfe) hezVar.c;
            } else {
                hfeVar = hfe.a;
            }
            url = hfnVar3.b.url;
            ((lnz) ((lnz) hfp.a.f()).j("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection$1", "onDownloadStarted", 162, "AstreaHttpConnection.java")).v("Started download from url='%s'", url);
            hfnVar3.b.c = hfeVar;
            hfnVar3.b.g.countDown();
            return;
        }
        throw null;
    }
}
