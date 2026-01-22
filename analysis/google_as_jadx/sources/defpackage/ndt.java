package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
/* compiled from: PG */
/* renamed from: ndt  reason: default package */
/* loaded from: classes.dex */
public class ndt extends ContextWrapper {
    public ac a;
    public LayoutInflater b;
    public LayoutInflater c;
    private final aba d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ndt(Context context, ac acVar) {
        super(context);
        ogl.X(context);
        nds ndsVar = new nds(this);
        this.d = ndsVar;
        this.b = null;
        this.a = acVar;
        acVar.ac.a(ndsVar);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.c == null) {
            if (this.b == null) {
                this.b = (LayoutInflater) getBaseContext().getSystemService("layout_inflater");
            }
            this.c = this.b.cloneInContext(this);
        }
        return this.c;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ndt(LayoutInflater layoutInflater, ac acVar) {
        super(r0);
        ogl.X(layoutInflater);
        Context context = layoutInflater.getContext();
        ogl.X(context);
        nds ndsVar = new nds(this);
        this.d = ndsVar;
        this.b = layoutInflater;
        this.a = acVar;
        acVar.ac.a(ndsVar);
    }
}
