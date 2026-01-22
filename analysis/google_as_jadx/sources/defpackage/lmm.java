package defpackage;

import java.util.Collection;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lmm  reason: default package */
/* loaded from: classes.dex */
public abstract class lmm extends lih {
    public static lmm u(lgq lgqVar, lhz lhzVar, lhz lhzVar2) {
        if (lgqVar.size() > (lhzVar.size() * lhzVar2.size()) / 2) {
            return new lff(lgqVar, lhzVar, lhzVar2);
        }
        return new lnb(lgqVar, lhzVar, lhzVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void v(Object obj, Object obj2, Object obj3, Object obj4) {
        if (obj3 == null) {
            return;
        }
        throw new IllegalArgumentException(hgz.X("Duplicate key: (row=%s, column=%s), values: [%s, %s].", obj, obj2, obj4, obj3));
    }

    @Override // defpackage.ldu
    public final /* bridge */ /* synthetic */ Collection b() {
        if (h()) {
            int i = lgq.d;
            return lmc.a;
        }
        return new lml(this);
    }

    @Override // defpackage.ldu
    public final /* bridge */ /* synthetic */ Set e() {
        if (h()) {
            return lmi.a;
        }
        return new lmk(this);
    }

    public abstract lnk l(int i);

    public abstract Object m(int i);

    @Override // defpackage.lih
    abstract Object writeReplace();
}
