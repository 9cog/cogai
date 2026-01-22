package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import java.util.List;
/* compiled from: PG */
/* renamed from: emj  reason: default package */
/* loaded from: classes.dex */
public final class emj implements emh {
    public static final lph a = fkx.a;
    public final List b;
    public final Context c;
    public final Runnable d;
    public elk g;
    public emp i;
    public final hnd j;
    public final elg e = new elg(this);
    public final ServiceConnection f = new emi(this);
    public int h = 2;

    public emj(Context context, hnd hndVar, List list, Runnable runnable) {
        this.c = context.getApplicationContext();
        this.j = hndVar;
        this.b = list;
        this.d = runnable;
    }
}
