package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: jwe  reason: default package */
/* loaded from: classes.dex */
public final class jwe implements jwh {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public jwe(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.jwh
    public final void a(jwz jwzVar) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (jwzVar instanceof jwc) {
                        jwi.e(jwzVar, (Bundle) this.a);
                        ((jwc) jwzVar).a();
                        return;
                    }
                    return;
                } else if (jwzVar instanceof jwa) {
                    jwi.e(jwzVar, (Bundle) this.a);
                    ((jwa) jwzVar).a();
                    return;
                } else {
                    return;
                }
            } else if (jwzVar instanceof jvw) {
                jwi.e(jwzVar, (Bundle) this.a);
                ((jvw) jwzVar).a();
                return;
            } else {
                return;
            }
        }
        ((jwi) this.a).d(jwzVar);
    }
}
