package v8;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* loaded from: classes.dex */
public abstract class a extends BroadcastReceiver {
    public abstract void a(Context context);

    public abstract void b(Context context, Intent intent);

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            a(context);
            t8.a.N(context);
            b(context, intent);
        } catch (b9.a e10) {
            e10.printStackTrace();
        } catch (Exception e11) {
            b9.b e12 = b9.b.e();
            e12.g("AwesomeBroadcastReceiver", "UNKNOWN_EXCEPTION", "unexpectedError." + e11.getClass().getSimpleName(), e11);
        }
    }
}
