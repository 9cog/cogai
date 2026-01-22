package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: igm  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class igm implements kab {
    public final /* synthetic */ iet a;
    private final /* synthetic */ int b;

    public /* synthetic */ igm(iet ietVar, int i) {
        this.b = i;
        this.a = ietVar;
    }

    @Override // defpackage.kab
    public final mpk a(bdy bdyVar, mpk mpkVar) {
        if (this.b != 0) {
            hvq hvqVar = (hvq) mpkVar;
            mns createBuilder = hvq.a.createBuilder();
            lnq it = bdyVar.w().entrySet().iterator();
            iet ietVar = this.a;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                try {
                    String str = (String) entry.getValue();
                    hgz.at(str);
                    try {
                        createBuilder.T((String) entry.getKey(), (hvj) gsc.s(str, hvj.a.getParserForType()));
                    } catch (mor e) {
                        iey.d("SharedPreferences file groups metadata had unexpected format: %s", e);
                        ietVar.k(1084);
                    }
                } catch (ClassCastException | NullPointerException e2) {
                    iey.d("SharedPreferences file groups metadata key wasn't a string: %s", e2);
                    ietVar.k(1083);
                }
            }
            return (hvq) createBuilder.m();
        }
        hwa hwaVar = (hwa) mpkVar;
        mns createBuilder2 = hwa.a.createBuilder();
        lnq it2 = bdyVar.w().entrySet().iterator();
        iet ietVar2 = this.a;
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            try {
                String str2 = (String) entry2.getValue();
                hgz.at(str2);
                try {
                    createBuilder2.V((String) entry2.getKey(), (hvy) gsc.s(str2, hvy.a.getParserForType()));
                } catch (mor e3) {
                    iey.d("SharedPreferences shared files metadata had unexpected format: %s", e3);
                    ietVar2.k(1084);
                }
            } catch (ClassCastException | NullPointerException e4) {
                iey.d("SharedPreferences shared files metadata key wasn't a string: %s", e4);
                ietVar2.k(1083);
            }
        }
        return (hwa) createBuilder2.m();
    }
}
