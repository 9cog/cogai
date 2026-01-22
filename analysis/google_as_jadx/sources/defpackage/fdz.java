package defpackage;

import java.util.Iterator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fdz  reason: default package */
/* loaded from: classes.dex */
final class fdz extends ogp implements oft {
    final /* synthetic */ fea a;
    final /* synthetic */ Set b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fdz(fea feaVar, Set set) {
        super(1);
        this.a = feaVar;
        this.b = set;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
        if (r0 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
        if (defpackage.obr.az(r6.b, r7) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        r1 = false;
     */
    @Override // defpackage.oft
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Object obj2;
        ewi ewiVar = (ewi) obj;
        ogo.e(ewiVar, "candidate");
        boolean z = true;
        if (this.a.a) {
            Iterator it = this.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj2 = it.next();
                    ewi ewiVar2 = (ewi) obj2;
                    String str = ewiVar2.b;
                    int i = ewiVar2.d;
                    ogo.e(str, "packageName");
                    if (ogo.i(ewiVar.b, str) && ewiVar.d == i) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
