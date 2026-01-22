package defpackage;

import android.os.Bundle;
import android.os.LocaleList;
import j$.time.ZonedDateTime;
/* compiled from: PG */
/* renamed from: bpm  reason: default package */
/* loaded from: classes.dex */
public final class bpm {
    public LocaleList a;
    public ZonedDateTime b;
    public String c;
    public Object d;
    public String e;
    private CharSequence f;
    private int g;
    private int h;
    private Bundle i;
    private byte j;

    public final bpn a() {
        CharSequence charSequence;
        Bundle bundle;
        if (this.j == 3 && (charSequence = this.f) != null && (bundle = this.i) != null) {
            return new bpn(charSequence, this.g, this.h, this.a, this.b, this.c, this.d, bundle, this.e);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f == null) {
            sb.append(" text");
        }
        if ((this.j & 1) == 0) {
            sb.append(" startIndex");
        }
        if ((this.j & 2) == 0) {
            sb.append(" endIndex");
        }
        if (this.i == null) {
            sb.append(" extras");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(int i) {
        this.h = i;
        this.j = (byte) (this.j | 2);
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            this.i = bundle;
            return;
        }
        throw new NullPointerException("Null extras");
    }

    public final void d(int i) {
        this.g = i;
        this.j = (byte) (this.j | 1);
    }

    public final void e(CharSequence charSequence) {
        if (charSequence != null) {
            this.f = charSequence;
            return;
        }
        throw new NullPointerException("Null text");
    }
}
