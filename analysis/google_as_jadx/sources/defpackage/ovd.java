package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
/* compiled from: PG */
/* renamed from: ovd  reason: default package */
/* loaded from: classes.dex */
public final class ovd implements otk {
    private final otm a;

    public ovd(otm otmVar) {
        this.a = otmVar;
    }

    private final boolean b(IOException iOException, oum oumVar, otp otpVar, boolean z) {
        ouu ouuVar;
        oup oupVar;
        otq otqVar;
        if (!this.a.f) {
            return false;
        }
        if ((z && (((otqVar = otpVar.d) != null && otqVar.c()) || (iOException instanceof FileNotFoundException))) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !((!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException)) : !((iOException instanceof SocketTimeoutException) && !z))) {
            return false;
        }
        oui ouiVar = oumVar.g;
        ogo.b(ouiVar);
        int i = ouiVar.e;
        if (i == 0) {
            if (ouiVar.f != 0 || ouiVar.g != 0) {
                i = 0;
            }
            return false;
        }
        if (ouiVar.h == null) {
            otv otvVar = null;
            if (i <= 1 && ouiVar.f <= 1 && ouiVar.g <= 0 && (oupVar = ouiVar.b.h) != null) {
                synchronized (oupVar) {
                    if (oupVar.j == 0) {
                        if (oty.t(oupVar.a.a.i, ouiVar.a.i)) {
                            otvVar = oupVar.a;
                        }
                    }
                }
            }
            if (otvVar != null) {
                ouiVar.h = otvVar;
            } else {
                out outVar = ouiVar.c;
                if ((outVar == null || !outVar.b()) && (ouuVar = ouiVar.d) != null && !ouuVar.a()) {
                    return false;
                }
            }
        }
        return true;
    }

    private static final int c(ots otsVar, int i) {
        String a = ots.a(otsVar, "Retry-After");
        if (a == null) {
            return i;
        }
        if (new oir("\\d+").a(a)) {
            return Integer.valueOf(a).intValue();
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x0256, code lost:
        r10.h(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x025a, code lost:
        return r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01f7 A[Catch: all -> 0x02ab, TryCatch #2 {all -> 0x02ab, blocks: (B:19:0x0080, B:21:0x0084, B:23:0x008a, B:25:0x009f, B:26:0x00a6, B:27:0x00ad, B:28:0x00ae, B:30:0x00b3, B:32:0x00c1, B:45:0x00e3, B:129:0x022b, B:131:0x022f, B:133:0x0235, B:135:0x0239, B:139:0x024a, B:140:0x0255, B:48:0x00f0, B:51:0x00fa, B:53:0x00fe, B:56:0x0106, B:58:0x010a, B:61:0x0110, B:64:0x0119, B:65:0x011c, B:68:0x012c, B:69:0x0133, B:70:0x0134, B:72:0x013a, B:75:0x013f, B:77:0x0148, B:79:0x014e, B:81:0x0154, B:85:0x015d, B:87:0x0179, B:90:0x0189, B:93:0x0190, B:96:0x0199, B:98:0x01a3, B:102:0x01ac, B:104:0x01c4, B:111:0x01dc, B:115:0x01ed, B:122:0x0202, B:124:0x0213, B:126:0x021d, B:127:0x0222, B:118:0x01f7, B:120:0x01fd, B:159:0x02a3, B:160:0x02aa, B:145:0x0260, B:147:0x026a, B:150:0x027a, B:151:0x027d, B:153:0x027f, B:155:0x028e, B:157:0x029d, B:158:0x02a2), top: B:174:0x0080, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0202 A[Catch: all -> 0x02ab, TryCatch #2 {all -> 0x02ab, blocks: (B:19:0x0080, B:21:0x0084, B:23:0x008a, B:25:0x009f, B:26:0x00a6, B:27:0x00ad, B:28:0x00ae, B:30:0x00b3, B:32:0x00c1, B:45:0x00e3, B:129:0x022b, B:131:0x022f, B:133:0x0235, B:135:0x0239, B:139:0x024a, B:140:0x0255, B:48:0x00f0, B:51:0x00fa, B:53:0x00fe, B:56:0x0106, B:58:0x010a, B:61:0x0110, B:64:0x0119, B:65:0x011c, B:68:0x012c, B:69:0x0133, B:70:0x0134, B:72:0x013a, B:75:0x013f, B:77:0x0148, B:79:0x014e, B:81:0x0154, B:85:0x015d, B:87:0x0179, B:90:0x0189, B:93:0x0190, B:96:0x0199, B:98:0x01a3, B:102:0x01ac, B:104:0x01c4, B:111:0x01dc, B:115:0x01ed, B:122:0x0202, B:124:0x0213, B:126:0x021d, B:127:0x0222, B:118:0x01f7, B:120:0x01fd, B:159:0x02a3, B:160:0x02aa, B:145:0x0260, B:147:0x026a, B:150:0x027a, B:151:0x027d, B:153:0x027f, B:155:0x028e, B:157:0x029d, B:158:0x02a2), top: B:174:0x0080, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x022b A[Catch: all -> 0x02ab, TryCatch #2 {all -> 0x02ab, blocks: (B:19:0x0080, B:21:0x0084, B:23:0x008a, B:25:0x009f, B:26:0x00a6, B:27:0x00ad, B:28:0x00ae, B:30:0x00b3, B:32:0x00c1, B:45:0x00e3, B:129:0x022b, B:131:0x022f, B:133:0x0235, B:135:0x0239, B:139:0x024a, B:140:0x0255, B:48:0x00f0, B:51:0x00fa, B:53:0x00fe, B:56:0x0106, B:58:0x010a, B:61:0x0110, B:64:0x0119, B:65:0x011c, B:68:0x012c, B:69:0x0133, B:70:0x0134, B:72:0x013a, B:75:0x013f, B:77:0x0148, B:79:0x014e, B:81:0x0154, B:85:0x015d, B:87:0x0179, B:90:0x0189, B:93:0x0190, B:96:0x0199, B:98:0x01a3, B:102:0x01ac, B:104:0x01c4, B:111:0x01dc, B:115:0x01ed, B:122:0x0202, B:124:0x0213, B:126:0x021d, B:127:0x0222, B:118:0x01f7, B:120:0x01fd, B:159:0x02a3, B:160:0x02aa, B:145:0x0260, B:147:0x026a, B:150:0x027a, B:151:0x027d, B:153:0x027f, B:155:0x028e, B:157:0x029d, B:158:0x02a2), top: B:174:0x0080, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0256 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.List] */
    @Override // defpackage.otk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ots a(ovb ovbVar) {
        odc odcVar;
        int i;
        oyz oyzVar;
        otv otvVar;
        String a;
        otj otjVar;
        boolean z;
        otq otqVar;
        otq otqVar2;
        otp otpVar;
        otq otqVar3;
        ots otsVar;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        oss ossVar;
        odc odcVar2 = odc.a;
        otp otpVar2 = ovbVar.b;
        ots otsVar2 = null;
        int i2 = 0;
        odc odcVar3 = odcVar2;
        while (true) {
            boolean z2 = true;
            while (true) {
                oum oumVar = ovbVar.a;
                ogo.e(otpVar2, "request");
                if (oumVar.n == null) {
                    synchronized (oumVar) {
                        if (!oumVar.j) {
                            if (oumVar.i) {
                                throw new IllegalStateException("Check failed.");
                            }
                        } else {
                            throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                        }
                    }
                    if (z2) {
                        our ourVar = oumVar.c;
                        otj otjVar2 = otpVar2.a;
                        if (otjVar2.e) {
                            otm otmVar = oumVar.a;
                            oss ossVar2 = otmVar.t;
                            HostnameVerifier hostnameVerifier2 = otmVar.s;
                            sSLSocketFactory = otmVar.a();
                            ossVar = ossVar2;
                            hostnameVerifier = hostnameVerifier2;
                        } else {
                            sSLSocketFactory = null;
                            hostnameVerifier = null;
                            ossVar = null;
                        }
                        String str = otjVar2.c;
                        int i3 = otjVar2.d;
                        otm otmVar2 = oumVar.a;
                        odcVar = odcVar3;
                        i = i2;
                        oumVar.g = new oui(ourVar, new osn(str, i3, otmVar2.j, otmVar2.n, sSLSocketFactory, hostnameVerifier, ossVar, otmVar2.m, otmVar2.k, otmVar2.r, otmVar2.q, otmVar2.l), oumVar);
                    } else {
                        odcVar = odcVar3;
                        i = i2;
                    }
                    try {
                        if (!oumVar.l) {
                            try {
                                ots a2 = ovbVar.a(otpVar2);
                                if (otsVar2 != null) {
                                    otr otrVar = new otr(a2);
                                    otr otrVar2 = new otr(otsVar2);
                                    otrVar2.c = null;
                                    ots a3 = otrVar2.a();
                                    if (a3.g == null) {
                                        otrVar.f = a3;
                                        a2 = otrVar.a();
                                    } else {
                                        throw new IllegalArgumentException("priorResponse.body != null");
                                    }
                                }
                                otsVar2 = a2;
                                oyz oyzVar2 = oumVar.n;
                                if (oyzVar2 != null) {
                                    otvVar = ((oup) oyzVar2.f).a;
                                    oyzVar = oyzVar2;
                                } else {
                                    oyzVar = null;
                                    otvVar = null;
                                }
                                int i4 = otsVar2.d;
                                otp otpVar3 = otsVar2.a;
                                String str2 = otpVar3.b;
                                if (i4 != 307 && i4 != 308) {
                                    if (i4 != 401) {
                                        if (i4 != 421) {
                                            if (i4 != 503) {
                                                if (i4 != 407) {
                                                    if (i4 != 408) {
                                                        switch (i4) {
                                                            case 300:
                                                            case 301:
                                                            case 302:
                                                            case 303:
                                                                break;
                                                            default:
                                                                otpVar2 = null;
                                                                break;
                                                        }
                                                    } else if (this.a.f && (((otqVar3 = otpVar3.d) == null || !otqVar3.c()) && (((otsVar = otsVar2.j) == null || otsVar.d != 408) && c(otsVar2, 0) <= 0))) {
                                                        otpVar = otsVar2.a;
                                                        otpVar2 = otpVar;
                                                    }
                                                } else {
                                                    ogo.b(otvVar);
                                                    if (otvVar.b.type() != Proxy.Type.HTTP) {
                                                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                                                    }
                                                }
                                            } else {
                                                ots otsVar3 = otsVar2.j;
                                                if (otsVar3 == null || otsVar3.d != 503) {
                                                    if (c(otsVar2, Integer.MAX_VALUE) == 0) {
                                                        otpVar = otsVar2.a;
                                                        otpVar2 = otpVar;
                                                    }
                                                }
                                            }
                                        } else {
                                            otq otqVar4 = otpVar3.d;
                                            if (otqVar4 == null || !otqVar4.c()) {
                                                if (oyzVar != null && !ogo.i(((oui) oyzVar.d).a.i.c, ((oup) oyzVar.f).a.a.i.c)) {
                                                    ((oup) oyzVar.f).d();
                                                    otpVar = otsVar2.a;
                                                    otpVar2 = otpVar;
                                                }
                                            }
                                        }
                                        if (otpVar2 == null && ((otqVar2 = otpVar2.d) == null || !otqVar2.c())) {
                                            otu otuVar = otsVar2.g;
                                            if (otuVar != null) {
                                                oty.q(otuVar);
                                            }
                                            i2 = i + 1;
                                            if (i2 <= 20) {
                                                oumVar.h(true);
                                                odcVar3 = odcVar;
                                            } else {
                                                throw new ProtocolException(a.ak(i2, "Too many follow-up requests: "));
                                            }
                                        }
                                    }
                                    otpVar2 = null;
                                    if (otpVar2 == null) {
                                    }
                                }
                                if (this.a.h && (a = ots.a(otsVar2, "Location")) != null) {
                                    oti i5 = otsVar2.a.a.i(a);
                                    if (i5 != null) {
                                        otjVar = i5.a();
                                    } else {
                                        otjVar = null;
                                    }
                                    if (otjVar != null) {
                                        ogo.i(otjVar.b, otsVar2.a.a.b);
                                        oto otoVar = new oto(otsVar2.a);
                                        if (nxl.F(str2)) {
                                            int i6 = otsVar2.d;
                                            ogo.e(str2, "method");
                                            if (!ogo.i(str2, "PROPFIND") && i6 != 308) {
                                                if (i6 == 307) {
                                                    i6 = 307;
                                                } else {
                                                    z = false;
                                                    ogo.e(str2, "method");
                                                    if (ogo.i(str2, "PROPFIND") && i6 != 308 && i6 != 307) {
                                                        otoVar.c("GET", null);
                                                    } else {
                                                        if (!z) {
                                                            otqVar = otsVar2.a.d;
                                                        } else {
                                                            otqVar = null;
                                                        }
                                                        otoVar.c(str2, otqVar);
                                                    }
                                                    if (!z) {
                                                        otoVar.d("Transfer-Encoding");
                                                        otoVar.d("Content-Length");
                                                        otoVar.d("Content-Type");
                                                    }
                                                }
                                            }
                                            z = true;
                                            ogo.e(str2, "method");
                                            if (ogo.i(str2, "PROPFIND")) {
                                            }
                                            if (!z) {
                                            }
                                            otoVar.c(str2, otqVar);
                                            if (!z) {
                                            }
                                        }
                                        if (!oty.t(otsVar2.a.a, otjVar)) {
                                            otoVar.d("Authorization");
                                        }
                                        otoVar.a = otjVar;
                                        otpVar2 = otoVar.a();
                                        if (otpVar2 == null) {
                                        }
                                    }
                                }
                                otpVar2 = null;
                                if (otpVar2 == null) {
                                }
                            } catch (IOException e) {
                                if (b(e, oumVar, otpVar2, !(e instanceof ovn))) {
                                    odcVar3 = obr.an(odcVar, e);
                                    oumVar.h(true);
                                    i2 = i;
                                    z2 = false;
                                } else {
                                    oty.E(e, odcVar);
                                    throw e;
                                }
                            } catch (ous e2) {
                                odc odcVar4 = odcVar;
                                if (b(e2.b, oumVar, otpVar2, false)) {
                                    odcVar3 = obr.an(odcVar4, e2.a);
                                    oumVar.h(true);
                                    z2 = false;
                                    i2 = i;
                                } else {
                                    IOException iOException = e2.a;
                                    oty.E(iOException, odcVar4);
                                    throw iOException;
                                }
                            }
                        } else {
                            throw new IOException("Canceled");
                        }
                    } catch (Throwable th) {
                        oumVar.h(true);
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("Check failed.");
                }
            }
        }
    }
}
