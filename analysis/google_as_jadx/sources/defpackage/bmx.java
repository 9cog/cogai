package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.apps.miphone.aiai.actions.data.ActionInvocationDatabase;
/* compiled from: PG */
/* renamed from: bmx  reason: default package */
/* loaded from: classes.dex */
public final class bmx implements ned {
    public static bmo b(Context context, ActionInvocationDatabase actionInvocationDatabase, maq maqVar) {
        ogo.e(context, "context");
        ogo.e(actionInvocationDatabase, "actionInvocationDatabase");
        PackageManager packageManager = context.getPackageManager();
        ogo.d(packageManager, "getPackageManager(...)");
        oms omsVar = efh.a;
        return new bmo(packageManager, actionInvocationDatabase, maqVar, ogy.U(efh.i.plus(new okg("ActionInvocationDataManagerImpl"))));
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
