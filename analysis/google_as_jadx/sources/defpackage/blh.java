package defpackage;

import android.content.Context;
import com.google.android.apps.miphone.aiai.actions.data.ActionInvocationDatabase;
/* compiled from: PG */
/* renamed from: blh  reason: default package */
/* loaded from: classes.dex */
public final class blh implements ned {
    public static ActionInvocationDatabase b(Context context) {
        ogo.e(context, "context");
        ActionInvocationDatabase actionInvocationDatabase = (ActionInvocationDatabase) xf.f(context, ActionInvocationDatabase.class, "action_invokes.db").a();
        ogl.V(actionInvocationDatabase);
        return actionInvocationDatabase;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
