package defpackage;

import android.content.Context;
import android.os.UserManager;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: eho  reason: default package */
/* loaded from: classes.dex */
public final class eho implements ned {
    public static ehn b(Context context, ehf ehfVar, hdy hdyVar, Executor executor) {
        return new ehn(ehfVar, hdyVar, executor, (UserManager) context.getSystemService("user"));
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
