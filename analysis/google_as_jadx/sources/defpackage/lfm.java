package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: lfm  reason: default package */
/* loaded from: classes.dex */
final class lfm extends lic {
    static final lfm a = new lfm();
    private static final long serialVersionUID = 0;

    private lfm() {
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
