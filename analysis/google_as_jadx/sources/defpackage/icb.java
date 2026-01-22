package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: icb  reason: default package */
/* loaded from: classes.dex */
public final class icb {
    public final Context a;
    public final icd b;
    public final ieq c;
    public final kzi d;
    public final kzi e;
    public final iet f;
    public final huz g;
    public final hzw h;
    public final kzi i;
    public final Executor j;
    public final hgz k;
    public final nzn l;
    public final hfc m;

    public icb(Context context, hgz hgzVar, icd icdVar, nzn nznVar, ieq ieqVar, kzi kziVar, kzi kziVar2, iet ietVar, huz huzVar, hzw hzwVar, kzi kziVar3, Executor executor, hfc hfcVar) {
        this.a = context;
        this.k = hgzVar;
        this.b = icdVar;
        this.l = nznVar;
        this.c = ieqVar;
        this.d = kziVar;
        this.e = kziVar2;
        this.f = ietVar;
        this.g = huzVar;
        this.h = hzwVar;
        this.i = kziVar3;
        this.j = executor;
        this.m = hfcVar;
    }

    public final man a(hvw hvwVar) {
        return knj.D(this.b.e(hvwVar), new ibs(this, hvwVar, 1), this.j);
    }

    public final man b() {
        try {
            Context context = this.a;
            mjx mjxVar = jxm.a;
            this.l.m(hfc.F("*.lease", context.getPackageName(), 0L));
            this.f.k(1077);
        } catch (jxy unused) {
            int i = iey.a;
        } catch (IOException e) {
            iey.g(e, "%s: Failed to release the leases in the android shared storage", "SharedFileManager");
            this.f.k(1078);
        }
        try {
            this.l.q(hie.c(this.a, this.i));
        } catch (IOException unused2) {
        }
        return mai.a;
    }

    public final man c(hvw hvwVar, String str, int i, long j, String str2, hvs hvsVar, hvh hvhVar, hvk hvkVar, hvl hvlVar, int i2, List list, mmm mmmVar) {
        return knj.D(f(hvwVar), new ibw(this, hvwVar, str, hvhVar, hvkVar, hvsVar, i, j, str2, hvlVar, i2, list, mmmVar, 1), this.j);
    }

    public final man d(final hvw hvwVar) {
        return knj.C(e(new lmy(hvwVar)), new kza() { // from class: ibx
            @Override // defpackage.kza
            public final Object a(Object obj) {
                return (Uri) ((lgy) obj).get(hvw.this);
            }
        }, lzj.a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final man e(lhz lhzVar) {
        return ihe.d(this.b.f(lhzVar)).f(new ibs(this, lhzVar, 3), this.j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final man f(hvw hvwVar) {
        return knj.D(this.b.e(hvwVar), new ibt(hvwVar, 0), this.j);
    }

    public final void g(hvs hvsVar, Uri uri) {
        if (this.e.e()) {
            try {
                long h = this.l.h(uri);
                if (h > 0) {
                    ((igx) this.e.b()).h(hvsVar.c, h);
                }
            } catch (IOException unused) {
            }
        }
    }

    public final man h(final List list, final int i, final int i2) {
        if (i == list.size()) {
            return mgb.I(null);
        }
        final hvk hvkVar = (hvk) list.get(i);
        int A = a.A(hvkVar.f);
        if (A == 0) {
            A = 1;
        }
        if (A != ((hxn) this.d.b()).b()) {
            return h(list, i + 1, i2);
        }
        mns createBuilder = hvw.a.createBuilder();
        hvf hvfVar = hvkVar.g;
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
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        hvw hvwVar2 = (hvw) createBuilder.b;
        hvwVar2.f = i2 - 1;
        hvwVar2.b |= 8;
        final hvw hvwVar3 = (hvw) createBuilder.m();
        return knj.D(this.b.e(hvwVar3), new lzc() { // from class: iby
            @Override // defpackage.lzc
            public final man a(Object obj) {
                icb icbVar = icb.this;
                hvy hvyVar = (hvy) obj;
                if (hvyVar != null) {
                    hvr b = hvr.b(hvyVar.d);
                    if (b == null) {
                        b = hvr.NONE;
                    }
                    if (b == hvr.DOWNLOAD_COMPLETE) {
                        hvw hvwVar4 = hvwVar3;
                        Context context = icbVar.a;
                        int C = a.C(hvwVar4.f);
                        if (C == 0) {
                            C = 1;
                        }
                        if (hie.g(context, C, hvyVar.c, hvwVar4.e, icbVar.i, false) != null) {
                            return mgb.I(hvkVar);
                        }
                    }
                }
                return icbVar.h(list, i + 1, i2);
            }
        }, this.j);
    }

    public final man i(int i, String str, String str2) {
        Uri g = hie.g(this.a, i, str, str2, this.i, false);
        if (g == null) {
            iey.d("%s: Failed to get file uri!", "SharedFileManager");
            kob a = huu.a();
            a.d = hut.UNABLE_TO_CREATE_FILE_URI_ERROR;
            return mgb.H(a.a());
        }
        return mgb.I(g);
    }
}
