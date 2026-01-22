package defpackage;

import android.net.Uri;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: iap  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iap implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ iap(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [android.content.SharedPreferences, java.lang.Object] */
    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return hie.S((List) obj, new iaq(1));
            }
            Void r6 = (Void) obj;
            boolean z = iba.a;
            this.a.edit().putBoolean("mdd_migrated_to_offroad", true).commit();
            return null;
        }
        lgu lguVar = new lgu();
        lnq it = ((lgy) obj).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            hvh hvhVar = (hvh) entry.getKey();
            if (entry.getValue() != null) {
                if ((hvhVar.b & 256) != 0) {
                    Uri uri = (Uri) entry.getValue();
                    ncm ncmVar = hvhVar.k;
                    if (ncmVar == null) {
                        ncmVar = ncm.a;
                    }
                    ((iba) this.a).l.l();
                    if (ncmVar.b.size() != 0) {
                        uri = uri.buildUpon().encodedFragment(jzc.a(ncmVar)).build();
                    }
                    lguVar.h(hvhVar, uri);
                } else {
                    lguVar.e(entry);
                }
            }
        }
        return lguVar.d();
    }
}
