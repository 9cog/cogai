package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: ndg  reason: default package */
/* loaded from: classes.dex */
public final class ndg implements ndx {
    public final ack a;
    public final Context b;
    private final Object c = new Object();
    private volatile bjy d;

    public ndg(ni niVar) {
        this.a = niVar;
        this.b = niVar;
    }

    public static final acj a(ack ackVar, Context context) {
        return new acj(ackVar, new ndc(context));
    }

    @Override // defpackage.ndx
    public final /* bridge */ /* synthetic */ Object bh() {
        if (this.d == null) {
            synchronized (this.c) {
                if (this.d == null) {
                    this.d = ((nde) a(this.a, this.b).a(nde.class)).b;
                }
            }
        }
        return this.d;
    }
}
