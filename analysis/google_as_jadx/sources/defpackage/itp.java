package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: itp  reason: default package */
/* loaded from: classes.dex */
public final class itp implements irk {
    public static final itl a = new ito(0);
    public static final itl b = new ito(1);
    private static final iht d = new itf();
    public final men c;
    private final boolean e;
    private final mep f;
    private final String g;
    private final itk h;
    private final Map i = new HashMap();
    private final ilm j;
    private final ggp k;

    public itp(itj itjVar) {
        ilm ilmVar = new ilm(lzj.a);
        this.j = ilmVar;
        this.e = itjVar.a;
        mep mepVar = itjVar.e;
        hgz.at(mepVar);
        this.f = mepVar;
        this.c = itjVar.g;
        this.k = itjVar.h;
        String str = itjVar.d;
        hgz.at(str);
        this.g = str;
        itl itlVar = itjVar.f;
        Context context = itjVar.b;
        Executor executor = itjVar.c;
        hgz.at(executor);
        this.h = itlVar.a(context, executor, ilmVar);
    }

    private static man g(mer merVar) {
        return lys.g(merVar.a(), new kza() { // from class: ite
            @Override // defpackage.kza
            public final Object a(Object obj) {
                return new ini(((meo) obj).a.a);
            }
        }, lzj.a);
    }

    @Override // defpackage.irk
    public final ilk a() {
        return this.j;
    }

    @Override // defpackage.irk
    public final synchronized void b(File file) {
        Map map = this.i;
        String absolutePath = file.getAbsolutePath();
        mer merVar = (mer) map.get(absolutePath);
        if (merVar == null) {
            ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/packs/pir/PirDownloadProtocol", "cancel", 374, "PirDownloadProtocol.java")).v("Attempted to cancel unknown request: %s", absolutePath);
        } else {
            merVar.b();
        }
    }

    @Override // defpackage.irk
    public final boolean c(String str) {
        if (!this.e) {
            return false;
        }
        return mgb.k(str);
    }

    @Override // defpackage.irk
    public final boolean d() {
        return this.h.c();
    }

