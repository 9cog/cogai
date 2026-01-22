package defpackage;

import java.util.concurrent.ExecutorService;
/* compiled from: PG */
/* renamed from: egz  reason: default package */
/* loaded from: classes.dex */
public final class egz {
    public static final lph a = fkx.a;
    public final egr b;
    public final lai c;
    public final ExecutorService d;
    public final egq e;

    public egz(egr egrVar, lai laiVar, ExecutorService executorService, egq egqVar) {
        this.b = egrVar;
        this.c = laiVar;
        this.d = executorService;
        this.e = egqVar;
    }

    public final egy a(msg msgVar, long j) {
        return new egy(this, msgVar, Long.valueOf(j));
    }
}
