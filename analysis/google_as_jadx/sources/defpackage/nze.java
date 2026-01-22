package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: nze  reason: default package */
/* loaded from: classes.dex */
public final class nze {
    int a;

    public nze() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a() {
        if (this.a > 0) {
            return true;
        }
        return false;
    }

    public final int b(lgy lgyVar, int i, int i2, mwt mwtVar) {
        mwv mwvVar;
        mwv mwvVar2;
        if (mwtVar.c == 6) {
            mwvVar = (mwv) mwtVar.d;
        } else {
            mwvVar = mwv.a;
        }
        if (mwvVar.g.size() != 0) {
            if (mwtVar.c == 6) {
                mwvVar2 = (mwv) mwtVar.d;
            } else {
                mwvVar2 = mwv.a;
            }
            Iterator it = mwvVar2.g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                mwu mwuVar = (mwu) it.next();
                for (Integer num : mwuVar.b) {
                    if (num.intValue() == i2) {
                        mvm mvmVar = mwuVar.c;
                        if (mvmVar == null) {
                            mvmVar = mvm.a;
                        }
                        int C = dor.C(mvmVar.b);
                        if (C == 0) {
                            C = 1;
                        }
                        int i3 = C - 2;
                        if (i3 != 2) {
                            if (i3 == 3) {
                                this.a = i + 1;
                            }
                        } else {
                            mvm mvmVar2 = mwuVar.c;
                            if (mvmVar2 == null) {
                                mvmVar2 = mvm.a;
                            }
                            if (lgyVar.containsKey(mvmVar2.c)) {
                                mvm mvmVar3 = mwuVar.c;
                                if (mvmVar3 == null) {
                                    mvmVar3 = mvm.a;
                                }
                                this.a = ((Integer) lgyVar.get(mvmVar3.c)).intValue();
                            }
                        }
                    }
                }
            }
        }
        return this.a;
    }

    public nze(byte[] bArr) {
        this.a = -1;
    }
}
