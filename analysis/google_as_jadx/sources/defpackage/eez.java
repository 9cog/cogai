package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: eez  reason: default package */
/* loaded from: classes.dex */
public final class eez extends lqq {
    public final AtomicBoolean a;
    private final obx b;
    private final obx c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eez(hdy hdyVar, String str) {
        super(str);
        ogo.e(hdyVar, "configReader");
        ogo.e(str, "tagName");
        this.b = new ocf(new eey(str, 1));
        this.c = new ocf(new eey(str, 0));
        this.a = new AtomicBoolean(((efb) hdyVar.f()).b);
        hdyVar.g(new hel() { // from class: eex
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                boolean z = ((efb) obj).b;
                if (z != ((efb) obj2).b) {
                    eez.this.a.set(z);
                }
            }
        });
    }

    public static final lpp c(String str, boolean z) {
        return lrd.c.b(z).a(str);
    }

    private final lpp f() {
        return (lpp) this.b.a();
    }

    private final lpp g() {
        return (lpp) this.c.a();
    }

    @Override // defpackage.lpp
    public final void a(lpo lpoVar) {
        if (this.a.get()) {
            g().a(lpoVar);
        } else {
            f().a(lpoVar);
        }
    }

    @Override // defpackage.lpp
    public final boolean b(Level level) {
        ogo.e(level, "lvl");
        if (this.a.get()) {
            return g().b(level);
        }
        return f().b(level);
    }
}
