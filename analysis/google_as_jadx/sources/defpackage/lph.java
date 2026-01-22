package defpackage;

import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: lph  reason: default package */
/* loaded from: classes.dex */
public final class lph extends lpf {
    public lph(lpp lppVar) {
        super(lppVar);
    }

    public static lph o(String str) {
        return new lph(lqn.d(str));
    }

    public static lph p(String str) {
        return new lph(lrd.c.a(str));
    }

    public static lph q() {
        return new lph(lqn.d(lqn.g().b(lph.class)));
    }

    @Override // defpackage.lns
    /* renamed from: n */
    public final lpe a(Level level) {
        boolean k = k(level);
        lqn.n(i(), level, k);
        if (!k) {
            return b;
        }
        return new lpg(this, level);
    }
}
