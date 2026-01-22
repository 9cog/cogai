package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: jbc  reason: default package */
/* loaded from: classes.dex */
public final class jbc {
    public static final jbc a;
    public static final jbc b;
    private static final /* synthetic */ jbc[] c;

    static {
        jbc jbcVar = new jbc("RAM", 0);
        a = jbcVar;
        jbc jbcVar2 = new jbc("DISK", 1);
        b = jbcVar2;
        jbc[] jbcVarArr = {jbcVar, jbcVar2};
        c = jbcVarArr;
        ogl.D(jbcVarArr);
    }

    private jbc(String str, int i) {
    }

    public static jbc[] values() {
        return (jbc[]) c.clone();
    }
}
