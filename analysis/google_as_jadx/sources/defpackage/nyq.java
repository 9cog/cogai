package defpackage;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.URI;
import java.security.cert.Certificate;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
/* compiled from: PG */
/* renamed from: nyq  reason: default package */
/* loaded from: classes.dex */
final class nyq implements Runnable {
    final /* synthetic */ CountDownLatch a;
    final /* synthetic */ CyclicBarrier b;
    final /* synthetic */ nyc c;
    final /* synthetic */ CountDownLatch d;
    final /* synthetic */ nyu e;

    public nyq(nyu nyuVar, CountDownLatch countDownLatch, CyclicBarrier cyclicBarrier, nyc nycVar, CountDownLatch countDownLatch2) {
        this.a = countDownLatch;
        this.b = cyclicBarrier;
        this.c = nycVar;
        this.d = countDownLatch2;
        this.e = nyuVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e0, code lost:
        r7 = new defpackage.oyj();
        r7.N(r15, 0, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e9, code lost:
        if (r8 >= r9) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00eb, code lost:
        r3 = r15.codePointAt(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ef, code lost:
        r17 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f3, code lost:
        if (r3 != 37) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f5, code lost:
        r3 = r8 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f7, code lost:
        if (r3 >= r9) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fb, code lost:
        r4 = defpackage.oaj.a(r15.charAt(r8 + 1));
        r3 = defpackage.oaj.a(r15.charAt(r3));
        r18 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0110, code lost:
        if (r4 == (-1)) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0112, code lost:
        if (r3 == (-1)) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0114, code lost:
        r7.I((r4 << 4) + r3);
        r8 = r3;
        r3 = 37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011f, code lost:
        r3 = 37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0122, code lost:
        r18 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0125, code lost:
        r18 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0127, code lost:
        r7.O(r3);
        r8 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012c, code lost:
        r8 = r8 + java.lang.Character.charCount(r3);
        r4 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0134, code lost:
        r3 = r7.l();
     */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0647 A[Catch: all -> 0x0684, Exception -> 0x0686, nkg -> 0x0688, TRY_ENTER, TryCatch #19 {nkg -> 0x0688, Exception -> 0x0686, all -> 0x0684, blocks: (B:174:0x0385, B:176:0x038b, B:178:0x0397, B:180:0x039e, B:182:0x03ad, B:184:0x03b8, B:186:0x03d3, B:188:0x03e3, B:190:0x03f8, B:193:0x0406, B:195:0x0413, B:197:0x0421, B:198:0x0424, B:200:0x042a, B:202:0x042e, B:204:0x043e, B:214:0x0467, B:216:0x0494, B:218:0x049c, B:220:0x04a9, B:222:0x04b3, B:228:0x04d6, B:223:0x04b8, B:224:0x04c7, B:205:0x0441, B:207:0x044b, B:208:0x044e, B:210:0x0458, B:211:0x045b, B:213:0x0465, B:225:0x04c8, B:226:0x04d3, B:194:0x040a, B:191:0x03fc, B:183:0x03b2, B:179:0x039c, B:44:0x00fb, B:47:0x0114, B:52:0x012c, B:51:0x0127, B:300:0x0647, B:301:0x064a, B:302:0x065b, B:53:0x0134, B:55:0x0142, B:57:0x014a, B:59:0x0152, B:117:0x021a, B:121:0x0227, B:123:0x022d, B:125:0x0231, B:129:0x0265, B:130:0x028a, B:131:0x028e, B:132:0x0293, B:133:0x0294, B:135:0x02c5, B:136:0x02e0, B:138:0x02f7, B:140:0x02ff, B:142:0x0307, B:144:0x0310, B:155:0x033c, B:158:0x0344, B:159:0x034c, B:161:0x0354, B:163:0x035a, B:164:0x0360, B:165:0x036b, B:166:0x036c, B:172:0x0380, B:266:0x0594, B:267:0x0599, B:272:0x05bc, B:273:0x05bf, B:274:0x05de, B:271:0x05a4, B:277:0x05eb, B:278:0x05f6, B:275:0x05df, B:276:0x05ea, B:147:0x0316, B:148:0x0319, B:149:0x0324, B:150:0x0325, B:151:0x0330, B:152:0x0331, B:154:0x0339, B:279:0x05f7, B:280:0x0602, B:281:0x0603, B:282:0x060a, B:283:0x060b, B:284:0x0612, B:285:0x0613, B:286:0x061e, B:287:0x061f, B:288:0x062c, B:62:0x0162, B:65:0x016e, B:70:0x0178, B:72:0x017c, B:74:0x0182, B:75:0x0185, B:81:0x0191, B:82:0x0198, B:83:0x01a0, B:87:0x01a7, B:89:0x01b1, B:93:0x01bd, B:94:0x01c0, B:95:0x01d8, B:96:0x01dd, B:97:0x01e2, B:99:0x01e5, B:103:0x01f7, B:105:0x01fd, B:110:0x020a, B:54:0x013b, B:289:0x062d, B:290:0x0636, B:303:0x065c, B:304:0x0683), top: B:356:0x004d }] */
    /* JADX WARN: Type inference failed for: r3v25, types: [java.util.List, java.lang.Object] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th;
        ozc ozcVar;
        Exception exc;
        ozc ozcVar2;
        nkg nkgVar;
        ozc ozcVar3;
        nyu nyuVar;
        nhg nhgVar;
        Socket socket;
        IOException iOException;
        Socket socket2;
        Socket createSocket;
        ozi d;
        oyk br;
        oai oaiVar;
        String hostName;
        String substring;
        String str;
        String lowerCase;
        int i;
        Socket socket3;
        int i2;
        int i3;
        SSLSession sSLSession;
        SSLSocket sSLSocket;
        boolean z;
        njt njtVar;
        char c;
        String str2;
        int port;
        String[] strArr;
        List list;
        List list2;
        nzt nztVar;
        String str3;
        ozc ozcVar4 = new ozc(new nyp());
        int i4 = 0;
        try {
            try {
                try {
                    try {
                        this.a.await();
                        this.b.await(1000L, TimeUnit.MILLISECONDS);
                    } catch (Throwable th2) {
                        th = th2;
                        nyu nyuVar2 = this.e;
                        nyuVar2.n = new nyt(nyuVar2, new oae(ozcVar4));
                        this.d.countDown();
                        throw th;
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (BrokenBarrierException | TimeoutException unused2) {
                    this.e.l(0, nzw.INTERNAL_ERROR, nkf.k.f("Timed out waiting for second handshake thread. The transport executor pool may have run out of threads"));
                    nyu nyuVar3 = this.e;
                    nyuVar3.n = new nyt(nyuVar3, new oae(ozcVar4));
                    this.d.countDown();
                }
                nyuVar = this.e;
                nhgVar = nyuVar.E;
            } catch (nkg e) {
                e = e;
                ozcVar3 = ozcVar4;
                nkgVar = e;
                ozcVar4 = ozcVar3;
                this.e.l(0, nzw.INTERNAL_ERROR, nkgVar.a);
                nyu nyuVar32 = this.e;
                nyuVar32.n = new nyt(nyuVar32, new oae(ozcVar4));
                this.d.countDown();
            } catch (Exception e2) {
                e = e2;
                ozcVar2 = ozcVar4;
                exc = e;
                ozcVar4 = ozcVar2;
                this.e.a(exc);
                nyu nyuVar322 = this.e;
                nyuVar322.n = new nyt(nyuVar322, new oae(ozcVar4));
                this.d.countDown();
            } catch (Throwable th3) {
                th = th3;
                ozcVar = ozcVar4;
                th = th;
                ozcVar4 = ozcVar;
                nyu nyuVar22 = this.e;
                nyuVar22.n = new nyt(nyuVar22, new oae(ozcVar4));
                this.d.countDown();
                throw th;
            }
            try {
                if (nhgVar == null) {
                    socket3 = nyuVar.s.createSocket(nyuVar.b.getAddress(), this.e.b.getPort());
                } else {
                    SocketAddress socketAddress = nhgVar.a;
                    if (socketAddress instanceof InetSocketAddress) {
                        InetSocketAddress inetSocketAddress = nhgVar.b;
                        String str4 = nhgVar.c;
                        String str5 = nhgVar.d;
                        try {
                            if (((InetSocketAddress) socketAddress).getAddress() != null) {
                                try {
                                    createSocket = nyuVar.s.createSocket(((InetSocketAddress) socketAddress).getAddress(), ((InetSocketAddress) socketAddress).getPort());
                                } catch (IOException e3) {
                                    iOException = e3;
                                    socket = null;
                                    socket2 = socket;
                                    if (socket2 != null) {
                                    }
                                    throw new nkg(nkf.k.f("Failed trying to connect with proxy").e(iOException));
                                }
                            } else {
                                createSocket = nyuVar.s.createSocket(((InetSocketAddress) socketAddress).getHostName(), ((InetSocketAddress) socketAddress).getPort());
                            }
                            try {
                                createSocket.setTcpNoDelay(true);
                                createSocket.setSoTimeout(nyuVar.F);
                                d = oyt.d(createSocket);
                                br = obr.br(oyt.b(createSocket));
                                oaiVar = new oai();
                                oaiVar.a = "https";
                                hostName = inetSocketAddress.getHostName();
                            } catch (IOException e4) {
                                e = e4;
                            }
                            try {
                                if (hostName != null) {
                                    int length = hostName.length();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < length) {
                                            if (hostName.charAt(i5) == '%') {
                                                break;
                                            }
                                            i5++;
                                            i4 = 0;
                                        } else {
                                            substring = hostName.substring(i4, length);
                                            break;
                                        }
                                    }
                                    if (substring.startsWith("[") && substring.endsWith("]")) {
                                        InetAddress b = oai.b(substring, substring.length() - 1);
                                        if (b == null) {
                                            str = hostName;
                                            lowerCase = null;
                                            break;
                                        }
                                        byte[] address = b.getAddress();
                                        if (address.length == 16) {
                                            int i6 = -1;
                                            int i7 = 0;
                                            int i8 = 0;
                                            while (i8 < address.length) {
                                                int i9 = i8;
                                                String str6 = hostName;
                                                while (i9 < 16 && address[i9] == 0 && address[i9 + 1] == 0) {
                                                    i9 += 2;
                                                }
                                                int i10 = i9 - i8;
                                                if (i10 > i7) {
                                                    i3 = i10;
                                                } else {
                                                    i3 = i7;
                                                }
                                                if (i10 > i7) {
                                                    i6 = i8;
                                                }
                                                i8 = i9 + 2;
                                                hostName = str6;
                                                i7 = i3;
                                            }
                                            str = hostName;
                                            oyj oyjVar = new oyj();
                                            int i11 = 0;
                                            while (i11 < address.length) {
                                                if (i11 == i6) {
                                                    oyjVar.I(58);
                                                    i11 += i7;
                                                    i2 = i6;
                                                    if (i11 == 16) {
                                                        oyjVar.I(58);
                                                    }
                                                } else {
                                                    i2 = i6;
                                                    if (i11 > 0) {
                                                        oyjVar.I(58);
                                                    }
                                                    oyjVar.Q((address[i11 + 1] & 255) | ((address[i11] & 255) << 8));
                                                    i11 += 2;
                                                    address = address;
                                                }
                                                i6 = i2;
                                            }
                                            lowerCase = oyjVar.l();
                                        } else {
                                            throw new AssertionError();
                                        }
                                    } else {
                                        str = hostName;
                                        try {
                                            lowerCase = IDN.toASCII(substring).toLowerCase(Locale.US);
                                            if (!lowerCase.isEmpty()) {
                                                for (int i12 = 0; i12 < lowerCase.length(); i12++) {
                                                    char charAt = lowerCase.charAt(i12);
                                                    if (charAt > 31 && charAt < 127 && " #%/:?@[\\]".indexOf(charAt) == -1) {
                                                    }
                                                }
                                            }
                                        } catch (IllegalArgumentException unused3) {
                                        }
                                        lowerCase = null;
                                        break;
                                    }
                                    if (lowerCase != null) {
                                        oaiVar.b = lowerCase;
                                        int port2 = inetSocketAddress.getPort();
                                        if (port2 > 0 && port2 <= 65535) {
                                            oaiVar.c = port2;
                                            if (oaiVar.a != null) {
                                                if (oaiVar.b != null) {
                                                    oaj oajVar = new oaj(oaiVar);
                                                    nzl nzlVar = new nzl();
                                                    obr.a("Host", oajVar.a + ":" + oajVar.b, nzlVar);
                                                    obr.a("User-Agent", nyuVar.d, nzlVar);
                                                    if (str4 != null && str5 != null) {
                                                        try {
                                                            obr.a("Proxy-Authorization", "Basic " + oym.f(a.ap(str5, str4, ":").getBytes("ISO-8859-1")).c(), nzlVar);
                                                        } catch (UnsupportedEncodingException unused4) {
                                                            throw new AssertionError();
                                                        }
                                                    }
                                                    ?? r3 = nzlVar.a;
                                                    String[] strArr2 = (String[]) r3.toArray(new String[r3.size()]);
                                                    br.S(String.format(Locale.US, "CONNECT %s:%d HTTP/1.1", oajVar.a, Integer.valueOf(oajVar.b)));
                                                    br.S("\r\n");
                                                    int b2 = obr.b(strArr2);
                                                    for (int i13 = 0; i13 < b2; i13++) {
                                                        br.S(obr.c(i13, strArr2));
                                                        br.S(": ");
                                                        br.S(obr.d(i13, strArr2));
                                                        br.S("\r\n");
                                                    }
                                                    br.S("\r\n");
                                                    br.flush();
                                                    String f = nyu.f(d);
                                                    if (f.startsWith("HTTP/1.")) {
                                                        i = 9;
                                                        if (f.length() >= 9 && f.charAt(8) == ' ') {
                                                            int charAt2 = f.charAt(7) - '0';
                                                            if (charAt2 == 0) {
                                                                nzt nztVar2 = nzt.HTTP_1_0;
                                                            } else if (charAt2 == 1) {
                                                                nzt nztVar3 = nzt.HTTP_1_0;
                                                            } else {
                                                                throw new ProtocolException("Unexpected status line: ".concat(f));
                                                            }
                                                        } else {
                                                            throw new ProtocolException("Unexpected status line: ".concat(f));
                                                        }
                                                    } else if (f.startsWith("ICY ")) {
                                                        nzt nztVar4 = nzt.HTTP_1_0;
                                                        i = 4;
                                                    } else {
                                                        throw new ProtocolException("Unexpected status line: ".concat(f));
                                                    }
                                                    int i14 = i + 3;
                                                    if (f.length() >= i14) {
                                                        try {
                                                            int parseInt = Integer.parseInt(f.substring(i, i14));
                                                            String str7 = "";
                                                            if (f.length() > i14) {
                                                                if (f.charAt(i14) == ' ') {
                                                                    str7 = f.substring(i + 4);
                                                                } else {
                                                                    throw new ProtocolException("Unexpected status line: ".concat(f));
                                                                }
                                                            }
                                                            do {
                                                            } while (!nyu.f(d).equals(""));
                                                            if (parseInt >= 200 && parseInt < 300) {
                                                                createSocket.setSoTimeout(0);
                                                                socket3 = createSocket;
                                                            } else {
                                                                oyj oyjVar2 = new oyj();
                                                                try {
                                                                    createSocket.shutdownOutput();
                                                                    d.b(oyjVar2, 1024L);
                                                                } catch (IOException e5) {
                                                                    oyjVar2.R("Unable to read body: " + e5.toString());
                                                                }
                                                                try {
                                                                    createSocket.close();
                                                                } catch (IOException unused5) {
                                                                }
                                                                throw new nkg(nkf.k.f(String.format(Locale.US, "Response returned from proxy was not successful (expected 2xx, got %d %s). Response body:\n%s", Integer.valueOf(parseInt), str7, oyjVar2.l())));
                                                            }
                                                        } catch (NumberFormatException unused6) {
                                                            throw new ProtocolException("Unexpected status line: ".concat(f));
                                                        }
                                                    } else {
                                                        throw new ProtocolException("Unexpected status line: ".concat(f));
                                                    }
                                                } else {
                                                    throw new IllegalStateException("host == null");
                                                }
                                            } else {
                                                throw new IllegalStateException("scheme == null");
                                            }
                                        } else {
                                            throw new IllegalArgumentException(a.ak(port2, "unexpected port: "));
                                        }
                                    } else {
                                        throw new IllegalArgumentException("unexpected host: ".concat(str));
                                    }
                                } else {
                                    throw new IllegalArgumentException("host == null");
                                }
                            } catch (IOException e6) {
                                e = e6;
                                iOException = e;
                                socket2 = createSocket;
                                if (socket2 != null) {
                                    nrh.g(socket2);
                                }
                                throw new nkg(nkf.k.f("Failed trying to connect with proxy").e(iOException));
                            }
                        } catch (IOException e7) {
                            socket = null;
                            iOException = e7;
                        }
                    } else {
                        throw new nkg(nkf.j.f("Unsupported SocketAddress implementation " + String.valueOf(this.e.E.a.getClass())));
                    }
                }
                nyu nyuVar4 = this.e;
                SSLSocketFactory sSLSocketFactory = nyuVar4.t;
                if (sSLSocketFactory != null) {
                    URI e8 = nrh.e(nyuVar4.c);
                    if (e8.getHost() != null) {
                        str2 = e8.getHost();
                    } else {
                        str2 = nyuVar4.c;
                    }
                    nyu nyuVar5 = this.e;
                    URI e9 = nrh.e(nyuVar5.c);
                    if (e9.getPort() != -1) {
                        port = e9.getPort();
                    } else {
                        port = nyuVar5.b.getPort();
                    }
                    nzj nzjVar = this.e.w;
                    int i15 = nyz.b;
                    a.x(socket3, "socket");
                    a.x(nzjVar, "spec");
                    SSLSocket sSLSocket2 = (SSLSocket) sSLSocketFactory.createSocket(socket3, str2, port, true);
                    if (nzjVar.c != null) {
                        strArr = (String[]) nzv.b(String.class, nzjVar.c, sSLSocket2.getEnabledCipherSuites());
                    } else {
                        strArr = null;
                    }
                    String[] strArr3 = (String[]) nzv.b(String.class, nzjVar.d, sSLSocket2.getEnabledProtocols());
                    nzi nziVar = new nzi(nzjVar);
                    if (strArr == null) {
                        nziVar.b = null;
                    } else {
                        nziVar.b = (String[]) strArr.clone();
                    }
                    if (strArr3 == null) {
                        list = null;
                        nziVar.c = null;
                    } else {
                        list = null;
                        nziVar.c = (String[]) strArr3.clone();
                    }
                    nzj nzjVar2 = new nzj(nziVar);
                    sSLSocket2.setEnabledProtocols(nzjVar2.d);
                    String[] strArr4 = nzjVar2.c;
                    if (strArr4 != null) {
                        sSLSocket2.setEnabledCipherSuites(strArr4);
                    }
                    nyx nyxVar = nyx.b;
                    if (nzjVar.e) {
                        list2 = nyz.a;
                    } else {
                        list2 = list;
                    }
                    String b3 = nyxVar.b(sSLSocket2, str2, list2);
                    List list3 = nyz.a;
                    if (b3.equals(nzt.HTTP_1_0.e)) {
                        nztVar = nzt.HTTP_1_0;
                    } else if (b3.equals(nzt.HTTP_1_1.e)) {
                        nztVar = nzt.HTTP_1_1;
                    } else if (b3.equals(nzt.HTTP_2.e)) {
                        nztVar = nzt.HTTP_2;
                    } else if (b3.equals(nzt.SPDY_3.e)) {
                        nztVar = nzt.SPDY_3;
                    } else {
                        throw new IOException("Unexpected protocol: ".concat(b3));
                    }
                    hgz.aq(list3.contains(nztVar), "Only " + String.valueOf(nyz.a) + " are supported, but negotiated protocol is %s", b3);
                    nzm nzmVar = nzm.a;
                    if (str2.startsWith("[") && str2.endsWith("]")) {
                        str3 = str2.substring(1, str2.length() - 1);
                    } else {
                        str3 = str2;
                    }
                    if (nzmVar.verify(str3, sSLSocket2.getSession())) {
                        sSLSession = sSLSocket2.getSession();
                        sSLSocket = sSLSocket2;
                    } else {
                        throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(String.valueOf(str2)));
                    }
                } else {
                    sSLSession = null;
                    sSLSocket = socket3;
                }
                sSLSocket.setTcpNoDelay(true);
                ozcVar4 = new ozc(oyt.d(sSLSocket));
                try {
                    nyc nycVar = this.c;
                    ozg b4 = oyt.b(sSLSocket);
                    if (nycVar.f == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hgz.an(z, "AsyncSink's becomeConnected should only be called once.");
                    nycVar.f = b4;
                    a.x(sSLSocket, "socket");
                    nycVar.g = sSLSocket;
                    nyu nyuVar6 = this.e;
                    nfq nfqVar = new nfq(nyuVar6.o);
                    nfqVar.b(nhe.a, sSLSocket.getRemoteSocketAddress());
                    nfqVar.b(nhe.b, sSLSocket.getLocalSocketAddress());
                    nfqVar.b(nhe.c, sSLSession);
                    nfr nfrVar = nra.a;
                    if (sSLSession == null) {
                        njtVar = njt.NONE;
                    } else {
                        njtVar = njt.PRIVACY_AND_INTEGRITY;
                    }
                    nfqVar.b(nfrVar, njtVar);
                    nyuVar6.o = nfqVar.a();
                    nyu nyuVar7 = this.e;
                    nyuVar7.n = new nyt(nyuVar7, new oae(ozcVar4));
                    this.d.countDown();
                    synchronized (this.e.j) {
                        a.x(sSLSocket, "socket");
                        if (sSLSession != null) {
                            sSLSession.getCipherSuite();
                            Certificate[] localCertificates = sSLSession.getLocalCertificates();
                            if (localCertificates != null) {
                                c = 0;
                                Certificate certificate = localCertificates[0];
                            } else {
                                c = 0;
                            }
                            try {
                                Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                                if (peerCertificates != null) {
                                    Certificate certificate2 = peerCertificates[c];
                                }
                            } catch (SSLPeerUnverifiedException e10) {
                                nhl.a.logp(Level.FINE, "io.grpc.InternalChannelz$Tls", "<init>", String.format("Peer cert not available for peerHost=%s", sSLSession.getPeerHost()), (Throwable) e10);
                            }
                        }
                    }
                } catch (nkg e11) {
                    nkgVar = e11;
                    this.e.l(0, nzw.INTERNAL_ERROR, nkgVar.a);
                    nyu nyuVar3222 = this.e;
                    nyuVar3222.n = new nyt(nyuVar3222, new oae(ozcVar4));
                    this.d.countDown();
                } catch (Exception e12) {
                    exc = e12;
                    this.e.a(exc);
                    nyu nyuVar32222 = this.e;
                    nyuVar32222.n = new nyt(nyuVar32222, new oae(ozcVar4));
                    this.d.countDown();
                }
            } catch (nkg e13) {
                e = e13;
                nkgVar = e;
                ozcVar4 = ozcVar3;
                this.e.l(0, nzw.INTERNAL_ERROR, nkgVar.a);
                nyu nyuVar322222 = this.e;
                nyuVar322222.n = new nyt(nyuVar322222, new oae(ozcVar4));
                this.d.countDown();
            } catch (Exception e14) {
                e = e14;
                exc = e;
                ozcVar4 = ozcVar2;
                this.e.a(exc);
                nyu nyuVar3222222 = this.e;
                nyuVar3222222.n = new nyt(nyuVar3222222, new oae(ozcVar4));
                this.d.countDown();
            } catch (Throwable th4) {
                th = th4;
                th = th;
                ozcVar4 = ozcVar;
                nyu nyuVar222 = this.e;
                nyuVar222.n = new nyt(nyuVar222, new oae(ozcVar4));
                this.d.countDown();
                throw th;
            }
        } catch (nkg e15) {
            nkgVar = e15;
            ozcVar3 = ozcVar4;
            ozcVar4 = ozcVar3;
            this.e.l(0, nzw.INTERNAL_ERROR, nkgVar.a);
            nyu nyuVar32222222 = this.e;
            nyuVar32222222.n = new nyt(nyuVar32222222, new oae(ozcVar4));
            this.d.countDown();
        } catch (Exception e16) {
            exc = e16;
            ozcVar2 = ozcVar4;
            ozcVar4 = ozcVar2;
            this.e.a(exc);
            nyu nyuVar322222222 = this.e;
            nyuVar322222222.n = new nyt(nyuVar322222222, new oae(ozcVar4));
            this.d.countDown();
        } catch (Throwable th5) {
            th = th5;
            ozcVar = ozcVar4;
            ozcVar4 = ozcVar;
            nyu nyuVar2222 = this.e;
            nyuVar2222.n = new nyt(nyuVar2222, new oae(ozcVar4));
            this.d.countDown();
            throw th;
        }
    }
}
