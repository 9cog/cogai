package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ieh  reason: default package */
/* loaded from: classes.dex */
public final class ieh implements iep {
    private final icd a;
    private final hvh b;
    private final String c;
    private final iet d;
    private final hvs e;
    private final int f;
    private final long g;
    private final String h;
    private final huz i;
    private final Executor j;
    private final int k;
    private final nzn l;

    public ieh(icd icdVar, nzn nznVar, hvh hvhVar, int i, iet ietVar, hvs hvsVar, int i2, long j, String str, huz huzVar, Executor executor) {
        this.a = icdVar;
        this.l = nznVar;
        this.b = hvhVar;
        this.k = i;
        this.c = hjl.l(hvhVar);
        this.d = ietVar;
        this.e = hvsVar;
        this.f = i2;
        this.g = j;
        this.h = str;
        this.i = huzVar;
        this.j = executor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static man c(final hvr hvrVar, hvh hvhVar, int i, final icd icdVar, Executor executor) {
        final hvw c = hgz.c(hvhVar, i);
        return ihe.d(e(icdVar, c, executor)).f(new lzc() { // from class: iee
            @Override // defpackage.lzc
            public final man a(Object obj) {
                hvy hvyVar = (hvy) obj;
                mns builder = hvyVar.toBuilder();
                if (!builder.b.isMutable()) {
                    builder.o();
                }
                hvr hvrVar2 = hvr.this;
                hvy hvyVar2 = (hvy) builder.b;
                hvyVar2.d = hvrVar2.h;
                hvyVar2.b |= 2;
                if (hvrVar2.equals(hvr.CORRUPTED)) {
                    int i2 = hvyVar.h + 1;
                    if (!builder.b.isMutable()) {
                        builder.o();
                    }
                    hvy hvyVar3 = (hvy) builder.b;
                    hvyVar3.b |= 32;
                    hvyVar3.h = i2;
                }
                return icdVar.h(c, (hvy) builder.m());
            }
        }, executor).f(new ieg(c, 1), executor);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static man d(icd icdVar, hvh hvhVar, int i, final nzn nznVar, final Uri uri, final String str, final iet ietVar, final huz huzVar, Executor executor) {
        return ihe.d(e(icdVar, hgz.c(hvhVar, i), executor)).f(new lzc() { // from class: ief
            @Override // defpackage.lzc
            public final man a(Object obj) {
                int i2 = ((hvy) obj).h;
                huz.this.k();
                nzn nznVar2 = nznVar;
                Uri uri2 = uri;
                if (i2 >= 5) {
                    iet ietVar2 = ietVar;
                    int i3 = iey.a;
                    ietVar2.k(1115);
                } else {
                    int i4 = iey.a;
                    try {
                        nznVar2.m(uri2);
                    } catch (IOException e) {
                        iey.g(e, "%s: Failed to remove corrupted file %s", "DownloaderCallbackImpl", str);
                        return mgb.H(e);
                    }
                }
                return mai.a;
            }
        }, executor);
    }

    private static man e(icd icdVar, hvw hvwVar, Executor executor) {
        return knj.D(icdVar.e(hvwVar), new ieg(hvwVar, 3), executor);
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0295, code lost:
        if (r0 != 2) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0132, code lost:
        r2 = r1.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0134, code lost:
        r2.j(r22, new defpackage.jym());
        r2.n(r22, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0141, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0142, code lost:
        defpackage.iey.g(r0, "%s: Failed to apply defrag download transform for file %s.", "DownloaderCallbackImpl", r22);
        r2 = defpackage.huu.a();
        r2.d = defpackage.hut.DOWNLOAD_TRANSFORM_IO_ERROR;
        r2.b = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0159, code lost:
        throw r2.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01c5, code lost:
        r14 = r5.h(r0);
        r16 = r5.h(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01cf, code lost:
        if (r14 <= r16) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01d1, code lost:
        r3 = defpackage.lwo.a.createBuilder();
        r6 = r8.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01d9, code lost:
        r18 = "DownloaderCallbackImpl";
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01e1, code lost:
        if (r3.b.isMutable() != false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01e3, code lost:
        r3.o();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01e6, code lost:
        r4 = r3.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01e8, code lost:
        r20 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ea, code lost:
        r0 = (defpackage.lwo) r4;
        r6.getClass();
        r0.b |= 1;
        r0.c = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01fe, code lost:
        if (r4.isMutable() != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0200, code lost:
        r3.o();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0203, code lost:
        r0 = r3.b;
        r1 = (defpackage.lwo) r0;
        r1.b |= 2;
        r1.d = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0214, code lost:
        if (r0.isMutable() != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0216, code lost:
        r3.o();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0219, code lost:
        r0 = r3.b;
        r1 = (defpackage.lwo) r0;
        r1.b |= 64;
        r1.i = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x022a, code lost:
        if (r0.isMutable() != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x022c, code lost:
        r3.o();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x022f, code lost:
        r0 = r3.b;
        r1 = (defpackage.lwo) r0;
        r12.getClass();
        r1.b |= 128;
        r1.j = r12;
        r1 = r8.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0245, code lost:
        if (r0.isMutable() != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0247, code lost:
        r3.o();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x024a, code lost:
        r0 = (defpackage.lwo) r3.b;
        r1.getClass();
        r0.b |= 4;
        r0.e = r1;
        r7.n((defpackage.lwo) r3.m(), 3, r14, r16, r13.c, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x026d, code lost:
        r20 = r0;
     */
    @Override // defpackage.iep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final man a(Uri uri) {
        String str;
        Uri uri2;
        Object obj;
        ieh iehVar = this;
        int i = iey.a;
        hvh hvhVar = iehVar.b;
        if ((hvhVar.b & 32) != 0) {
            str = hvhVar.i;
        } else {
            str = hvhVar.g;
        }
        try {
            iei.c(iehVar.l, hvhVar, uri, str);
        } catch (huu e) {
            e = e;
        }
        if ((iehVar.b.b & 32) != 0) {
            Uri h = hie.h(uri);
            if (hjl.m(iehVar.b)) {
                iet ietVar = iehVar.d;
                nzn nznVar = iehVar.l;
                hvs hvsVar = iehVar.e;
                int i2 = iehVar.f;
                long j = iehVar.g;
                String str2 = iehVar.h;
                String str3 = iehVar.b.c;
                try {
                    nznVar.j(uri, new ier(h));
                    try {
                        mns createBuilder = lwo.a.createBuilder();
                        String str4 = hvsVar.c;
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        mnz mnzVar = createBuilder.b;
                        lwo lwoVar = (lwo) mnzVar;
                        str4.getClass();
                        lwoVar.b = 1 | lwoVar.b;
                        lwoVar.c = str4;
                        if (!mnzVar.isMutable()) {
                            createBuilder.o();
                        }
                        mnz mnzVar2 = createBuilder.b;
                        lwo lwoVar2 = (lwo) mnzVar2;
                        lwoVar2.b |= 2;
                        lwoVar2.d = i2;
                        if (!mnzVar2.isMutable()) {
                            createBuilder.o();
                        }
                        mnz mnzVar3 = createBuilder.b;
                        lwo lwoVar3 = (lwo) mnzVar3;
                        lwoVar3.b |= 64;
                        lwoVar3.i = j;
                        if (!mnzVar3.isMutable()) {
                            createBuilder.o();
                        }
                        mnz mnzVar4 = createBuilder.b;
                        lwo lwoVar4 = (lwo) mnzVar4;
                        str2.getClass();
                        lwoVar4.b |= 128;
                        lwoVar4.j = str2;
                        String str5 = hvsVar.d;
                        if (!mnzVar4.isMutable()) {
                            createBuilder.o();
                        }
                        lwo lwoVar5 = (lwo) createBuilder.b;
                        str5.getClass();
                        lwoVar5.b |= 4;
                        lwoVar5.e = str5;
                        ietVar.n((lwo) createBuilder.m(), 5, ((Long) nznVar.j(h, new jyt())).longValue(), nznVar.h(uri), str3, 0);
                        nznVar.m(uri);
                    } catch (IOException unused) {
                    }
                } catch (IOException e2) {
                    iey.g(e2, "%s: Failed to apply zip download transform for file %s.", "DownloaderCallbackImpl", uri);
                    kob a = huu.a();
                    a.d = hut.DOWNLOAD_TRANSFORM_IO_ERROR;
                    a.b = e2;
                    throw a.a();
                }
            } else {
                hvh hvhVar2 = iehVar.b;
                if ((hvhVar2.b & 32) != 0) {
                    ncm ncmVar = hvhVar2.h;
                    if (ncmVar == null) {
                        ncmVar = ncm.a;
                    }
                    Iterator it = ncmVar.b.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((ncl) it.next()).b == 6) {
                                break;
                            }
                        }
                    }
                }
                try {
                    Uri.Builder buildUpon = uri.buildUpon();
                    ncm ncmVar2 = iehVar.b.h;
                    if (ncmVar2 == null) {
                        ncmVar2 = ncm.a;
                    }
                    Uri build = buildUpon.encodedFragment(jzc.a(ncmVar2)).build();
                    iet ietVar2 = iehVar.d;
                    nzn nznVar2 = iehVar.l;
                    hvs hvsVar2 = iehVar.e;
                    int i3 = iehVar.f;
                    long j2 = iehVar.g;
                    String str6 = iehVar.h;
                    hvh hvhVar3 = iehVar.b;
                    try {
                        InputStream inputStream = (InputStream) nznVar2.j(build, new jyr());
                        try {
                            OutputStream outputStream = (OutputStream) nznVar2.j(h, new jyw());
                            ltz.a(inputStream, outputStream);
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            try {
                                try {
                                    if ((hvhVar3.b & 32) != 0) {
                                        ncm ncmVar3 = hvhVar3.h;
                                        if (ncmVar3 == null) {
                                            ncmVar3 = ncm.a;
                                        }
                                        Iterator it2 = ncmVar3.b.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                break;
                                            } else if (((ncl) it2.next()).b == 1) {
                                                break;
                                            }
                                        }
                                    }
                                    uri2 = h;
                                    obj = "DownloaderCallbackImpl";
                                    nznVar2.m(build);
                                } catch (huu e3) {
                                    e = e3;
                                    iehVar = this;
                                }
                            } catch (IOException unused2) {
                                uri2 = h;
                                obj = "DownloaderCallbackImpl";
                            }
                            iehVar = this;
                            int A = a.A(iehVar.b.f);
                            if (A != 0) {
                            }
                            Uri uri3 = uri2;
                            if (!iei.d(iehVar.l, uri3, iehVar.c)) {
                                iey.e("%s: Final file checksum verification failed. %s.", obj, uri3);
                                kob a2 = huu.a();
                                a2.d = hut.FINAL_FILE_CHECKSUM_MISMATCH_ERROR;
                                throw a2.a();
                            }
                        } catch (Throwable th) {
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e4) {
                        iey.g(e4, "%s: Failed to apply download transform for file %s.", "DownloaderCallbackImpl", build);
                        kob a3 = huu.a();
                        a3.d = hut.DOWNLOAD_TRANSFORM_IO_ERROR;
                        a3.b = e4;
                        throw a3.a();
                    }
                } catch (IllegalArgumentException e5) {
                    iey.g(e5, "%s: Exception while trying to serialize download transform", "DownloaderCallbackImpl");
                    kob a4 = huu.a();
                    a4.d = hut.UNABLE_TO_SERIALIZE_DOWNLOAD_TRANSFORM_ERROR;
                    a4.b = e5;
                    throw a4.a();
                }
            }
            e = e;
            if (e.a.equals(hut.DOWNLOADED_FILE_CHECKSUM_MISMATCH_ERROR)) {
                return ihe.d(d(iehVar.a, iehVar.b, iehVar.k, iehVar.l, uri, iehVar.c, iehVar.d, iehVar.i, iehVar.j)).b(IOException.class, new ieg(e, 0), iehVar.j).f(new ieg(e, 2), iehVar.j);
            }
            return mgb.H(e);
        }
        return c(hvr.DOWNLOAD_COMPLETE, iehVar.b, iehVar.k, iehVar.a, iehVar.j);
    }

    @Override // defpackage.iep
    public final man b(huu huuVar) {
        int i = iey.a;
        if (huuVar.a.equals(hut.DOWNLOADED_FILE_CHECKSUM_MISMATCH_ERROR)) {
            return c(hvr.CORRUPTED, this.b, this.k, this.a, this.j);
        }
        return c(hvr.DOWNLOAD_FAILED, this.b, this.k, this.a, this.j);
    }
}
