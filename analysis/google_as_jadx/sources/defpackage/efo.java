package defpackage;

import android.content.Context;
import android.content.Intent;
/* compiled from: PG */
/* renamed from: efo  reason: default package */
/* loaded from: classes.dex */
public final class efo extends ogp implements oft {
    final /* synthetic */ Class a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public efo(Class cls, int i) {
        super(1);
        this.b = i;
        this.a = cls;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.b != 0) {
            Context context = (Context) obj;
            ogo.e(context, "it");
            return new Intent(context, this.a);
        }
        Context context2 = (Context) obj;
        ogo.e(context2, "it");
        return new Intent(context2, this.a);
    }
}
