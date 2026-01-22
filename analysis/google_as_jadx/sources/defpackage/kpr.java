package defpackage;

import android.graphics.Typeface;
import java.util.Map;
/* compiled from: PG */
/* renamed from: kpr  reason: default package */
/* loaded from: classes.dex */
public final class kpr {
    public final int a;
    public final Object b;

    public kpr(int i, byte[] bArr) {
        this.b = null;
        this.a = i;
    }

    public kpr(Typeface typeface) {
        this.b = typeface;
        this.a = 0;
    }

    public kpr(int i, Map map, byte[] bArr) {
        this.a = i;
        if (map != null) {
            lgy.h(map);
        }
        this.b = bArr;
    }

    public kpr(int i) {
        this(i, (kpd) null);
    }

    public kpr(int i, kpd kpdVar) {
        this.a = i;
        this.b = kpdVar;
        if (i == 4) {
            knj.d(kpdVar, "CompatService cannot be null when state is connected");
        }
    }
}
