package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* renamed from: bfc  reason: default package */
/* loaded from: classes.dex */
public final class bfc implements bfi {
    public static final bfc a = new bfc();
    private static final abs b = abs.y("c", "v", "i", "o");

    private bfc() {
    }

    @Override // defpackage.bfi
    public final /* bridge */ /* synthetic */ Object a(bfl bflVar, float f) {
        if (bflVar.p() == 1) {
            bflVar.g();
        }
        bflVar.h();
        List list = null;
        List list2 = null;
        List list3 = null;
        boolean z = false;
        while (bflVar.n()) {
            int q = bflVar.q(b);
            if (q != 0) {
                if (q != 1) {
                    if (q != 2) {
                        if (q != 3) {
                            bflVar.l();
                            bflVar.m();
                        } else {
                            list3 = bep.d(bflVar, f);
                        }
                    } else {
                        list2 = bep.d(bflVar, f);
                    }
                } else {
                    list = bep.d(bflVar, f);
                }
            } else {
                z = bflVar.o();
            }
        }
        bflVar.j();
        if (bflVar.p() == 2) {
            bflVar.i();
        }
        if (list != null && list2 != null && list3 != null) {
            if (list.isEmpty()) {
                return new bde(new PointF(), false, Collections.emptyList());
            }
            int size = list.size();
            PointF pointF = (PointF) list.get(0);
            ArrayList arrayList = new ArrayList(size);
            for (int i = 1; i < size; i++) {
                PointF pointF2 = (PointF) list.get(i);
                int i2 = i - 1;
                arrayList.add(new bca(bfs.c((PointF) list.get(i2), (PointF) list3.get(i2)), bfs.c(pointF2, (PointF) list2.get(i)), pointF2));
            }
            if (z) {
                PointF pointF3 = (PointF) list.get(0);
                int i3 = size - 1;
                arrayList.add(new bca(bfs.c((PointF) list.get(i3), (PointF) list3.get(i3)), bfs.c(pointF3, (PointF) list2.get(0)), pointF3));
            }
            return new bde(pointF, z, arrayList);
        }
        throw new IllegalArgumentException("Shape data was missing information.");
    }
}
