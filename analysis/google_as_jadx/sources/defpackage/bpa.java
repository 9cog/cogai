package defpackage;

import android.app.RemoteAction;
import android.os.Bundle;
/* compiled from: PG */
/* renamed from: bpa  reason: default package */
/* loaded from: classes.dex */
public final class bpa {
    public String a;
    public CharSequence b;
    public RemoteAction c;
    public float d;
    public Bundle e;
    public Object f;
    public byte g;

    public final void a(Bundle bundle) {
        if (bundle != null) {
            this.e = bundle;
            return;
        }
        throw new NullPointerException("Null extras");
    }
}
