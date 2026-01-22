package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
/* compiled from: PG */
/* renamed from: dq  reason: default package */
/* loaded from: classes.dex */
public final class dq {
    final int a;
    int b;
    int c;
    int d;
    ViewGroup e;
    View f;
    View g;
    public fg h;
    fc i;
    Context j;
    boolean k;
    boolean l;
    boolean m;
    boolean n = false;
    boolean o;
    Bundle p;

    public dq(int i) {
        this.a = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(fg fgVar) {
        fc fcVar;
        fg fgVar2 = this.h;
        if (fgVar != fgVar2) {
            if (fgVar2 != null) {
                fgVar2.m(this.i);
            }
            this.h = fgVar;
            if (fgVar != null && (fcVar = this.i) != null) {
                fgVar.g(fcVar);
            }
        }
    }
}
