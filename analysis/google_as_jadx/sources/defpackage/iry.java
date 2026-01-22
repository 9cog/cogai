package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: iry  reason: default package */
/* loaded from: classes.dex */
public final class iry {
    public Context a;
    public Executor b;
    public iyh c;
    public iyi d;
    private final String e = "superpacks";

    public final isc a() {
        jju jjuVar = new jju(null);
        jjuVar.a = 3;
        jjuVar.b = this.e;
        if (this.c == null) {
            iyi iyiVar = this.d;
            if (iyiVar == null) {
                long j = ise.a;
                otl otlVar = new otl();
                isd isdVar = isd.a;
                byte[] bArr = oty.a;
                otlVar.w = new pac(isdVar);
                otlVar.a(ise.a, TimeUnit.MILLISECONDS);
                otlVar.b(ise.b, TimeUnit.MILLISECONDS);
                long j2 = ise.c;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                ogo.e(timeUnit, "unit");
                otlVar.v = oty.A(j2, timeUnit);
                otlVar.d = true;
                iyiVar = new iyj(new otm(otlVar));
            }
            Context context = this.a;
            hgz.at(context);
            Executor executor = this.b;
            hgz.at(executor);
            this.c = new iyh(iyiVar, context, executor, jjuVar);
        }
        return new isc(this);
    }
}
