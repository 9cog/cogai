package defpackage;

import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* renamed from: bck  reason: default package */
/* loaded from: classes.dex */
public final class bck extends bcu {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bck(List list) {
        super(list);
        for (int i = 0; i < list.size(); i++) {
            bfy bfyVar = (bfy) list.get(i);
            abs absVar = (abs) bfyVar.b;
            abs absVar2 = (abs) bfyVar.c;
            if (absVar != null && absVar2 != null) {
                Object obj = absVar.b;
                int length = ((float[]) obj).length;
                Object obj2 = absVar2.b;
                int length2 = ((float[]) obj2).length;
                if (length != length2) {
                    int i2 = length + length2;
                    float[] fArr = new float[i2];
                    System.arraycopy(obj, 0, fArr, 0, length);
                    System.arraycopy(obj2, 0, fArr, length, length2);
                    Arrays.sort(fArr);
                    float f = Float.NaN;
                    int i3 = 0;
                    for (int i4 = 0; i4 < i2; i4++) {
                        float f2 = fArr[i4];
                        if (f2 != f) {
                            fArr[i3] = f2;
                            i3++;
                            f = fArr[i4];
                        }
                    }
                    float[] copyOfRange = Arrays.copyOfRange(fArr, 0, i3);
                    bfyVar = new bfy(absVar.z(copyOfRange), absVar2.z(copyOfRange));
                }
            }
            list.set(i, bfyVar);
        }
    }

    @Override // defpackage.bct
    public final bbh a() {
        return new bbm(this.a);
    }
}
