package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: fjm  reason: default package */
/* loaded from: classes.dex */
public final class fjm {
    public static final fjm a;
    public static final fjm b;
    public static final fjm c;
    private static final /* synthetic */ fjm[] d;

    static {
        fjm fjmVar = new fjm("CONTENT_CAPTURE_PREDICTOR", 0);
        a = fjmVar;
        fjm fjmVar2 = new fjm("NOTIFICATION_PREDICTOR", 1);
        b = fjmVar2;
        fjm fjmVar3 = new fjm("NO_PREDICTOR", 2);
        c = fjmVar3;
        fjm[] fjmVarArr = {fjmVar, fjmVar2, fjmVar3};
        d = fjmVarArr;
        ogl.D(fjmVarArr);
    }

    private fjm(String str, int i) {
    }

    public static fjm[] values() {
        return (fjm[]) d.clone();
    }
}
