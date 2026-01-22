package defpackage;

import android.view.View;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ho  reason: default package */
/* loaded from: classes.dex */
public final class ho extends jl {
    final /* synthetic */ hu a;
    final /* synthetic */ hy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho(hy hyVar, View view, hu huVar) {
        super(view);
        this.b = hyVar;
        this.a = huVar;
    }

    @Override // defpackage.jl
    public final fw a() {
        return this.a;
    }

    @Override // defpackage.jl
    public final boolean b() {
        if (!this.b.b.u()) {
            this.b.b();
            return true;
        }
        return true;
    }
}
