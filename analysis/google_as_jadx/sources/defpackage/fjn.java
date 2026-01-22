package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: fjn  reason: default package */
/* loaded from: classes.dex */
public final class fjn {
    public static final fjn a;
    public static final fjn b;
    public static final fjn c;
    public static final fjn d;
    public static final fjn e;
    private static final /* synthetic */ fjn[] f;

    static {
        fjn fjnVar = new fjn("WHEN_ONLY", 0);
        a = fjnVar;
        fjn fjnVar2 = new fjn("TEXT_ONLY", 1);
        b = fjnVar2;
        fjn fjnVar3 = new fjn("WHEN_MATCHES_TEXT", 2);
        c = fjnVar3;
        fjn fjnVar4 = new fjn("WHEN_FALLBACK_TO_TEXT", 3);
        d = fjnVar4;
        fjn fjnVar5 = new fjn("TEXT_FALLBACK_TO_WHEN", 4);
        e = fjnVar5;
        fjn[] fjnVarArr = {fjnVar, fjnVar2, fjnVar3, fjnVar4, fjnVar5};
        f = fjnVarArr;
        ogl.D(fjnVarArr);
    }

    private fjn(String str, int i) {
    }

    public static fjn[] values() {
        return (fjn[]) f.clone();
    }
}
