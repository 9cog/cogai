package defpackage;

import java.util.Objects;
/* compiled from: PG */
/* renamed from: aau  reason: default package */
/* loaded from: classes.dex */
public final class aau implements ajd {
    @Override // defpackage.ajd
    public final void a(ajg ajgVar) {
        if (ajgVar instanceof ack) {
            bdx av = ((ack) ajgVar).av();
            chy au = ajgVar.au();
            for (String str : av.q()) {
                ace p = av.p(str);
                if (p != null) {
                    aaw.d(p, au, ajgVar.J());
                }
            }
            if (!av.q().isEmpty()) {
                au.d(aau.class);
                return;
            }
            return;
        }
        Objects.toString(ajgVar);
        throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ".concat(ajgVar.toString()));
    }
}
