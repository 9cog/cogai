package defpackage;

import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lfl  reason: default package */
/* loaded from: classes.dex */
public final class lfl extends lgs {
    static final lfl a = new lfl();
    private static final long serialVersionUID = 0;

    private lfl() {
        super(lmh.a, 0);
    }

    private Object readResolve() {
        return a;
    }

    @Override // defpackage.lhp, defpackage.ldo, defpackage.llh
    public final /* synthetic */ Map u() {
        return this.map;
    }
}
