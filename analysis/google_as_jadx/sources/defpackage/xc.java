package defpackage;

import android.animation.TimeInterpolator;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: xc  reason: default package */
/* loaded from: classes.dex */
public final class xc extends WindowInsetsAnimation.Callback {
    private final xb a;
    private List b;
    private ArrayList c;
    private final HashMap d;

    public xc(xb xbVar) {
        super(0);
        this.d = new HashMap();
        this.a = xbVar;
    }

    private final ndp a(WindowInsetsAnimation windowInsetsAnimation) {
        ndp ndpVar = (ndp) this.d.get(windowInsetsAnimation);
        if (ndpVar == null) {
            ndp ndpVar2 = new ndp(windowInsetsAnimation);
            this.d.put(windowInsetsAnimation, ndpVar2);
            return ndpVar2;
        }
        return ndpVar;
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        this.a.a.setTranslationY(0.0f);
        this.d.remove(windowInsetsAnimation);
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        xb xbVar = this.a;
        xbVar.a.getLocationOnScreen(xbVar.d);
        xbVar.b = xbVar.d[1];
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = DesugarCollections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            ndp a = a(windowInsetsAnimation);
            ((WindowInsetsAnimation) ((bdx) a.a).a).setFraction(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        xb xbVar = this.a;
        xn m = xn.m(windowInsets);
        Iterator it = this.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ndp ndpVar = (ndp) it.next();
            if ((((WindowInsetsAnimation) ((bdx) ndpVar.a).a).getTypeMask() & 8) != 0) {
                int i = xbVar.c;
                float interpolatedFraction = ((WindowInsetsAnimation) ((bdx) ndpVar.a).a).getInterpolatedFraction() * (-i);
                TimeInterpolator timeInterpolator = khf.a;
                xbVar.a.setTranslationY(i + Math.round(interpolatedFraction));
                break;
            }
        }
        return m.e();
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        a(windowInsetsAnimation);
        um c = um.c(bounds.getLowerBound());
        um c2 = um.c(bounds.getUpperBound());
        xb xbVar = this.a;
        xbVar.a.getLocationOnScreen(xbVar.d);
        int i = xbVar.b - xbVar.d[1];
        xbVar.c = i;
        xbVar.a.setTranslationY(i);
        return new WindowInsetsAnimation.Bounds(c.a(), c2.a());
    }
}
