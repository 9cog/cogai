package defpackage;

import android.os.Bundle;
import android.os.LocaleList;
import android.view.textclassifier.TextClassificationContext;
/* compiled from: PG */
/* renamed from: bpz  reason: default package */
/* loaded from: classes.dex */
public final class bpz {
    public LocaleList a;
    public String b;
    public Boolean c;
    public Object d;
    public Bundle e;
    public TextClassificationContext f;
    private CharSequence g;
    private int h;
    private int i;
    private boolean j;
    private byte k;

    public bpz() {
    }

    public final bqa a() {
        CharSequence charSequence;
        Bundle bundle;
        if (this.k == 7 && (charSequence = this.g) != null && (bundle = this.e) != null) {
            return new bqa(charSequence, this.h, this.i, this.a, this.b, this.c, this.d, bundle, this.j, this.f);
        }
        StringBuilder sb = new StringBuilder();
        if (this.g == null) {
            sb.append(" text");
        }
        if ((this.k & 1) == 0) {
            sb.append(" startIndex");
        }
        if ((this.k & 2) == 0) {
            sb.append(" endIndex");
        }
        if (this.e == null) {
            sb.append(" extras");
        }
        if ((this.k & 4) == 0) {
            sb.append(" returnHiddenEntities");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(int i) {
        this.i = i;
        this.k = (byte) (this.k | 2);
    }

    public final void c(boolean z) {
        this.j = z;
        this.k = (byte) (this.k | 4);
    }

    public final void d(int i) {
        this.h = i;
        this.k = (byte) (this.k | 1);
    }

    public final void e(CharSequence charSequence) {
        if (charSequence != null) {
            this.g = charSequence;
            return;
        }
        throw new NullPointerException("Null text");
    }

    public bpz(bqa bqaVar) {
        this.g = bqaVar.a;
        this.h = bqaVar.b;
        this.i = bqaVar.c;
        this.a = bqaVar.d;
        this.b = bqaVar.e;
        this.c = bqaVar.f;
        this.d = bqaVar.g;
        this.e = bqaVar.h;
        this.j = bqaVar.i;
        this.f = bqaVar.j;
        this.k = (byte) 7;
    }
}
