package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: ber  reason: default package */
/* loaded from: classes.dex */
public final class ber {
    static final abs a = abs.y("k");

    public static List a(bfl bflVar, azj azjVar, float f, bfi bfiVar, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (bflVar.p() == 6) {
            azjVar.d("Lottie doesn't support expressions.");
            return arrayList;
        }
        bflVar.h();
        while (bflVar.n()) {
            if (bflVar.q(a) != 0) {
                bflVar.m();
            } else if (bflVar.p() == 1) {
                bflVar.g();
                if (bflVar.p() != 7) {
                    while (bflVar.n()) {
                        arrayList.add(beq.a(bflVar, azjVar, f, bfiVar, true, z));
                    }
                } else {
                    arrayList.add(beq.a(bflVar, azjVar, f, bfiVar, false, z));
                }
                bflVar.i();
            } else {
                arrayList.add(beq.a(bflVar, azjVar, f, bfiVar, false, z));
            }
        }
        bflVar.j();
        b(arrayList);
        return arrayList;
    }

    public static void b(List list) {
        int i;
        Object obj;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            bfy bfyVar = (bfy) list.get(i2);
            i2++;
            bfy bfyVar2 = (bfy) list.get(i2);
            bfyVar.h = Float.valueOf(bfyVar2.g);
            if (bfyVar.c == null && (obj = bfyVar2.b) != null) {
                bfyVar.c = obj;
                if (bfyVar instanceof bbp) {
                    ((bbp) bfyVar).a();
                }
            }
        }
        bfy bfyVar3 = (bfy) list.get(i);
        if ((bfyVar3.b == null || bfyVar3.c == null) && list.size() > 1) {
            list.remove(bfyVar3);
        }
    }
}
