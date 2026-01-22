package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: fad  reason: default package */
/* loaded from: classes.dex */
public final class fad {
    public static final fad a;
    public static final fad b;
    public static final fad c;
    public static final fad d;
    public static final fad e;
    public static final fad f;
    private static final /* synthetic */ fad[] g;

    static {
        fad fadVar = new fad("PRIVATE_PROFILE", 0);
        a = fadVar;
        fad fadVar2 = new fad("WORK_PROFILE", 1);
        b = fadVar2;
        fad fadVar3 = new fad("SCREEN", 2);
        c = fadVar3;
        fad fadVar4 = new fad("WIFI", 3);
        d = fadVar4;
        fad fadVar5 = new fad("HEADSET", 4);
        e = fadVar5;
        fad fadVar6 = new fad("LOCALE", 5);
        f = fadVar6;
        fad[] fadVarArr = {fadVar, fadVar2, fadVar3, fadVar4, fadVar5, fadVar6};
        g = fadVarArr;
        ogl.D(fadVarArr);
    }

    private fad(String str, int i) {
    }

    public static fad[] values() {
        return (fad[]) g.clone();
    }
}
