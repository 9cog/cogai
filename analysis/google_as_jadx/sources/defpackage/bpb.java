package defpackage;

import android.app.RemoteAction;
import android.os.Bundle;
/* compiled from: PG */
/* renamed from: bpb  reason: default package */
/* loaded from: classes.dex */
public final class bpb {
    public final String a;
    public final CharSequence b;
    public final RemoteAction c;
    public final float d;
    public final Bundle e;
    private final Object f;

    public bpb() {
        throw null;
    }

    public final boolean equals(Object obj) {
        CharSequence charSequence;
        RemoteAction remoteAction;
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpb) {
            bpb bpbVar = (bpb) obj;
            if (this.a.equals(bpbVar.a) && ((charSequence = this.b) != null ? charSequence.equals(bpbVar.b) : bpbVar.b == null) && ((remoteAction = this.c) != null ? remoteAction.equals(bpbVar.c) : bpbVar.c == null)) {
                if (Float.floatToIntBits(this.d) == Float.floatToIntBits(bpbVar.d) && this.e.equals(bpbVar.e) && ((obj2 = this.f) != null ? obj2.equals(bpbVar.f) : bpbVar.f == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = this.a.hashCode() ^ 1000003;
        CharSequence charSequence = this.b;
        int i = 0;
        if (charSequence == null) {
            hashCode = 0;
        } else {
            hashCode = charSequence.hashCode();
        }
        int i2 = ((hashCode3 * 1000003) ^ hashCode) * 1000003;
        RemoteAction remoteAction = this.c;
        if (remoteAction == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = remoteAction.hashCode();
        }
        int floatToIntBits = (((((i2 ^ hashCode2) * 1000003) ^ Float.floatToIntBits(this.d)) * 1000003) ^ this.e.hashCode()) * 1000003;
        Object obj = this.f;
        if (obj != null) {
            i = obj.hashCode();
        }
        return floatToIntBits ^ i;
    }

    public final String toString() {
        Object obj = this.f;
        Bundle bundle = this.e;
        RemoteAction remoteAction = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(remoteAction);
        String valueOf3 = String.valueOf(bundle);
        String valueOf4 = String.valueOf(obj);
        return "AiaiConversationAction{type=" + this.a + ", textReply=" + valueOf + ", action=" + valueOf2 + ", score=" + this.d + ", extras=" + valueOf3 + ", systemRepresentation=" + valueOf4 + "}";
    }

    public bpb(String str, CharSequence charSequence, RemoteAction remoteAction, float f, Bundle bundle, Object obj) {
        this.a = str;
        this.b = charSequence;
        this.c = remoteAction;
        this.d = f;
        this.e = bundle;
        this.f = obj;
    }
}
