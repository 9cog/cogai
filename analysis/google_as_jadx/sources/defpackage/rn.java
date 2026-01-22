package defpackage;
/* compiled from: PG */
/* renamed from: rn  reason: default package */
/* loaded from: classes.dex */
public final class rn {
    static final boolean[] a = new boolean[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(rj rjVar, qz qzVar, ri riVar) {
        riVar.p = -1;
        riVar.q = -1;
        if (rjVar.aq[0] != 2 && riVar.aq[0] == 4) {
            rh rhVar = riVar.J;
            int i = rhVar.f;
            int j = rjVar.j() - riVar.L.f;
            rhVar.h = qzVar.b(rhVar);
            rh rhVar2 = riVar.L;
            rhVar2.h = qzVar.b(rhVar2);
            qzVar.f(riVar.J.h, i);
            qzVar.f(riVar.L.h, j);
            riVar.p = 2;
            riVar.Z = i;
            int i2 = j - i;
            riVar.V = i2;
            int i3 = riVar.ac;
            if (i2 < i3) {
                riVar.V = i3;
            }
        }
        if (rjVar.aq[1] != 2 && riVar.aq[1] == 4) {
            rh rhVar3 = riVar.K;
            int i4 = rhVar3.f;
            int h = rjVar.h() - riVar.M.f;
            rhVar3.h = qzVar.b(rhVar3);
            rh rhVar4 = riVar.M;
            rhVar4.h = qzVar.b(rhVar4);
            qzVar.f(riVar.K.h, i4);
            qzVar.f(riVar.M.h, h);
            if (riVar.ab > 0 || riVar.ah == 8) {
                rh rhVar5 = riVar.N;
                rhVar5.h = qzVar.b(rhVar5);
                qzVar.f(riVar.N.h, riVar.ab + i4);
            }
            riVar.q = 2;
            riVar.aa = i4;
            int i5 = h - i4;
            riVar.W = i5;
            int i6 = riVar.ad;
            if (i5 < i6) {
                riVar.W = i6;
            }
        }
    }

    public static final boolean b(int i, int i2) {
        if ((i & i2) == i2) {
            return true;
        }
        return false;
    }
}
