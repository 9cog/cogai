package defpackage;

import android.os.Bundle;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: abw  reason: default package */
/* loaded from: classes.dex */
public final class abw {
    public static final acn a = new ncu();
    public static final acn b = new ncu();
    public static final acn c = new ncu();

    public static final abs a(aco acoVar) {
        aby abyVar;
        ajg ajgVar = (ajg) acoVar.a(a);
        if (ajgVar != null) {
            ack ackVar = (ack) acoVar.a(b);
            if (ackVar != null) {
                Bundle bundle = (Bundle) acoVar.a(c);
                String str = (String) acoVar.a(acj.a);
                if (str != null) {
                    aje e = ajgVar.au().e();
                    Bundle bundle2 = null;
                    if (e instanceof aby) {
                        abyVar = (aby) e;
                    } else {
                        abyVar = null;
                    }
                    if (abyVar != null) {
                        abz b2 = b(ackVar);
                        abs absVar = (abs) b2.a.get(str);
                        if (absVar == null) {
                            abyVar.b();
                            Bundle bundle3 = abyVar.a;
                            if (bundle3 != null && bundle3.containsKey(str)) {
                                if (!bundle3.containsKey(str)) {
                                    ajh.a(wl.z((ocb[]) Arrays.copyOf(new ocb[0], 0)));
                                }
                                Bundle bundle4 = bundle3.getBundle(str);
                                if (bundle4 == null) {
                                    bundle4 = wl.z((ocb[]) Arrays.copyOf(new ocb[0], 0));
                                    ajh.a(bundle4);
                                }
                                ajh.a(bundle3);
                                bundle3.remove(str);
                                if (bundle3.isEmpty()) {
                                    abyVar.a = null;
                                }
                                bundle2 = bundle4;
                            }
                            abs b3 = abo.b(bundle2, bundle);
                            b2.a.put(str, b3);
                            return b3;
                        }
                        return absVar;
                    }
                    throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    public static final abz b(ack ackVar) {
        abv abvVar = new abv();
        aco h = wr.h(ackVar);
        ogo.e(h, "extras");
        acj acjVar = new acj(ackVar.av(), abvVar, h);
        int i = ogx.a;
        return (abz) acjVar.b.j(new ogj(abz.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final void c(ajg ajgVar) {
        aay aayVar = ajgVar.J().a;
        if (aayVar != aay.INITIALIZED && aayVar != aay.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (ajgVar.au().e() == null) {
            aby abyVar = new aby(ajgVar.au(), (ack) ajgVar);
            ajgVar.au().c("androidx.lifecycle.internal.SavedStateHandlesProvider", abyVar);
            ajgVar.J().a(new abt(abyVar));
        }
    }
}
