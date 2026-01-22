package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: ewv  reason: default package */
/* loaded from: classes.dex */
public final class ewv {
    public static final ewv a;
    public static final ewv b;
    public static final ewv c;
    private static final /* synthetic */ ewv[] e;
    public final int d;

    static {
        ewv ewvVar = new ewv("TYPE_UNKNOWN", 0, 0);
        a = ewvVar;
        ewv ewvVar2 = new ewv("TYPE_OPEN", 1, 1);
        b = ewvVar2;
        ewv ewvVar3 = new ewv("TYPE_DISMISS", 2, 2);
        c = ewvVar3;
        ewv[] ewvVarArr = {ewvVar, ewvVar2, ewvVar3};
        e = ewvVarArr;
        ogl.D(ewvVarArr);
    }

    private ewv(String str, int i, int i2) {
        this.d = i2;
    }

    public static ewv[] values() {
        return (ewv[]) e.clone();
    }
}
