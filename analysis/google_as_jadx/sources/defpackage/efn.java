package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: efn  reason: default package */
/* loaded from: classes.dex */
public final class efn extends ogp implements ofi {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public efn(Object obj, int i) {
        super(0);
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        if (this.b != 0) {
            Context u = ((ac) this.a).u();
            ogo.b(u);
            return u;
        }
        return this.a;
    }
}
