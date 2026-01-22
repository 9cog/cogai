package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Set;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: epj  reason: default package */
/* loaded from: classes.dex */
public final class epj implements ned {
    public static ikf b(Context context, iuv iuvVar, hdy hdyVar, Set set, Set set2, Optional optional, maq maqVar) {
        ((lpe) fme.a.l().j("com/google/android/apps/miphone/aiai/common/superpacks/impl/SuperpacksModule", "providesSuperpacks", 59, "SuperpacksModule.java")).s("Creating Superpacks");
        hgz.at(iuvVar);
        if (!((eox) hdyVar.f()).g) {
            optional = Optional.empty();
        }
        boolean z = ((eox) hdyVar.f()).b;
        boolean z2 = ((eox) hdyVar.f()).c;
        boolean z3 = ((eox) hdyVar.f()).d;
        boolean z4 = ((eox) hdyVar.f()).e;
        final ike ikeVar = new ike(context.getApplicationContext());
        long j = ivf.a;
        ive iveVar = new ive();
        iveVar.a = context;
        iveVar.c = z;
        iveVar.d = z2;
        iveVar.e = z3;
        iveVar.f = z4;
        iveVar.b = iuvVar;
        iveVar.g = 2;
        if (iveVar.i == null) {
            iveVar.i = new idq(ipi.b(iveVar.a));
        }
        if (iveVar.b == null) {
            int i = iva.a;
            iuz iuzVar = new iuz();
            iuzVar.b = iveVar.a;
            iveVar.b = iuzVar.a();
        }
        ivf ivfVar = new ivf(iveVar);
        iiu iiuVar = new iiu(iml.a);
        nqj nqjVar = new nqj(null, null);
        nqjVar.c = context.getAssets();
        if (!TextUtils.isEmpty("bundled")) {
            nqjVar.a = "bundled";
            nqjVar.b = iml.a;
            iql iqlVar = new iql(nqjVar);
            itd itdVar = new itd(iml.a);
            iqn iqnVar = new iqn(maqVar);
            ikeVar.j = iip.a;
            ikeVar.a(ivfVar);
            ikeVar.a(iqlVar);
            ikeVar.a(iiuVar);
            ikeVar.c.a(itdVar);
            ikeVar.d.a(iqnVar);
            ikeVar.f = imk.a;
            ikeVar.g = 1;
            lnq it = ((lmi) set).iterator();
            while (it.hasNext()) {
                iiw iiwVar = (iiw) it.next();
                ikeVar.e.put(iiwVar.a(), iiwVar.b());
            }
            lnq it2 = ((lmi) set2).iterator();
            while (it2.hasNext()) {
                ikeVar.a((inj) it2.next());
            }
            Objects.requireNonNull(ikeVar);
            optional.ifPresent(new Consumer() { // from class: eou
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ike.this.h = (iki) obj;
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return new ikf(ikeVar);
        }
        throw new IllegalArgumentException("Asset directory must be empty or start with '/'");
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
