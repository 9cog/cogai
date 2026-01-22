package defpackage;

import android.net.Uri;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: kag  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class kag implements lzb {
    public final /* synthetic */ kal a;
    private final /* synthetic */ int b;

    public /* synthetic */ kag(kal kalVar, int i) {
        this.b = i;
        this.a = kalVar;
    }

    @Override // defpackage.lzb
    public final man a() {
        if (this.b != 0) {
            kal kalVar = this.a;
            return mgb.J(lys.h(kalVar.a, kwy.c(new kae(kalVar, 2)), kalVar.b));
        }
        kal kalVar2 = this.a;
        try {
            return mgb.I(kalVar2.b((Uri) mgb.P(kalVar2.a)));
        } catch (IOException e) {
            kak kakVar = new kak(kalVar2);
            if (!kalVar2.c.e()) {
                return mgb.H(e);
            }
            if (!(e instanceof jxr) && !(e.getCause() instanceof jxr)) {
                return lys.h(((bdy) kalVar2.c.b()).y(e, kakVar), kwy.c(new kae(kalVar2, 0)), kalVar2.b);
            }
            return mgb.H(e);
        }
    }
}
