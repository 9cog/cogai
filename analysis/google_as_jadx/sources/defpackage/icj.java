package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: icj  reason: default package */
/* loaded from: classes.dex */
public final class icj implements icd {
    private final Context a;
    private final kzi b;
    private final huz c;
    private final hgz d;

    public icj(Context context, hgz hgzVar, kzi kziVar, huz huzVar) {
        this.a = context;
        this.d = hgzVar;
        this.b = kziVar;
        this.c = huzVar;
    }

    @Override // defpackage.icd
    public final man a() {
        gsc.r(this.a, "gms_icing_mdd_shared_files", this.b).edit().clear().commit();
        return mgb.I(null);
    }

    @Override // defpackage.icd
    public final man c() {
        ArrayList arrayList = new ArrayList();
        SharedPreferences r = gsc.r(this.a, "gms_icing_mdd_shared_files", this.b);
        SharedPreferences.Editor editor = null;
        for (String str : r.getAll().keySet()) {
            try {
                arrayList.add(gsc.D(str, this.a));
            } catch (ign e) {
                iey.k(e, "Failed to deserialize newFileKey:".concat(String.valueOf(str)));
                mjx.f("|").c(str).size();
                if (editor == null) {
                    editor = r.edit();
                }
                editor.remove(str);
            }
        }
        if (editor != null) {
            editor.commit();
        }
        return mgb.I(arrayList);
    }

    @Override // defpackage.icd
    public final man d() {
        boolean z;
        if (hgz.d(this.a)) {
            this.c.t();
            Context context = this.a;
            ian ianVar = ian.USE_CHECKSUM_ONLY;
            ian g = hgz.g(context);
            int i = ianVar.d;
            int i2 = g.d;
            int i3 = 1;
            if (i == i2) {
                z = true;
            } else {
                if (i < i2) {
                    iey.f("%s Cannot migrate back from value %s to %s. Clear everything!", "SharedFilesMetadata", g, ianVar);
                    new Exception("Downgraded file key from " + String.valueOf(g) + " to " + String.valueOf(ianVar) + ".");
                    hgz.e(this.a, ianVar);
                } else {
                    int i4 = i2 + 1;
                    while (i4 <= ianVar.d) {
                        try {
                            ian a = ian.a(i4);
                            int ordinal = a.ordinal();
                            if (ordinal != i3) {
                                if (ordinal == 2) {
                                    int i5 = iey.a;
                                    SharedPreferences r = gsc.r(this.a, "gms_icing_mdd_shared_files", this.b);
                                    SharedPreferences.Editor edit = r.edit();
                                    for (String str : r.getAll().keySet()) {
                                        try {
                                            hvw D = gsc.D(str, this.a);
                                            hvy hvyVar = (hvy) gsc.t(r, str, hvy.a.getParserForType());
                                            if (hvyVar == null) {
                                                iey.d("%s: Unable to read sharedFile from shared preferences.", "SharedFilesMetadata");
                                                edit.remove(str);
                                            } else {
                                                gsc.w(edit, str);
                                                gsc.x(edit, gsc.B(D), hvyVar);
                                            }
                                        } catch (ign unused) {
                                            iey.e("%s Failed to deserialize file key %s, remove and continue.", "SharedFilesMetadata", str);
                                            edit.remove(str);
                                        }
                                    }
                                    if (!edit.commit()) {
                                        iey.c("Failed to commit migration metadata to disk");
                                        new Exception("Migrate to ChecksumOnly failed.");
                                        if (hgz.g(this.a).d != ianVar.d && !hgz.e(this.a, ianVar)) {
                                            iey.c(bfn.e(ianVar, "Failed to commit migration version to disk. Fail to set target version to ", "."));
                                            new Exception(bfn.e(ianVar, "Fail to set target version ", "."));
                                        }
                                    }
                                    hgz.e(this.a, ian.a(i4));
                                    i4++;
                                    i3 = 1;
                                } else {
                                    throw new UnsupportedOperationException("Upgrade to version " + a.name() + "not supported!");
                                }
                            } else {
                                int i6 = iey.a;
                                SharedPreferences r2 = gsc.r(this.a, "gms_icing_mdd_shared_files", this.b);
                                SharedPreferences.Editor edit2 = r2.edit();
                                for (String str2 : r2.getAll().keySet()) {
                                    try {
                                        hvw D2 = gsc.D(str2, this.a);
                                        hvy hvyVar2 = (hvy) gsc.t(r2, str2, hvy.a.getParserForType());
                                        if (hvyVar2 == null) {
                                            iey.d("%s: Unable to read sharedFile from shared preferences.", "SharedFilesMetadata");
                                            edit2.remove(str2);
                                        } else {
                                            gsc.w(edit2, str2);
                                            gsc.x(edit2, gsc.C(D2), hvyVar2);
                                        }
                                    } catch (ign unused2) {
                                        iey.e("%s Failed to deserialize file key %s, remove and continue.", "SharedFilesMetadata", str2);
                                        edit2.remove(str2);
                                    }
                                }
                                if (!edit2.commit()) {
                                    iey.c("Failed to commit migration metadata to disk");
                                    new Exception("Migrate to DownloadTransform failed.");
                                    if (hgz.g(this.a).d != ianVar.d) {
                                        iey.c(bfn.e(ianVar, "Failed to commit migration version to disk. Fail to set target version to ", "."));
                                        new Exception(bfn.e(ianVar, "Fail to set target version ", "."));
                                    }
                                }
                                hgz.e(this.a, ian.a(i4));
                                i4++;
                                i3 = 1;
                            }
                        } finally {
                            if (hgz.g(this.a).d != ianVar.d && !hgz.e(this.a, ianVar)) {
                                iey.c(bfn.e(ianVar, "Failed to commit migration version to disk. Fail to set target version to ", "."));
                                new Exception(bfn.e(ianVar, "Fail to set target version ", "."));
                            }
                        }
                    }
                    z = true;
                }
                z = false;
            }
            return mgb.I(Boolean.valueOf(z));
        }
        int i7 = iey.a;
        hgz.f(this.a);
        Context context2 = this.a;
        this.c.t();
        hgz.e(context2, ian.USE_CHECKSUM_ONLY);
        return mgb.I(false);
    }

