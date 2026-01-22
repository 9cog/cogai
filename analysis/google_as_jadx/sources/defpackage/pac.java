package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.google.android.apps.miphone.aiai.app.AiAiContentCaptureService;
import com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService;
import com.google.android.as.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import j$.util.Optional;
import java.io.IOException;
import java.util.Set;
import javax.net.ssl.SSLSocket;
/* compiled from: PG */
/* renamed from: pac  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class pac {
    public final /* synthetic */ Object a;

    public pac() {
        this.a = "com.google.android.gms.org.conscrypt";
    }

    public static /* synthetic */ void Q(pac pacVar, kbm kbmVar) {
        if (((kbk) pacVar.a).c.b(kbmVar.a) != null) {
            ((kbk) pacVar.a).d.b();
        }
    }

    public static final void w() {
        ((lpe) ((lpe) eqe.a.e()).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerImpl$3", "onSurveyPrompted", 122, "SurveyManagerImpl.java")).s("onSurveyPrompted");
    }

    public final void A(bys bysVar) {
        ogo.e(bysVar, "inputSession");
        byl bylVar = (byl) this.a;
        bylVar.b.d(bylVar.g());
        ((byl) this.a).b.e(bysVar);
    }

    public final void B(Set set, Set set2) {
        if (true == set.isEmpty()) {
            set = null;
        }
        if (true == set2.isEmpty()) {
            set2 = null;
        }
        ((AiAiContentCaptureService) this.a).setContentCaptureWhitelist(set, set2);
    }

    public final lk C(int i) {
        RecyclerView recyclerView = (RecyclerView) this.a;
        int c = recyclerView.h.c();
        int i2 = 0;
        lk lkVar = null;
        while (true) {
            if (i2 >= c) {
                break;
            }
            lk g = RecyclerView.g(recyclerView.h.f(i2));
            if (g != null && !g.v() && g.c == i) {
                if (recyclerView.h.k(g.a)) {
                    lkVar = g;
                } else {
                    lkVar = g;
                    break;
                }
            }
            i2++;
        }
        if (lkVar == null || ((RecyclerView) this.a).h.k(lkVar.a)) {
            return null;
        }
        return lkVar;
    }

    public final void D(gv gvVar) {
        int i = gvVar.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    return;
                }
                kw kwVar = ((RecyclerView) this.a).n;
                int i2 = gvVar.b;
                int i3 = gvVar.d;
                Object obj = gvVar.c;
                kwVar.z(i2, i3);
                return;
            }
            ((RecyclerView) this.a).n.y(gvVar.b, gvVar.d);
            return;
        }
        ((RecyclerView) this.a).n.w(gvVar.b, gvVar.d);
    }

    public final void E(int i, int i2, Object obj) {
        int i3;
        int i4;
        int i5;
        RecyclerView recyclerView = (RecyclerView) this.a;
        int c = recyclerView.h.c();
        int i6 = 0;
        while (true) {
            i3 = i + i2;
            if (i6 >= c) {
                break;
            }
            View f = recyclerView.h.f(i6);
            lk g = RecyclerView.g(f);
            if (g != null && !g.A() && (i5 = g.c) >= i && i5 < i3) {
                g.f(2);
                g.e(obj);
                ((kx) f.getLayoutParams()).e = true;
            }
            i6++;
        }
        la laVar = recyclerView.e;
        int size = laVar.c.size();
        while (true) {
            size--;
            if (size >= 0) {
                lk lkVar = (lk) laVar.c.get(size);
                if (lkVar != null && (i4 = lkVar.c) >= i && i4 < i3) {
                    lkVar.f(2);
                    laVar.i(size);
                }
            } else {
                ((RecyclerView) this.a).N = true;
                return;
            }
        }
    }

    public final void F(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.a;
        int c = recyclerView.h.c();
        for (int i3 = 0; i3 < c; i3++) {
            lk g = RecyclerView.g(recyclerView.h.f(i3));
            if (g != null && !g.A() && g.c >= i) {
                g.k(i2, false);
                recyclerView.K.f = true;
            }
        }
        la laVar = recyclerView.e;
        int size = laVar.c.size();
        for (int i4 = 0; i4 < size; i4++) {
            lk lkVar = (lk) laVar.c.get(i4);
            if (lkVar != null && lkVar.c >= i) {
                lkVar.k(i2, false);
            }
        }
        recyclerView.requestLayout();
        ((RecyclerView) this.a).M = true;
    }

    public final void G(int i, int i2) {
        ((RecyclerView) this.a).L(i, i2, true);
        RecyclerView recyclerView = (RecyclerView) this.a;
        recyclerView.M = true;
        recyclerView.K.c += i2;
    }

    public final int H() {
        return ((RecyclerView) this.a).getChildCount();
    }

    public final int I(View view) {
        return ((RecyclerView) this.a).indexOfChild(view);
    }

    public final View J(int i) {
        return ((RecyclerView) this.a).getChildAt(i);
    }

    public final void K(View view) {
        lk g = RecyclerView.g(view);
        if (g != null) {
            ((RecyclerView) this.a).al(g, g.o);
            g.o = 0;
        }
    }

    public final void L(int i) {
        View childAt = ((RecyclerView) this.a).getChildAt(i);
        if (childAt != null) {
            ((RecyclerView) this.a).x(childAt);
            childAt.clearAnimation();
        }
        ((RecyclerView) this.a).removeViewAt(i);
    }

    public final void M(lk lkVar) {
        RecyclerView recyclerView = (RecyclerView) this.a;
        recyclerView.n.aM(lkVar.a, recyclerView.e);
    }

    public final void N(lk lkVar, amq amqVar, amq amqVar2) {
        int i;
        int i2;
        lkVar.n(false);
        RecyclerView recyclerView = (RecyclerView) this.a;
        kt ktVar = recyclerView.E;
        if (amqVar != null && ((i = amqVar.b) != (i2 = amqVar2.b) || amqVar.a != amqVar2.a)) {
            if (!ktVar.g(lkVar, i, amqVar.a, i2, amqVar2.a)) {
                return;
            }
        } else {
            ktVar.f(lkVar);
            lkVar.a.setAlpha(0.0f);
            ktVar.c.add(lkVar);
        }
        recyclerView.P();
    }

    public final void O(lk lkVar, amq amqVar, amq amqVar2) {
        int i;
        int i2;
        ((RecyclerView) this.a).e.m(lkVar);
        RecyclerView recyclerView = (RecyclerView) this.a;
        recyclerView.p(lkVar);
        lkVar.n(false);
        kt ktVar = recyclerView.E;
        int i3 = amqVar.b;
        int i4 = amqVar.a;
        View view = lkVar.a;
        if (amqVar2 == null) {
            i = view.getLeft();
        } else {
            i = amqVar2.b;
        }
        int i5 = i;
        if (amqVar2 == null) {
            i2 = view.getTop();
        } else {
            i2 = amqVar2.a;
        }
        int i6 = i2;
        if (!lkVar.v() && (i3 != i5 || i4 != i6)) {
            view.layout(i5, i6, view.getWidth() + i5, view.getHeight() + i6);
            if (!ktVar.g(lkVar, i3, i4, i5, i6)) {
                return;
            }
        } else {
            ktVar.f(lkVar);
            ktVar.b.add(lkVar);
        }
        recyclerView.P();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, ajg] */
    public final void P() {
        Bundle bundle;
        ((ac) this.a).ad.b();
        abw.c(this.a);
        Bundle bundle2 = ((ac) this.a).g;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("registryState");
        } else {
            bundle = null;
        }
        ((ac) this.a).ad.c(bundle);
    }

    public final boolean a(SSLSocket sSLSocket) {
        ogo.e(sSLSocket, "sslSocket");
        String name = sSLSocket.getClass().getName();
        ogo.d(name, "getName(...)");
        return ogy.Q(name, ((String) this.a).concat("."));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kza, java.lang.Object] */
    public final Object b(Object obj) {
        return this.a.a(obj);
    }

    public final /* bridge */ /* synthetic */ Object c() {
        return ((gzc) this.a).b();
    }

    public final void d(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        ((kon) this.a).d(0);
    }

    public final knh e(knh knhVar) {
        if (knhVar instanceof kno) {
            return knhVar;
        }
        return new knf(-((knm) this.a).b(), knhVar);
    }

    public final void f(Drawable drawable) {
        if (drawable != null) {
            FloatingActionButton.d((FloatingActionButton) this.a, drawable);
        }
    }

    public final boolean g() {
        return ((FloatingActionButton) this.a).b;
    }

    public final void h() {
        kbk.a();
        long epochMilli = hnd.K().toEpochMilli();
        kbk kbkVar = (kbk) this.a;
        kbkVar.i = epochMilli;
        pac pacVar = kbkVar.l;
        if (pacVar != null) {
            kbkVar.d.b();
            pacVar.v();
        }
    }

    public final void i(kbm kbmVar) {
        if (!kbmVar.b.equals(kbt.EMBEDDED)) {
            kbk.a();
        }
        Object obj = this.a;
        String str = kbmVar.a;
        kbt kbtVar = kbmVar.b;
        kbk kbkVar = (kbk) obj;
        kbl kblVar = kbkVar.c;
        pac b = kblVar.b(str);
        kbs a = kblVar.a(str);
        if (kbtVar != kbt.EMBEDDED) {
            kbkVar.i = hnd.K().toEpochMilli();
        }
        if (b != null && a != null) {
            a.b();
            b.v();
        }
        kbl kblVar2 = kbkVar.c;
        kblVar2.f.remove(kbmVar.a);
    }

    public final void j() {
        kbk.b();
        kbk kbkVar = (kbk) this.a;
        if (kbkVar.l != null) {
            kbkVar.d.b();
            w();
        }
    }

    public final void k(kbm kbmVar) {
        if (!kbmVar.b.equals(kbt.EMBEDDED)) {
            kbk.b();
        }
        Object obj = this.a;
        String str = kbmVar.a;
        kbk kbkVar = (kbk) obj;
        pac b = kbkVar.c.b(str);
        kbs a = kbkVar.c.a(str);
        if (b != null && a != null) {
            a.b();
            w();
        }
    }

    public final void l() {
        ((ilm) this.a).c(new ihn() { // from class: ith
            @Override // defpackage.ihn
            public final void a(Object obj) {
                ((Runnable) obj).run();
            }
        });
    }

    public final ikz m(String str) {
        ikz ikzVar = (ikz) ((ism) this.a).h.get(str);
        if (ikzVar == null) {
            return ikz.a;
        }
        return ikzVar;
    }

    public final Iterable n() {
        ilu iluVar;
        synchronized (this.a) {
            iluVar = ((ism) this.a).b;
        }
        return iluVar;
    }

    public final Iterable o() {
        ilu iluVar;
        synchronized (this.a) {
            iluVar = ((ism) this.a).d;
        }
        return iluVar;
    }

    public final Iterable p() {
        ilu iluVar;
        synchronized (this.a) {
            iluVar = ((ism) this.a).e;
        }
        return iluVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [hkz, java.lang.Object] */
    public final void q(his hisVar) {
        this.a.i(hisVar);
    }

    public final void r(String str, Exception exc) {
        hft hftVar;
        ((hhi) this.a).j.e(exc, "Failed to download URL [%s].", str);
        hhi hhiVar = (hhi) this.a;
        hhiVar.g.a(hhiVar.f, exc);
        mns createBuilder = hfr.a.createBuilder();
        if (((hhi) this.a).d) {
            hftVar = hft.PCS_PIR_DOWNLOAD_FAILURE;
        } else {
            hftVar = hft.PCS_INPROCESS_PIR_DOWNLOAD_FAILURE;
        }
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        Object obj = this.a;
        hfr hfrVar = (hfr) createBuilder.b;
        hfrVar.c = hftVar.H;
        hfrVar.b |= 1;
        ((hhi) obj).c.a((hfr) createBuilder.m());
    }

    public final void s(IOException iOException) {
        hhi hhiVar = (hhi) this.a;
        hhiVar.j.e(iOException, "Failed to download URL [%s].", hhiVar.a);
        ((hhi) this.a).b();
        nqj nqjVar = new nqj();
        nqjVar.b = iOException;
        nqjVar.c = lwf.IO_ERROR_WRITING_TO_DISK;
        r(((hhi) this.a).a, new mel(nqjVar));
    }

    public final boolean t() {
        boolean z;
        if (!((Optional) hen.c.a).isPresent()) {
            synchronized (hen.b) {
                if (((Optional) hen.c.a).isEmpty()) {
                    ndp ndpVar = hen.c;
                    if (((Context) this.a).checkSelfPermission("android.permission.READ_DEVICE_CONFIG") == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ndpVar.a = Optional.of(Boolean.valueOf(z));
                }
            }
            if (!((Boolean) ((Optional) hen.c.a).get()).booleanValue()) {
                ((lnz) ((lnz) hen.a.g()).j("com/google/android/apps/miphone/astrea/common/config/impl/DeviceFlagManager$1", "deviceConfigAvailable", 75, "DeviceFlagManager.java")).s("Device Config not available: relying on defaults");
            }
            return ((Boolean) ((Optional) hen.c.a).get()).booleanValue();
        }
        return ((Boolean) ((Optional) hen.c.a).get()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List, java.lang.Object] */
    public final void u(Object obj) {
        lob lobVar = hen.a;
        ((hea) obj).a(this.a);
    }

    public final void v() {
        ((lpe) ((lpe) eqe.a.e()).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerImpl$3", "onSurveyClosed", 127, "SurveyManagerImpl.java")).s("onSurveyClosed");
        if (!((eps) this.a).a.b()) {
            eqe.a(((eps) this.a).b, 2);
            return;
        }
        eps epsVar = (eps) this.a;
        mgb.Q(epsVar.a.a(epsVar.g), new eqd(epsVar), lzj.a);
    }

    public final void x(int i) {
        Object obj = this.a;
        if (i == 100) {
            dbp dbpVar = (dbp) obj;
            dbpVar.v.setVisibility(8);
            dbpVar.C();
            return;
        }
        dbp dbpVar2 = (dbp) obj;
        View view = (View) dbpVar2.v.getParent();
        if (view == null) {
            return;
        }
        dbpVar2.v.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = dbpVar2.v.getLayoutParams();
        layoutParams.width = (view.getWidth() * i) / 100;
        dbpVar2.v.setLayoutParams(layoutParams);
    }

    public final void y() {
        Toast.makeText((Context) this.a, (int) R.string.captions_foreground_download_failed_toast_text, 1).show();
    }

    public final void z() {
        ((CaptionsForegroundService) this.a).d();
    }

    public /* synthetic */ pac(Object obj) {
        this.a = obj;
    }

    public pac(Object obj, byte[] bArr) {
        this.a = obj;
    }
}
