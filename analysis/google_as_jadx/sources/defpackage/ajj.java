package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ajj  reason: default package */
/* loaded from: classes.dex */
public final class ajj {
    public final ajg a;
    public boolean c;
    public Bundle d;
    public boolean e;
    private final ofi h;
    public final wp g = new wp(null);
    public final Map b = new LinkedHashMap();
    public boolean f = true;

    public ajj(ajg ajgVar, ofi ofiVar) {
        this.a = ajgVar;
        this.h = ofiVar;
    }

    public final void a() {
        if (this.a.J().a == aay.INITIALIZED) {
            if (!this.c) {
                this.h.a();
                this.a.J().a(new aba() { // from class: aji
                    @Override // defpackage.aba
                    public final void a(abc abcVar, aax aaxVar) {
                        boolean z;
                        ajj ajjVar = ajj.this;
                        if (aaxVar == aax.ON_START) {
                            z = true;
                        } else if (aaxVar == aax.ON_STOP) {
                            z = false;
                        } else {
                            return;
                        }
                        ajjVar.f = z;
                    }
                });
                this.c = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }
}
