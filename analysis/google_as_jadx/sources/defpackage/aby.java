package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;
/* compiled from: PG */
/* renamed from: aby  reason: default package */
/* loaded from: classes.dex */
public final class aby implements aje {
    public Bundle a;
    private boolean b;
    private final obx c;
    private final chy d;

    public aby(chy chyVar, ack ackVar) {
        this.d = chyVar;
        this.c = new ocf(new abx(ackVar));
    }

    private final abz c() {
        return (abz) this.c.a();
    }

    @Override // defpackage.aje
    public final Bundle a() {
        Bundle z = wl.z((ocb[]) Arrays.copyOf(new ocb[0], 0));
        ajh.a(z);
        Bundle bundle = this.a;
        if (bundle != null) {
            z.putAll(bundle);
        }
        for (Map.Entry entry : c().a.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a = ((abs) entry.getValue()).b().a();
            if (!a.isEmpty()) {
                z.putBundle(str, a);
            }
        }
        this.b = false;
        return z;
    }

    public final void b() {
        if (!this.b) {
            Bundle b = this.d.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle z = wl.z((ocb[]) Arrays.copyOf(new ocb[0], 0));
            ajh.a(z);
            Bundle bundle = this.a;
            if (bundle != null) {
                z.putAll(bundle);
            }
            if (b != null) {
                z.putAll(b);
            }
            this.a = z;
            this.b = true;
            c();
        }
    }
}
