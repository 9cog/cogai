package defpackage;

import java.util.concurrent.Executors;
/* compiled from: PG */
/* renamed from: dwg  reason: default package */
/* loaded from: classes.dex */
public final class dwg {
    public static final maq a;

    static {
        nhh nhhVar = new nhh(null, null);
        nhhVar.h("aiai-photography-%d");
        nhhVar.i(1);
        a = mgb.B(Executors.newFixedThreadPool(2, nhh.j(nhhVar)));
    }
}
