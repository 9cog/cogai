package defpackage;

import android.content.Context;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: m  reason: default package */
/* loaded from: classes.dex */
public final class m extends p {
    private final boolean b;
    private boolean c;
    private csx d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ce ceVar, boolean z) {
        super(ceVar);
        ogo.e(ceVar, "operation");
        this.b = z;
    }

    public final csx a(Context context) {
        boolean z;
        ogo.e(context, "context");
        if (this.c) {
            return this.d;
        }
        ce ceVar = this.a;
        if (ceVar.a == cd.VISIBLE) {
            z = true;
        } else {
            z = false;
        }
        csx aj = a.aj(context, ceVar.c, z, this.b);
        this.d = aj;
        this.c = true;
        return aj;
    }
}
