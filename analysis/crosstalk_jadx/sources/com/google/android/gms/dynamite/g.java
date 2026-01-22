package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
/* loaded from: classes.dex */
final class g implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0086b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0086b c0086b = new DynamiteModule.b.C0086b();
        c0086b.f6480a = aVar.b(context, str);
        int i10 = 1;
        int a10 = aVar.a(context, str, true);
        c0086b.f6481b = a10;
        int i11 = c0086b.f6480a;
        if (i11 == 0) {
            if (a10 == 0) {
                i10 = 0;
                c0086b.f6482c = i10;
                return c0086b;
            }
            i11 = 0;
        }
        if (i11 >= a10) {
            i10 = -1;
        }
        c0086b.f6482c = i10;
        return c0086b;
    }
}
