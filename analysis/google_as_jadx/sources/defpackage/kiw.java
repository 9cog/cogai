package defpackage;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kiw  reason: default package */
/* loaded from: classes.dex */
public final class kiw implements Runnable {
    final /* synthetic */ kix a;

    public kiw(kix kixVar) {
        this.a = kixVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kix kixVar = this.a;
        kixVar.b = false;
        yu yuVar = kixVar.c.x;
        if (yuVar != null && yuVar.l()) {
            kix kixVar2 = this.a;
            kixVar2.a(kixVar2.a);
            return;
        }
        kix kixVar3 = this.a;
        BottomSheetBehavior bottomSheetBehavior = kixVar3.c;
        if (bottomSheetBehavior.w == 2) {
            bottomSheetBehavior.ak(kixVar3.a);
        }
    }
}
