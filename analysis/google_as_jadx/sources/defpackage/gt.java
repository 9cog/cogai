package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewDebug;
import android.view.ViewGroup;
/* compiled from: PG */
/* renamed from: gt  reason: default package */
/* loaded from: classes.dex */
public final class gt extends js {
    @ViewDebug.ExportedProperty
    public boolean a;
    @ViewDebug.ExportedProperty
    public int b;
    @ViewDebug.ExportedProperty
    public int c;
    @ViewDebug.ExportedProperty
    public boolean d;
    @ViewDebug.ExportedProperty
    public boolean e;
    public boolean f;

    public gt() {
        super(-2);
        this.a = false;
    }

    public gt(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public gt(gt gtVar) {
        super((ViewGroup.LayoutParams) gtVar);
        this.a = gtVar.a;
    }

    public gt(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }
}
