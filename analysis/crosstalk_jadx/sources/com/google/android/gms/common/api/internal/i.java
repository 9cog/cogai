package com.google.android.gms.common.api.internal;

import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class i implements w3.f {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ w3.m f6403a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ j f6404b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(j jVar, w3.m mVar) {
        this.f6404b = jVar;
        this.f6403a = mVar;
    }

    @Override // w3.f
    public final void a(w3.l lVar) {
        Map map;
        map = this.f6404b.f6408b;
        map.remove(this.f6403a);
    }
}
