package defpackage;

import android.content.Context;
import android.media.AudioManager;
/* compiled from: PG */
/* renamed from: iwy  reason: default package */
/* loaded from: classes.dex */
public abstract class iwy {
    protected AudioManager a;

    public iwy(Context context, String[] strArr) {
        this.a = (AudioManager) context.getSystemService("audio");
    }

    public abstract void a();

    public abstract void b();

    public abstract int c();
}
