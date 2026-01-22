package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: evx  reason: default package */
/* loaded from: classes.dex */
public final class evx {
    public static final evx a;
    public static final evx b;
    public static final evx c;
    public static final evx d;
    public static final evx e;
    public static final evx f;
    public static final evx g;
    public static final evx h;
    private static final /* synthetic */ evx[] k;
    public final String i;
    public final int j;

    static {
        evx evxVar = new evx("UNSPECIFIED", 0, "unspecified", 0);
        a = evxVar;
        evx evxVar2 = new evx("APP", 1, "app", 1);
        b = evxVar2;
        evx evxVar3 = new evx("SHORTCUT", 2, "shortcut", 2);
        c = evxVar3;
        evx evxVar4 = new evx("FOLDER", 3, "folder", 3);
        d = evxVar4;
        evx evxVar5 = new evx("WIDGET", 4, "widget", 4);
        e = evxVar5;
        evx evxVar6 = new evx("PENDING", 5, "block", 5);
        f = evxVar6;
        evx evxVar7 = new evx("CHOOSER_TARGET", 6, "chooser_target", 6);
        g = evxVar7;
        evx evxVar8 = new evx("LAUNCHER", 7, "launcher", 7);
        h = evxVar8;
        evx[] evxVarArr = {evxVar, evxVar2, evxVar3, evxVar4, evxVar5, evxVar6, evxVar7, evxVar8};
        k = evxVarArr;
        ogl.D(evxVarArr);
    }

    private evx(String str, int i, String str2, int i2) {
        this.i = str2;
        this.j = i2;
    }

    public static evx[] values() {
        return (evx[]) k.clone();
    }
}
