package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: hln  reason: default package */
/* loaded from: classes.dex */
public final class hln extends hlg {
    final /* synthetic */ hlo g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hln(hlo hloVar, int i, Bundle bundle) {
        super(hloVar, i, bundle);
        this.g = hloVar;
    }

    @Override // defpackage.hlg
    protected final void a(his hisVar) {
        this.g.f.a(hisVar);
        System.currentTimeMillis();
    }

    @Override // defpackage.hlg
    protected final boolean c() {
        this.g.f.a(his.a);
        return true;
    }
}
