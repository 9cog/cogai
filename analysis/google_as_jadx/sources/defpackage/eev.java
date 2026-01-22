package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: eev  reason: default package */
/* loaded from: classes.dex */
public final class eev extends lqq {
    public final AtomicBoolean a;
    private final List b;
    private final lpp c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eev(List list, lpp lppVar, hdy hdyVar, String str) {
        super(str);
        ogo.e(hdyVar, "configReader");
        ogo.e(str, "tagName");
        this.b = list;
        this.c = lppVar;
        this.a = new AtomicBoolean(((efb) hdyVar.f()).a);
        hdyVar.g(new hel() { // from class: eeu
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                boolean z = ((efb) obj).a;
                if (z != ((efb) obj2).a) {
                    eev.this.a.set(z);
                }
            }
        });
    }

    @Override // defpackage.lpp
    public final void a(lpo lpoVar) {
        if (this.a.get()) {
            for (lpp lppVar : this.b) {
                if (lppVar.b(lpoVar.o())) {
                    lppVar.a(lpoVar);
                }
            }
            return;
        }
        this.c.a(lpoVar);
    }

    @Override // defpackage.lpp
    public final boolean b(Level level) {
        ogo.e(level, "lvl");
        if (this.a.get()) {
            for (lpp lppVar : this.b) {
                if (lppVar.b(level)) {
                    return true;
                }
            }
            return false;
        }
        return this.c.b(level);
    }
}
