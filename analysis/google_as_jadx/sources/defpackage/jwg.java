package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: jwg  reason: default package */
/* loaded from: classes.dex */
public final class jwg implements jwh {
    final /* synthetic */ Bundle a;
    private final /* synthetic */ int b;

    public jwg(Bundle bundle, int i) {
        this.b = i;
        this.a = bundle;
    }

    @Override // defpackage.jwh
    public final void a(jwz jwzVar) {
        if (this.b != 0) {
            if (jwzVar instanceof jwm) {
                jwi.e(jwzVar, this.a);
                ((jwm) jwzVar).a();
            }
        } else if (jwzVar instanceof jww) {
            Bundle bundle = new Bundle();
            ((jww) jwzVar).a();
            String c = jwi.c(jwzVar);
            jxc.a(c);
            this.a.putBundle(c, bundle);
        }
    }
}
