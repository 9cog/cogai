package defpackage;

import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: lob  reason: default package */
/* loaded from: classes.dex */
public final class lob extends lns {
    private static final lop b = new lop(null);

    public lob(lpp lppVar) {
        super(lppVar);
    }

    @Deprecated
    public static lob m(String str) {
        lre.j(!str.isEmpty(), "injected class name is empty");
        return new lob(lqn.d(str.replace('/', '.')));
    }

    @Override // defpackage.lns
    /* renamed from: l */
    public final lnz a(Level level) {
        boolean k = k(level);
        lqn.n(i(), level, k);
        if (!k) {
            return b;
        }
        return new loa(this, level);
    }
}
