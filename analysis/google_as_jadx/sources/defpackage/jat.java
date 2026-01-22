package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: jat  reason: default package */
/* loaded from: classes.dex */
public final class jat {
    public static final jat a;
    public static final jat b;
    private static final /* synthetic */ jat[] c;

    static {
        jat jatVar = new jat("LOG", 0);
        a = jatVar;
        jat jatVar2 = new jat("STRICT", 1);
        b = jatVar2;
        jat[] jatVarArr = {jatVar, jatVar2};
        c = jatVarArr;
        ogl.D(jatVarArr);
    }

    private jat(String str, int i) {
    }

    public static jat[] values() {
        return (jat[]) c.clone();
    }
}
