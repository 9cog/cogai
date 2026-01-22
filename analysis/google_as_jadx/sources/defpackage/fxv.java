package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: fxv  reason: default package */
/* loaded from: classes.dex */
public final class fxv extends ogp implements oft {
    public static final fxv a = new fxv();

    public fxv() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        fxj fxjVar = (fxj) obj;
        ogo.e(fxjVar, "it");
        ogo.e(fxjVar, "<this>");
        Integer valueOf = Integer.valueOf(fye.e(fxjVar.d));
        Integer valueOf2 = Integer.valueOf(fye.e(fxjVar.e));
        Integer valueOf3 = Integer.valueOf(fxjVar.c.length() % 100);
        String f = fye.f(fxjVar.c);
        bqi bqiVar = fxjVar.f;
        String format = String.format("(%d.%d.%s.%s.%s)", Arrays.copyOf(new Object[]{valueOf, valueOf2, valueOf3, f, (bqiVar == null || (r4 = bqiVar.b()) == null) ? "-1" : "-1"}, 5));
        ogo.d(format, "format(...)");
        return format;
    }
}
