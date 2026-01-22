package defpackage;

import java.util.concurrent.TimeUnit;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: oiy  reason: default package */
/* loaded from: classes.dex */
public final class oiy {
    public static final oiy a;
    public static final oiy b;
    public static final oiy c;
    public static final oiy d;
    public static final oiy e;
    public static final oiy f;
    public static final oiy g;
    private static final /* synthetic */ oiy[] i;
    public final TimeUnit h;

    static {
        oiy oiyVar = new oiy("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
        a = oiyVar;
        oiy oiyVar2 = new oiy("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
        b = oiyVar2;
        oiy oiyVar3 = new oiy("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
        c = oiyVar3;
        oiy oiyVar4 = new oiy("SECONDS", 3, TimeUnit.SECONDS);
        d = oiyVar4;
        oiy oiyVar5 = new oiy("MINUTES", 4, TimeUnit.MINUTES);
        e = oiyVar5;
        oiy oiyVar6 = new oiy("HOURS", 5, TimeUnit.HOURS);
        f = oiyVar6;
        oiy oiyVar7 = new oiy("DAYS", 6, TimeUnit.DAYS);
        g = oiyVar7;
        oiy[] oiyVarArr = {oiyVar, oiyVar2, oiyVar3, oiyVar4, oiyVar5, oiyVar6, oiyVar7};
        i = oiyVarArr;
        ogl.D(oiyVarArr);
    }

    private oiy(String str, int i2, TimeUnit timeUnit) {
        this.h = timeUnit;
    }

    public static oiy[] values() {
        return (oiy[]) i.clone();
    }
}
