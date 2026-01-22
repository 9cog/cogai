package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: mjc  reason: default package */
/* loaded from: classes.dex */
public final class mjc {
    public boolean a;
    public Object b;

    public mjc() {
        this.a = true;
    }

    public mjc(byte[] bArr) {
    }

    public mjc(Bundle bundle, byte[] bArr) {
        if (!bundle.containsKey("packageName")) {
            this.a = false;
            return;
        }
        this.a = true;
        this.b = bundle.getString("packageName");
    }

    public mjc(Bundle bundle) {
        if (!bundle.containsKey("deeplinkUri")) {
            this.a = false;
            return;
        }
        this.a = true;
        this.b = bundle.getString("deeplinkUri");
    }
}
