package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.f;
import z2.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class y extends e {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ f.a f6460e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(f.a aVar, c cVar, y2.c[] cVarArr, boolean z9, int i10) {
        super(cVar, cVarArr, z9, i10);
        this.f6460e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.e
    public final void d(a.b bVar, w3.m<Void> mVar) {
        a3.i iVar;
        iVar = this.f6460e.f6384a;
        iVar.accept(bVar, mVar);
    }
}
