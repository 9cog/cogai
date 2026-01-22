package defpackage;

import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: hfp  reason: default package */
/* loaded from: classes.dex */
public final class hfp extends HttpURLConnection {
    public static final lob a = lob.m("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection");
    private static final lhz h = new lmy("content-length");
    public final AtomicReference b;
    public volatile hfe c;
    public volatile OutputStream d;
    public volatile ParcelFileDescriptor[] e;
    public final CountDownLatch f;
    public final CountDownLatch g;
    private final hdy i;
    private final hfi j;
    private volatile InputStream k;
    private man l;
    private final AtomicBoolean m;

    public hfp(hfi hfiVar, URL url, hdy hdyVar) {
        super(url);
        this.b = new AtomicReference();
        this.m = new AtomicBoolean(false);
        this.f = new CountDownLatch(1);
        this.g = new CountDownLatch(1);
        this.j = hfiVar;
        this.i = hdyVar;
    }

    @Override // java.net.URLConnection
    public final synchronized void connect() {
        ParcelFileDescriptor[] parcelFileDescriptorArr;
        ParcelFileDescriptor parcelFileDescriptor;
        final oap a2;
        ((lnz) ((lnz) a.c()).j("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection", "connect", 128, "AstreaHttpConnection.java")).s("AstreaHttpConnection#connect");
        if (!this.m.get()) {
            mns createBuilder = hey.a.createBuilder();
            String url = getURL().toString();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            hey heyVar = (hey) createBuilder.b;
            url.getClass();
            heyVar.b |= 1;
            heyVar.c = url;
            for (Map.Entry entry : getRequestProperties().entrySet()) {
                mns createBuilder2 = hfa.a.createBuilder();
                String str = (String) entry.getKey();
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                hfa hfaVar = (hfa) createBuilder2.b;
                str.getClass();
                hfaVar.b |= 1;
                hfaVar.c = str;
                Iterable iterable = (Iterable) entry.getValue();
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                hfa hfaVar2 = (hfa) createBuilder2.b;
                moo mooVar = hfaVar2.d;
                if (!mooVar.c()) {
                    hfaVar2.d = mnz.mutableCopy(mooVar);
                }
                mmh.addAll(iterable, hfaVar2.d);
                hfa hfaVar3 = (hfa) createBuilder2.m();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                hey heyVar2 = (hey) createBuilder.b;
                hfaVar3.getClass();
                moo mooVar2 = heyVar2.d;
                if (!mooVar2.c()) {
                    heyVar2.d = mnz.mutableCopy(mooVar2);
                }
                heyVar2.d.add(hfaVar3);
            }
            if (((hfk) this.i.f()).a) {
                parcelFileDescriptorArr = ParcelFileDescriptor.createReliablePipe();
            } else {
                parcelFileDescriptorArr = null;
            }
            this.e = parcelFileDescriptorArr;
            if (this.e != null) {
                this.k = new ParcelFileDescriptor.AutoCloseInputStream(this.e[0]);
            } else {
                this.d = new PipedOutputStream();
                this.k = new PipedInputStream((PipedOutputStream) this.d);
                this.f.countDown();
            }
            final hfi hfiVar = this.j;
            final hey heyVar3 = (hey) createBuilder.m();
            if (this.e == null) {
                parcelFileDescriptor = null;
            } else {
                parcelFileDescriptor = this.e[1];
            }
            final hfn hfnVar = new hfn(this);
            ((lnz) ((lnz) hfi.a.c()).j("com/google/android/apps/miphone/astrea/http/client/HttpDownloaderClient", "download", 63, "HttpDownloaderClient.java")).v("Preparing to start downloading from url='%s'", heyVar3.c);
            if (parcelFileDescriptor != null) {
                niy niyVar = new niy();
                niyVar.f(her.a, parcelFileDescriptor);
                oap a3 = hfc.a(hfiVar.b);
                a2 = new oap(ogl.S(a3.a, Arrays.asList(new oaz(niyVar))), a3.b, (char[]) null);
            } else {
                a2 = hfc.a(hfiVar.b);
            }
            this.l = kr.y(new qq() { // from class: hff
                @Override // defpackage.qq
                public final Object a(qo qoVar) {
                    final mbc mbcVar = new mbc();
                    final hey heyVar4 = heyVar3;
                    qoVar.a(new Runnable() { // from class: hfg
                        @Override // java.lang.Runnable
                        public final void run() {
                            mbc mbcVar2 = mbc.this;
                            hey heyVar5 = heyVar4;
                            try {
                                oar oarVar = (oar) mgb.P(mbcVar2);
                                ((lnz) ((lnz) hfi.a.c()).j("com/google/android/apps/miphone/astrea/http/client/HttpDownloaderClient", "download", 86, "HttpDownloaderClient.java")).G("Cancelling download for url [%s] requestStream [%s]", heyVar5.c, oarVar);
                                oarVar.a();
                            } catch (ExecutionException e) {
                                ((lnz) ((lnz) ((lnz) hfi.a.g()).i(e)).j("com/google/android/apps/miphone/astrea/http/client/HttpDownloaderClient", "download", 91, "HttpDownloaderClient.java")).v("Invariant violated: it should be impossible to cancel before setting the observer for url[%s]", heyVar5.c);
                            }
                        }
                    }, lzj.a);
                    hfh hfhVar = new hfh(hfi.this, heyVar4, mbcVar, hfnVar, qoVar);
                    njc njcVar = hfc.d;
                    if (njcVar == null) {
                        synchronized (hfc.class) {
                            njcVar = hfc.d;
                            if (njcVar == null) {
                                niz a4 = njc.a();
                                a4.c = njb.SERVER_STREAMING;
                                a4.d = njc.c("com.google.android.apps.miphone.astrea.http.api.HttpService", "Download");
                                a4.b();
                                hey heyVar5 = hey.a;
                                mnl mnlVar = oam.a;
                                a4.a = new oal(heyVar5);
                                a4.b = new oal(hez.a);
                                njcVar = a4.a();
                                hfc.d = njcVar;
                            }
                        }
                    }
                    oap oapVar = a2;
                    oax.b(oapVar.a.a(njcVar, oapVar.b), heyVar4, hfhVar);
                    hgz.am(mbcVar.isDone());
                    return "HTTP download scheduled for ".concat(String.valueOf(heyVar4.c));
                }
            });
            try {
                lob lobVar = a;
                ((lnz) ((lnz) lobVar.c()).j("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection", "connect", 240, "AstreaHttpConnection.java")).s("awaiting headers");
                if (getConnectTimeout() == 0) {
                    this.g.await();
                } else if (!this.g.await(getConnectTimeout(), TimeUnit.MILLISECONDS)) {
                    h();
                    throw new IOException(String.format("Timed out waiting for response for url=[%s]", this.url));
                }
                ((lnz) ((lnz) lobVar.c()).j("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection", "connect", 251, "AstreaHttpConnection.java")).s("awaiting headers done");
                g();
            } catch (InterruptedException e) {
                h();
                Thread.currentThread().interrupt();
                throw new IOException(String.format("Interrupted waiting for response: url=[%s]", this.url), e);
            }
        } else {
            throw new IOException("Already disconnected");
        }
    }

