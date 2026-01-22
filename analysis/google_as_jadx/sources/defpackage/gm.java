package defpackage;

import android.view.View;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gm  reason: default package */
/* loaded from: classes.dex */
public final class gm extends jl {
    final /* synthetic */ gn a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm(gn gnVar, View view) {
        super(view);
        this.a = gnVar;
    }

    @Override // defpackage.jl
    public final fw a() {
        go goVar = this.a.a.i;
        if (goVar == null) {
            return null;
        }
        return goVar.a();
    }

    @Override // defpackage.jl
    public final boolean b() {
        this.a.a.m();
        return true;
    }

    @Override // defpackage.jl
    public final boolean c() {
        gq gqVar = this.a.a;
        if (gqVar.k != null) {
            return false;
        }
        gqVar.k();
        return true;
    }
}
