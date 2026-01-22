package defpackage;

import android.graphics.Typeface;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kks  reason: default package */
/* loaded from: classes.dex */
public final class kks implements kmx {
    final /* synthetic */ kkt a;
    private final /* synthetic */ int b;

    public kks(kkt kktVar, int i) {
        this.b = i;
        this.a = kktVar;
    }

    @Override // defpackage.kmx
    public final void a(Typeface typeface) {
        if (this.b != 0) {
            kkt kktVar = this.a;
            knb knbVar = kktVar.v;
            if (knbVar != null) {
                knbVar.a();
            }
            if (kktVar.k != typeface) {
                kktVar.k = typeface;
                kktVar.j = knj.i(kktVar.a.getContext().getResources().getConfiguration(), typeface);
                Typeface typeface2 = kktVar.j;
                if (typeface2 == null) {
                    typeface2 = kktVar.k;
                }
                kktVar.i = typeface2;
                kktVar.f();
                return;
            }
            return;
        }
        kkt kktVar2 = this.a;
        knb knbVar2 = kktVar2.u;
        if (knbVar2 != null) {
            knbVar2.a();
        }
        if (kktVar2.n != typeface) {
            kktVar2.n = typeface;
            kktVar2.m = knj.i(kktVar2.a.getContext().getResources().getConfiguration(), typeface);
            Typeface typeface3 = kktVar2.m;
            if (typeface3 == null) {
                typeface3 = kktVar2.n;
            }
            kktVar2.l = typeface3;
            kktVar2.f();
        }
    }
}