    @Override // defpackage.icd
    public final man e(final hvw hvwVar) {
        return knj.C(f(new lmy(hvwVar)), new kza() { // from class: ici
            @Override // defpackage.kza
            public final Object a(Object obj) {
                return (hvy) ((lgy) obj).get(hvw.this);
            }
        }, lzj.a);
    }

    @Override // defpackage.icd
    public final man f(lhz lhzVar) {
        SharedPreferences r = gsc.r(this.a, "gms_icing_mdd_shared_files", this.b);
        lgu lguVar = new lgu();
        lnq it = lhzVar.iterator();
        while (it.hasNext()) {
            hvw hvwVar = (hvw) it.next();
            hvy hvyVar = (hvy) gsc.t(r, gsc.E(hvwVar, this.a), hvy.a.getParserForType());
            if (hvyVar != null) {
                lguVar.h(hvwVar, hvyVar);
            }
        }
        return mgb.I(lguVar.d());
    }

    @Override // defpackage.icd
    public final man g(hvw hvwVar) {
        Context context = this.a;
        kzi kziVar = this.b;
        return mgb.I(Boolean.valueOf(gsc.y(gsc.r(context, "gms_icing_mdd_shared_files", kziVar), gsc.E(hvwVar, context))));
    }

    @Override // defpackage.icd
    public final man h(hvw hvwVar, hvy hvyVar) {
        Context context = this.a;
        kzi kziVar = this.b;
        return mgb.I(Boolean.valueOf(gsc.z(gsc.r(context, "gms_icing_mdd_shared_files", kziVar), gsc.E(hvwVar, context), hvyVar)));
    }
}
