package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.StatFs;
import android.util.Pair;
import j$.util.Objects;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ieq  reason: default package */
/* loaded from: classes.dex */
public final class ieq {
    public final Context a;
    public final lab b;
    public final ihb c;
    public final kzi d;
    public final iez e;
    public final Executor f;
    public final huz g;
    final HashMap h = new HashMap();
    public final nzn i;

    public ieq(Context context, lab labVar, nzn nznVar, ihb ihbVar, kzi kziVar, iez iezVar, Executor executor, huz huzVar) {
        this.a = context;
        this.b = labVar;
        this.i = nznVar;
        this.c = ihbVar;
        this.d = kziVar;
        this.e = iezVar;
        this.f = executor;
        this.g = huzVar;
        izc.j(executor);
    }

    public final man a(String str, final hvs hvsVar, final int i, final long j, final String str2, final Uri uri, final String str3, final long j2, final hvl hvlVar, final iep iepVar, final int i2, final List list, final mmm mmmVar) {
        return knj.D(b(uri), new lzc() { // from class: iej
            @Override // defpackage.lzc
            public final man a(Object obj) {
                kzi kziVar = (kzi) obj;
                if (kziVar.e()) {
                    return (man) kziVar.b();
                }
                final mmm mmmVar2 = mmmVar;
                final List list2 = list;
                final int i3 = i2;
                final hvl hvlVar2 = hvlVar;
                final long j3 = j2;
                final String str4 = str3;
                final String str5 = str2;
                final long j4 = j;
                final int i4 = i;
                final hvs hvsVar2 = hvsVar;
                iep iepVar2 = iepVar;
                final Uri uri2 = uri;
                final ieq ieqVar = ieq.this;
                lzc lzcVar = new lzc() { // from class: ieo
                    @Override // defpackage.lzc
                    public final man a(Object obj2) {
                        long j5;
                        float min;
                        Object obj3;
                        String str6;
                        Object obj4;
                        lgq lgqVar;
                        Object obj5;
                        File e;
                        int C;
                        Void r1 = (Void) obj2;
                        Uri uri3 = uri2;
                        ieq ieqVar2 = ieq.this;
                        String str7 = str4;
                        if (str7.startsWith("http")) {
                            ieqVar2.g.j();
                            if (!str7.startsWith("https")) {
                                iey.e("%s: File url = %s is not secure", "MddFileDownloader", str7);
                                kob a = huu.a();
                                a.d = hut.INSECURE_URL_ERROR;
                                return mgb.H(a.a());
                            }
                        }
                        try {
                            j5 = ieqVar2.i.h(uri3);
                        } catch (IOException unused) {
                            j5 = 0;
                        }
                        try {
                            Context context = ieqVar2.a;
                            long j6 = j3 - j5;
                            huz huzVar = ieqVar2.g;
                            huzVar.s();
                            boolean n = hjl.n(str7, new lmy("inlinefile"));
                            hvl hvlVar3 = hvlVar2;
                            char c = 65535;
                            if (!n || j6 != 0) {
                                StatFs statFs = new StatFs(context.getFilesDir().getAbsolutePath());
                                long availableBlocks = (statFs.getAvailableBlocks() * statFs.getBlockSize()) - j6;
                                huzVar.u();
                                float blockCount = ((float) (statFs.getBlockCount() * statFs.getBlockSize())) * 0.1f;
                                huzVar.e();
                                double min2 = Math.min(blockCount, 5.24288E8f);
                                if (hvlVar3 != null) {
                                    int C2 = a.C(hvlVar3.c);
                                    if (C2 == 0) {
                                        C2 = 1;
                                    }
                                    int i5 = C2 - 1;
                                    if (i5 != 1) {
                                        if (i5 == 2) {
                                            huzVar.u();
                                            huzVar.f();
                                            min = Math.min(blockCount, 2097152.0f);
                                        }
                                    } else {
                                        huzVar.u();
                                        huzVar.g();
                                        min = Math.min(blockCount, 1.048576E8f);
                                    }
                                    min2 = min;
                                }
                                if (availableBlocks <= min2) {
                                    kob a2 = huu.a();
                                    a2.d = hut.LOW_DISK_ERROR;
                                    throw a2.a();
                                }
                            }
                            ieqVar2.g.w();
                            ihb ihbVar = ieqVar2.c;
                            iez iezVar = ieqVar2.e;
                            mns createBuilder = hvn.a.createBuilder();
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            hvs hvsVar3 = hvsVar2;
                            mnz mnzVar = createBuilder.b;
                            hvn hvnVar = (hvn) mnzVar;
                            hvsVar3.getClass();
                            hvnVar.c = hvsVar3;
                            hvnVar.b |= 1;
                            if (!mnzVar.isMutable()) {
                                createBuilder.o();
                            }
                            long j7 = j4;
                            mnz mnzVar2 = createBuilder.b;
                            hvn hvnVar2 = (hvn) mnzVar2;
                            hvnVar2.b |= 2;
                            hvnVar2.d = j7;
                            if (!mnzVar2.isMutable()) {
                                createBuilder.o();
                            }
                            String str8 = str5;
                            mnz mnzVar3 = createBuilder.b;
                            hvn hvnVar3 = (hvn) mnzVar3;
                            str8.getClass();
                            hvnVar3.b |= 4;
                            hvnVar3.e = str8;
                            if (!mnzVar3.isMutable()) {
                                createBuilder.o();
                            }
                            int i6 = i4;
                            hvn hvnVar4 = (hvn) createBuilder.b;
                            hvnVar4.b |= 8;
                            hvnVar4.f = i6;
                            hvn hvnVar5 = (hvn) createBuilder.m();
                            synchronized (ihbVar.b) {
                                if (!ihbVar.c.containsKey(hvnVar5)) {
                                    HashMap hashMap = ihbVar.c;
                                    iha ihaVar = new iha(ihbVar.a, iezVar, hvnVar5);
                                    Objects.requireNonNull(ihbVar.e);
                                    hashMap.put(hvnVar5, new jyk(ihaVar, new jyi() { // from class: igy
                                        @Override // defpackage.jyi
                                        public final long a() {
                                            return hfc.j();
                                        }
                                    }, 10L, TimeUnit.SECONDS));
                                }
                                ihbVar.d.put(uri3, (jyk) ihbVar.c.get(hvnVar5));
                            }
                            if (ieqVar2.d.e()) {
                                igx igxVar = (igx) ieqVar2.d.b();
                                String str9 = hvsVar3.c;
                                synchronized (igx.class) {
                                    igxVar.b.put(uri3, str9);
                                }
                            }
                            iji ijiVar = new iji(null, null);
                            ijiVar.i(-1);
                            int i7 = lgq.d;
                            ijiVar.h(lmc.a);
                            ijiVar.f(mmm.a);
                            if (uri3 != null) {
                                ijiVar.f = uri3;
                                if (str7 != null) {
                                    ijiVar.a = str7;
                                    if (hvlVar3 != null && (C = a.C(hvlVar3.d)) != 0 && C == 2) {
                                        ijiVar.g(hxp.c);
                                    } else {
                                        ijiVar.g(hxp.b);
                                    }
                                    int i8 = i3;
                                    if (i8 > 0) {
                                        ijiVar.i(i8);
                                    }
                                    List<hvm> list3 = list2;
                                    lgl lglVar = new lgl();
                                    for (hvm hvmVar : list3) {
                                        lglVar.h(Pair.create(hvmVar.b, hvmVar.c));
                                    }
                                    mmm mmmVar3 = mmmVar2;
                                    ijiVar.h(lglVar.f());
                                    ijiVar.f(mmmVar3);
                                    final nzn nznVar = (nzn) ieqVar2.b.a();
                                    String str10 = ijiVar.a;
                                    if (str10 != null) {
                                        if (str10.startsWith("inlinefile")) {
                                            hgz.ab(false, "InlineDownloadParams must be set when using inlinefile: scheme");
                                            ijiVar.g(hxp.a);
                                        }
                                        if (ijiVar.d == 1 && (obj3 = ijiVar.f) != null && (str6 = ijiVar.a) != null && (obj4 = ijiVar.g) != null && (lgqVar = ijiVar.c) != null && (obj5 = ijiVar.e) != null) {
                                            final hxq hxqVar = new hxq((Uri) obj3, str6, (hxp) obj4, ijiVar.b, lgqVar, (kzi) ijiVar.h, (mmm) obj5);
                                            final String lastPathSegment = hxqVar.a.getLastPathSegment();
                                            hgz.at(lastPathSegment);
                                            try {
                                                Object obj6 = nznVar.b;
                                                Uri uri4 = hxqVar.a;
                                                String scheme = uri4.getScheme();
                                                int hashCode = scheme.hashCode();
                                                if (hashCode != -861391249) {
                                                    if (hashCode == 3143036 && scheme.equals("file")) {
                                                        c = 1;
                                                    }
                                                } else if (scheme.equals("android")) {
                                                    c = 0;
                                                }
                                                if (c != 0) {
                                                    if (c == 1) {
                                                        e = hfc.C(uri4);
                                                    } else {
                                                        throw new jxw("Couldn't convert URI to path: ".concat(String.valueOf(String.valueOf(uri4))));
                                                    }
                                                } else {
                                                    e = jro.e(uri4, (Context) obj6);
                                                }
                                                final File parentFile = e.getParentFile();
                                                hgz.at(parentFile);
                                                try {
                                                    final iyk iykVar = (iyk) ((nzn) nznVar.a).j(hxqVar.a, new jyh());
                                                    return kr.y(new qq() { // from class: hxt
                                                        @Override // defpackage.qq
                                                        public final Object a(qo qoVar) {
                                                            hxr hxrVar = new hxr(qoVar);
                                                            final nzn nznVar2 = nzn.this;
                                                            hxq hxqVar2 = hxqVar;
                                                            String str11 = hxqVar2.b;
                                                            final File file = parentFile;
                                                            final String str12 = lastPathSegment;
                                                            iya iyaVar = new iya((iyh) nznVar2.c, str11, file, str12, hxrVar, iykVar);
                                                            iyaVar.j = null;
                                                            if (hxp.c == hxqVar2.c) {
                                                                iyaVar.h(ixz.WIFI_OR_CELLULAR);
                                                            } else {
                                                                iyaVar.h(ixz.WIFI_ONLY);
                                                            }
                                                            int i9 = hxqVar2.d;
                                                            if (i9 > 0) {
                                                                iyaVar.k = i9;
                                                            }
                                                            lgq lgqVar2 = hxqVar2.e;
                                                            for (int i10 = 0; i10 < ((lmc) lgqVar2).c; i10++) {
                                                                Pair pair = (Pair) lgqVar2.get(i10);
                                                                iyaVar.f.q((String) pair.first, (String) pair.second);
                                                            }
                                                            qoVar.a(new Runnable() { // from class: hxs
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    ((iyh) nzn.this.c).d(file, str12);
                                                                }
                                                            }, lzj.a);
                                                            boolean e2 = iyaVar.e();
                                                            int i11 = iey.a;
                                                            if (!e2) {
                                                                kob a3 = huu.a();
                                                                a3.d = hut.DUPLICATE_REQUEST_ERROR;
                                                                a3.c = "Duplicate request for: ".concat(String.valueOf(hxqVar2.b));
                                                                qoVar.d(a3.a());
                                                            }
                                                            return "Data download scheduled for file ".concat(String.valueOf(hxqVar2.b));
                                                        }
                                                    });
                                                } catch (IOException e2) {
                                                    iey.g(e2, "%s: Unable to create mobstore ResponseWriter for file %s", "OffroadFileDownloader", hxqVar.a);
                                                    kob a3 = huu.a();
                                                    a3.d = hut.UNABLE_TO_CREATE_MOBSTORE_RESPONSE_WRITER_ERROR;
                                                    a3.b = e2;
                                                    return mgb.H(a3.a());
                                                }
                                            } catch (IOException e3) {
                                                iey.e("%s: The file uri is malformed, uri = %s", "OffroadFileDownloader", hxqVar.a);
                                                kob a4 = huu.a();
                                                a4.d = hut.MALFORMED_FILE_URI_ERROR;
                                                a4.b = e3;
                                                return mgb.H(a4.a());
                                            }
                                        }
                                        StringBuilder sb = new StringBuilder();
                                        if (ijiVar.f == null) {
                                            sb.append(" fileUri");
                                        }
                                        if (ijiVar.a == null) {
                                            sb.append(" urlToDownload");
                                        }
                                        if (ijiVar.g == null) {
                                            sb.append(" downloadConstraints");
                                        }
                                        if (ijiVar.d == 0) {
                                            sb.append(" trafficTag");
                                        }
                                        if (ijiVar.c == null) {
                                            sb.append(" extraHttpHeaders");
                                        }
                                        if (ijiVar.e == null) {
                                            sb.append(" customDownloaderMetadata");
                                        }
                                        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                    }
                                    throw new IllegalStateException("Property \"urlToDownload\" has not been set");
                                }
                                throw new NullPointerException("Null urlToDownload");
                            }
                            throw new NullPointerException("Null fileUri");
                        } catch (huu e4) {
                            iey.e("%s: Not enough space to download file %s", "MddFileDownloader", str7);
                            return mgb.H(e4);
                        }
                    }
                };
                mao maoVar = new mao(new Callable() { // from class: iel
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return null;
                    }
                });
                ihe b = ihe.d(maoVar).f(lzcVar, ieqVar.f).f(new iem(iepVar2, uri2, 0), ieqVar.f).b(Exception.class, new iem(ieqVar, iepVar2, 2), ieqVar.f);
                ieqVar.g.o();
                ieqVar.h.put(uri2, b);
                ihe f = ihe.d(mai.a).f(new iem(maoVar, b, 3), ieqVar.f);
                f.c(new Runnable() { // from class: ien
                    @Override // java.lang.Runnable
                    public final void run() {
                        ieq.this.c(uri2);
                    }
                }, ieqVar.f);
                return f;
            }
        }, this.f);
    }

    public final man b(Uri uri) {
        this.g.o();
        return mgb.I(kzi.g((man) this.h.get(uri)));
    }

    public final man c(Uri uri) {
        this.g.o();
        man manVar = (man) this.h.remove(uri);
        if (manVar != null) {
            return manVar;
        }
        return mai.a;
    }

    public final void d(Uri uri) {
        knj.D(b(uri), new iem(this, uri, 1), this.f);
    }
}
