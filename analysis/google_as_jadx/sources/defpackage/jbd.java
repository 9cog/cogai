package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: jbd  reason: default package */
/* loaded from: classes.dex */
public final class jbd {
    public static final jbd a;
    public static final jbd b;
    public static final jbd c;
    public static final jbd d;
    private static final /* synthetic */ jbd[] e;

    static {
        jbd jbdVar = new jbd("ANY", 0);
        a = jbdVar;
        jbd jbdVar2 = new jbd("EGRESS", 1);
        b = jbdVar2;
        jbd jbdVar3 = new jbd("JOIN", 2);
        c = jbdVar3;
        jbd jbdVar4 = new jbd("SANDBOX", 3);
        d = jbdVar4;
        jbd[] jbdVarArr = {jbdVar, jbdVar2, jbdVar3, jbdVar4};
        e = jbdVarArr;
        ogl.D(jbdVarArr);
    }

    private jbd(String str, int i) {
    }

    public static jbd[] values() {
        return (jbd[]) e.clone();
    }
}
