package defpackage;
/* compiled from: PG */
/* renamed from: mra  reason: default package */
/* loaded from: classes.dex */
public final class mra {
    public static final mnj a;

    static {
        mns createBuilder = mnj.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        ((mnj) mnzVar).b = -315576000000L;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        ((mnj) createBuilder.b).c = -999999999;
        mnj mnjVar = (mnj) createBuilder.m();
        mns createBuilder2 = mnj.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar2 = createBuilder2.b;
        ((mnj) mnzVar2).b = 315576000000L;
        if (!mnzVar2.isMutable()) {
            createBuilder2.o();
        }
        ((mnj) createBuilder2.b).c = 999999999;
        mnj mnjVar2 = (mnj) createBuilder2.m();
        mns createBuilder3 = mnj.a.createBuilder();
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        mnz mnzVar3 = createBuilder3.b;
        ((mnj) mnzVar3).b = 0L;
        if (!mnzVar3.isMutable()) {
            createBuilder3.o();
        }
        ((mnj) createBuilder3.b).c = 0;
        a = (mnj) createBuilder3.m();
    }

    public static mnj a(long j) {
        return b(j, 0);
    }

    public static mnj b(long j, int i) {
        if (i <= -1000000000 || i >= 1000000000) {
            j = mgb.ag(j, i / 1000000000);
            i %= 1000000000;
        }
        if (j > 0 && i < 0) {
            i += 1000000000;
            j--;
        }
        if (j < 0 && i > 0) {
            i -= 1000000000;
            j++;
        }
        mns createBuilder = mnj.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        ((mnj) mnzVar).b = j;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        ((mnj) createBuilder.b).c = i;
        mnj mnjVar = (mnj) createBuilder.m();
        c(mnjVar);
        return mnjVar;
    }

    public static void c(mnj mnjVar) {
        long j = mnjVar.b;
        int i = (j > (-315576000000L) ? 1 : (j == (-315576000000L) ? 0 : -1));
        int i2 = mnjVar.c;
        if (i >= 0 && j <= 315576000000L && i2 >= -999999999 && i2 < 1000000000) {
            int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i3 < 0 || i2 < 0) {
                if (i3 <= 0 && i2 <= 0) {
                    return;
                }
            } else {
                return;
            }
        }
        throw new IllegalArgumentException(hgz.X("Duration is not valid. See proto definition for valid values. Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. Nanos (%s) must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", Long.valueOf(j), Integer.valueOf(i2)));
    }
}
