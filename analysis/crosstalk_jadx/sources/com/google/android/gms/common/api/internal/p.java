package com.google.android.gms.common.api.internal;

import z2.a;
/* loaded from: classes.dex */
final class p implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ q f6424e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(q qVar) {
        this.f6424e = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.f fVar;
        a.f fVar2;
        r rVar = this.f6424e.f6425a;
        fVar = rVar.f6427g;
        fVar2 = rVar.f6427g;
        fVar.b(fVar2.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
