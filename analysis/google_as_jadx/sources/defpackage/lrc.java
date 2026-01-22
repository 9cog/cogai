package defpackage;

import java.util.Set;
import java.util.logging.Level;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lrc  reason: default package */
/* loaded from: classes.dex */
public final class lrc extends lqq {
    private final Level a;
    private final Set b;
    private final lqa c;
    private final int d;

    public lrc(String str, int i, Level level, Set set, lqa lqaVar) {
        super(str);
        this.d = 2;
        this.a = level;
        this.b = set;
        this.c = lqaVar;
    }

    @Override // defpackage.lpp
    public final void a(lpo lpoVar) {
        String str = (String) lpoVar.l().d(lpi.a);
        if (str == null) {
            str = d();
        }
        if (str == null) {
            str = lpoVar.f().b();
            int indexOf = str.indexOf(36, str.lastIndexOf(46));
            if (indexOf >= 0) {
                str = str.substring(0, indexOf);
            }
        }
        lrd.c(lpoVar, lre.e(str), 2, this.a, this.b, this.c);
    }

    @Override // defpackage.lpp
    public final boolean b(Level level) {
        return true;
    }
}
