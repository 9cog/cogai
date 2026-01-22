package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: bdz  reason: default package */
/* loaded from: classes.dex */
public final class bdz {
    private static final abs a = abs.y("k", "x", "y");

    public static bcm a(bfl bflVar, azj azjVar) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (bflVar.p() == 1) {
            bflVar.g();
            while (bflVar.n()) {
                if (bflVar.p() == 3) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new bbp(azjVar, beq.a(bflVar, azjVar, bfx.a(), bev.a, z, false)));
            }
            bflVar.i();
            ber.b(arrayList);
        } else {
            arrayList.add(new bfy(bep.c(bflVar, bfx.a())));
        }
        return new bcm(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static bct b(bfl bflVar, azj azjVar) {
        bflVar.h();
        boolean z = false;
        bcm bcmVar = null;
        bcj bcjVar = null;
        bcj bcjVar2 = null;
        while (bflVar.p() != 4) {
            int q = bflVar.q(a);
            if (q != 0) {
                if (q != 1) {
                    if (q != 2) {
                        bflVar.l();
                        bflVar.m();
                    } else if (bflVar.p() == 6) {
                        bflVar.m();
                        z = true;
                    } else {
                        bcjVar2 = wp.p(bflVar, azjVar);
                    }
                } else if (bflVar.p() == 6) {
                    bflVar.m();
                    z = true;
                } else {
                    bcjVar = wp.p(bflVar, azjVar);
                }
            } else {
                bcmVar = a(bflVar, azjVar);
            }
        }
        bflVar.j();
        if (z) {
            azjVar.d("Lottie doesn't support expressions.");
        }
        if (bcmVar != null) {
            return bcmVar;
        }
        return new bcq(bcjVar, bcjVar2);
    }
}
