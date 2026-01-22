package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
/* loaded from: classes.dex */
final class f implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0086b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0086b c0086b = new DynamiteModule.b.C0086b();
        int a10 = aVar.a(context, str, false);
        c0086b.f6481b = a10;
        c0086b.f6482c = a10 != 0 ? 1 : 0;
        return c0086b;
    }
}
