package defpackage;

import android.content.IntentFilter;
import android.content.pm.ShortcutManager;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fji  reason: default package */
/* loaded from: classes.dex */
final class fji extends ofb implements ofx {
    final /* synthetic */ fjk a;
    final /* synthetic */ IntentFilter b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fji(fjk fjkVar, IntentFilter intentFilter, oei oeiVar) {
        super(2, oeiVar);
        this.a = fjkVar;
        this.b = intentFilter;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fji) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Object, hdy] */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        fjk fjkVar = this.a;
        List<ShortcutManager.ShareShortcutInfo> shareTargets = fjkVar.b.getShareTargets(this.b);
        ogo.d(shareTargets, "getShareTargets(...)");
        ArrayList arrayList = new ArrayList();
        for (ShortcutManager.ShareShortcutInfo shareShortcutInfo : shareTargets) {
            evx evxVar = evx.c;
            String packageName = shareShortcutInfo.getTargetComponent().getPackageName();
            ogo.d(packageName, "getPackageName(...)");
            String className = shareShortcutInfo.getTargetComponent().getClassName();
            ogo.d(className, "getClassName(...)");
            arrayList.add(new ewi(evxVar, packageName, className, Process.myUserHandle().getIdentifier(), shareShortcutInfo.getShortcutInfo(), 0.0f));
        }
        fjkVar.k = arrayList;
        ((lpe) fli.a.f()).t(" shortcutManager#getShareTargets finished with %s shortcuts.", this.a.k.size());
        this.a.j.isPresent();
        if (((ggi) this.a.j.get().f()).d) {
            this.a.i.isPresent();
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fji(this.a, this.b, oeiVar);
    }
}
