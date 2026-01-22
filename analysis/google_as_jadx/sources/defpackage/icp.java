package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: icp  reason: default package */
/* loaded from: classes.dex */
public final class icp implements ned {
    private final ico a;

    public icp(ico icoVar) {
        this.a = icoVar;
    }

    public static Context c(ico icoVar) {
        Object obj = icoVar.a;
        ogl.V(obj);
        return (Context) obj;
    }

    @Override // defpackage.obt, defpackage.obs
    /* renamed from: b */
    public final Context a() {
        return c(this.a);
    }
}
