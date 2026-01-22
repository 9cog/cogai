package com.google.android.gms.common.api.internal;

import android.os.Handler;
import com.google.android.gms.common.api.internal.a;
/* loaded from: classes.dex */
final class m implements a.InterfaceC0085a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ b f6419a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(b bVar) {
        this.f6419a = bVar;
    }

    @Override // com.google.android.gms.common.api.internal.a.InterfaceC0085a
    public final void a(boolean z9) {
        Handler handler;
        Handler handler2;
        b bVar = this.f6419a;
        handler = bVar.f6365n;
        handler2 = bVar.f6365n;
        handler.sendMessage(handler2.obtainMessage(1, Boolean.valueOf(z9)));
    }
}
