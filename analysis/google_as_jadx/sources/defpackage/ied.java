package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ied  reason: default package */
/* loaded from: classes.dex */
public final class ied implements iep {
    public final Context a;
    public final icd b;
    public final hvh c;
    public final hxn d;
    public final hvk e;
    public final iet f;
    public final hvs g;
    public final int h;
    public final long i;
    public final String j;
    public final kzi k;
    public final Executor l;
    public final int m;
    public final nzn n;
    private final huz o;

    public ied(Context context, icd icdVar, nzn nznVar, hvh hvhVar, int i, hxn hxnVar, hvk hvkVar, iet ietVar, hvs hvsVar, int i2, long j, String str, kzi kziVar, huz huzVar, Executor executor) {
        this.a = context;
        this.b = icdVar;
        this.n = nznVar;
        this.c = hvhVar;
        this.m = i;
        this.d = hxnVar;
        this.e = hvkVar;
        this.f = ietVar;
        this.g = hvsVar;
        this.h = i2;
        this.i = j;
        this.j = str;
        this.k = kziVar;
        this.o = huzVar;
        this.l = executor;
    }

    @Override // defpackage.iep
    public final man a(final Uri uri) {
        int i = iey.a;
        if (!iei.d(this.n, uri, this.e.e)) {
            iey.f("%s: Downloaded delta file at uri = %s, checksum = %s verification failed", "DeltaFileDownloaderCallbackImpl", uri, this.e.e);
            kob a = huu.a();
            a.d = hut.DOWNLOADED_FILE_CHECKSUM_MISMATCH_ERROR;
            final huu a2 = a.a();
            return ihe.d(ieh.d(this.b, this.c, this.m, this.n, uri, this.e.e, this.f, this.o, this.l)).b(IOException.class, new lzc() { // from class: ieb
                @Override // defpackage.lzc
                public final man a(Object obj) {
                    if (r2 != 0) {
                        a2.addSuppressed((IOException) obj);
                        return mai.a;
                    }
                    Void r2 = (Void) obj;
                    return mgb.H(a2);
                }
            }, this.l).f(new lzc() { // from class: ieb
                @Override // defpackage.lzc
                public final man a(Object obj) {
                    if (r2 != 0) {
                        a2.addSuppressed((IOException) obj);
                        return mai.a;
                    }
                    Void r2 = (Void) obj;
                    return mgb.H(a2);
                }
            }, this.l);
        }
        final Uri h = hie.h(uri);
        mns createBuilder = hvw.a.createBuilder();
        hvf hvfVar = this.e.g;
        if (hvfVar == null) {
            hvfVar = hvf.a;
        }
        String str = hvfVar.b;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        hvw hvwVar = (hvw) mnzVar;
        str.getClass();
        hvwVar.b |= 4;
        hvwVar.e = str;
        int i2 = this.m;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        hvw hvwVar2 = (hvw) createBuilder.b;
        hvwVar2.f = i2 - 1;
        hvwVar2.b |= 8;
        final hvw hvwVar3 = (hvw) createBuilder.m();
        return knj.D(knj.D(this.b.e(hvwVar3), new lzc() { // from class: iea
            @Override // defpackage.lzc
            public final man a(Object obj) {
                int i3;
                ied iedVar = ied.this;
                Uri uri2 = h;
                Uri uri3 = uri;
                hvy hvyVar = (hvy) obj;
                Uri uri4 = null;
                if (hvyVar != null) {
                    hvr b = hvr.b(hvyVar.d);
                    if (b == null) {
                        b = hvr.NONE;
                    }
                    if (b == hvr.DOWNLOAD_COMPLETE) {
                        uri4 = hie.g(iedVar.a, iedVar.m, hvyVar.c, hvwVar3.e, iedVar.k, false);
                    }
                }
                if (uri4 == null) {
                    kob a3 = huu.a();
                    a3.d = hut.DELTA_DOWNLOAD_BASE_FILE_NOT_FOUND_ERROR;
                    return mgb.H(a3.a());
                }
                try {
                    if (iedVar.n.o(uri2)) {
                        iedVar.n.m(uri2);
                    }
                    iedVar.d.a();
                    iedVar.n.m(uri3);
                    mns createBuilder2 = lwo.a.createBuilder();
                    String str2 = iedVar.g.c;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar2 = createBuilder2.b;
                    lwo lwoVar = (lwo) mnzVar2;
                    str2.getClass();
                    lwoVar.b |= 1;
                    lwoVar.c = str2;
                    int i4 = iedVar.h;
                    if (!mnzVar2.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar3 = createBuilder2.b;
                    lwo lwoVar2 = (lwo) mnzVar3;
                    lwoVar2.b |= 2;
                    lwoVar2.d = i4;
                    String str3 = iedVar.g.d;
                    if (!mnzVar3.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar4 = createBuilder2.b;
                    lwo lwoVar3 = (lwo) mnzVar4;
                    str3.getClass();
                    lwoVar3.b |= 4;
                    lwoVar3.e = str3;
                    long j = iedVar.i;
                    if (!mnzVar4.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar5 = createBuilder2.b;
                    lwo lwoVar4 = (lwo) mnzVar5;
                    lwoVar4.b |= 64;
                    lwoVar4.i = j;
                    String str4 = iedVar.j;
                    if (!mnzVar5.isMutable()) {
                        createBuilder2.o();
                    }
                    lwo lwoVar5 = (lwo) createBuilder2.b;
                    str4.getClass();
                    lwoVar5.b |= 128;
                    lwoVar5.j = str4;
                    lwo lwoVar6 = (lwo) createBuilder2.m();
                    iet ietVar = iedVar.f;
                    hvh hvhVar = iedVar.c;
                    hvk hvkVar = iedVar.e;
                    long j2 = hvhVar.e;
                    long j3 = hvkVar.d;
                    String str5 = hvhVar.c;
                    int i5 = 0;
                    while (true) {
                        if (i5 < iedVar.c.l.size()) {
                            int i6 = i5 + 1;
                            if (knj.u(((hvk) iedVar.c.l.get(i5)).e, iedVar.e.e)) {
                                i3 = i6;
                                break;
                            }
                            i5 = i6;
                        } else {
                            i3 = 0;
                            break;
                        }
                    }
                    ietVar.n(lwoVar6, 4, j2, j3, str5, i3);
                    return mai.a;
                } catch (IOException e) {
                    iey.g(e, "%s: Failed to decode delta file with url = %s failed. checksum = %s ", "DeltaFileDownloaderCallbackImpl", iedVar.e.c, iedVar.c.g);
                    kob a4 = huu.a();
                    a4.d = hut.DELTA_DOWNLOAD_DECODE_IO_ERROR;
                    a4.b = e;
                    return mgb.H(a4.a());
                }
            }
        }, this.l), new lzc() { // from class: iec
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Void r4 = (Void) obj;
                ied iedVar = ied.this;
                nzn nznVar = iedVar.n;
                Uri uri2 = h;
                if (!iei.d(nznVar, uri2, iedVar.c.g)) {
                    iey.e("%s: Final file checksum verification failed. %s.", "DeltaFileDownloaderCallbackImpl", uri2);
                    kob a3 = huu.a();
                    a3.d = hut.FINAL_FILE_CHECKSUM_MISMATCH_ERROR;
                    return mgb.H(a3.a());
                }
                return ieh.c(hvr.DOWNLOAD_COMPLETE, iedVar.c, iedVar.m, iedVar.b, iedVar.l);
            }
        }, this.l);
    }

    @Override // defpackage.iep
    public final man b(huu huuVar) {
        String str = this.c.g;
        int i = iey.a;
        if (huuVar.a.equals(hut.DOWNLOADED_FILE_CHECKSUM_MISMATCH_ERROR)) {
            return ieh.c(hvr.CORRUPTED, this.c, this.m, this.b, this.l);
        }
        return ieh.c(hvr.DOWNLOAD_FAILED, this.c, this.m, this.b, this.l);
    }
}
