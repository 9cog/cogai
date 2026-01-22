package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: ve  reason: default package */
/* loaded from: classes.dex */
public final class ve implements Callable {
    final /* synthetic */ String a;
    final /* synthetic */ Context b;
    final /* synthetic */ List c;
    final /* synthetic */ int d;

    public ve(String str, Context context, List list, int i) {
        this.a = str;
        this.b = context;
        this.c = list;
        this.d = i;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a */
    public final kpr call() {
        try {
            return vg.b(this.a, this.b, this.c, this.d);
        } catch (Throwable unused) {
            return new kpr(-3, (byte[]) null);
        }
    }
}