    @Override // java.net.HttpURLConnection
    public final void disconnect() {
        ((lnz) ((lnz) a.c()).j("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection", "disconnect", 79, "AstreaHttpConnection.java")).v("AstreaHttpConnection#disconnect [%s]", this.url);
        if (this.m.getAndSet(true)) {
            return;
        }
        this.g.countDown();
        synchronized (this) {
            man manVar = this.l;
            if (manVar != null) {
                manVar.cancel(true);
            }
        }
    }

    public final void g() {
        IOException iOException;
        if (this.m.get() || (iOException = (IOException) this.b.getAndSet(null)) == null) {
            return;
        }
        throw iOException;
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String str) {
        String s = knj.s(str);
        if (h.contains(s)) {
            int size = this.c.c.size();
            for (int i = 0; i < size; i++) {
                hfa hfaVar = (hfa) this.c.c.get(i);
                if (hfaVar.d.size() > 0 && knj.u(hfaVar.c, s)) {
                    return (String) hfaVar.d.get(0);
                }
            }
            return null;
        }
        return null;
    }

    @Override // java.net.URLConnection
    public final InputStream getInputStream() {
        return new hfo(this, this.k);
    }

    @Override // java.net.HttpURLConnection
    public final int getResponseCode() {
        if (this.c == null) {
            return -1;
        }
        return this.c.b;
    }

    public final void h() {
        this.f.countDown();
        if (this.d == null) {
            return;
        }
        try {
            this.d.close();
        } catch (IOException e) {
            ((lnz) ((lnz) ((lnz) a.h()).i(e)).j("com/google/android/apps/miphone/astrea/http/transport/AstreaHttpConnection", "tryCloseOutputPipe", 332, "AstreaHttpConnection.java")).v("Error while closing output stream for download (url=[%s]).", this.url);
        }
    }

    @Override // java.net.HttpURLConnection
    public final boolean usingProxy() {
        return false;
    }
}
