package defpackage;

import android.content.SharedPreferences;
import android.net.Uri;
/* compiled from: PG */
/* renamed from: ibs  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ibs implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ ibs(icb icbVar, hvw hvwVar, int i) {
        this.c = i;
        this.a = icbVar;
        this.b = hvwVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = this.c;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    lgy lgyVar = (lgy) obj;
                    lgu lguVar = new lgu();
                    lnq it = ((lhz) this.a).iterator();
                    while (it.hasNext()) {
                        hvw hvwVar = (hvw) it.next();
                        if (!lgyVar.containsKey(hvwVar)) {
                            iey.e("%s: getOnDeviceUris called on file that doesn't exist. Key = %s!", "SharedFileManager", hvwVar);
                            return mgb.H(new icc());
                        }
                        Object obj2 = this.b;
                        hvy hvyVar = (hvy) lgyVar.get(hvwVar);
                        int C = a.C(hvwVar.f);
                        if (C == 0) {
                            i3 = 1;
                        } else {
                            i3 = C;
                        }
                        icb icbVar = (icb) obj2;
                        Uri g = hie.g(icbVar.a, i3, hvyVar.c, hvyVar.g, icbVar.i, hvyVar.e);
                        if (g != null) {
                            lguVar.h(hvwVar, g);
                        }
                    }
                    return mgb.I(lguVar.d());
                }
                hvy hvyVar2 = (hvy) obj;
                Object obj3 = this.b;
                if (hvyVar2 == null) {
                    iey.e("%s: No file entry with key %s", "SharedFileManager", obj3);
                    return mgb.I(false);
                }
                Object obj4 = this.a;
                hvw hvwVar2 = (hvw) obj3;
                int C2 = a.C(hvwVar2.f);
                if (C2 == 0) {
                    i2 = 1;
                } else {
                    i2 = C2;
                }
                icb icbVar2 = (icb) obj4;
                Uri g2 = hie.g(icbVar2.a, i2, hvyVar2.c, hvwVar2.e, icbVar2.i, false);
                if (g2 != null) {
                    ieq ieqVar = icbVar2.c;
                    String str = hvwVar2.e;
                    ieqVar.d(g2);
                }
                return knj.D(icbVar2.b.g(hvwVar2), new ibt(obj3, 3), icbVar2.j);
            }
            hvy hvyVar3 = (hvy) obj;
            if (hvyVar3 == null) {
                iey.d("%s: Unable to read sharedFile from shared preferences.", "SharedFileManager");
                return mgb.H(new icc());
            }
            hvr b = hvr.b(hvyVar3.d);
            if (b == null) {
                b = hvr.NONE;
            }
            if (b != hvr.DOWNLOAD_COMPLETE) {
                Object obj5 = this.b;
                Object obj6 = this.a;
                hvw hvwVar3 = (hvw) obj5;
                int C3 = a.C(hvwVar3.f);
                if (C3 == 0) {
                    i = 1;
                } else {
                    i = C3;
                }
                icb icbVar3 = (icb) obj6;
                Uri g3 = hie.g(icbVar3.a, i, hvyVar3.c, hvwVar3.e, icbVar3.i, false);
                if (g3 != null) {
                    ieq ieqVar2 = icbVar3.c;
                    String str2 = hvwVar3.e;
                    ieqVar2.d(g3);
                }
                hvr b2 = hvr.b(hvyVar3.d);
                if (b2 == null) {
                    b2 = hvr.NONE;
                }
                if (b2 == hvr.DOWNLOAD_IN_PROGRESS) {
                    icd icdVar = icbVar3.b;
                    mns builder = hvyVar3.toBuilder();
                    hvr hvrVar = hvr.SUBSCRIBED;
                    if (!builder.b.isMutable()) {
                        builder.o();
                    }
                    hvy hvyVar4 = (hvy) builder.b;
                    hvyVar4.d = hvrVar.h;
                    hvyVar4.b = 2 | hvyVar4.b;
                    return knj.D(icdVar.h(hvwVar3, (hvy) builder.m()), new ibz(0), icbVar3.j);
                }
            }
            return mai.a;
        } else if (((hvy) obj) != null) {
            return mgb.I(true);
        } else {
            Object obj7 = this.b;
            icb icbVar4 = (icb) this.a;
            SharedPreferences r = gsc.r(icbVar4.a, "gms_icing_mdd_shared_file_manager_metadata", icbVar4.i);
            long j = r.getLong("next_file_name_v2", System.currentTimeMillis());
            if (!r.edit().putLong("next_file_name_v2", 1 + j).commit()) {
                iey.e("%s: Unable to update file name %s", "SharedFileManager", obj7);
                return mgb.I(false);
            }
            String as = a.as(j, "datadownloadfile_");
            mns createBuilder = hvy.a.createBuilder();
            hvr hvrVar2 = hvr.SUBSCRIBED;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            hvy hvyVar5 = (hvy) mnzVar;
            hvyVar5.d = hvrVar2.h;
            hvyVar5.b = 2 | hvyVar5.b;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            hvy hvyVar6 = (hvy) createBuilder.b;
            hvyVar6.b |= 1;
            hvyVar6.c = as;
            return knj.D(icbVar4.b.h((hvw) obj7, (hvy) createBuilder.m()), new ibt(obj7, 4), icbVar4.j);
        }
    }

    public /* synthetic */ ibs(icb icbVar, lhz lhzVar, int i) {
        this.c = i;
        this.b = icbVar;
        this.a = lhzVar;
    }
}
