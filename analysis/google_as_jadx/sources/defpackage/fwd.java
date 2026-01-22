package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: fwd  reason: default package */
/* loaded from: classes.dex */
public final class fwd {
    public static final fwd a;
    public static final fwd b;
    public static final fwd c;
    public static final fwd d;
    public static final fwd e;
    private static final /* synthetic */ fwd[] f;

    static {
        fwd fwdVar = new fwd("PENDING_ENTER", 0);
        a = fwdVar;
        fwd fwdVar2 = new fwd("ENTERED", 1);
        b = fwdVar2;
        fwd fwdVar3 = new fwd("ON_SCREEN_PAUSED", 2);
        c = fwdVar3;
        fwd fwdVar4 = new fwd("ON_SCREEN_RESUMED", 3);
        d = fwdVar4;
        fwd fwdVar5 = new fwd("EXITED", 4);
        e = fwdVar5;
        fwd[] fwdVarArr = {fwdVar, fwdVar2, fwdVar3, fwdVar4, fwdVar5};
        f = fwdVarArr;
        ogl.D(fwdVarArr);
    }

    private fwd(String str, int i) {
    }

    public static fwd[] values() {
        return (fwd[]) f.clone();
    }
}
