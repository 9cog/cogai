package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: ebs  reason: default package */
/* loaded from: classes.dex */
public final class ebs {
    public static final ebs a;
    public static final ebs b;
    private static final /* synthetic */ ebs[] c;

    static {
        ebs ebsVar = new ebs("UNKNOWN", 0);
        a = ebsVar;
        ebs ebsVar2 = new ebs("PRODUCTION", 1);
        b = ebsVar2;
        ebs[] ebsVarArr = {ebsVar, ebsVar2};
        c = ebsVarArr;
        ogl.D(ebsVarArr);
    }

    private ebs(String str, int i) {
    }

    public static ebs[] values() {
        return (ebs[]) c.clone();
    }
}
