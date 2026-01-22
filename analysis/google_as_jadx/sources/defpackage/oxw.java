package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketPermission;
import java.net.URL;
import java.security.Permission;
import java.text.DateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: oxw  reason: default package */
/* loaded from: classes.dex */
public final class oxw extends HttpURLConnection {
    otm a;
    final oxv b;
    oth c;
    boolean d;
    long e;
    public final Object f;
    ots g;
    boolean h;
    Proxy i;
    otg j;
    oum k;
    final ftc l;
    private ots m;
    private Throwable n;

    public oxw(URL url, otm otmVar) {
        super(url);
        this.b = new oxv(this);
        this.l = new ftc(null, null);
        this.e = -1L;
        this.f = new Object();
        this.h = true;
        this.a = otmVar;
    }

    private final ots e(boolean z) {
        ots otsVar;
        synchronized (this.f) {
            ots otsVar2 = this.m;
            if (otsVar2 != null) {
                return otsVar2;
            }
            Throwable th = this.n;
            if (th != null) {
                if (z && (otsVar = this.g) != null) {
                    return otsVar;
                }
                throw oyc.a(th);
            }
            oum f = f();
            this.b.b();
            otq otqVar = f.b.d;
            if (otqVar != null) {
                ((oxy) otqVar).e.close();
            }
            if (this.d) {
                synchronized (this.f) {
                    while (this.m == null && this.n == null) {
                        try {
                            try {
                                this.f.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        } finally {
                        }
                    }
                }
            } else {
                this.d = true;
                try {
                    if (f.f.compareAndSet(false, true)) {
                        f.e.e();
                        f.f();
                        f.a.c.b(f);
                        ots d = f.d();
                        f.a.c.d(f);
                        d(d);
                    } else {
                        throw new IllegalStateException("Already Executed");
                    }
                } catch (IOException e) {
                    c(e);
                }
            }
            synchronized (this.f) {
                Throwable th2 = this.n;
                if (th2 == null) {
                    ots otsVar3 = this.m;
                    if (otsVar3 != null) {
                        return otsVar3;
                    }
                    throw new AssertionError();
                }
                throw oyc.a(th2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
        r10 = new defpackage.oyj();
        r10.N(r4, 0, r5);
        r10.O(63);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
        r5 = r5 + java.lang.Character.charCount(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0074, code lost:
        if (r5 >= r6) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
        r7 = r4.codePointAt(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007a, code lost:
        if (r7 <= 31) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007c, code lost:
        if (r7 >= 127) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007e, code lost:
        r12 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0080, code lost:
        r12 = 63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0081, code lost:
        r10.O(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0085, code lost:
        r4 = r10.l();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final oum f() {
        oxy oxyVar;
        oum oumVar = this.k;
        if (oumVar != null) {
            return oumVar;
        }
        boolean z = true;
        this.connected = true;
        if (this.doOutput) {
            if (this.method.equals("GET")) {
                this.method = "POST";
            } else if (!oyc.f(this.method)) {
                throw new ProtocolException(String.valueOf(this.method).concat(" does not support writing"));
            }
        }
        if (this.l.S("User-Agent") == null) {
            ftc ftcVar = this.l;
            String g = oyc.g();
            if (g != null) {
                int i = 0;
                while (true) {
                    int length = g.length();
                    if (i >= length) {
                        break;
                    }
                    int codePointAt = g.codePointAt(i);
                    if (codePointAt <= 31 || codePointAt >= 127) {
                        break;
                    }
                    i += Character.charCount(codePointAt);
                }
            } else {
                g = "ObsoleteUrlFactory";
            }
            ftcVar.W("User-Agent", g);
        }
        if (oyc.f(this.method)) {
            if (this.l.S("Content-Type") == null) {
                this.l.W("Content-Type", "application/x-www-form-urlencoded");
            }
            long j = -1;
            if (this.e == -1 && this.chunkLength <= 0) {
                z = false;
            }
            String S = this.l.S("Content-Length");
            long j2 = this.e;
            if (j2 != -1) {
                j = j2;
            } else if (S != null) {
                j = Long.parseLong(S);
            }
            if (z) {
                oxyVar = new oxz(j);
            } else {
                oxyVar = new oxt(j);
            }
            oxyVar.c.n(this.a.x, TimeUnit.MILLISECONDS);
        } else {
            oxyVar = null;
        }
        try {
            String url = getURL().toString();
            char[] cArr = otj.a;
            ogo.e(url, "<this>");
            oti otiVar = new oti();
            otiVar.c(null, url);
            otj a = otiVar.a();
            oto otoVar = new oto();
            otoVar.a = a;
            otoVar.e = this.l.T().e();
            otoVar.c(this.method, oxyVar);
            otp a2 = otoVar.a();
            otl otlVar = new otl(this.a);
            otlVar.b.clear();
            otlVar.b.add(oyb.a);
            otlVar.c.clear();
            otlVar.c.add(this.b);
            otlVar.a = new ota(this.a.c.a());
            getUseCaches();
            oum oumVar2 = new oum(new otm(otlVar), a2);
            this.k = oumVar2;
            return oumVar2;
        } catch (IllegalArgumentException e) {
            MalformedURLException malformedURLException = new MalformedURLException();
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    final oth a() {
        String str;
        if (this.c == null) {
            ots e = e(true);
            oth othVar = e.f;
            otn otnVar = e.b;
            ftc e2 = othVar.e();
            e2.W("ObsoleteUrlFactory-Selected-Protocol", otnVar.g);
            ots otsVar = e.h;
            int i = oyc.e;
            if (otsVar == null) {
                if (e.i == null) {
                    str = "NONE";
                } else {
                    str = "CACHE " + e.d;
                }
            } else if (e.i == null) {
                str = "NETWORK " + e.d;
            } else {
                ots otsVar2 = e.h;
                str = "CONDITIONAL_CACHE " + otsVar2.d;
            }
            e2.W("ObsoleteUrlFactory-Response-Source", str);
            this.c = e2.T();
        }
        return this.c;
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String str, String str2) {
        if (!this.connected) {
            if (str != null) {
                if (str2 == null) {
                    return;
                }
                this.l.W(str, str2);
                return;
            }
            throw new NullPointerException("field == null");
        }
        throw new IllegalStateException("Cannot add request property after connection is made");
    }

    public final void c(IOException iOException) {
        synchronized (this.f) {
            boolean z = iOException instanceof oyb;
            Throwable th = iOException;
            if (z) {
                th = iOException.getCause();
            }
            this.n = th;
            this.f.notifyAll();
        }
    }

    @Override // java.net.URLConnection
    public final void connect() {
        ouj oujVar;
        if (this.d) {
            return;
        }
        oum f = f();
        this.d = true;
        if (f.f.compareAndSet(false, true)) {
            f.f();
            otm otmVar = f.a;
            ouj oujVar2 = new ouj(f, this);
            ota otaVar = otmVar.c;
            synchronized (otaVar) {
                otaVar.a.add(oujVar2);
                String a = oujVar2.a();
                Iterator it = otaVar.b.iterator();
                ogo.d(it, "iterator(...)");
                while (true) {
                    if (it.hasNext()) {
                        oujVar = (ouj) it.next();
                        if (ogo.i(oujVar.a(), a)) {
                            break;
                        }
                    } else {
                        Iterator it2 = otaVar.a.iterator();
                        ogo.d(it2, "iterator(...)");
                        while (true) {
                            if (it2.hasNext()) {
                                oujVar = (ouj) it2.next();
                                if (ogo.i(oujVar.a(), a)) {
                                    break;
                                }
                            } else {
                                oujVar = null;
                                break;
                            }
                        }
                    }
                }
                if (oujVar != null) {
                    oujVar2.a = oujVar.a;
                }
            }
            otaVar.e();
            synchronized (this.f) {
                while (this.h && this.m == null && this.n == null) {
                    try {
                        this.f.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                Throwable th = this.n;
                if (th != null) {
                    throw oyc.a(th);
                }
            }
            return;
        }
        throw new IllegalStateException("Already Executed");
    }

    public final void d(ots otsVar) {
        synchronized (this.f) {
            this.m = otsVar;
            this.j = otsVar.e;
            this.url = otsVar.a.a.g();
            this.f.notifyAll();
        }
    }

    @Override // java.net.HttpURLConnection
    public final void disconnect() {
        if (this.k == null) {
            return;
        }
        this.b.b();
        this.k.g();
    }

    @Override // java.net.URLConnection
    public final int getConnectTimeout() {
        return this.a.v;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
        if ("chunked".equalsIgnoreCase(defpackage.ots.a(r6, "Transfer-Encoding")) == false) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e A[Catch: IOException -> 0x0059, TRY_ENTER, TryCatch #0 {IOException -> 0x0059, blocks: (B:3:0x0002, B:6:0x0015, B:15:0x0028, B:22:0x003e, B:24:0x004c, B:26:0x0052, B:19:0x0036), top: B:31:0x0002 }] */
    @Override // java.net.HttpURLConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InputStream getErrorStream() {
        long parseLong;
        try {
            ots e = e(true);
            int i = oyc.e;
            if (!e.a.b.equals("HEAD")) {
                int i2 = e.d;
                if ((i2 >= 100 && i2 < 200) || i2 == 204 || i2 == 304) {
                    String b = e.f.b("Content-Length");
                    if (b != null) {
                        try {
                            parseLong = Long.parseLong(b);
                        } catch (NumberFormatException unused) {
                        }
                        if (parseLong == -1) {
                        }
                    }
                    parseLong = -1;
                    if (parseLong == -1) {
                    }
                }
                if (e.d >= 400) {
                    return e.g.c();
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int i) {
        try {
            oth a = a();
            if (i >= 0 && i < a.a()) {
                return a.d(i);
            }
        } catch (IOException unused) {
        }
        return null;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderFieldKey(int i) {
        try {
            oth a = a();
            if (i >= 0 && i < a.a()) {
                return a.c(i);
            }
        } catch (IOException unused) {
        }
        return null;
    }

    @Override // java.net.URLConnection
    public final Map getHeaderFields() {
        try {
            return oyc.e(a(), oyc.b(e(true)));
        } catch (IOException unused) {
            return Collections.emptyMap();
        }
    }

    @Override // java.net.URLConnection
    public final InputStream getInputStream() {
        if (this.doInput) {
            ots e = e(false);
            if (e.d < 400) {
                return e.g.c();
            }
            throw new FileNotFoundException(this.url.toString());
        }
        throw new ProtocolException("This protocol does not support input");
    }

    @Override // java.net.HttpURLConnection
    public final boolean getInstanceFollowRedirects() {
        return this.a.h;
    }

    @Override // java.net.URLConnection
    public final OutputStream getOutputStream() {
        otq otqVar = f().b.d;
        if (otqVar != null) {
            if (otqVar instanceof oxz) {
                connect();
                this.b.b();
            }
            oxy oxyVar = (oxy) otqVar;
            if (!oxyVar.f) {
                return oxyVar.e;
            }
            throw new ProtocolException("cannot write request body after response has been read");
        }
        throw new ProtocolException("method does not support a request body: ".concat(String.valueOf(this.method)));
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final Permission getPermission() {
        int L;
        URL url = getURL();
        String host = url.getHost();
        if (url.getPort() != -1) {
            L = url.getPort();
        } else {
            String protocol = url.getProtocol();
            char[] cArr = otj.a;
            L = nxl.L(protocol);
        }
        if (usingProxy()) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress) this.a.k.address();
            host = inetSocketAddress.getHostName();
            L = inetSocketAddress.getPort();
        }
        return new SocketPermission(host + ":" + L, "connect, resolve");
    }

    @Override // java.net.URLConnection
    public final int getReadTimeout() {
        return this.a.w;
    }

    @Override // java.net.URLConnection
    public final Map getRequestProperties() {
        if (!this.connected) {
            return oyc.e(this.l.T(), null);
        }
        throw new IllegalStateException("Cannot access request header fields after connection is set");
    }

    @Override // java.net.URLConnection
    public final String getRequestProperty(String str) {
        if (str == null) {
            return null;
        }
        return this.l.S(str);
    }

    @Override // java.net.HttpURLConnection
    public final int getResponseCode() {
        return e(true).d;
    }

    @Override // java.net.HttpURLConnection
    public final String getResponseMessage() {
        return e(true).c;
    }

    @Override // java.net.URLConnection
    public final void setConnectTimeout(int i) {
        otl otlVar = new otl(this.a);
        otlVar.a(i, TimeUnit.MILLISECONDS);
        this.a = new otm(otlVar);
    }

    @Override // java.net.HttpURLConnection
    public final void setFixedLengthStreamingMode(int i) {
        setFixedLengthStreamingMode(i);
    }

    @Override // java.net.URLConnection
    public final void setIfModifiedSince(long j) {
        super.setIfModifiedSince(j);
        if (this.ifModifiedSince != 0) {
            this.l.V("If-Modified-Since", ((DateFormat) oyc.c.get()).format(new Date(this.ifModifiedSince)));
            return;
        }
        this.l.X("If-Modified-Since");
    }

    @Override // java.net.HttpURLConnection
    public final void setInstanceFollowRedirects(boolean z) {
        otl otlVar = new otl(this.a);
        otlVar.f = z;
        this.a = new otm(otlVar);
    }

    @Override // java.net.URLConnection
    public final void setReadTimeout(int i) {
        otl otlVar = new otl(this.a);
        otlVar.b(i, TimeUnit.MILLISECONDS);
        this.a = new otm(otlVar);
    }

    @Override // java.net.HttpURLConnection
    public final void setRequestMethod(String str) {
        if (oyc.a.contains(str)) {
            this.method = str;
            return;
        }
        String valueOf = String.valueOf(oyc.a);
        throw new ProtocolException("Expected one of " + valueOf + " but was " + str);
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String str, String str2) {
        if (!this.connected) {
            if (str != null) {
                if (str2 == null) {
                    return;
                }
                this.l.V(str, str2);
                return;
            }
            throw new NullPointerException("field == null");
        }
        throw new IllegalStateException("Cannot set request property after connection is made");
    }

    @Override // java.net.HttpURLConnection
    public final boolean usingProxy() {
        if (this.i != null) {
            return true;
        }
        Proxy proxy = this.a.k;
        if (proxy != null && proxy.type() != Proxy.Type.DIRECT) {
            return true;
        }
        return false;
    }

    @Override // java.net.HttpURLConnection
    public final void setFixedLengthStreamingMode(long j) {
        if (!((HttpURLConnection) this).connected) {
            if (this.chunkLength > 0) {
                throw new IllegalStateException("Already in chunked mode");
            }
            if (j >= 0) {
                this.e = j;
                ((HttpURLConnection) this).fixedContentLength = (int) Math.min(j, 2147483647L);
                return;
            }
            throw new IllegalArgumentException("contentLength < 0");
        }
        throw new IllegalStateException("Already connected");
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String str) {
        try {
            if (str == null) {
                return oyc.b(e(true));
            }
            return a().b(str);
        } catch (IOException unused) {
            return null;
        }
    }
}
