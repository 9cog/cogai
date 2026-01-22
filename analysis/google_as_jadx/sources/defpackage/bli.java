package defpackage;

import com.google.android.apps.miphone.aiai.actions.data.ActionInvocationDatabase_Impl;
/* compiled from: PG */
/* renamed from: bli  reason: default package */
/* loaded from: classes.dex */
public final class bli extends ogp implements ofi {
    final /* synthetic */ ActionInvocationDatabase_Impl a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bli(ActionInvocationDatabase_Impl actionInvocationDatabase_Impl, int i) {
        super(0);
        this.b = i;
        this.a = actionInvocationDatabase_Impl;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        if (this.b != 0) {
            return new blg(this.a);
        }
        return new blp(this.a);
    }
}
