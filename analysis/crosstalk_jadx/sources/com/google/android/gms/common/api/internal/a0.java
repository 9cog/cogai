package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.g;
import z2.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a0 extends g {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ g.a f6347d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(g.a aVar, y2.c[] cVarArr, boolean z9, int i10) {
        super(cVarArr, z9, i10);
        this.f6347d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.g
    public final void b(a.b bVar, w3.m mVar) {
        a3.i iVar;
        iVar = this.f6347d.f6395a;
        iVar.accept(bVar, mVar);
    }
}
