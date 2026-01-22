package defpackage;

import android.os.Binder;
import android.os.Bundle;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.lang.reflect.Array;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: ggp  reason: default package */
/* loaded from: classes.dex */
public final class ggp {
    public final Object a;

    public ggp() {
        throw null;
    }

    public static lgq d(Bundle bundle) {
        lgq f;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("gms.textclassifier.entities");
        if (parcelableArrayList == null) {
            int i = lgq.d;
            f = lmc.a;
        } else {
            int i2 = lgq.d;
            lgl lglVar = new lgl();
            int size = parcelableArrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i3);
                miq miqVar = new miq();
                miqVar.a = bundle2.getString("type");
                miqVar.b(bundle2.getFloat("conf"));
                miqVar.i = bundle2.getInt("start");
                miqVar.j = bundle2.getInt("end");
                miqVar.h = bundle2.getBundle("extras");
                lglVar.h(miqVar.a());
            }
            f = lglVar.f();
        }
        return (lgq) Collection.EL.stream(f).map(new goq(0)).collect(led.a);
    }

    public static final boolean r(long j, long j2) {
        if (j % j2 == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, hdy] */
    public final int a() {
        return ((git) this.a.f()).w;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [cji, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [cji, java.lang.Object] */
    public final void b(SettingsFragment settingsFragment) {
        ogo.e(settingsFragment, "fragment");
        Preference a = settingsFragment.a(settingsFragment.N(R.string.captions_settings_lang_id_switch_key));
        if (a != null) {
            final SwitchPreference switchPreference = (SwitchPreference) a;
            this.a.am();
            switchPreference.aa();
            switchPreference.m = new aec() { // from class: guq
                @Override // defpackage.aec
                public final boolean a(Preference preference, Object obj) {
                    wr ab;
                    ogo.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean booleanValue = ((Boolean) obj).booleanValue();
                    SwitchPreference switchPreference2 = SwitchPreference.this;
                    switchPreference2.j(booleanValue);
                    if (booleanValue && (ab = preference.ab()) != null) {
                        ab.f(switchPreference2.i.getString(R.string.captions_settings_download_chip_dismissal_count_key), 0);
                        return true;
                    }
                    return true;
                }
            };
            if (!this.a.ai()) {
                switchPreference.M(false);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, gps] */
    public final bpg c(String str, float f, mix mixVar) {
        bpf a = bpg.a();
        a.b(str);
        a.c(f);
        lgh lghVar = mixVar.c;
        a.b = lhz.G(lhz.G(lghVar));
        Stream stream = Collection.EL.stream(lghVar);
        final ?? r1 = this.a;
        Objects.requireNonNull(r1);
        a.c = lhz.G((java.util.Collection) stream.map(new Function() { // from class: goo
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return gps.this.a((String) obj);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new Predicate() { // from class: gop
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Optional) obj).isPresent();
            }
        }).map(new goq(1)).collect(led.b));
        Optional ofNullable = Optional.ofNullable(mixVar.a);
        if (ofNullable != null) {
            a.d = ofNullable;
            return a.a();
        }
        throw new NullPointerException("Null mid");
    }

    public final hei e(hej hejVar, Executor executor) {
        lob lobVar = hen.a;
        Binder.clearCallingIdentity();
        return new hen(hejVar, executor, new pac(this.a, null));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, java.lang.Object] */
    public final hda f(String str) {
        return (hda) this.a.get(str);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, java.lang.Object] */
    public final java.util.Collection g() {
        return this.a.values();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, java.lang.Object] */
    public final void h(String str, hda hdaVar) {
        this.a.put(str, hdaVar);
    }

    public final lgq i(List list, List list2, lgq lgqVar) {
        int i;
        int i2;
        int i3;
        Set set = (Set) Collection.EL.stream(lgqVar).filter(new Predicate() { // from class: gyr
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                gwx gwxVar = (gwx) obj;
                if (gwxVar.a.isPresent() && gwxVar.b.isPresent()) {
                    return true;
                }
                return false;
            }
        }).collect(Collectors.toCollection(new Supplier() { // from class: gys
            @Override // java.util.function.Supplier
            public final Object get() {
                return new HashSet();
            }
        }));
        int size = list.size();
        int i4 = size + 1;
        int size2 = list2.size();
        int i5 = size2 + 1;
        int i6 = 1;
        int[][] iArr = (int[][]) Array.newInstance(Integer.TYPE, i5, i4);
        gyt[][] gytVarArr = (gyt[][]) Array.newInstance(gyt.class, i5, i4);
        Arrays.fill(gytVarArr[0], 1, i4, gyt.END);
        for (int i7 = 1; i7 < i5; i7++) {
            gytVarArr[i7][0] = gyt.END;
        }
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 1; i11 < i4; i11++) {
            int i12 = i6;
            while (i12 < i5) {
                int i13 = i11 - 1;
                int i14 = iArr[i12][i13] - 1;
                int i15 = size;
                int i16 = i12 - 1;
                int[] iArr2 = iArr[i16];
                int i17 = i4;
                int i18 = iArr2[i11] - 1;
                int i19 = iArr2[i13];
                Object obj = list.get(i13);
                Object obj2 = list2.get(i16);
                int i20 = 1000;
                if (obj == null) {
                    i = size2;
                    i2 = i5;
                } else {
                    i = size2;
                    i2 = i5;
                    if (((kyz) this.a).d(obj, obj2)) {
                        if (!set.contains(gwx.a(obj, obj2))) {
                            i20 = 1;
                        }
                    } else {
                        i20 = Integer.MIN_VALUE;
                    }
                }
                int i21 = i19 + i20;
                int[] iArr3 = iArr[i12];
                int[] iArr4 = {i14, i18, i21, 0};
                hgz.aa(true);
                int i22 = iArr4[0];
                Set set2 = set;
                for (int i23 = 1; i23 < 4; i23++) {
                    int i24 = iArr4[i23];
                    if (i24 > i22) {
                        i22 = i24;
                    }
                }
                iArr3[i11] = i22;
                int i25 = iArr[i12][i11];
                if (i25 == i21) {
                    gytVarArr[i12][i11] = gyt.DIAG;
                } else if (i25 == i14) {
                    gytVarArr[i12][i11] = gyt.LEFT;
                } else if (i25 == i18) {
                    gytVarArr[i12][i11] = gyt.UP;
                } else if (i25 == 0) {
                    gytVarArr[i12][i11] = gyt.END;
                }
                int i26 = iArr[i12][i11];
                if (i26 > i10) {
                    i3 = i26;
                } else {
                    i3 = i10;
                }
                if (i26 > i10) {
                    i9 = i11;
                }
                if (i26 > i10) {
                    i8 = i12;
                }
                i12++;
                i10 = i3;
                size = i15;
                i6 = 1;
                set = set2;
                i4 = i17;
                size2 = i;
                i5 = i2;
            }
        }
        int i27 = size;
        int i28 = lgq.d;
        lgl lglVar = new lgl();
        while (size2 > i8) {
            size2--;
            lglVar.h(gwx.a(null, list2.get(size2)));
        }
        int i29 = i27;
        while (i29 > i9) {
            i29--;
            lglVar.h(gwx.a(list.get(i29), null));
        }
        while (size2 > 0 && i29 > 0 && iArr[size2][i29] > 0) {
            gyt gytVar = gytVarArr[size2][i29];
            if (gytVar == gyt.DIAG) {
                size2--;
                i29--;
                lglVar.h(gwx.a(list.get(i29), list2.get(size2)));
            } else if (gytVar == gyt.LEFT) {
                i29--;
                lglVar.h(gwx.a(list.get(i29), null));
            } else if (gytVar != gyt.UP) {
                break;
            } else {
                size2--;
                lglVar.h(gwx.a(null, list2.get(size2)));
            }
        }
        while (size2 > 0) {
            size2--;
            lglVar.h(gwx.a(null, list2.get(size2)));
        }
        while (i29 > 0) {
            i29--;
            lglVar.h(gwx.a(list.get(i29), null));
        }
        return lgq.j(lglVar.f().bv());
    }

    public final synchronized int j(Object obj) {
        lco lcoVar = ((lbq) this.a).a;
        int a = lcoVar.a(obj);
        Integer num = (Integer) lcoVar.b(a).f(obj, a);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final synchronized void k(Object obj) {
        ((lbq) this.a).a.remove(obj);
    }

    public final synchronized boolean l(Object obj, iux iuxVar) {
        boolean z;
        int j = j(obj);
        int i = 0;
        if (j == -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((iva) iuxVar.a).e((imf) iuxVar.b, 0);
        }
        Object obj2 = this.a;
        if (!z) {
            i = j + 1;
        }
        ((lbq) obj2).a.put(obj, Integer.valueOf(i));
        return z;
    }

    public final man m(Callable callable, Executor executor) {
        return ((ngw) this.a).a(kwy.e(callable), executor);
    }

    public final man n(lzb lzbVar, Executor executor) {
        return ((ngw) this.a).b(kwy.b(lzbVar), executor);
    }

    public final man o(Callable callable, Executor executor) {
        return ((bdy) this.a).o(callable, executor);
    }

    public final man p(lzb lzbVar, Executor executor) {
        return ((bdy) this.a).p(lzbVar, executor);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, iez] */
    public final man q(final long j, kzi kziVar) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            return mgb.I(kyi.a);
        }
        if (i < 0) {
            iey.d("Bad sample interval (negative number): %d", Long.valueOf(j));
            return mgb.I(kyi.a);
        } else if (!kziVar.e()) {
            if (i != 0 && r(((Random) this.a).nextLong(), j)) {
                mns createBuilder = lxh.a.createBuilder();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                lxh lxhVar = (lxh) createBuilder.b;
                lxhVar.b |= 1;
                lxhVar.c = false;
                return mgb.I(kzi.h((lxh) createBuilder.m()));
            }
            return mgb.I(kyi.a);
        } else {
            return ihe.d(kziVar.b().d()).e(new kza() { // from class: iex
                @Override // defpackage.kza
                public final Object a(Object obj) {
                    boolean z;
                    long j2 = j;
                    hvx hvxVar = (hvx) obj;
                    if (100 % j2 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        iey.d("Bad sample interval (1 percent cohort will not log): %d", Long.valueOf(j2));
                    }
                    if (!ggp.r(hvxVar.c, j2)) {
                        return kyi.a;
                    }
                    mns createBuilder2 = lxh.a.createBuilder();
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    lxh lxhVar2 = (lxh) createBuilder2.b;
                    lxhVar2.b |= 1;
                    lxhVar2.c = true;
                    mqg mqgVar = hvxVar.d;
                    if (mqgVar == null) {
                        mqgVar = mqg.a;
                    }
                    long a = mrc.a(mqgVar);
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    lxh lxhVar3 = (lxh) createBuilder2.b;
                    lxhVar3.b |= 2;
                    lxhVar3.d = a;
                    boolean r = ggp.r(hvxVar.c, 100L);
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar = createBuilder2.b;
                    lxh lxhVar4 = (lxh) mnzVar;
                    lxhVar4.b |= 4;
                    lxhVar4.e = r;
                    if (!mnzVar.isMutable()) {
                        createBuilder2.o();
                    }
                    lxh lxhVar5 = (lxh) createBuilder2.b;
                    lxhVar5.b |= 8;
                    lxhVar5.f = z;
                    return kzi.h((lxh) createBuilder2.m());
                }
            }, lzj.a);
        }
    }

    public final void s(hvj hvjVar) {
        t(1008, hvjVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [iet, java.lang.Object] */
    public final void t(int i, hvj hvjVar) {
        this.a.l(i, hvjVar.d, hvjVar.f, hvjVar.s, hvjVar.t);
    }

    public ggp(cji cjiVar) {
        ogo.e(cjiVar, "captionsConfig");
        this.a = cjiVar;
    }

    public ggp(Object obj) {
        this.a = obj;
    }

    public ggp(Object obj, byte[] bArr) {
        this.a = obj;
    }

    public ggp(byte[] bArr) {
        this.a = new HashMap();
    }

    public ggp(byte[] bArr, byte[] bArr2) {
        this.a = new bdy((char[]) null, (byte[]) null);
    }

    public ggp(long j, final ihn ihnVar) {
        lap lapVar = new lap();
        lapVar.d(1);
        lapVar.f(j, TimeUnit.MILLISECONDS);
        lapVar.g(4L);
        lapVar.h(new lcr() { // from class: ila
            @Override // defpackage.lcr
            public final void a(lcs lcsVar) {
                lcq lcqVar = lcsVar.a;
                if (lcqVar != lcq.EXPIRED && lcqVar != lcq.EXPLICIT && lcqVar != lcq.COLLECTED) {
                    return;
                }
                ihn.this.a(lcsVar.getKey());
            }
        });
        this.a = lapVar.a();
    }

    public ggp(pac pacVar) {
        new HashMap();
        this.a = pacVar.a;
    }

    public ggp(char[] cArr) {
        this.a = new SecureRandom();
    }
}
