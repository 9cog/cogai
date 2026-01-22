package defpackage;

import android.content.Context;
import com.google.android.apps.miphone.aiai.common.superpacks.impl.AiAiPersistentDownloadJobService;
/* compiled from: PG */
/* renamed from: epi  reason: default package */
/* loaded from: classes.dex */
public final class epi implements ned {
    public static iuv b(Context context, iuo iuoVar) {
        nfq nfqVar = new nfq(null, null);
        nfqVar.k(iuoVar, new kzk() { // from class: eph
            @Override // defpackage.kzk
            public final boolean a(Object obj) {
                if (r1 != 0) {
                    return ((imh) obj).b();
                }
                if (!((imh) obj).b()) {
                    return true;
                }
                return false;
            }
        });
        int i = iva.a;
        iuz iuzVar = new iuz();
        iuzVar.c = AiAiPersistentDownloadJobService.class;
        iuzVar.b = context;
        iuzVar.f = 16384;
        iuzVar.g = 32767;
        nfqVar.k(iuzVar.a(), new kzk() { // from class: eph
            @Override // defpackage.kzk
            public final boolean a(Object obj) {
                if (r1 != 0) {
                    return ((imh) obj).b();
                }
                if (!((imh) obj).b()) {
                    return true;
                }
                return false;
            }
        });
        Object obj = nfqVar.b;
        if (obj != null) {
            nfqVar.a = ((lgl) obj).f();
        } else if (nfqVar.a == null) {
            int i2 = lgq.d;
            nfqVar.a = lmc.a;
        }
        return new iuv((lgq) nfqVar.a);
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
