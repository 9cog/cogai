package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.DesugarCollections;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: bd  reason: default package */
/* loaded from: classes.dex */
public final class bd {
    private final vp B;
    private final vp C;
    private final vp D;
    private final vp E;
    private final al F;
    private og G;
    private og H;
    private og I;
    private boolean J;
    private ArrayList K;
    private ArrayList L;
    private ArrayList M;
    private final Runnable N;
    private final a O;
    private final pac P;
    public nx d;
    final ArrayList i;
    public final CopyOnWriteArrayList j;
    int k;
    public am l;
    public aj m;
    public ac n;
    ac o;
    ArrayDeque p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public bh u;
    public final csx w;
    private boolean x;
    private ArrayList y;
    public final ArrayList a = new ArrayList();
    public final bcc v = new bcc();
    ArrayList b = new ArrayList();
    public final ao c = new ao(this);
    d e = null;
    boolean f = false;
    public final nq g = new ar(this);
    public final AtomicInteger h = new AtomicInteger();
    private final Map z = DesugarCollections.synchronizedMap(new HashMap());
    private final Map A = DesugarCollections.synchronizedMap(new HashMap());

    public bd() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.i = new ArrayList();
        this.w = new csx(this);
        this.j = new CopyOnWriteArrayList();
        this.B = new vp(this) { // from class: aq
            public final /* synthetic */ bd a;

            {
                this.a = this;
            }

            @Override // defpackage.vp
            public final void a(Object obj) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            doe doeVar = (doe) obj;
                            bd bdVar = this.a;
                            if (bdVar.W()) {
                                bdVar.z(doeVar.a, false);
                                return;
                            }
                            return;
                        }
                        doe doeVar2 = (doe) obj;
                        bd bdVar2 = this.a;
                        if (bdVar2.W()) {
                            bdVar2.u(doeVar2.a, false);
                            return;
                        }
                        return;
                    }
                    Configuration configuration = (Configuration) obj;
                    bd bdVar3 = this.a;
                    if (bdVar3.W()) {
                        bdVar3.q(configuration, false);
                        return;
                    }
                    return;
                }
                Integer num = (Integer) obj;
                bd bdVar4 = this.a;
                if (bdVar4.W() && num.intValue() == 80) {
                    bdVar4.t(false);
                }
            }
        };
        this.C = new vp(this) { // from class: aq
            public final /* synthetic */ bd a;

            {
                this.a = this;
            }

            @Override // defpackage.vp
            public final void a(Object obj) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            doe doeVar = (doe) obj;
                            bd bdVar = this.a;
                            if (bdVar.W()) {
                                bdVar.z(doeVar.a, false);
                                return;
                            }
                            return;
                        }
                        doe doeVar2 = (doe) obj;
                        bd bdVar2 = this.a;
                        if (bdVar2.W()) {
                            bdVar2.u(doeVar2.a, false);
                            return;
                        }
                        return;
                    }
                    Configuration configuration = (Configuration) obj;
                    bd bdVar3 = this.a;
                    if (bdVar3.W()) {
                        bdVar3.q(configuration, false);
                        return;
                    }
                    return;
                }
                Integer num = (Integer) obj;
                bd bdVar4 = this.a;
                if (bdVar4.W() && num.intValue() == 80) {
                    bdVar4.t(false);
                }
            }
        };
        this.D = new vp(this) { // from class: aq
            public final /* synthetic */ bd a;

            {
                this.a = this;
            }

            @Override // defpackage.vp
            public final void a(Object obj) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            doe doeVar = (doe) obj;
                            bd bdVar = this.a;
                            if (bdVar.W()) {
                                bdVar.z(doeVar.a, false);
                                return;
                            }
                            return;
                        }
                        doe doeVar2 = (doe) obj;
                        bd bdVar2 = this.a;
                        if (bdVar2.W()) {
                            bdVar2.u(doeVar2.a, false);
                            return;
                        }
                        return;
                    }
                    Configuration configuration = (Configuration) obj;
                    bd bdVar3 = this.a;
                    if (bdVar3.W()) {
                        bdVar3.q(configuration, false);
                        return;
                    }
                    return;
                }
                Integer num = (Integer) obj;
                bd bdVar4 = this.a;
                if (bdVar4.W() && num.intValue() == 80) {
                    bdVar4.t(false);
                }
            }
        };
        this.E = new vp(this) { // from class: aq
            public final /* synthetic */ bd a;

            {
                this.a = this;
            }

            @Override // defpackage.vp
            public final void a(Object obj) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            doe doeVar = (doe) obj;
                            bd bdVar = this.a;
                            if (bdVar.W()) {
                                bdVar.z(doeVar.a, false);
                                return;
                            }
                            return;
                        }
                        doe doeVar2 = (doe) obj;
                        bd bdVar2 = this.a;
                        if (bdVar2.W()) {
                            bdVar2.u(doeVar2.a, false);
                            return;
                        }
                        return;
                    }
                    Configuration configuration = (Configuration) obj;
                    bd bdVar3 = this.a;
                    if (bdVar3.W()) {
                        bdVar3.q(configuration, false);
                        return;
                    }
                    return;
                }
                Integer num = (Integer) obj;
                bd bdVar4 = this.a;
                if (bdVar4.W() && num.intValue() == 80) {
                    bdVar4.t(false);
                }
            }
        };
        this.P = new pac(this, null);
        this.k = -1;
        this.F = new as(this);
        this.O = new a();
        this.p = new ArrayDeque();
        this.N = new at(this, 0);
    }

    public static boolean V(int i) {
        if (Log.isLoggable("FragmentManager", i)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Set ab(d dVar) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < dVar.d.size(); i++) {
            ac acVar = ((bo) dVar.d.get(i)).b;
            if (acVar != null && dVar.j) {
                hashSet.add(acVar);
            }
        }
        return hashSet;
    }

    public static final boolean ac(ac acVar) {
        if (!acVar.L || !acVar.M) {
            boolean z = false;
            for (ac acVar2 : acVar.C.v.f()) {
                if (acVar2 != null) {
                    z = ac(acVar2);
                    continue;
                }
                if (z) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    static final boolean ad(ac acVar) {
        if (acVar == null) {
            return true;
        }
        if (acVar.M && (acVar.A == null || ad(acVar.D))) {
            return true;
        }
        return false;
    }

    static final void af(ac acVar) {
        if (V(2)) {
            Objects.toString(acVar);
        }
        if (acVar.H) {
            acVar.H = false;
            acVar.T = !acVar.T;
        }
    }

    private final ViewGroup ai(ac acVar) {
        ViewGroup viewGroup = acVar.O;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (acVar.F > 0 && this.m.b()) {
            View a = this.m.a(acVar.F);
            if (a instanceof ViewGroup) {
                return (ViewGroup) a;
            }
            return null;
        }
        return null;
    }

    private final Set aj() {
        HashSet hashSet = new HashSet();
        for (bn bnVar : this.v.e()) {
            ViewGroup viewGroup = bnVar.a.O;
            if (viewGroup != null) {
                hashSet.add(a.W(viewGroup, ah()));
            }
        }
        return hashSet;
    }

    private final void ak() {
        if (!Y()) {
            return;
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }

    private final void al() {
        this.x = false;
        this.L.clear();
        this.K.clear();
    }

    private final void am() {
        if (this.J) {
            this.J = false;
            as();
        }
    }

    private final void an(boolean z) {
        if (!this.x) {
            if (this.l == null) {
                if (this.t) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            } else if (Looper.myLooper() == this.l.d.getLooper()) {
                if (!z) {
                    ak();
                }
                if (this.K == null) {
                    this.K = new ArrayList();
                    this.L = new ArrayList();
                    return;
                }
                return;
            } else {
                throw new IllegalStateException("Must be called from main thread of fragment host");
            }
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    /* JADX WARN: Code restructure failed: missing block: B:269:0x0654, code lost:
        if (r7 == r6) goto L333;
     */
    /* JADX WARN: Removed duplicated region for block: B:348:0x07d7 A[Catch: all -> 0x0829, LOOP:35: B:346:0x07d1->B:348:0x07d7, LOOP_END, TryCatch #0 {, blocks: (B:202:0x04e4, B:203:0x04f3, B:205:0x04f9, B:207:0x0507, B:211:0x0510, B:212:0x0513, B:213:0x0517, B:215:0x051d, B:217:0x0527, B:219:0x052e, B:220:0x0531, B:226:0x0546, B:228:0x054c, B:222:0x0536, B:224:0x053d, B:225:0x0540, B:229:0x0552, B:231:0x055a, B:235:0x056c, B:236:0x0580, B:238:0x0586, B:240:0x05a0, B:245:0x05ac, B:246:0x05b6, B:248:0x05bc, B:250:0x05d6, B:255:0x05df, B:257:0x05e8, B:258:0x05ee, B:259:0x0604, B:261:0x060a, B:262:0x0633, B:263:0x0639, B:265:0x063f, B:272:0x065d, B:273:0x066e, B:274:0x0677, B:276:0x067d, B:278:0x068a, B:279:0x068e, B:280:0x0697, B:282:0x069d, B:283:0x06a7, B:284:0x06ab, B:286:0x06b1, B:287:0x06bb, B:288:0x06c9, B:290:0x06cf, B:291:0x06dd, B:292:0x06e6, B:294:0x06ec, B:296:0x0705, B:298:0x0709, B:299:0x070d, B:301:0x0717, B:303:0x071e, B:304:0x0722, B:306:0x0728, B:307:0x072b, B:308:0x0735, B:309:0x0739, B:311:0x073f, B:313:0x074b, B:315:0x0752, B:317:0x0758, B:319:0x075f, B:320:0x0763, B:321:0x076c, B:323:0x0771, B:325:0x0777, B:327:0x0785, B:330:0x078e, B:331:0x0792, B:333:0x0798, B:337:0x07a8, B:338:0x07b1, B:340:0x07b7, B:341:0x07c3, B:345:0x07cc, B:346:0x07d1, B:348:0x07d7, B:353:0x07ea, B:355:0x07f2, B:360:0x0811, B:357:0x07fb, B:359:0x0805), top: B:394:0x04e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x07f2 A[Catch: all -> 0x0829, TryCatch #0 {, blocks: (B:202:0x04e4, B:203:0x04f3, B:205:0x04f9, B:207:0x0507, B:211:0x0510, B:212:0x0513, B:213:0x0517, B:215:0x051d, B:217:0x0527, B:219:0x052e, B:220:0x0531, B:226:0x0546, B:228:0x054c, B:222:0x0536, B:224:0x053d, B:225:0x0540, B:229:0x0552, B:231:0x055a, B:235:0x056c, B:236:0x0580, B:238:0x0586, B:240:0x05a0, B:245:0x05ac, B:246:0x05b6, B:248:0x05bc, B:250:0x05d6, B:255:0x05df, B:257:0x05e8, B:258:0x05ee, B:259:0x0604, B:261:0x060a, B:262:0x0633, B:263:0x0639, B:265:0x063f, B:272:0x065d, B:273:0x066e, B:274:0x0677, B:276:0x067d, B:278:0x068a, B:279:0x068e, B:280:0x0697, B:282:0x069d, B:283:0x06a7, B:284:0x06ab, B:286:0x06b1, B:287:0x06bb, B:288:0x06c9, B:290:0x06cf, B:291:0x06dd, B:292:0x06e6, B:294:0x06ec, B:296:0x0705, B:298:0x0709, B:299:0x070d, B:301:0x0717, B:303:0x071e, B:304:0x0722, B:306:0x0728, B:307:0x072b, B:308:0x0735, B:309:0x0739, B:311:0x073f, B:313:0x074b, B:315:0x0752, B:317:0x0758, B:319:0x075f, B:320:0x0763, B:321:0x076c, B:323:0x0771, B:325:0x0777, B:327:0x0785, B:330:0x078e, B:331:0x0792, B:333:0x0798, B:337:0x07a8, B:338:0x07b1, B:340:0x07b7, B:341:0x07c3, B:345:0x07cc, B:346:0x07d1, B:348:0x07d7, B:353:0x07ea, B:355:0x07f2, B:360:0x0811, B:357:0x07fb, B:359:0x0805), top: B:394:0x04e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x07f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void ao(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        Object obj;
        boolean z;
        Iterator it;
        Object obj2;
        Object obj3;
        boolean z2;
        boolean z3;
        boolean z4;
        Iterator it2;
        boolean z5;
        boolean z6;
        int i3;
        int i4;
        int i5;
        int i6;
        byte[] bArr;
        ArrayList arrayList3 = arrayList;
        ArrayList arrayList4 = arrayList2;
        boolean z7 = ((d) arrayList3.get(i)).s;
        ArrayList arrayList5 = this.M;
        if (arrayList5 == null) {
            this.M = new ArrayList();
        } else {
            arrayList5.clear();
        }
        this.M.addAll(this.v.g());
        ac acVar = this.o;
        int i7 = i;
        boolean z8 = false;
        while (true) {
            int i8 = 2;
            int i9 = 1;
            if (i7 < i2) {
                d dVar = (d) arrayList3.get(i7);
                if (!((Boolean) arrayList4.get(i7)).booleanValue()) {
                    ArrayList arrayList6 = this.M;
                    int i10 = 0;
                    while (i10 < dVar.d.size()) {
                        bo boVar = (bo) dVar.d.get(i10);
                        int i11 = boVar.a;
                        if (i11 != i9) {
                            if (i11 != i8) {
                                if (i11 != 3 && i11 != 6) {
                                    if (i11 != 7) {
                                        if (i11 == 8) {
                                            dVar.d.add(i10, new bo(9, acVar, null));
                                            boVar.c = true;
                                            acVar = boVar.b;
                                            i10++;
                                        }
                                    } else {
                                        i5 = 1;
                                    }
                                } else {
                                    arrayList6.remove(boVar.b);
                                    ac acVar2 = boVar.b;
                                    if (acVar2 == acVar) {
                                        dVar.d.add(i10, new bo(9, acVar2));
                                        i10++;
                                        i5 = 1;
                                        acVar = null;
                                        i10 += i5;
                                        i9 = i5;
                                        i8 = 2;
                                    }
                                }
                                i5 = 1;
                                i10 += i5;
                                i9 = i5;
                                i8 = 2;
                            } else {
                                ac acVar3 = boVar.b;
                                int i12 = acVar3.F;
                                int size = arrayList6.size() - 1;
                                boolean z9 = false;
                                while (size >= 0) {
                                    ac acVar4 = (ac) arrayList6.get(size);
                                    if (acVar4.F == i12) {
                                        if (acVar4 == acVar3) {
                                            i6 = i12;
                                            z9 = true;
                                        } else {
                                            if (acVar4 == acVar) {
                                                i6 = i12;
                                                bArr = null;
                                                dVar.d.add(i10, new bo(9, acVar4, null));
                                                i10++;
                                                acVar = null;
                                            } else {
                                                i6 = i12;
                                                bArr = null;
                                            }
                                            bo boVar2 = new bo(3, acVar4, bArr);
                                            boVar2.d = boVar.d;
                                            boVar2.f = boVar.f;
                                            boVar2.e = boVar.e;
                                            boVar2.g = boVar.g;
                                            dVar.d.add(i10, boVar2);
                                            arrayList6.remove(acVar4);
                                            i10++;
                                        }
                                    } else {
                                        i6 = i12;
                                    }
                                    size--;
                                    i12 = i6;
                                }
                                if (z9) {
                                    dVar.d.remove(i10);
                                    i10--;
                                    i5 = 1;
                                    i10 += i5;
                                    i9 = i5;
                                    i8 = 2;
                                } else {
                                    i5 = 1;
                                    boVar.a = 1;
                                    boVar.c = true;
                                    arrayList6.add(acVar3);
                                    i10 += i5;
                                    i9 = i5;
                                    i8 = 2;
                                }
                            }
                        } else {
                            i5 = i9;
                        }
                        arrayList6.add(boVar.b);
                        i10 += i5;
                        i9 = i5;
                        i8 = 2;
                    }
                } else {
                    ArrayList arrayList7 = this.M;
                    for (int size2 = dVar.d.size() - 1; size2 >= 0; size2--) {
                        bo boVar3 = (bo) dVar.d.get(size2);
                        int i13 = boVar3.a;
                        if (i13 != 1) {
                            if (i13 != 3) {
                                switch (i13) {
                                    case 8:
                                        acVar = null;
                                        break;
                                    case Barcode.WIFI /* 9 */:
                                        acVar = boVar3.b;
                                        break;
                                    case Barcode.GEO /* 10 */:
                                        boVar3.i = boVar3.h;
                                        break;
                                }
                            }
                            arrayList7.add(boVar3.b);
                        }
                        arrayList7.remove(boVar3.b);
                    }
                }
                if (!z8 && !dVar.j) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                i7++;
                arrayList3 = arrayList;
                arrayList4 = arrayList2;
            } else {
                this.M.clear();
                if (!z7 && this.k > 0) {
                    for (int i14 = i; i14 < i2; i14++) {
                        ArrayList arrayList8 = ((d) arrayList.get(i14)).d;
                        int size3 = arrayList8.size();
                        for (int i15 = 0; i15 < size3; i15++) {
                            ac acVar5 = ((bo) arrayList8.get(i15)).b;
                            if (acVar5 != null && acVar5.A != null) {
                                this.v.j(i(acVar5));
                            }
                        }
                    }
                }
                for (int i16 = i; i16 < i2; i16++) {
                    d dVar2 = (d) arrayList.get(i16);
                    if (((Boolean) arrayList2.get(i16)).booleanValue()) {
                        dVar2.a(-1);
                        for (int size4 = dVar2.d.size() - 1; size4 >= 0; size4--) {
                            bo boVar4 = (bo) dVar2.d.get(size4);
                            ac acVar6 = boVar4.b;
                            if (acVar6 != null) {
                                acVar6.t = false;
                                acVar6.ae(true);
                                int i17 = dVar2.i;
                                int i18 = 8194;
                                int i19 = 4097;
                                if (i17 != 4097) {
                                    if (i17 != 8194) {
                                        i18 = 4100;
                                        i19 = 8197;
                                        if (i17 != 8197) {
                                            if (i17 != 4099) {
                                                if (i17 != 4100) {
                                                    i18 = 0;
                                                }
                                            } else {
                                                i18 = 4099;
                                            }
                                        }
                                    }
                                    i18 = i19;
                                }
                                acVar6.ad(i18);
                                acVar6.af(dVar2.r, dVar2.q);
                            }
                            switch (boVar4.a) {
                                case 1:
                                    acVar6.Z(boVar4.d, boVar4.e, boVar4.f, boVar4.g);
                                    dVar2.a.N(acVar6, true);
                                    dVar2.a.L(acVar6);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + boVar4.a);
                                case 3:
                                    acVar6.Z(boVar4.d, boVar4.e, boVar4.f, boVar4.g);
                                    dVar2.a.h(acVar6);
                                    break;
                                case 4:
                                    acVar6.Z(boVar4.d, boVar4.e, boVar4.f, boVar4.g);
                                    bd bdVar = dVar2.a;
                                    af(acVar6);
                                    break;
                                case Barcode.PRODUCT /* 5 */:
                                    acVar6.Z(boVar4.d, boVar4.e, boVar4.f, boVar4.g);
                                    dVar2.a.N(acVar6, true);
                                    dVar2.a.I(acVar6);
                                    break;
                                case Barcode.SMS /* 6 */:
                                    acVar6.Z(boVar4.d, boVar4.e, boVar4.f, boVar4.g);
                                    dVar2.a.n(acVar6);
                                    break;
                                case Barcode.TEXT /* 7 */:
                                    acVar6.Z(boVar4.d, boVar4.e, boVar4.f, boVar4.g);
                                    dVar2.a.N(acVar6, true);
                                    dVar2.a.o(acVar6);
                                    break;
                                case 8:
                                    dVar2.a.P(null);
                                    break;
                                case Barcode.WIFI /* 9 */:
                                    dVar2.a.P(acVar6);
                                    break;
                                case Barcode.GEO /* 10 */:
                                    dVar2.a.O(acVar6, boVar4.h);
                                    break;
                            }
                        }
                        continue;
                    } else {
                        dVar2.a(1);
                        int size5 = dVar2.d.size();
                        for (int i20 = 0; i20 < size5; i20++) {
                            bo boVar5 = (bo) dVar2.d.get(i20);
                            ac acVar7 = boVar5.b;
                            if (acVar7 != null) {
                                acVar7.t = false;
                                acVar7.ae(false);
                                acVar7.ad(dVar2.i);
                                acVar7.af(dVar2.q, dVar2.r);
                            }
                            switch (boVar5.a) {
                                case 1:
                                    acVar7.Z(boVar5.d, boVar5.e, boVar5.f, boVar5.g);
                                    dVar2.a.N(acVar7, false);
                                    dVar2.a.h(acVar7);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + boVar5.a);
                                case 3:
                                    acVar7.Z(boVar5.d, boVar5.e, boVar5.f, boVar5.g);
                                    dVar2.a.L(acVar7);
                                    break;
                                case 4:
                                    acVar7.Z(boVar5.d, boVar5.e, boVar5.f, boVar5.g);
                                    dVar2.a.I(acVar7);
                                    break;
                                case Barcode.PRODUCT /* 5 */:
                                    acVar7.Z(boVar5.d, boVar5.e, boVar5.f, boVar5.g);
                                    dVar2.a.N(acVar7, false);
                                    bd bdVar2 = dVar2.a;
                                    af(acVar7);
                                    break;
                                case Barcode.SMS /* 6 */:
                                    acVar7.Z(boVar5.d, boVar5.e, boVar5.f, boVar5.g);
                                    dVar2.a.o(acVar7);
                                    break;
                                case Barcode.TEXT /* 7 */:
                                    acVar7.Z(boVar5.d, boVar5.e, boVar5.f, boVar5.g);
                                    dVar2.a.N(acVar7, false);
                                    dVar2.a.n(acVar7);
                                    break;
                                case 8:
                                    dVar2.a.P(acVar7);
                                    break;
                                case Barcode.WIFI /* 9 */:
                                    dVar2.a.P(null);
                                    break;
                                case Barcode.GEO /* 10 */:
                                    dVar2.a.O(acVar7, boVar5.i);
                                    break;
                            }
                        }
                        continue;
                    }
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                if (z8 && !this.i.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int size6 = arrayList.size();
                    for (int i21 = 0; i21 < size6; i21++) {
                        linkedHashSet.addAll(ab((d) arrayList.get(i21)));
                    }
                    if (this.e == null) {
                        ArrayList arrayList9 = this.i;
                        int size7 = arrayList9.size();
                        int i22 = 0;
                        while (i22 < size7) {
                            az azVar = (az) arrayList9.get(i22);
                            Iterator it3 = linkedHashSet.iterator();
                            while (true) {
                                i4 = i22 + 1;
                                if (it3.hasNext()) {
                                    ac acVar8 = (ac) it3.next();
                                    azVar.e();
                                }
                            }
                            i22 = i4;
                        }
                        ArrayList arrayList10 = this.i;
                        int size8 = arrayList10.size();
                        int i23 = 0;
                        while (i23 < size8) {
                            az azVar2 = (az) arrayList10.get(i23);
                            Iterator it4 = linkedHashSet.iterator();
                            while (true) {
                                i3 = i23 + 1;
                                if (it4.hasNext()) {
                                    ac acVar9 = (ac) it4.next();
                                    azVar2.c();
                                }
                            }
                            i23 = i3;
                        }
                    }
                }
                for (int i24 = i; i24 < i2; i24++) {
                    d dVar3 = (d) arrayList.get(i24);
                    if (booleanValue) {
                        for (int size9 = dVar3.d.size() - 1; size9 >= 0; size9--) {
                            ac acVar10 = ((bo) dVar3.d.get(size9)).b;
                            if (acVar10 != null) {
                                i(acVar10).d();
                            }
                        }
                    } else {
                        ArrayList arrayList11 = dVar3.d;
                        int size10 = arrayList11.size();
                        for (int i25 = 0; i25 < size10; i25++) {
                            ac acVar11 = ((bo) arrayList11.get(i25)).b;
                            if (acVar11 != null) {
                                i(acVar11).d();
                            }
                        }
                    }
                }
                boolean z10 = true;
                J(this.k, true);
                Iterator it5 = k(arrayList, i, i2).iterator();
                while (it5.hasNext()) {
                    final cf cfVar = (cf) it5.next();
                    cfVar.e = booleanValue;
                    synchronized (cfVar.b) {
                        cfVar.i();
                        List list = cfVar.b;
                        ListIterator listIterator = list.listIterator(list.size());
                        while (true) {
                            if (listIterator.hasPrevious()) {
                                obj = listIterator.previous();
                                ce ceVar = (ce) obj;
                                View view = ceVar.c.P;
                                ogo.d(view, "operation.fragment.mView");
                                cd V = a.V(view);
                                cd cdVar = ceVar.a;
                                cd cdVar2 = cd.VISIBLE;
                                if (cdVar != cdVar2 || V == cdVar2) {
                                }
                            } else {
                                obj = null;
                            }
                        }
                        ce ceVar2 = (ce) obj;
                    }
                    if (!cfVar.a.isAttachedToWindow()) {
                        cfVar.g();
                        cfVar.e = false;
                    } else {
                        synchronized (cfVar.b) {
                            List<ce> au = obr.au(cfVar.c);
                            cfVar.c.clear();
                            for (ce ceVar3 : au) {
                                if (!cfVar.b.isEmpty() && ceVar3.c.s) {
                                    z6 = z10;
                                } else {
                                    z6 = false;
                                }
                                ceVar3.f = z6;
                            }
                            for (ce ceVar4 : au) {
                                if (cfVar.d) {
                                    if (V(2)) {
                                        Objects.toString(ceVar4);
                                    }
                                    ceVar4.a();
                                } else {
                                    if (V(2)) {
                                        Objects.toString(ceVar4);
                                    }
                                    ceVar4.e(cfVar.a);
                                }
                                cfVar.d = false;
                                if (!ceVar4.e) {
                                    cfVar.c.add(ceVar4);
                                }
                            }
                            if (!cfVar.b.isEmpty()) {
                                cfVar.i();
                                List<ce> au2 = obr.au(cfVar.b);
                                if (!au2.isEmpty()) {
                                    cfVar.b.clear();
                                    cfVar.c.addAll(au2);
                                    V(2);
                                    boolean z11 = cfVar.e;
                                    Iterator it6 = au2.iterator();
                                    while (true) {
                                        if (it6.hasNext()) {
                                            obj2 = it6.next();
                                            ce ceVar5 = (ce) obj2;
                                            View view2 = ceVar5.c.P;
                                            z = booleanValue;
                                            ogo.d(view2, "operation.fragment.mView");
                                            cd V2 = a.V(view2);
                                            cd cdVar3 = cd.VISIBLE;
                                            if (V2 != cdVar3 || ceVar5.a == cdVar3) {
                                                booleanValue = z;
                                            }
                                        } else {
                                            z = booleanValue;
                                            obj2 = null;
                                        }
                                    }
                                    ce ceVar6 = (ce) obj2;
                                    ListIterator listIterator2 = au2.listIterator(au2.size());
                                    while (true) {
                                        if (listIterator2.hasPrevious()) {
                                            obj3 = listIterator2.previous();
                                            ce ceVar7 = (ce) obj3;
                                            View view3 = ceVar7.c.P;
                                            ListIterator listIterator3 = listIterator2;
                                            ogo.d(view3, "operation.fragment.mView");
                                            cd V3 = a.V(view3);
                                            cd cdVar4 = cd.VISIBLE;
                                            if (V3 == cdVar4 || ceVar7.a != cdVar4) {
                                                listIterator2 = listIterator3;
                                            }
                                        } else {
                                            obj3 = null;
                                        }
                                    }
                                    ce ceVar8 = (ce) obj3;
                                    if (V(2)) {
                                        Objects.toString(ceVar6);
                                        Objects.toString(ceVar8);
                                    }
                                    ArrayList<m> arrayList12 = new ArrayList();
                                    ArrayList arrayList13 = new ArrayList();
                                    ac acVar12 = ((ce) obr.aj(au2)).c;
                                    for (ce ceVar9 : au2) {
                                        aa aaVar = ceVar9.c.S;
                                        Iterator it7 = it5;
                                        aa aaVar2 = acVar12.S;
                                        aaVar.b = aaVar2.b;
                                        aaVar.c = aaVar2.c;
                                        aaVar.d = aaVar2.d;
                                        aaVar.e = aaVar2.e;
                                        it5 = it7;
                                        acVar12 = acVar12;
                                    }
                                    it = it5;
                                    Iterator it8 = au2.iterator();
                                    while (it8.hasNext()) {
                                        final ce ceVar10 = (ce) it8.next();
                                        arrayList12.add(new m(ceVar10, z11));
                                        if (z11) {
                                            if (ceVar10 == ceVar6) {
                                                it2 = it8;
                                                z5 = true;
                                            }
                                            it2 = it8;
                                            z5 = false;
                                        }
                                        arrayList13.add(new q(ceVar10, z11, z5));
                                        ceVar10.c(new Runnable() { // from class: i
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                cf.this.d(ceVar10);
                                            }
                                        });
                                        it8 = it2;
                                    }
                                    ArrayList<q> arrayList14 = new ArrayList();
                                    for (Object obj4 : arrayList13) {
                                        if (!((q) obj4).b()) {
                                            arrayList14.add(obj4);
                                        }
                                    }
                                    ArrayList<q> arrayList15 = new ArrayList();
                                    for (q qVar : arrayList14) {
                                        qVar.a();
                                    }
                                    for (q qVar2 : arrayList15) {
                                        qVar2.a();
                                    }
                                    ArrayList<m> arrayList16 = new ArrayList();
                                    ArrayList arrayList17 = new ArrayList();
                                    for (m mVar : arrayList12) {
                                        obr.aA(arrayList17, mVar.a.i);
                                    }
                                    boolean isEmpty = arrayList17.isEmpty();
                                    boolean z12 = false;
                                    for (m mVar2 : arrayList12) {
                                        ViewGroup viewGroup = cfVar.a;
                                        ce ceVar11 = mVar2.a;
                                        Context context = viewGroup.getContext();
                                        ogo.d(context, "context");
                                        csx a = mVar2.a(context);
                                        if (a != null) {
                                            if (a.a == null) {
                                                arrayList16.add(mVar2);
                                            } else {
                                                ac acVar13 = ceVar11.c;
                                                if (!ceVar11.i.isEmpty()) {
                                                    if (V(2)) {
                                                        Objects.toString(acVar13);
                                                    }
                                                } else {
                                                    if (ceVar11.a == cd.GONE) {
                                                        ceVar11.h();
                                                    }
                                                    ceVar11.d(new o(mVar2));
                                                    z12 = true;
                                                }
                                            }
                                        }
                                    }
                                    for (m mVar3 : arrayList16) {
                                        ce ceVar12 = mVar3.a;
                                        ac acVar14 = ceVar12.c;
                                        if (!isEmpty) {
                                            if (V(2)) {
                                                Objects.toString(acVar14);
                                            }
                                        } else if (z12) {
                                            if (V(2)) {
                                                Objects.toString(acVar14);
                                            }
                                        } else {
                                            ceVar12.d(new l(mVar3));
                                        }
                                    }
                                    while (true) {
                                        boolean z13 = true;
                                        for (ce ceVar13 : au2) {
                                            if (!ceVar13.i.isEmpty()) {
                                                List<ca> list2 = ceVar13.i;
                                                if (list2.isEmpty()) {
                                                    break;
                                                }
                                                for (ca caVar : list2) {
                                                    if (!caVar.e()) {
                                                        break;
                                                    }
                                                }
                                            }
                                            z13 = false;
                                        }
                                        if (z13) {
                                            ArrayList arrayList18 = new ArrayList();
                                            for (ce ceVar14 : au2) {
                                                obr.aA(arrayList18, ceVar14.i);
                                            }
                                            if (!arrayList18.isEmpty()) {
                                                z2 = true;
                                                z3 = true;
                                                for (ce ceVar15 : au2) {
                                                    z3 &= ceVar15.c.s;
                                                }
                                                if (!z3 && !z2) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                cfVar.d = z4;
                                                V(2);
                                                if (z3) {
                                                    cfVar.h(au2);
                                                    cfVar.e(au2);
                                                } else if (z2) {
                                                    cfVar.h(au2);
                                                    int size11 = au2.size();
                                                    for (int i26 = 0; i26 < size11; i26++) {
                                                        cfVar.d((ce) au2.get(i26));
                                                    }
                                                }
                                                cfVar.e = false;
                                                V(2);
                                            }
                                        }
                                        z2 = false;
                                        z3 = true;
                                        while (r1.hasNext()) {
                                        }
                                        if (!z3) {
                                        }
                                        z4 = false;
                                        cfVar.d = z4;
                                        V(2);
                                        if (z3) {
                                        }
                                        cfVar.e = false;
                                        V(2);
                                    }
                                }
                            } else {
                                z = booleanValue;
                                it = it5;
                            }
                            booleanValue = z;
                            it5 = it;
                            z10 = true;
                        }
                    }
                }
                for (int i27 = i; i27 < i2; i27++) {
                    d dVar4 = (d) arrayList.get(i27);
                    if (((Boolean) arrayList2.get(i27)).booleanValue() && dVar4.c >= 0) {
                        dVar4.c = -1;
                    }
                    if (dVar4.t != null) {
                        for (int i28 = 0; i28 < dVar4.t.size(); i28++) {
                            ((Runnable) dVar4.t.get(i28)).run();
                        }
                        dVar4.t = null;
                    }
                }
                if (z8) {
                    for (int i29 = 0; i29 < this.i.size(); i29++) {
                        ((az) this.i.get(i29)).b();
                    }
                    return;
                }
                return;
            }
        }
    }

    private final void ap() {
        for (cf cfVar : aj()) {
        }
    }

    private final void aq(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((d) arrayList.get(i)).s) {
                        if (i2 != i) {
                            ao(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((d) arrayList.get(i2)).s) {
                                i2++;
                            }
                        }
                        ao(arrayList, arrayList2, i, i2);
                        i = i2 - 1;
                    }
                    i++;
                }
                if (i2 != size) {
                    ao(arrayList, arrayList2, i2, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    private final void ar(ac acVar) {
        ViewGroup ai = ai(acVar);
        if (ai != null && acVar.q() + acVar.r() + acVar.s() + acVar.t() > 0) {
            if (ai.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                ai.setTag(R.id.visible_removing_fragment_view_tag, acVar);
            }
            ((ac) ai.getTag(R.id.visible_removing_fragment_view_tag)).ae(acVar.ai());
        }
    }

    private final void as() {
        for (bn bnVar : this.v.e()) {
            K(bnVar);
        }
    }

    private final void at(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new bw());
        am amVar = this.l;
        if (amVar != null) {
            try {
                ((ag) amVar).a.dump("  ", null, printWriter, new String[0]);
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
            }
        } else {
            try {
                E("  ", null, printWriter, new String[0]);
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
            }
        }
        throw runtimeException;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ac f(View view) {
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if (tag instanceof ac) {
            return (ac) tag;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void A() {
        this.r = false;
        this.s = false;
        this.u.g = false;
        C(7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void B() {
        this.r = false;
        this.s = false;
        this.u.g = false;
        C(5);
    }

    public final void C(int i) {
        try {
            this.x = true;
            for (bn bnVar : ((HashMap) this.v.b).values()) {
                if (bnVar != null) {
                    bnVar.b = i;
                }
            }
            J(i, false);
            for (cf cfVar : aj()) {
                cfVar.g();
            }
            this.x = false;
            ag(true);
        } catch (Throwable th) {
            this.x = false;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void D() {
        this.s = true;
        this.u.g = true;
        C(4);
    }

    public final void E(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        bcc bccVar = this.v;
        if (!((HashMap) bccVar.b).isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (bn bnVar : ((HashMap) bccVar.b).values()) {
                printWriter.print(str);
                if (bnVar != null) {
                    String valueOf = String.valueOf(str);
                    ac acVar = bnVar.a;
                    printWriter.println(acVar);
                    String concat = valueOf.concat("    ");
                    printWriter.print(concat);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(acVar.E));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(acVar.F));
                    printWriter.print(" mTag=");
                    printWriter.println(acVar.G);
                    printWriter.print(concat);
                    printWriter.print("mState=");
                    printWriter.print(acVar.f);
                    printWriter.print(" mWho=");
                    printWriter.print(acVar.k);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(acVar.z);
                    printWriter.print(concat);
                    printWriter.print("mAdded=");
                    printWriter.print(acVar.q);
                    printWriter.print(" mRemoving=");
                    printWriter.print(acVar.r);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(acVar.u);
                    printWriter.print(" mInLayout=");
                    printWriter.println(acVar.v);
                    printWriter.print(concat);
                    printWriter.print("mHidden=");
                    printWriter.print(acVar.H);
                    printWriter.print(" mDetached=");
                    printWriter.print(acVar.I);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(acVar.M);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(acVar.L);
                    printWriter.print(concat);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(acVar.J);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(acVar.R);
                    if (acVar.A != null) {
                        printWriter.print(concat);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(acVar.A);
                    }
                    if (acVar.B != null) {
                        printWriter.print(concat);
                        printWriter.print("mHost=");
                        printWriter.println(acVar.B);
                    }
                    if (acVar.D != null) {
                        printWriter.print(concat);
                        printWriter.print("mParentFragment=");
                        printWriter.println(acVar.D);
                    }
                    if (acVar.l != null) {
                        printWriter.print(concat);
                        printWriter.print("mArguments=");
                        printWriter.println(acVar.l);
                    }
                    if (acVar.g != null) {
                        printWriter.print(concat);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(acVar.g);
                    }
                    if (acVar.h != null) {
                        printWriter.print(concat);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(acVar.h);
                    }
                    if (acVar.i != null) {
                        printWriter.print(concat);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(acVar.i);
                    }
                    Object A = acVar.A(false);
                    if (A != null) {
                        printWriter.print(concat);
                        printWriter.print("mTarget=");
                        printWriter.print(A);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(acVar.o);
                    }
                    printWriter.print(concat);
                    printWriter.print("mPopDirection=");
                    printWriter.println(acVar.ai());
                    if (acVar.q() != 0) {
                        printWriter.print(concat);
                        printWriter.print("getEnterAnim=");
                        printWriter.println(acVar.q());
                    }
                    if (acVar.r() != 0) {
                        printWriter.print(concat);
                        printWriter.print("getExitAnim=");
                        printWriter.println(acVar.r());
                    }
                    if (acVar.s() != 0) {
                        printWriter.print(concat);
                        printWriter.print("getPopEnterAnim=");
                        printWriter.println(acVar.s());
                    }
                    if (acVar.t() != 0) {
                        printWriter.print(concat);
                        printWriter.print("getPopExitAnim=");
                        printWriter.println(acVar.t());
                    }
                    if (acVar.O != null) {
                        printWriter.print(concat);
                        printWriter.print("mContainer=");
                        printWriter.println(acVar.O);
                    }
                    if (acVar.P != null) {
                        printWriter.print(concat);
                        printWriter.print("mView=");
                        printWriter.println(acVar.P);
                    }
                    aa aaVar = acVar.S;
                    if (acVar.u() != null) {
                        acs.a(acVar).c(concat, printWriter);
                    }
                    printWriter.print(concat);
                    printWriter.println("Child " + acVar.C + ":");
                    acVar.C.E(concat.concat("  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = ((ArrayList) bccVar.a).size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(((ac) ((ArrayList) bccVar.a).get(i)).toString());
            }
        }
        ArrayList arrayList = this.y;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(((ac) this.y.get(i2)).toString());
            }
        }
        int size3 = this.b.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                String valueOf2 = String.valueOf(str);
                d dVar = (d) this.b.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(dVar.toString());
                dVar.f(valueOf2.concat("    "), printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.h.get());
        synchronized (this.a) {
            int size4 = this.a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i4 = 0; i4 < size4; i4++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println((ba) this.a.get(i4));
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.l);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.m);
        if (this.n != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.n);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.k);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.r);
        printWriter.print(" mStopped=");
        printWriter.print(this.s);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.t);
        if (this.q) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.q);
        }
    }

    public final void F() {
        for (cf cfVar : aj()) {
            cfVar.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void G(ba baVar, boolean z) {
        if (!z) {
            if (this.l == null) {
                if (this.t) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            ak();
        }
        synchronized (this.a) {
            if (this.l == null) {
                if (z) {
                    return;
                }
                throw new IllegalStateException("Activity has been destroyed");
            }
            this.a.add(baVar);
            synchronized (this.a) {
                if (this.a.size() == 1) {
                    this.l.d.removeCallbacks(this.N);
                    this.l.d.post(this.N);
                    Q();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void H(ba baVar, boolean z) {
        if (z && (this.l == null || this.t)) {
            return;
        }
        an(z);
        d dVar = this.e;
        if (dVar != null) {
            dVar.b = false;
            dVar.b();
            if (V(3)) {
                Objects.toString(this.e);
                Objects.toString(baVar);
            }
            this.e.k(false, false);
            this.e.h(this.K, this.L);
            ArrayList arrayList = this.e.d;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ac acVar = ((bo) arrayList.get(i)).b;
                if (acVar != null) {
                    acVar.s = false;
                }
            }
            this.e = null;
        }
        baVar.h(this.K, this.L);
        this.x = true;
        try {
            aq(this.K, this.L);
            al();
            Q();
            am();
            this.v.i();
        } catch (Throwable th) {
            al();
            throw th;
        }
    }

    final void I(ac acVar) {
        if (V(2)) {
            Objects.toString(acVar);
        }
        if (!acVar.H) {
            acVar.H = true;
            acVar.T = true ^ acVar.T;
            ar(acVar);
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List, java.lang.Object] */
    final void J(int i, boolean z) {
        am amVar;
        if (this.l == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.k) {
            this.k = i;
            bcc bccVar = this.v;
            ?? r7 = bccVar.a;
            int size = r7.size();
            for (int i2 = 0; i2 < size; i2++) {
                bn bnVar = (bn) ((HashMap) bccVar.b).get(((ac) r7.get(i2)).k);
                if (bnVar != null) {
                    bnVar.d();
                }
            }
            for (bn bnVar2 : ((HashMap) bccVar.b).values()) {
                if (bnVar2 != null) {
                    bnVar2.d();
                    ac acVar = bnVar2.a;
                    if (acVar.r && !acVar.al()) {
                        boolean z2 = acVar.t;
                        bccVar.k(bnVar2);
                    }
                }
            }
            as();
            if (this.q && (amVar = this.l) != null && this.k == 7) {
                amVar.c();
                this.q = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void K(bn bnVar) {
        ac acVar = bnVar.a;
        if (acVar.Q) {
            if (this.x) {
                this.J = true;
                return;
            }
            acVar.Q = false;
            bnVar.d();
        }
    }

    final void L(ac acVar) {
        if (V(2)) {
            Objects.toString(acVar);
            int i = acVar.z;
        }
        boolean al = acVar.al();
        if (acVar.I && al) {
            return;
        }
        this.v.l(acVar);
        if (ac(acVar)) {
            this.q = true;
        }
        acVar.r = true;
        ar(acVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void M(Parcelable parcelable) {
        boolean z;
        bn bnVar;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.l.c.getClassLoader());
                this.A.put(str.substring(7), bundle2);
            }
        }
        HashMap hashMap = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.l.c.getClassLoader());
                hashMap.put(str2.substring(9), bundle);
            }
        }
        bcc bccVar = this.v;
        ((HashMap) bccVar.c).clear();
        ((HashMap) bccVar.c).putAll(hashMap);
        bf bfVar = (bf) bundle3.getParcelable("state");
        if (bfVar == null) {
            return;
        }
        ((HashMap) this.v.b).clear();
        ArrayList arrayList = bfVar.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Bundle a = this.v.a((String) arrayList.get(i), null);
            if (a != null) {
                ac acVar = (ac) this.u.b.get(((bl) a.getParcelable("state")).b);
                if (acVar != null) {
                    if (V(2)) {
                        Objects.toString(acVar);
                    }
                    bnVar = new bn(this.w, this.v, acVar, a);
                } else {
                    bnVar = new bn(this.w, this.v, this.l.c.getClassLoader(), g(), a);
                }
                ac acVar2 = bnVar.a;
                acVar2.g = a;
                acVar2.A = this;
                if (V(2)) {
                    String str3 = acVar2.k;
                    Objects.toString(acVar2);
                }
                bnVar.e(this.l.c.getClassLoader());
                this.v.j(bnVar);
                bnVar.b = this.k;
            }
        }
        for (ac acVar3 : new ArrayList(this.u.b.values())) {
            if (!this.v.m(acVar3.k)) {
                if (V(2)) {
                    Objects.toString(acVar3);
                    Objects.toString(bfVar.a);
                }
                this.u.d(acVar3);
                acVar3.A = this;
                bn bnVar2 = new bn(this.w, this.v, acVar3);
                bnVar2.b = 1;
                bnVar2.d();
                acVar3.r = true;
                bnVar2.d();
            }
        }
        bcc bccVar2 = this.v;
        ArrayList<String> arrayList2 = bfVar.b;
        ((ArrayList) bccVar2.a).clear();
        if (arrayList2 != null) {
            for (String str4 : arrayList2) {
                ac b = bccVar2.b(str4);
                if (b != null) {
                    if (V(2)) {
                        Objects.toString(b);
                    }
                    bccVar2.h(b);
                } else {
                    throw new IllegalStateException(a.am(str4, "No instantiated fragment for (", ")"));
                }
            }
        }
        f[] fVarArr = bfVar.c;
        if (fVarArr != null) {
            this.b = new ArrayList(fVarArr.length);
            int i2 = 0;
            while (true) {
                f[] fVarArr2 = bfVar.c;
                if (i2 >= fVarArr2.length) {
                    break;
                }
                f fVar = fVarArr2[i2];
                d dVar = new d(this);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    int[] iArr = fVar.a;
                    if (i3 >= iArr.length) {
                        break;
                    }
                    bo boVar = new bo();
                    int i5 = i3 + 1;
                    boVar.a = iArr[i3];
                    if (V(2)) {
                        dVar.toString();
                        int i6 = fVar.a[i5];
                    }
                    boVar.h = aay.values()[fVar.c[i4]];
                    boVar.i = aay.values()[fVar.d[i4]];
                    int[] iArr2 = fVar.a;
                    int i7 = i3 + 2;
                    if (iArr2[i5] != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boVar.c = z;
                    int i8 = iArr2[i7];
                    boVar.d = i8;
                    int i9 = iArr2[i3 + 3];
                    boVar.e = i9;
                    int i10 = i3 + 5;
                    int i11 = iArr2[i3 + 4];
                    boVar.f = i11;
                    i3 += 6;
                    int i12 = iArr2[i10];
                    boVar.g = i12;
                    dVar.e = i8;
                    dVar.f = i9;
                    dVar.g = i11;
                    dVar.h = i12;
                    dVar.m(boVar);
                    i4++;
                }
                dVar.i = fVar.e;
                dVar.l = fVar.f;
                dVar.j = true;
                dVar.m = fVar.h;
                dVar.n = fVar.i;
                dVar.o = fVar.j;
                dVar.p = fVar.k;
                dVar.q = fVar.l;
                dVar.r = fVar.m;
                dVar.s = fVar.n;
                dVar.c = fVar.g;
                for (int i13 = 0; i13 < fVar.b.size(); i13++) {
                    String str5 = (String) fVar.b.get(i13);
                    if (str5 != null) {
                        ((bo) dVar.d.get(i13)).b = c(str5);
                    }
                }
                dVar.a(1);
                if (V(2)) {
                    int i14 = dVar.c;
                    dVar.toString();
                    PrintWriter printWriter = new PrintWriter(new bw());
                    dVar.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.b.add(dVar);
                i2++;
            }
        } else {
            this.b = new ArrayList();
        }
        this.h.set(bfVar.d);
        String str6 = bfVar.e;
        if (str6 != null) {
            ac c = c(str6);
            this.o = c;
            x(c);
        }
        ArrayList arrayList3 = bfVar.f;
        if (arrayList3 != null) {
            for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                this.z.put((String) arrayList3.get(i15), (h) bfVar.g.get(i15));
            }
        }
        this.p = new ArrayDeque(bfVar.h);
    }

    final void N(ac acVar, boolean z) {
        ViewGroup ai = ai(acVar);
        if (ai != null && (ai instanceof ak)) {
            ((ak) ai).a = !z;
        }
    }

    final void O(ac acVar, aay aayVar) {
        if (acVar.equals(c(acVar.k)) && (acVar.B == null || acVar.A == this)) {
            acVar.X = aayVar;
            return;
        }
        throw new IllegalArgumentException(a.ao(this, acVar, "Fragment ", " is not an active fragment of FragmentManager "));
    }

    final void P(ac acVar) {
        if (acVar != null && (!acVar.equals(c(acVar.k)) || (acVar.B != null && acVar.A != this))) {
            throw new IllegalArgumentException(a.ao(this, acVar, "Fragment ", " is not an active fragment of FragmentManager "));
        }
        ac acVar2 = this.o;
        this.o = acVar;
        x(acVar2);
        x(this.o);
    }

    public final void Q() {
        synchronized (this.a) {
            boolean z = true;
            if (!this.a.isEmpty()) {
                this.g.g(true);
                if (V(3)) {
                    toString();
                }
                return;
            }
            if (a() <= 0 || !X(this.n)) {
                z = false;
            }
            if (V(3)) {
                toString();
            }
            this.g.g(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean R(MenuItem menuItem) {
        if (this.k <= 0) {
            return false;
        }
        for (ac acVar : this.v.g()) {
            if (acVar != null && !acVar.H && (acVar.aq() || acVar.C.R(menuItem))) {
                return true;
            }
        }
        return false;
    }

    public final boolean S(Menu menu, MenuInflater menuInflater) {
        boolean z;
        if (this.k <= 0) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (ac acVar : this.v.g()) {
            if (acVar != null && ad(acVar) && !acVar.H) {
                if (acVar.L && acVar.M) {
                    acVar.S(menu, menuInflater);
                    z = true;
                } else {
                    z = false;
                }
                if (z | acVar.C.S(menu, menuInflater)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(acVar);
                    z2 = true;
                }
            }
        }
        if (this.y != null) {
            for (int i = 0; i < this.y.size(); i++) {
                ac acVar2 = (ac) this.y.get(i);
                if (arrayList != null) {
                    arrayList.contains(acVar2);
                }
            }
        }
        this.y = arrayList;
        return z2;
    }

    public final boolean T(MenuItem menuItem) {
        if (this.k <= 0) {
            return false;
        }
        for (ac acVar : this.v.g()) {
            if (acVar != null && !acVar.H && ((acVar.L && acVar.M && acVar.ar()) || acVar.C.T(menuItem))) {
                return true;
            }
        }
        return false;
    }

    public final boolean U(Menu menu) {
        boolean z;
        if (this.k <= 0) {
            return false;
        }
        boolean z2 = false;
        for (ac acVar : this.v.g()) {
            if (acVar != null && ad(acVar) && !acVar.H) {
                if (acVar.L && acVar.M) {
                    acVar.as();
                    z = true;
                } else {
                    z = false;
                }
                if (acVar.C.U(menu) | z) {
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final boolean W() {
        ac acVar = this.n;
        if (acVar == null) {
            return true;
        }
        if (acVar.aj() && acVar.F().W()) {
            return true;
        }
        return false;
    }

    final boolean X(ac acVar) {
        if (acVar == null) {
            return true;
        }
        bd bdVar = acVar.A;
        if (acVar.equals(bdVar.o) && X(bdVar.n)) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        if (!this.r && !this.s) {
            return false;
        }
        return true;
    }

    public final boolean Z() {
        ag(false);
        an(true);
        ac acVar = this.o;
        if (acVar != null && acVar.E().Z()) {
            return true;
        }
        boolean ae = ae(this.K, this.L, -1, 0);
        if (ae) {
            this.x = true;
            try {
                aq(this.K, this.L);
            } finally {
                al();
            }
        }
        Q();
        am();
        this.v.i();
        return ae;
    }

    public final int a() {
        int i;
        int size = this.b.size();
        if (this.e != null) {
            i = 1;
        } else {
            i = 0;
        }
        return size + i;
    }

    public final void aa() {
        ag(true);
        ap();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ae(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        int i3;
        if (!this.b.isEmpty()) {
            if (i < 0) {
                i3 = i2 != 0 ? 0 : this.b.size() - 1;
            } else {
                int size = this.b.size() - 1;
                while (size >= 0 && i != ((d) this.b.get(size)).c) {
                    size--;
                }
                if (size >= 0) {
                    if (i2 == 0) {
                        if (size != this.b.size() - 1) {
                            i3 = size + 1;
                        }
                    } else {
                        while (size > 0) {
                            int i4 = size - 1;
                            if (i != ((d) this.b.get(i4)).c) {
                                break;
                            }
                            size = i4;
                        }
                    }
                }
                i3 = size;
            }
            if (i3 >= 0) {
                return false;
            }
            for (int size2 = this.b.size() - 1; size2 >= i3; size2--) {
                arrayList.add((d) this.b.remove(size2));
                arrayList2.add(true);
            }
            return true;
        }
        i3 = -1;
        if (i3 >= 0) {
        }
    }

    public final void ag(boolean z) {
        d dVar;
        an(z);
        if (!this.f && (dVar = this.e) != null) {
            dVar.b = false;
            dVar.b();
            if (V(3)) {
                Objects.toString(this.e);
                Objects.toString(this.a);
            }
            this.e.k(false, false);
            this.a.add(0, this.e);
            ArrayList arrayList = this.e.d;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ac acVar = ((bo) arrayList.get(i)).b;
                if (acVar != null) {
                    acVar.s = false;
                }
            }
            this.e = null;
        }
        while (true) {
            ArrayList arrayList2 = this.K;
            ArrayList arrayList3 = this.L;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    break;
                }
                int size2 = this.a.size();
                boolean z2 = false;
                for (int i2 = 0; i2 < size2; i2++) {
                    z2 |= ((ba) this.a.get(i2)).h(arrayList2, arrayList3);
                }
                this.a.clear();
                this.l.d.removeCallbacks(this.N);
                if (!z2) {
                    break;
                }
                this.x = true;
                try {
                    aq(this.K, this.L);
                } finally {
                    al();
                }
            }
        }
        Q();
        am();
        this.v.i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final a ah() {
        ac acVar = this.n;
        if (acVar != null) {
            return acVar.A.ah();
        }
        return this.O;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Bundle b() {
        int i;
        f[] fVarArr;
        ArrayList arrayList;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        ap();
        F();
        ag(true);
        this.r = true;
        this.u.g = true;
        bcc bccVar = this.v;
        ArrayList arrayList2 = new ArrayList(((HashMap) bccVar.b).size());
        Iterator it = ((HashMap) bccVar.b).values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            bn bnVar = (bn) it.next();
            if (bnVar != null) {
                ac acVar = bnVar.a;
                String str = acVar.k;
                Bundle bundle3 = new Bundle();
                ac acVar2 = bnVar.a;
                if (acVar2.f == -1 && (bundle = acVar2.g) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new bl(bnVar.a));
                if (bnVar.a.f >= 0) {
                    Bundle bundle4 = new Bundle();
                    bnVar.a.j(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    bnVar.c.w(bnVar.a, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    bnVar.a.ad.d(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle b = bnVar.a.C.b();
                    if (!b.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", b);
                    }
                    if (bnVar.a.P != null) {
                        bnVar.f();
                    }
                    SparseArray<? extends Parcelable> sparseArray = bnVar.a.h;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = bnVar.a.i;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = bnVar.a.l;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                bccVar.a(str, bundle3);
                arrayList2.add(acVar.k);
                if (V(2)) {
                    Objects.toString(acVar);
                    Objects.toString(acVar.g);
                }
            }
        }
        HashMap hashMap = (HashMap) this.v.c;
        if (hashMap.isEmpty()) {
            V(2);
        } else {
            bcc bccVar2 = this.v;
            synchronized (bccVar2.a) {
                fVarArr = null;
                if (((ArrayList) bccVar2.a).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) bccVar2.a).size());
                    Iterator it2 = ((ArrayList) bccVar2.a).iterator();
                    while (it2.hasNext()) {
                        ac acVar3 = (ac) it2.next();
                        arrayList.add(acVar3.k);
                        if (V(2)) {
                            String str2 = acVar3.k;
                            Objects.toString(acVar3);
                        }
                    }
                }
            }
            int size = this.b.size();
            if (size > 0) {
                fVarArr = new f[size];
                for (i = 0; i < size; i++) {
                    fVarArr[i] = new f((d) this.b.get(i));
                    if (V(2)) {
                        Objects.toString(this.b.get(i));
                    }
                }
            }
            bf bfVar = new bf();
            bfVar.a = arrayList2;
            bfVar.b = arrayList;
            bfVar.c = fVarArr;
            bfVar.d = this.h.get();
            ac acVar4 = this.o;
            if (acVar4 != null) {
                bfVar.e = acVar4.k;
            }
            bfVar.f.addAll(this.z.keySet());
            bfVar.g.addAll(this.z.values());
            bfVar.h = new ArrayList(this.p);
            bundle2.putParcelable("state", bfVar);
            for (String str3 : this.A.keySet()) {
                bundle2.putBundle("result_".concat(String.valueOf(str3)), (Bundle) this.A.get(str3));
            }
            for (String str4 : hashMap.keySet()) {
                bundle2.putBundle("fragment_".concat(String.valueOf(str4)), (Bundle) hashMap.get(str4));
            }
        }
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ac c(String str) {
        return this.v.b(str);
    }

    public final ac d(int i) {
        bcc bccVar = this.v;
        int size = ((ArrayList) bccVar.a).size();
        while (true) {
            size--;
            if (size >= 0) {
                ac acVar = (ac) ((ArrayList) bccVar.a).get(size);
                if (acVar != null && acVar.E == i) {
                    return acVar;
                }
            } else {
                for (bn bnVar : ((HashMap) bccVar.b).values()) {
                    if (bnVar != null) {
                        ac acVar2 = bnVar.a;
                        if (acVar2.E == i) {
                            return acVar2;
                        }
                    }
                }
                return null;
            }
        }
    }

    public final ac e(String str) {
        bcc bccVar = this.v;
        if (str != null) {
            int size = ((ArrayList) bccVar.a).size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                ac acVar = (ac) ((ArrayList) bccVar.a).get(size);
                if (acVar != null && str.equals(acVar.G)) {
                    return acVar;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (bn bnVar : ((HashMap) bccVar.b).values()) {
            if (bnVar != null) {
                ac acVar2 = bnVar.a;
                if (str.equals(acVar2.G)) {
                    return acVar2;
                }
            }
        }
        return null;
    }

    public final al g() {
        ac acVar = this.n;
        if (acVar != null) {
            return acVar.A.g();
        }
        return this.F;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final bn h(ac acVar) {
        String str = acVar.W;
        if (str != null) {
            zz.a(acVar, str);
        }
        if (V(2)) {
            Objects.toString(acVar);
        }
        bn i = i(acVar);
        acVar.A = this;
        this.v.j(i);
        if (!acVar.I) {
            this.v.h(acVar);
            acVar.r = false;
            if (acVar.P == null) {
                acVar.T = false;
            }
            if (ac(acVar)) {
                this.q = true;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final bn i(ac acVar) {
        bn d = this.v.d(acVar.k);
        if (d != null) {
            return d;
        }
        bn bnVar = new bn(this.w, this.v, acVar);
        bnVar.e(this.l.c.getClassLoader());
        bnVar.b = this.k;
        return bnVar;
    }

    public final List j() {
        return this.v.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Set k(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((d) arrayList.get(i)).d;
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                ac acVar = ((bo) arrayList2.get(i3)).b;
                if (acVar != null && (viewGroup = acVar.O) != null) {
                    hashSet.add(cf.c(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void l(bi biVar) {
        this.j.add(biVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r4v8, types: [am, ajg] */
    public final void m(am amVar, aj ajVar, ac acVar) {
        String str;
        ac acVar2;
        if (this.l == null) {
            this.l = amVar;
            this.m = ajVar;
            this.n = acVar;
            if (acVar != null) {
                l(new au());
            } else if (amVar instanceof bi) {
                l(amVar);
            }
            if (this.n != null) {
                Q();
            }
            if (amVar instanceof ny) {
                nx i = ((ag) amVar).a.i();
                this.d = i;
                if (acVar != null) {
                    acVar2 = acVar;
                } else {
                    acVar2 = amVar;
                }
                i.a(acVar2, this.g);
            }
            if (acVar != null) {
                bh bhVar = acVar.A.u;
                bh bhVar2 = (bh) bhVar.c.get(acVar.k);
                if (bhVar2 == null) {
                    bh bhVar3 = new bh(bhVar.e);
                    bhVar.c.put(acVar.k, bhVar3);
                    bhVar2 = bhVar3;
                }
                this.u = bhVar2;
            } else {
                if (amVar instanceof ack) {
                    this.u = (bh) new acj(amVar.av(), bh.a).a(bh.class);
                } else {
                    this.u = new bh(false);
                }
                acVar = null;
            }
            bh bhVar4 = this.u;
            bhVar4.g = Y();
            this.v.d = bhVar4;
            ?? r4 = this.l;
            if ((r4 instanceof ajg) && acVar == null) {
                chy au = r4.au();
                au.c("android:support:fragments", new aje() { // from class: ap
                    @Override // defpackage.aje
                    public final Bundle a() {
                        return bd.this.b();
                    }
                });
                Bundle b = au.b("android:support:fragments");
                if (b != null) {
                    M(b);
                }
            }
            am amVar2 = this.l;
            if (amVar2 instanceof om) {
                ol olVar = ((ag) amVar2).a.h;
                if (acVar != null) {
                    str = String.valueOf(acVar.k).concat(":");
                } else {
                    str = "";
                }
                or orVar = new or();
                av avVar = new av(this, 0);
                String concat = "FragmentManager:".concat(str);
                this.G = olVar.a(concat.concat("StartActivityForResult"), orVar, avVar);
                this.H = olVar.a(concat.concat("StartIntentSenderForResult"), new aw(), new av(this, 2));
                this.I = olVar.a(concat.concat("RequestPermissions"), new oq(), new av(this, 1));
            }
            am amVar3 = this.l;
            if (amVar3 instanceof ty) {
                ((ag) amVar3).a.m(this.B);
            }
            am amVar4 = this.l;
            if (amVar4 instanceof tz) {
                vp vpVar = this.C;
                ah ahVar = ((ag) amVar4).a;
                ogo.e(vpVar, "listener");
                ahVar.j.add(vpVar);
            }
            am amVar5 = this.l;
            if (amVar5 instanceof bx) {
                vp vpVar2 = this.D;
                ah ahVar2 = ((ag) amVar5).a;
                ogo.e(vpVar2, "listener");
                ahVar2.l.add(vpVar2);
            }
            am amVar6 = this.l;
            if (amVar6 instanceof by) {
                vp vpVar3 = this.E;
                ah ahVar3 = ((ag) amVar6).a;
                ogo.e(vpVar3, "listener");
                ahVar3.m.add(vpVar3);
            }
            am amVar7 = this.l;
            if ((amVar7 instanceof vz) && acVar == null) {
                pac pacVar = this.P;
                ah ahVar4 = ((ag) amVar7).a;
                ogo.e(pacVar, "provider");
                nzn nznVar = ahVar4.o;
                ((CopyOnWriteArrayList) nznVar.b).add(pacVar);
                nznVar.a.run();
                return;
            }
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    final void n(ac acVar) {
        if (V(2)) {
            Objects.toString(acVar);
        }
        if (acVar.I) {
            acVar.I = false;
            if (!acVar.q) {
                this.v.h(acVar);
                if (V(2)) {
                    Objects.toString(acVar);
                }
                if (ac(acVar)) {
                    this.q = true;
                }
            }
        }
    }

    public void noteStateNotSaved() {
        if (this.l != null) {
            this.r = false;
            this.s = false;
            this.u.g = false;
            for (ac acVar : this.v.g()) {
                if (acVar != null) {
                    acVar.C.noteStateNotSaved();
                }
            }
        }
    }

    final void o(ac acVar) {
        if (V(2)) {
            Objects.toString(acVar);
        }
        if (!acVar.I) {
            acVar.I = true;
            if (acVar.q) {
                if (V(2)) {
                    Objects.toString(acVar);
                }
                this.v.l(acVar);
                if (ac(acVar)) {
                    this.q = true;
                }
                ar(acVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void p() {
        this.r = false;
        this.s = false;
        this.u.g = false;
        C(4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void q(Configuration configuration, boolean z) {
        if (z && (this.l instanceof ty)) {
            at(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (ac acVar : this.v.g()) {
            if (acVar != null) {
                acVar.onConfigurationChanged(configuration);
                if (z) {
                    acVar.C.q(configuration, true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void r() {
        this.r = false;
        this.s = false;
        this.u.g = false;
        C(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.Map, java.lang.Object] */
    public final void s() {
        boolean isChangingConfigurations;
        this.t = true;
        ag(true);
        F();
        am amVar = this.l;
        if (amVar instanceof ack) {
            isChangingConfigurations = ((bh) this.v.d).f;
        } else {
            isChangingConfigurations = true ^ ((Activity) amVar.c).isChangingConfigurations();
        }
        if (isChangingConfigurations) {
            for (h hVar : this.z.values()) {
                for (String str : hVar.a) {
                    ((bh) this.v.d).b(str, false);
                }
            }
        }
        C(-1);
        am amVar2 = this.l;
        if (amVar2 instanceof tz) {
            vp vpVar = this.C;
            ah ahVar = ((ag) amVar2).a;
            ogo.e(vpVar, "listener");
            ahVar.j.remove(vpVar);
        }
        am amVar3 = this.l;
        if (amVar3 instanceof ty) {
            vp vpVar2 = this.B;
            ah ahVar2 = ((ag) amVar3).a;
            ogo.e(vpVar2, "listener");
            ahVar2.i.remove(vpVar2);
        }
        am amVar4 = this.l;
        if (amVar4 instanceof bx) {
            vp vpVar3 = this.D;
            ah ahVar3 = ((ag) amVar4).a;
            ogo.e(vpVar3, "listener");
            ahVar3.l.remove(vpVar3);
        }
        am amVar5 = this.l;
        if (amVar5 instanceof by) {
            vp vpVar4 = this.E;
            ah ahVar4 = ((ag) amVar5).a;
            ogo.e(vpVar4, "listener");
            ahVar4.m.remove(vpVar4);
        }
        am amVar6 = this.l;
        if ((amVar6 instanceof vz) && this.n == null) {
            pac pacVar = this.P;
            ah ahVar5 = ((ag) amVar6).a;
            ogo.e(pacVar, "provider");
            nzn nznVar = ahVar5.o;
            ((CopyOnWriteArrayList) nznVar.b).remove(pacVar);
            if (((wl) nznVar.c.remove(pacVar)) == null) {
                nznVar.a.run();
            } else {
                throw null;
            }
        }
        this.l = null;
        this.m = null;
        this.n = null;
        if (this.d != null) {
            for (my myVar : this.g.c) {
                myVar.b();
            }
            this.d = null;
        }
        og ogVar = this.G;
        if (ogVar != null) {
            ogVar.a();
            this.H.a();
            this.I.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void t(boolean z) {
        if (z && (this.l instanceof tz)) {
            at(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (ac acVar : this.v.g()) {
            if (acVar != null) {
                acVar.onLowMemory();
                if (z) {
                    acVar.C.t(true);
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        ac acVar = this.n;
        if (acVar != null) {
            sb.append(acVar.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.n)));
            sb.append("}");
        } else {
            am amVar = this.l;
            if (amVar != null) {
                sb.append(amVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.l)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void u(boolean z, boolean z2) {
        if (z2 && (this.l instanceof bx)) {
            at(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (ac acVar : this.v.g()) {
            if (acVar != null && z2) {
                acVar.C.u(z, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void v() {
        for (ac acVar : this.v.f()) {
            if (acVar != null) {
                acVar.C.v();
            }
        }
    }

    public final void w(Menu menu) {
        if (this.k > 0) {
            for (ac acVar : this.v.g()) {
                if (acVar != null && !acVar.H) {
                    acVar.C.w(menu);
                }
            }
        }
    }

    public final void x(ac acVar) {
        if (acVar != null && acVar.equals(c(acVar.k))) {
            boolean X = acVar.A.X(acVar);
            Boolean bool = acVar.p;
            if (bool == null || bool.booleanValue() != X) {
                acVar.p = Boolean.valueOf(X);
                bd bdVar = acVar.C;
                bdVar.Q();
                bdVar.x(bdVar.o);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void y() {
        C(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void z(boolean z, boolean z2) {
        if (z2 && (this.l instanceof by)) {
            at(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (ac acVar : this.v.g()) {
            if (acVar != null && z2) {
                acVar.C.z(z, true);
            }
        }
    }
}
