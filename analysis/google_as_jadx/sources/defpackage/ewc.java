package defpackage;

import android.os.Process;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: ewc  reason: default package */
/* loaded from: classes.dex */
public final class ewc {
    public static final ewc a;
    public static final ewc b;
    public static final ewc c;
    private static final /* synthetic */ ewc[] f;
    public final lgq d;
    public final int e;

    static {
        ewc ewcVar = new ewc("POPULAR_USED_APPS", 0, ewd.i, Process.myUserHandle().getIdentifier());
        a = ewcVar;
        ewc ewcVar2 = new ewc("POPULAR_MUSIC_APPS", 1, ewd.j, Process.myUserHandle().getIdentifier());
        b = ewcVar2;
        ewc ewcVar3 = new ewc("POPULAR_VIDEO_APPS", 2, ewd.k, Process.myUserHandle().getIdentifier());
        c = ewcVar3;
        ewc[] ewcVarArr = {ewcVar, ewcVar2, ewcVar3};
        f = ewcVarArr;
        ogl.D(ewcVarArr);
    }

    private ewc(String str, int i, lgq lgqVar, int i2) {
        this.d = lgqVar;
        this.e = i2;
    }

    public static ewc[] values() {
        return (ewc[]) f.clone();
    }
}
