package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: atj  reason: default package */
/* loaded from: classes.dex */
public class atj extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    static {
        apt.a("ConstraintProxy");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        apt.b();
        Objects.toString(intent);
        context.startService(ati.b(context));
    }
}
