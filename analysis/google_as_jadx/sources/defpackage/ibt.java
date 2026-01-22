package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: ibt  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ibt implements lzc {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ ibt(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (!((Boolean) obj).booleanValue()) {
                            iey.e("%s: Unable to write back subscription for file entry with %s", "SharedFileManager", this.a);
                            return mgb.I(false);
                        }
                        return mgb.I(true);
                    } else if (!((Boolean) obj).booleanValue()) {
                        iey.e("%s: Unable to modify file subscription for key %s", "SharedFileManager", this.a);
                        return mgb.I(false);
                    } else {
                        return mgb.I(true);
                    }
                }
                List<hvw> list = (List) obj;
                ArrayList arrayList = new ArrayList();
                Object obj2 = this.a;
                try {
                    for (hvw hvwVar : list) {
                        arrayList.add(((icb) obj2).a(hvwVar));
                    }
                } catch (Exception unused) {
                }
                final icb icbVar = (icb) obj2;
                return gsc.H(arrayList).n(new lzb() { // from class: ibu
                    @Override // defpackage.lzb
                    public final man a() {
                        return icb.this.b();
                    }
                }, icbVar.j);
            }
            iey.e("%s: Start download called on file that doesn't exist. Key = %s!", "SharedFileManager", this.a);
            kob a = huu.a();
            a.d = hut.SHARED_FILE_NOT_FOUND_ERROR;
            a.b = (icc) obj;
            return mgb.H(a.a());
        }
        hvy hvyVar = (hvy) obj;
        if (hvyVar == null) {
            iey.e("%s: getSharedFile called on file that doesn't exist! Key = %s", "SharedFileManager", this.a);
            return mgb.H(new icc());
        }
        return mgb.I(hvyVar);
    }
}
