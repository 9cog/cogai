package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: jag  reason: default package */
/* loaded from: classes.dex */
public final class jag {
    public static final jag a;
    public static final jag b;
    public static final jag c;
    private static final /* synthetic */ jag[] e;
    public final int d;

    static {
        jag jagVar = new jag("MEMORY", 0, 0);
        a = jagVar;
        jag jagVar2 = new jag("LOCAL_DISK", 1, 1);
        b = jagVar2;
        jag jagVar3 = new jag("REMOTE_DISK", 2, 2);
        c = jagVar3;
        jag[] jagVarArr = {jagVar, jagVar2, jagVar3};
        e = jagVarArr;
        ogl.D(jagVarArr);
    }

    private jag(String str, int i, int i2) {
        this.d = i2;
    }

    public static jag[] values() {
        return (jag[]) e.clone();
    }
}
