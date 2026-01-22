package defpackage;

import android.content.ComponentName;
/* compiled from: PG */
/* renamed from: gzt  reason: default package */
/* loaded from: classes.dex */
public final class gzt {
    public static final /* synthetic */ int a = 0;
    private final lgy b;

    static {
        lph lphVar = flh.a;
    }

    public gzt(lgy lgyVar) {
        this.b = lgyVar;
    }

    public final mfk a(ComponentName componentName) {
        return (mfk) this.b.getOrDefault(componentName, null);
    }
}