    @Override // defpackage.irk
    public final man e(String str, String str2, File file, inh inhVar, kbj kbjVar) {
        long nextLong = ((SecureRandom) this.k.a).nextLong();
        boolean j = inhVar.j(false);
        ime e = imf.e();
        e.e(j);
        e.c(inhVar.h(false));
        e.d(inhVar.i(false));
        e.b(inhVar.g(false));
        kbjVar.f(str2, e.a());
        String absolutePath = file.getAbsolutePath();
        try {
            if (this.e) {
                if (!mgb.k(str2)) {
                    lwf lwfVar = lwf.INVALID_URI;
                    men menVar = this.c;
                    if (menVar != null) {
                        mns createBuilder = lwl.a.createBuilder();
                        mns createBuilder2 = lwk.a.createBuilder();
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        mnz mnzVar = createBuilder2.b;
                        lwk lwkVar = (lwk) mnzVar;
                        lwkVar.b = 4 | lwkVar.b;
                        lwkVar.g = nextLong;
                        if (!mnzVar.isMutable()) {
                            createBuilder2.o();
                        }
                        mnz mnzVar2 = createBuilder2.b;
                        lwk lwkVar2 = (lwk) mnzVar2;
                        lwkVar2.b |= 8;
                        lwkVar2.h = 0L;
                        if (!mnzVar2.isMutable()) {
                            createBuilder2.o();
                        }
                        lwk lwkVar3 = (lwk) createBuilder2.b;
                        lwkVar3.b |= 16;
                        lwkVar3.i = 0L;
                        mns createBuilder3 = lwi.a.createBuilder();
                        mns createBuilder4 = lwg.a.createBuilder();
                        if (!createBuilder4.b.isMutable()) {
                            createBuilder4.o();
                        }
                        mnz mnzVar3 = createBuilder4.b;
                        lwg lwgVar = (lwg) mnzVar3;
                        lwgVar.d = lwfVar.x;
                        lwgVar.b |= 2;
                        lwb lwbVar = lwb.CREATION;
                        if (!mnzVar3.isMutable()) {
                            createBuilder4.o();
                        }
                        lwg lwgVar2 = (lwg) createBuilder4.b;
                        lwgVar2.c = lwbVar.k;
                        lwgVar2.b |= 1;
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        lwi lwiVar = (lwi) createBuilder3.b;
                        lwg lwgVar3 = (lwg) createBuilder4.m();
                        lwgVar3.getClass();
                        lwiVar.c = lwgVar3;
                        lwiVar.b = 2;
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        lwk lwkVar4 = (lwk) createBuilder2.b;
                        lwi lwiVar2 = (lwi) createBuilder3.m();
                        lwiVar2.getClass();
                        lwkVar4.d = lwiVar2;
                        lwkVar4.c = 7;
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        lwl lwlVar = (lwl) createBuilder.b;
                        lwk lwkVar5 = (lwk) createBuilder2.m();
                        lwkVar5.getClass();
                        lwlVar.c = lwkVar5;
                        lwlVar.b = 1;
                        menVar.c((lwl) createBuilder.m());
                    }
                    nqj nqjVar = new nqj();
                    nqjVar.a = "Invalid PIR url: " + mgb.j(str2);
                    nqjVar.c = lwf.INVALID_URI;
                    throw new mel(nqjVar);
                }
                try {
                    Uri parse = Uri.parse(str2);
                    String scheme = parse.getScheme();
                    hgz.at(scheme);
                    String host = parse.getHost();
                    hgz.at(host);
                    int port = parse.getPort();
                    String path = parse.getPath();
                    hgz.at(path);
                    if (path.startsWith("/")) {
                        String[] split = path.substring(1).split("/", 4);
                        if (split.length >= 3) {
                            try {
                                meu a2 = meu.a(str2, scheme, host, port, split[0], split[1], Integer.parseInt(split[2]));
                                String b2 = a2.b();
                                if (b2 == null) {
                                    synchronized (this) {
                                        mer merVar = (mer) this.i.get(absolutePath);
                                        if (merVar != null) {
                                            ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/pir/PirDownloadProtocol", "download", 182, "PirDownloadProtocol.java")).v("Request is already being executed for key: %s", absolutePath);
                                            return g(merVar);
                                        }
                                        meq a3 = this.f.a();
                                        a3.d = this.g;
                                        a3.e = a2;
                                        a3.k = new nzl(file, (byte[]) null);
                                        a3.h = 100;
                                        a3.g = nextLong;
                                        a3.f = new itg(this, absolutePath, kbjVar, file);
                                        a3.i = d;
                                        this.h.b(a3, j);
                                        mer a4 = a3.a();
                                        this.i.put(absolutePath, a4);
                                        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/pir/PirDownloadProtocol", "download", 241, "PirDownloadProtocol.java")).v("Scheduling task %s", a4);
                                        this.h.a(a4);
                                        return g(a4);
                                    }
                                }
                                throw new IllegalArgumentException(b2);
                            } catch (NumberFormatException e2) {
                                throw new IllegalArgumentException("PIR Uri had non-integer entry index", e2);
                            }
                        }
                        throw new IllegalArgumentException("PIR Uri lacked valid database name/version/entry");
                    }
                    throw new IllegalArgumentException("PIR Uri path did not start with /");
                } catch (Exception e3) {
                    throw new IllegalArgumentException("Exception while attempting to parse URL", e3);
                }
            }
            nqj nqjVar2 = new nqj();
            nqjVar2.a = "Attempted download, but protocol was disabled.";
            nqjVar2.c = lwf.INTERNAL_ERROR;
            throw new mel(nqjVar2);
        } catch (IOException e4) {
            kbjVar.d(str2, file, e4);
            return mgb.H(e4);
        }
    }

    public final synchronized void f(String str) {
        this.i.remove(str);
    }
}
