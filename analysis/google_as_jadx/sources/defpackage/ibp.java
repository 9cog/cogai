package defpackage;

import android.net.Uri;
/* compiled from: PG */
/* renamed from: ibp  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ibp implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ mnz c;
    private final /* synthetic */ int d;

    public /* synthetic */ ibp(icb icbVar, mns mnsVar, hvw hvwVar, int i) {
        this.d = i;
        this.b = icbVar;
        this.a = mnsVar;
        this.c = hvwVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.d;
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        Uri uri = (Uri) obj;
                        Object obj2 = this.a;
                        hvr hvrVar = hvr.DOWNLOAD_IN_PROGRESS;
                        mns mnsVar = (mns) obj2;
                        if (!mnsVar.b.isMutable()) {
                            mnsVar.o();
                        }
                        mnz mnzVar = this.c;
                        Object obj3 = this.b;
                        hvy hvyVar = (hvy) mnsVar.b;
                        hvy hvyVar2 = hvy.a;
                        hvyVar.d = hvrVar.h;
                        hvyVar.b |= 2;
                        return ((icb) obj3).b.h((hvw) mnzVar, (hvy) mnsVar.m());
                    }
                    iey.e("%s: reVerifyFile lost or corrupted code %s", "SharedFileManager", ((huu) obj).a);
                    mns builder = ((mnz) this.b).toBuilder();
                    hvr hvrVar2 = hvr.CORRUPTED;
                    if (!builder.b.isMutable()) {
                        builder.o();
                    }
                    mnz mnzVar2 = this.c;
                    Object obj4 = this.a;
                    hvy hvyVar3 = (hvy) builder.b;
                    hvyVar3.d = hvrVar2.h;
                    hvyVar3.b |= 2;
                    icb icbVar = (icb) obj4;
                    return ihe.d(icbVar.b.h((hvw) mnzVar2, (hvy) builder.m())).f(new ibz(3), icbVar.j);
                }
                Uri uri2 = (Uri) obj;
                if (uri2 != null) {
                    Object obj5 = this.b;
                    Object obj6 = this.a;
                    if (((hvy) obj5).e) {
                        if (!((icb) obj6).l.o(uri2)) {
                            kob a = huu.a();
                            a.d = hut.DOWNLOADED_FILE_NOT_FOUND_ERROR;
                            throw a.a();
                        }
                    } else {
                        hvh hvhVar = (hvh) this.c;
                        iei.c(((icb) obj6).l, hvhVar, uri2, hvhVar.g);
                    }
                    return mai.a;
                }
                kob a2 = huu.a();
                a2.d = hut.DOWNLOADED_FILE_NOT_FOUND_ERROR;
                throw a2.a();
            }
            hvy hvyVar4 = (hvy) obj;
            hvr b = hvr.b(hvyVar4.d);
            if (b == null) {
                b = hvr.NONE;
            }
            if (b != hvr.DOWNLOAD_COMPLETE) {
                return mai.a;
            }
            mnz mnzVar3 = this.c;
            Object obj7 = this.b;
            icb icbVar2 = (icb) this.a;
            return ihe.d(icbVar2.d((hvw) obj7)).f(new ibp(icbVar2, hvyVar4, mnzVar3, 2), icbVar2.j).b(huu.class, new ibp(icbVar2, hvyVar4, (mnz) obj7, 3), icbVar2.j);
        }
        String str = (String) obj;
        int C = a.C(((hvw) this.b).f);
        if (C != 0) {
            i2 = C;
        }
        return ((icb) this.a).i(i2, str, ((hvh) this.c).g);
    }

    public /* synthetic */ ibp(icb icbVar, mnz mnzVar, mnz mnzVar2, int i) {
        this.d = i;
        this.a = icbVar;
        this.b = mnzVar;
        this.c = mnzVar2;
    }
}
