package defpackage;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.google.android.libraries.barhopper.Barcode;
import java.util.List;
/* compiled from: PG */
/* renamed from: beb  reason: default package */
/* loaded from: classes.dex */
public final class beb {
    private static final abs a = abs.y("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");
    private static final abs b = abs.y("k");

    /* JADX WARN: Code restructure failed: missing block: B:64:0x016c, code lost:
        if (r0.b == 1.0f) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static bcs a(bfl bflVar, azj azjVar) {
        bct bctVar;
        bco bcoVar;
        bcj bcjVar;
        bcj bcjVar2;
        bcj q;
        bcj bcjVar3;
        bcj bcjVar4;
        bcj bcjVar5;
        int p = bflVar.p();
        int i = 3;
        if (p == 3) {
            bflVar.h();
        }
        bcj bcjVar6 = null;
        bcm bcmVar = null;
        bct bctVar2 = null;
        bco bcoVar2 = null;
        bcj bcjVar7 = null;
        bcj bcjVar8 = null;
        bcl bclVar = null;
        bcj bcjVar9 = null;
        bcj bcjVar10 = null;
        while (bflVar.n()) {
            switch (bflVar.q(a)) {
                case 0:
                    bcj bcjVar11 = bcjVar7;
                    bflVar.h();
                    while (bflVar.n()) {
                        if (bflVar.q(b) != 0) {
                            bflVar.l();
                            bflVar.m();
                        } else {
                            bcmVar = bdz.a(bflVar, azjVar);
                        }
                    }
                    bflVar.j();
                    bcjVar7 = bcjVar11;
                    break;
                case 1:
                    bctVar2 = bdz.b(bflVar, azjVar);
                    break;
                case 2:
                    bcoVar2 = new bco(wp.v(bflVar, azjVar, bfb.a));
                    break;
                case 3:
                    azjVar.d("Lottie doesn't support 3D layers.");
                    q = wp.q(bflVar, azjVar, false);
                    if (!q.a.isEmpty()) {
                        List list = q.a;
                        Float valueOf = Float.valueOf(0.0f);
                        bcjVar3 = q;
                        bcjVar4 = bcjVar7;
                        list.add(new bfy(azjVar, valueOf, valueOf, (Interpolator) null, 0.0f, Float.valueOf(azjVar.i)));
                    } else {
                        bcjVar3 = q;
                        bcjVar4 = bcjVar7;
                        if (((bfy) bcjVar3.a.get(0)).b == null) {
                            List list2 = bcjVar3.a;
                            Float valueOf2 = Float.valueOf(0.0f);
                            bcjVar5 = bcjVar3;
                            list2.set(0, new bfy(azjVar, valueOf2, valueOf2, (Interpolator) null, 0.0f, Float.valueOf(azjVar.i)));
                            bcjVar7 = bcjVar4;
                            bcjVar6 = bcjVar5;
                            break;
                        }
                    }
                    bcjVar5 = bcjVar3;
                    bcjVar7 = bcjVar4;
                    bcjVar6 = bcjVar5;
                case 4:
                    q = wp.q(bflVar, azjVar, false);
                    if (!q.a.isEmpty()) {
                    }
                    bcjVar5 = bcjVar3;
                    bcjVar7 = bcjVar4;
                    bcjVar6 = bcjVar5;
                    break;
                case Barcode.PRODUCT /* 5 */:
                    bclVar = wp.s(bflVar, azjVar);
                    continue;
                case Barcode.SMS /* 6 */:
                    bcjVar9 = wp.q(bflVar, azjVar, false);
                    continue;
                case Barcode.TEXT /* 7 */:
                    bcjVar10 = wp.q(bflVar, azjVar, false);
                    continue;
                case 8:
                    bcjVar7 = wp.q(bflVar, azjVar, false);
                    continue;
                case Barcode.WIFI /* 9 */:
                    bcjVar8 = wp.q(bflVar, azjVar, false);
                    continue;
                default:
                    bflVar.l();
                    bflVar.m();
                    break;
            }
            i = 3;
        }
        bcj bcjVar12 = bcjVar7;
        if (p == i) {
            bflVar.j();
        }
        if (bcmVar == null || (bcmVar.c() && ((PointF) ((bfy) bcmVar.a.get(0)).b).equals(0.0f, 0.0f))) {
            bcmVar = null;
        }
        if (bctVar2 != null && ((bctVar2 instanceof bcq) || !bctVar2.c() || !((PointF) ((bfy) bctVar2.b().get(0)).b).equals(0.0f, 0.0f))) {
            bctVar = bctVar2;
        } else {
            bctVar = null;
        }
        if (true == b(bcjVar6)) {
            bcjVar6 = null;
        }
        if (bcoVar2 != null) {
            if (bcoVar2.c()) {
                bgb bgbVar = (bgb) ((bfy) bcoVar2.a.get(0)).b;
                if (bgbVar.a == 1.0f) {
                }
            }
            bcoVar = bcoVar2;
            if (true != b(bcjVar12)) {
                bcjVar = null;
            } else {
                bcjVar = bcjVar12;
            }
            if (true != b(bcjVar8)) {
                bcjVar2 = null;
            } else {
                bcjVar2 = bcjVar8;
            }
            return new bcs(bcmVar, bctVar, bcoVar, bcjVar6, bclVar, bcjVar9, bcjVar10, bcjVar, bcjVar2);
        }
        bcoVar = null;
        if (true != b(bcjVar12)) {
        }
        if (true != b(bcjVar8)) {
        }
        return new bcs(bcmVar, bctVar, bcoVar, bcjVar6, bclVar, bcjVar9, bcjVar10, bcjVar, bcjVar2);
    }

    private static /* synthetic */ boolean b(bcj bcjVar) {
        if (bcjVar == null) {
            return true;
        }
        if (bcjVar.c() && ((Float) ((bfy) bcjVar.a.get(0)).b).floatValue() == 0.0f) {
            return true;
        }
        return false;
    }
}
