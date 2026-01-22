package defpackage;

import java.util.HashSet;
import java.util.Set;
/* compiled from: PG */
/* renamed from: dhp  reason: default package */
/* loaded from: classes.dex */
final class dhp implements dho {
    private static final lph a = flc.a;
    private final iwy b;
    private boolean d = true;
    private final Set c = new HashSet();

    public dhp(iwy iwyVar) {
        this.b = iwyVar;
    }

    @Override // defpackage.dho
    public final void a() {
        this.c.clear();
        if (!this.d) {
            this.b.b();
        }
        this.d = true;
    }

    @Override // defpackage.dho
    public final void b(dhg dhgVar) {
        boolean z = true;
        if (this.b.c() == 2) {
            if (this.c.isEmpty()) {
                this.d = true;
            }
            z = false;
        } else {
            this.d = false;
        }
        this.c.add(dhgVar);
        if (z) {
            try {
                this.b.a();
            } catch (iwz e) {
                ((lpe) ((lpe) ((lpe) a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkMuteMediatorImpl", "maybeMute", '/', "UplinkMuteMediatorImpl.java")).s("Error muting call");
            }
        }
    }

    @Override // defpackage.dho
    public final void c(dhg dhgVar) {
        this.c.remove(dhgVar);
        if (this.c.isEmpty() && !this.d) {
            this.b.b();
            this.d = true;
        }
    }
}
