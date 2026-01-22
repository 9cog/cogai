package defpackage;

import j$.util.Objects;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: ijc  reason: default package */
/* loaded from: classes.dex */
public final class ijc implements imj {
    private static final ilv a = new ikp(-1, -1);
    private final iib b;
    private final ict d;
    private final idq e;

    public ijc(idq idqVar, ict ictVar, iib iibVar) {
        this.e = idqVar;
        this.d = ictVar;
        this.b = iibVar;
    }

    private static String a(long j) {
        if (j >= 0) {
            return Long.toString(j);
        }
        return "?";
    }

    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, boolean z) {
        boolean z2;
        iom iomVar;
        ilv ilvVar;
        String str;
        String e;
        ino inoVar;
        ijj ijjVar;
        long j;
        long j2;
        ijb ijbVar;
        ijc ijcVar = this;
        PrintWriter printWriter2 = printWriter;
        try {
            boolean z3 = true;
            List<iom> b = ijcVar.e.b(true);
            if (b.isEmpty()) {
                return;
            }
            printWriter2.println("## Fetch progress status report");
            imp a2 = imq.a();
            a2.b('|');
            imo a3 = ina.a();
            int i = 0;
            a3.e(false);
            a2.a = "id";
            a3.b(a2.a());
            a2.a = "progress";
            a2.c(true);
            a2.e(50);
            a3.b(a2.a());
            a2.a = "cur/total bytes";
            a2.e(16);
            a3.b(a2.a());
            a2.a = "%";
            a2.d(8);
            a3.b(a2.a());
            for (iom iomVar2 : b) {
                try {
                    String l = iomVar2.l();
                    try {
                        ily d = ily.d(l);
                        iib iibVar = ijcVar.b;
                        HashSet hashSet = new HashSet();
                        Objects.requireNonNull(hashSet);
                        iibVar.e(new ihz(hashSet, i));
                        iib iibVar2 = ijcVar.b;
                        Iterator it = hashSet.iterator();
                        while (true) {
                            inoVar = null;
                            if (it.hasNext()) {
                                inc incVar = (inc) it.next();
                                if (incVar.b().equals(((ikq) d).a)) {
                                    try {
                                        ijjVar = iibVar2.b(incVar.b(), incVar.a(), z3);
                                        if (ijjVar != null) {
                                            break;
                                        }
                                    } catch (iiv | IOException unused) {
                                        continue;
                                    }
                                }
                            } else {
                                ijjVar = null;
                                break;
                            }
                        }
                        if (ijjVar != null) {
                            try {
                                inoVar = ijjVar.g(d);
                            } catch (IllegalArgumentException unused2) {
                            }
                        }
                        if (inoVar == null) {
                            ilvVar = a;
                            z2 = z3;
                            iomVar = iomVar2;
                        } else {
                            ict ictVar = ijcVar.d;
                            ily o = inoVar.o();
                            boolean m = inoVar.m();
                            if (m) {
                                j = inoVar.d();
                            } else {
                                j = -1;
                            }
                            int i2 = iln.a;
                            File g = ((ips) ictVar.a).g(o);
                            iomVar = iomVar2;
                            long a4 = ((ilg) ictVar.b).a(g);
                            if (ict.a(g, j, a4)) {
                                ijbVar = new ijb(4, a4);
                            } else {
                                File g2 = ((ips) ictVar.a).g(iln.b(o));
                                long a5 = ((ilg) ictVar.b).a(g2);
                                if (ict.a(g2, j, a5)) {
                                    ijbVar = new ijb(3, a5);
                                } else {
                                    File g3 = ((ips) ictVar.a).g(iln.a(o, inoVar.k()));
                                    long a6 = ((ilg) ictVar.b).a(g3);
                                    if (m) {
                                        j2 = hgz.m(inoVar);
                                    } else {
                                        j2 = -1;
                                    }
                                    if (ict.a(g3, j2, a6)) {
                                        ijbVar = new ijb(2, a6);
                                    } else {
                                        z2 = true;
                                        ijbVar = new ijb(1, a6);
                                        ilvVar = new ikp(ijbVar.a, inoVar.d());
                                    }
                                }
                            }
                            z2 = true;
                            ilvVar = new ikp(ijbVar.a, inoVar.d());
                        }
                    } catch (ils unused3) {
                        z2 = z3;
                        iomVar = iomVar2;
                        ilvVar = a;
                    }
                    if (z) {
                        l = ina.k(((ikq) iomVar.f()).a, l);
                    }
                    if (((ikp) ilvVar).c == null) {
                        synchronized (ilvVar) {
                            if (((ikp) ilvVar).c == null) {
                                int c = (int) (ilvVar.c() * 80.0f);
                                if (c < 0) {
                                    e = "?";
                                } else if (c == 80) {
                                    if (((ikp) ilvVar).d == null) {
                                        synchronized (ilvVar) {
                                            if (((ikp) ilvVar).d == null) {
                                                ((ikp) ilvVar).d = ilv.e(80);
                                                if (((ikp) ilvVar).d == null) {
                                                    throw new NullPointerException("fullProgressBar() cannot return null");
                                                }
                                            }
                                        }
                                    }
                                    e = ((ikp) ilvVar).d;
                                } else if (c == 0) {
                                    e = "o";
                                } else {
                                    e = ilv.e(c);
                                }
                                ((ikp) ilvVar).c = e;
                                if (((ikp) ilvVar).c == null) {
                                    throw new NullPointerException("progressBar() cannot return null");
                                }
                            }
                        }
                    }
                    String str2 = ((ikp) ilvVar).c;
                    String str3 = a(((ikp) ilvVar).a) + "/" + a(((ikp) ilvVar).b);
                    float c2 = ilvVar.c() * 100.0f;
                    if (c2 >= 0.0f) {
                        str = String.format(Locale.US, "%.2f", Float.valueOf(c2));
                    } else {
                        str = "?";
                    }
                    a3.c(l, str2, str3, str);
                    z3 = z2;
                    i = 0;
                    ijcVar = this;
                } catch (IOException e2) {
                    e = e2;
                    printWriter2 = printWriter;
                    printWriter2.printf("Error printing progress status report: %s\n", e.getMessage());
                    return;
                }
            }
            printWriter2 = printWriter;
            a3.a().m(printWriter2);
        } catch (IOException e3) {
            e = e3;
        }
    }
}
