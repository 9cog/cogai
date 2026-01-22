package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: iaq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iaq implements kza {
    private final /* synthetic */ int a;

    public /* synthetic */ iaq(int i) {
        this.a = i;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                Void r5 = (Void) obj;
                                iba.a = true;
                                return null;
                            }
                            boolean z = iba.a;
                            ArrayList arrayList = new ArrayList();
                            for (icm icmVar : (List) obj) {
                                hvi hviVar = icmVar.b.c;
                                if (hviVar == null) {
                                    hviVar = hvi.a;
                                }
                                if (!hviVar.h) {
                                    arrayList.add(icmVar);
                                }
                            }
                            return arrayList;
                        }
                        kzi kziVar = (kzi) obj;
                        boolean z2 = iba.a;
                        if (!kziVar.e()) {
                            return -1;
                        }
                        Integer num = (Integer) kziVar.b();
                        if (num.intValue() < 0) {
                            return -1;
                        }
                        return num;
                    }
                    IOException iOException = (IOException) obj;
                    boolean z3 = iba.a;
                    int i2 = iey.a;
                    return kzi.h(-1);
                }
                Void r52 = (Void) obj;
                boolean z4 = iba.a;
                return true;
            }
            return iba.f((hvj) obj);
        }
        Boolean bool = (Boolean) obj;
        boolean z5 = iba.a;
        return null;
    }
}
