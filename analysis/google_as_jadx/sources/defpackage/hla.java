package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.widget.ListView;
/* compiled from: PG */
/* renamed from: hla  reason: default package */
/* loaded from: classes.dex */
public final class hla {
    public final int a;
    public final Object b;
    public final Object c;

    public hla(hkh hkhVar, int i, hjr hjrVar) {
        this.b = hkhVar;
        this.a = i;
        this.c = hjrVar;
    }

    public final ListView a() {
        return ((ke) this.c).e;
    }

    public hla(kh khVar, fg fgVar, int i) {
        this.c = khVar;
        this.b = fgVar;
        this.a = i;
    }

    public hla(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.b = colorStateList;
        this.c = configuration;
        this.a = theme == null ? 0 : theme.hashCode();
    }
}
