package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: fvc  reason: default package */
/* loaded from: classes.dex */
public final class fvc {
    public static final fvc a;
    public static final fvc b;
    public static final fvc c;
    public static final fvc d;
    public static final fvc e;
    public static final fvc f;
    private static final /* synthetic */ fvc[] g;

    static {
        fvc fvcVar = new fvc("UNKNOWN", 0);
        a = fvcVar;
        fvc fvcVar2 = new fvc("CONVERSATION_NOTIFICATION", 1);
        b = fvcVar2;
        fvc fvcVar3 = new fvc("CONVERSATION_RECONSTRUCTION", 2);
        c = fvcVar3;
        fvc fvcVar4 = new fvc("MY_VOICE", 3);
        d = fvcVar4;
        fvc fvcVar5 = new fvc("TRANSCRIPTION_CAPTION", 4);
        e = fvcVar5;
        fvc fvcVar6 = new fvc("AMBIENT_ASR", 5);
        f = fvcVar6;
        fvc[] fvcVarArr = {fvcVar, fvcVar2, fvcVar3, fvcVar4, fvcVar5, fvcVar6};
        g = fvcVarArr;
        ogl.D(fvcVarArr);
    }

    private fvc(String str, int i) {
    }

    public static fvc[] values() {
        return (fvc[]) g.clone();
    }
}
