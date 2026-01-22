package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.Random;
/* compiled from: PG */
/* renamed from: bnm  reason: default package */
/* loaded from: classes.dex */
public final class bnm implements ned {
    public static bmg b(Context context, hdy hdyVar, bmd bmdVar, bmc bmcVar) {
        new Random();
        int i = bng.a;
        PackageManager packageManager = context.getPackageManager();
        ogo.e(packageManager, "packageManager");
        bkq bkqVar = bkq.o;
        ogo.e(packageManager, "packageManager");
        ogo.e(bkqVar, "rankingStrategy");
        return new bnf(new bnj(hdyVar, bmdVar, bmcVar));
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
