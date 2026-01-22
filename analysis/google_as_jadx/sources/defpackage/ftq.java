package defpackage;

import java.util.Comparator;
/* compiled from: PG */
/* renamed from: ftq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ftq implements Comparator {
    public final /* synthetic */ boolean a;
    private final /* synthetic */ int b;

    public /* synthetic */ ftq(boolean z, int i) {
        this.b = i;
        this.a = z;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        mlk mlkVar;
        int i;
        int i2;
        mlk mlkVar2;
        if (this.b != 0) {
            mlt mltVar = (mlt) obj;
            mlt mltVar2 = (mlt) obj2;
            lph lphVar = ftr.a;
            if (this.a) {
                mlkVar2 = mltVar2.d;
                if (mlkVar2 == null) {
                    mlkVar2 = mlk.a;
                }
            } else {
                mlkVar2 = mltVar.d;
                if (mlkVar2 == null) {
                    mlkVar2 = mlk.a;
                }
                mltVar = mltVar2;
            }
            i = mlkVar2.c;
            mlk mlkVar3 = mltVar.d;
            if (mlkVar3 == null) {
                mlkVar3 = mlk.a;
            }
            i2 = mlkVar3.c;
        } else {
            mlt mltVar3 = (mlt) obj;
            mlt mltVar4 = (mlt) obj2;
            lph lphVar2 = ftr.a;
            if (this.a) {
                mlkVar = mltVar4.d;
                if (mlkVar == null) {
                    mlkVar = mlk.a;
                }
            } else {
                mlkVar = mltVar3.d;
                if (mlkVar == null) {
                    mlkVar = mlk.a;
                }
                mltVar3 = mltVar4;
            }
            i = mlkVar.c;
            mlk mlkVar4 = mltVar3.d;
            if (mlkVar4 == null) {
                mlkVar4 = mlk.a;
            }
            i2 = mlkVar4.c;
        }
        return i - i2;
    }
}
