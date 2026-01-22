package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.List;
/* compiled from: PG */
/* renamed from: ibw  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ibw implements lzc {
    public final /* synthetic */ icb a;
    public final /* synthetic */ hvk b;
    public final /* synthetic */ hvh c;
    public final /* synthetic */ hvw d;
    public final /* synthetic */ hvs e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;
    public final /* synthetic */ String h;
    public final /* synthetic */ hvl i;
    public final /* synthetic */ int j;
    public final /* synthetic */ List k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    private final /* synthetic */ int n;

    public /* synthetic */ ibw(icb icbVar, hvw hvwVar, String str, hvh hvhVar, hvk hvkVar, hvs hvsVar, int i, long j, String str2, hvl hvlVar, int i2, List list, mmm mmmVar, int i3) {
        this.n = i3;
        this.a = icbVar;
        this.d = hvwVar;
        this.m = str;
        this.c = hvhVar;
        this.b = hvkVar;
        this.e = hvsVar;
        this.f = i;
        this.g = j;
        this.h = str2;
        this.i = hvlVar;
        this.j = i2;
        this.k = list;
        this.l = mmmVar;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.concurrent.Future, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i;
        hvk hvkVar;
        int i2;
        int i3;
        if (this.n != 0) {
            hvy hvyVar = (hvy) obj;
            hvr b = hvr.b(hvyVar.d);
            if (b == null) {
                b = hvr.NONE;
            }
            if (b == hvr.DOWNLOAD_COMPLETE) {
                return mai.a;
            }
            hvw hvwVar = this.d;
            mns builder = hvyVar.toBuilder();
            int C = a.C(hvwVar.f);
            if (C == 0) {
                i3 = 1;
            } else {
                i3 = C;
            }
            Object obj2 = this.l;
            List list = this.k;
            int i4 = this.j;
            hvl hvlVar = this.i;
            String str = this.h;
            long j = this.g;
            int i5 = this.f;
            hvs hvsVar = this.e;
            hvk hvkVar2 = this.b;
            hvh hvhVar = this.c;
            Object obj3 = this.m;
            icb icbVar = this.a;
            man i6 = icbVar.i(i3, (String) obj3, hvhVar.g);
            return ihe.d(i6).f(new ibp(icbVar, builder, hvwVar, 4), icbVar.j).f(new ibw(icbVar, i6, hvkVar2, hvhVar, hvwVar, hvsVar, i5, j, str, hvlVar, i4, list, (mmm) obj2, 0), icbVar.j);
        }
        Boolean bool = (Boolean) obj;
        Uri uri = (Uri) mgb.P(this.l);
        icb icbVar2 = this.a;
        hvh hvhVar2 = this.c;
        hvw hvwVar2 = this.d;
        hvs hvsVar2 = this.e;
        int i7 = this.f;
        long j2 = this.g;
        String str2 = this.h;
        hvl hvlVar2 = this.i;
        int i8 = this.j;
        List list2 = this.k;
        Object obj4 = this.m;
        if (icbVar2.d.e() && (hvkVar = this.b) != null) {
            Context context = icbVar2.a;
            icd icdVar = icbVar2.b;
            nzn nznVar = icbVar2.l;
            int C2 = a.C(hvwVar2.f);
            if (C2 == 0) {
                i2 = 1;
            } else {
                i2 = C2;
            }
            ied iedVar = new ied(context, icdVar, nznVar, hvhVar2, i2, (hxn) icbVar2.d.b(), hvkVar, icbVar2.f, hvsVar2, i7, j2, str2, icbVar2.i, icbVar2.g, icbVar2.j);
            icbVar2.g(hvsVar2, uri);
            return icbVar2.c.a(hvwVar2.e, hvsVar2, i7, j2, str2, uri, hvkVar.c, hvkVar.d, hvlVar2, iedVar, i8, list2, (mmm) obj4);
        }
        icd icdVar2 = icbVar2.b;
        nzn nznVar2 = icbVar2.l;
        int C3 = a.C(hvwVar2.f);
        if (C3 == 0) {
            i = 1;
        } else {
            i = C3;
        }
        ieh iehVar = new ieh(icdVar2, nznVar2, hvhVar2, i, icbVar2.f, hvsVar2, i7, j2, str2, icbVar2.g, icbVar2.j);
        icbVar2.g(hvsVar2, uri);
        return icbVar2.c.a(hvwVar2.e, hvsVar2, i7, j2, str2, uri, hvhVar2.d, hvhVar2.e, hvlVar2, iehVar, i8, list2, (mmm) obj4);
    }

    public /* synthetic */ ibw(icb icbVar, man manVar, hvk hvkVar, hvh hvhVar, hvw hvwVar, hvs hvsVar, int i, long j, String str, hvl hvlVar, int i2, List list, mmm mmmVar, int i3) {
        this.n = i3;
        this.a = icbVar;
        this.l = manVar;
        this.b = hvkVar;
        this.c = hvhVar;
        this.d = hvwVar;
        this.e = hvsVar;
        this.f = i;
        this.g = j;
        this.h = str;
        this.i = hvlVar;
        this.j = i2;
        this.k = list;
        this.m = mmmVar;
    }
}
