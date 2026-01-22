package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
/* compiled from: PG */
/* renamed from: ndj  reason: default package */
/* loaded from: classes.dex */
public final class ndj implements ndx {
    private volatile Object a;
    private final Object b = new Object();
    private final ac c;
    private final ndo d;

    public ndj(ac acVar) {
        this.c = acVar;
        this.d = new ndo(acVar);
    }

    public static final Context a(Context context) {
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    @Override // defpackage.ndx
    public final Object bh() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    ac acVar = this.c;
                    if (acVar.M() != null) {
                        ogl.W(acVar.M() instanceof ndx, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s", acVar.M().getClass());
                        bkg e = ((ndi) mic.H(this.c.M(), ndi.class)).e();
                        e.b = this.d.bh();
                        e.a = this.c;
                        ogl.T(e.a, ac.class);
                        ogl.T(e.b, ncq.class);
                        this.a = new bjz(e.c, e.d);
                    } else {
                        throw new NullPointerException("Hilt Fragments must be attached before creating the component.");
                    }
                }
            }
        }
        return this.a;
    }
}
