package b1;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
/* loaded from: classes.dex */
public abstract class c extends a {

    /* renamed from: m  reason: collision with root package name */
    private int f5496m;

    /* renamed from: n  reason: collision with root package name */
    private int f5497n;

    /* renamed from: o  reason: collision with root package name */
    private LayoutInflater f5498o;

    @Deprecated
    public c(Context context, int i10, Cursor cursor, boolean z9) {
        super(context, cursor, z9);
        this.f5497n = i10;
        this.f5496m = i10;
        this.f5498o = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // b1.a
    public View f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f5498o.inflate(this.f5497n, viewGroup, false);
    }

    @Override // b1.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f5498o.inflate(this.f5496m, viewGroup, false);
    }
}
