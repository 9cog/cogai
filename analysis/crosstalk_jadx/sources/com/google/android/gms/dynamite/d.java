package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
/* loaded from: classes.dex */
final class d implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0086b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0086b c0086b = new DynamiteModule.b.C0086b();
        int a10 = aVar.a(context, str, true);
        c0086b.f6481b = a10;
        if (a10 != 0) {
            c0086b.f6482c = 1;
        } else {
            int b10 = aVar.b(context, str);
            c0086b.f6480a = b10;
            if (b10 != 0) {
                c0086b.f6482c = -1;
            }
        }
        return c0086b;
    }
}
