package defpackage;

import java.util.Set;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: lrb  reason: default package */
/* loaded from: classes.dex */
public final class lrb implements lqs {
    private final Level a;
    private final Set b;
    private final lqa c;
    private final int d;

    public lrb(int i, Level level, Set set, lqa lqaVar) {
        this.d = 2;
        this.a = level;
        this.b = set;
        this.c = lqaVar;
    }

    @Override // defpackage.lqs
    public final lpp a(String str) {
        return new lrd(str, 2, this.a, this.b, this.c);
    }

    public final lrb b(boolean z) {
        Level level;
        if (z) {
            level = Level.ALL;
        } else {
            level = Level.OFF;
        }
        return new lrb(2, level, this.b, this.c);
    }

    private lrb() {
        this(2, Level.ALL, lrd.a, lrd.b);
    }
}
