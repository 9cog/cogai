package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: oeq  reason: default package */
/* loaded from: classes.dex */
public final class oeq {
    public static final oeq a;
    public static final oeq b;
    public static final oeq c;
    private static final /* synthetic */ oeq[] d;

    static {
        oeq oeqVar = new oeq("COROUTINE_SUSPENDED", 0);
        a = oeqVar;
        oeq oeqVar2 = new oeq("UNDECIDED", 1);
        b = oeqVar2;
        oeq oeqVar3 = new oeq("RESUMED", 2);
        c = oeqVar3;
        oeq[] oeqVarArr = {oeqVar, oeqVar2, oeqVar3};
        d = oeqVarArr;
        ogl.D(oeqVarArr);
    }

    private oeq(String str, int i) {
    }

    public static oeq[] values() {
        return (oeq[]) d.clone();
    }
}
