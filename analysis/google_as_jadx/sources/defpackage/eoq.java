package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: eoq  reason: default package */
/* loaded from: classes.dex */
public final class eoq implements eot {
    private final iyi a;

    public eoq(iyi iyiVar) {
        this.a = iyiVar;
    }

    @Override // defpackage.eot
    public final int a() {
        return 100;
    }

    @Override // defpackage.eot
    public final irk b(Context context, Executor executor) {
        iry iryVar = new iry();
        iryVar.a = context;
        iryVar.b = executor;
        iryVar.d = this.a;
        return iryVar.a();
    }
}
