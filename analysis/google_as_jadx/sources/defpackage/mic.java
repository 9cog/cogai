package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextClassifierEvent;
import androidx.core.app.RemoteActionCompat;
import com.google.android.libraries.barhopper.Barcode;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.NamedVariant;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.RemoteActionTemplate;
import com.google.protobuf.contrib.android.ProtoParsers$InternalDontUse;
import j$.time.ZonedDateTime;
import java.lang.annotation.Annotation;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: mic */
/* loaded from: classes.dex */
public class mic {
    public mic() {
    }

    public static mkc A(TextClassifier.EntityConfig entityConfig, Collection collection) {
        if (entityConfig == null) {
            return null;
        }
        return new mkc(entityConfig.resolveEntityListModifications(collection), entityConfig.getHints(), false);
    }

    public static Long B(ZonedDateTime zonedDateTime) {
        if (zonedDateTime == null) {
            return null;
        }
        return Long.valueOf(zonedDateTime.toInstant().toEpochMilli());
    }

    public static TextClassification C(mka mkaVar) {
        String str = null;
        if (mkaVar == null) {
            return null;
        }
        TextClassification.Builder builder = new TextClassification.Builder();
        String str2 = mkaVar.b;
        if (str2 != null) {
            str = str2.toString();
        }
        TextClassification.Builder text = builder.setText(str);
        int size = mkaVar.d.b().size();
        for (int i = 0; i < size; i++) {
            String str3 = (String) mkaVar.d.b().get(i);
            text.setEntityType(str3, mkaVar.d.a(str3));
        }
        text.setId(mkaVar.e);
        for (RemoteActionCompat remoteActionCompat : mkaVar.c) {
            text.addAction(remoteActionCompat.a());
        }
        text.setExtras(mkaVar.f.deepCopy());
        return text.build();
    }

    public static Intent D(String str) {
        if (str.isEmpty()) {
            return new Intent();
        }
        if (str.startsWith("intent:")) {
            try {
                return Intent.parseUri(str, 0);
            } catch (URISyntaxException e) {
                throw new IllegalArgumentException(e);
            }
        }
        return new Intent().setData(Uri.parse(str));
    }

    public static void E(nzl nzlVar, Map.Entry entry) {
        mnw mnwVar = (mnw) entry.getKey();
        if (mnwVar.c) {
            mqr mqrVar = mqr.DOUBLE;
            switch (mnwVar.b.ordinal()) {
                case 0:
                    boolean z = mnwVar.d;
                    mqa.q(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                case 1:
                    boolean z2 = mnwVar.d;
                    mqa.u(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                case 2:
                    boolean z3 = mnwVar.d;
                    mqa.x(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                case 3:
                    boolean z4 = mnwVar.d;
                    mqa.F(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                case 4:
                    boolean z5 = mnwVar.d;
                    mqa.w(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                case Barcode.PRODUCT /* 5 */:
                    boolean z6 = mnwVar.d;
                    mqa.t(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                case Barcode.SMS /* 6 */:
                    boolean z7 = mnwVar.d;
                    mqa.s(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                case Barcode.TEXT /* 7 */:
                    boolean z8 = mnwVar.d;
                    mqa.o(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                case 8:
                    mqa.D(mnwVar.a, (List) entry.getValue(), nzlVar);
                    return;
                case Barcode.WIFI /* 9 */:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        mqa.v(mnwVar.a, (List) entry.getValue(), nzlVar, mpt.a.a(list.get(0).getClass()));
                        return;
                    }
                    return;
                case Barcode.GEO /* 10 */:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        mqa.y(mnwVar.a, (List) entry.getValue(), nzlVar, mpt.a.a(list2.get(0).getClass()));
                        return;
                    }
                    return;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    mqa.p(mnwVar.a, (List) entry.getValue(), nzlVar);
                    return;
                case Barcode.DRIVER_LICENSE /* 12 */:
                    boolean z9 = mnwVar.d;
                    mqa.E(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                case Barcode.BOARDING_PASS /* 13 */:
                    boolean z10 = mnwVar.d;
                    mqa.w(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                case 14:
                    boolean z11 = mnwVar.d;
                    mqa.z(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                case 15:
                    boolean z12 = mnwVar.d;
                    mqa.A(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                case 16:
                    boolean z13 = mnwVar.d;
                    mqa.B(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                case 17:
                    boolean z14 = mnwVar.d;
                    mqa.C(mnwVar.a, (List) entry.getValue(), nzlVar, false);
                    return;
                default:
                    return;
            }
        }
        mqr mqrVar2 = mqr.DOUBLE;
        switch (mnwVar.b.ordinal()) {
            case 0:
                nzlVar.i(mnwVar.a, ((Double) entry.getValue()).doubleValue());
                return;
            case 1:
                nzlVar.m(mnwVar.a, ((Float) entry.getValue()).floatValue());
                return;
            case 2:
                nzlVar.p(mnwVar.a, ((Long) entry.getValue()).longValue());
                return;
            case 3:
                nzlVar.y(mnwVar.a, ((Long) entry.getValue()).longValue());
                return;
            case 4:
                nzlVar.o(mnwVar.a, ((Integer) entry.getValue()).intValue());
                return;
            case Barcode.PRODUCT /* 5 */:
                nzlVar.l(mnwVar.a, ((Long) entry.getValue()).longValue());
                return;
            case Barcode.SMS /* 6 */:
                nzlVar.k(mnwVar.a, ((Integer) entry.getValue()).intValue());
                return;
            case Barcode.TEXT /* 7 */:
                nzlVar.g(mnwVar.a, ((Boolean) entry.getValue()).booleanValue());
                return;
            case 8:
                nzlVar.w(mnwVar.a, (String) entry.getValue());
                return;
            case Barcode.WIFI /* 9 */:
                nzlVar.n(mnwVar.a, entry.getValue(), mpt.a.a(entry.getValue().getClass()));
                return;
            case Barcode.GEO /* 10 */:
                nzlVar.q(mnwVar.a, entry.getValue(), mpt.a.a(entry.getValue().getClass()));
                return;
            case Barcode.CALENDAR_EVENT /* 11 */:
                nzlVar.h(mnwVar.a, (mmy) entry.getValue());
                return;
            case Barcode.DRIVER_LICENSE /* 12 */:
                nzlVar.x(mnwVar.a, ((Integer) entry.getValue()).intValue());
                return;
            case Barcode.BOARDING_PASS /* 13 */:
                nzlVar.o(mnwVar.a, ((Integer) entry.getValue()).intValue());
                return;
            case 14:
                nzlVar.s(mnwVar.a, ((Integer) entry.getValue()).intValue());
                return;
            case 15:
                nzlVar.t(mnwVar.a, ((Long) entry.getValue()).longValue());
                return;
            case 16:
                nzlVar.u(mnwVar.a, ((Integer) entry.getValue()).intValue());
                return;
            case 17:
                nzlVar.v(mnwVar.a, ((Long) entry.getValue()).longValue());
                return;
            default:
                return;
        }
    }

    public static boolean F(Context context) {
        boolean z;
        Set C = ((ncr) G(context, ncr.class)).C();
        lmi lmiVar = (lmi) C;
        if (lmiVar.e <= 1) {
            z = true;
        } else {
            z = false;
        }
        ogl.W(z, "Cannot bind the flag @DisableFragmentGetContextFix more than once.", new Object[0]);
        if (C.isEmpty()) {
            return true;
        }
        return ((Boolean) lmiVar.iterator().next()).booleanValue();
    }

    public static Object G(Context context, Class cls) {
        ogo.e(context, "context");
        return H(ogl.ab(context.getApplicationContext()), cls);
    }

    public static Object H(Object obj, Class cls) {
        if (obj instanceof ndw) {
            if (obj instanceof ndz) {
                Annotation[] annotations = cls.getAnnotations();
                int length = annotations.length;
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    } else if (annotations[i].annotationType().getCanonicalName().contentEquals("dagger.hilt.android.EarlyEntryPoint")) {
                        z = true;
                        break;
                    } else {
                        i++;
                    }
                }
                ogl.W(!z, "Interface, %s, annotated with @EarlyEntryPoint should be called with EarlyEntryPoints.get() rather than EntryPoints.get()", cls.getCanonicalName());
            }
            return cls.cast(obj);
        } else if (obj instanceof ndx) {
            return H(((ndx) obj).bh(), cls);
        } else {
            throw new IllegalStateException(String.format("Given component holder %s does not implement %s or %s", obj.getClass(), ndw.class, ndx.class));
        }
    }

    public static int I(int i) {
        if (i != 0) {
            if (i != 2) {
                return 0;
            }
            return 3;
        }
        return 1;
    }

    public static /* synthetic */ int J(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 4;
        }
        if (i != 3) {
            if (i != 4) {
                return 0;
            }
            return 6;
        }
        return 5;
    }

    public static int K(int i) {
        return i - 2;
    }

    public static int L(int i) {
        if (i != 130) {
            switch (i) {
                case 0:
                    return 1;
                case 1:
                    return 2;
                case 2:
                    return 3;
                case 3:
                    return 4;
                case 4:
                    return 5;
                case Barcode.PRODUCT /* 5 */:
                    return 6;
                case Barcode.SMS /* 6 */:
                    return 7;
                case Barcode.TEXT /* 7 */:
                    return 8;
                case 8:
                    return 9;
                case Barcode.WIFI /* 9 */:
                    return 10;
                default:
                    switch (i) {
                        case 100:
                            return 101;
                        case 101:
                            return 102;
                        case 102:
                            return 103;
                        case 103:
                            return 104;
                        case 104:
                            return 105;
                        case 105:
                            return 106;
                        case 106:
                            return 107;
                        case 107:
                            return 108;
                        case 108:
                            return 109;
                        case 109:
                            return 110;
                        default:
                            switch (i) {
                                case 111:
                                    return 112;
                                case 112:
                                    return 113;
                                case 113:
                                    return 114;
                                case 114:
                                    return 115;
                                case 115:
                                    return 116;
                                case 116:
                                    return 117;
                                case 117:
                                    return 118;
                                case 118:
                                    return 119;
                                default:
                                    return 0;
                            }
                    }
            }
        }
        return 131;
    }

    public static int M(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case Barcode.PRODUCT /* 5 */:
                return 6;
            case Barcode.SMS /* 6 */:
                return 7;
            case Barcode.TEXT /* 7 */:
                return 8;
            case 8:
                return 9;
            case Barcode.WIFI /* 9 */:
                return 10;
            case Barcode.GEO /* 10 */:
                return 11;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return 12;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return 13;
            case Barcode.BOARDING_PASS /* 13 */:
                return 14;
            case 14:
                return 15;
            case 15:
                return 16;
            case 16:
                return 17;
            case 17:
                return 18;
            case 18:
                return 19;
            case 19:
                return 20;
            case 20:
                return 21;
            case 21:
                return 22;
            case 22:
                return 23;
            case 23:
                return 24;
            case 24:
                return 25;
            case 25:
                return 26;
            case 26:
                return 27;
            case 27:
                return 28;
            case 28:
                return 29;
            case 29:
                return 30;
            case 30:
                return 31;
            case 31:
                return 32;
            case 32:
                return 33;
            case 33:
                return 34;
            case 34:
                return 35;
            default:
                return 0;
        }
    }

    public static /* synthetic */ int N(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case Barcode.PRODUCT /* 5 */:
                return 6;
            case Barcode.SMS /* 6 */:
                return 7;
            case Barcode.TEXT /* 7 */:
                return 8;
            case 8:
                return 9;
            case Barcode.WIFI /* 9 */:
                return 10;
            case Barcode.GEO /* 10 */:
                return 11;
            default:
                return 0;
        }
    }

    public static int O(int i) {
        if (i != 200) {
            if (i != 300) {
                if (i != 302) {
                    if (i != 312) {
                        if (i != 15000) {
                            if (i == 304) {
                                return 305;
                            }
                            if (i != 305) {
                                switch (i) {
                                    case 0:
                                        return 1;
                                    case 1:
                                        return 2;
                                    case 2:
                                        return 3;
                                    case 3:
                                        return 4;
                                    case 4:
                                        return 5;
                                    case Barcode.PRODUCT /* 5 */:
                                        return 6;
                                    case Barcode.SMS /* 6 */:
                                        return 7;
                                    default:
                                        switch (i) {
                                            case Barcode.WIFI /* 9 */:
                                                return 10;
                                            case Barcode.GEO /* 10 */:
                                                return 11;
                                            case Barcode.CALENDAR_EVENT /* 11 */:
                                                return 12;
                                            case Barcode.DRIVER_LICENSE /* 12 */:
                                                return 13;
                                            case Barcode.BOARDING_PASS /* 13 */:
                                                return 14;
                                            default:
                                                switch (i) {
                                                    case 43:
                                                        return 44;
                                                    case 44:
                                                        return 45;
                                                    case 45:
                                                        return 46;
                                                    default:
                                                        switch (i) {
                                                            case 220:
                                                                return 221;
                                                            case 221:
                                                                return 222;
                                                            case 222:
                                                                return 223;
                                                            case 223:
                                                                return 224;
                                                            case 224:
                                                                return 225;
                                                            case 225:
                                                                return 226;
                                                            case 226:
                                                                return 227;
                                                            case 227:
                                                                return 228;
                                                            default:
                                                                switch (i) {
                                                                    case 238:
                                                                        return 239;
                                                                    case 239:
                                                                        return 240;
                                                                    case 240:
                                                                        return 241;
                                                                    case 241:
                                                                        return 242;
                                                                    case 242:
                                                                        return 243;
                                                                    case 243:
                                                                        return 244;
                                                                    default:
                                                                        switch (i) {
                                                                            case 314:
                                                                                return 315;
                                                                            case 315:
                                                                                return 316;
                                                                            case 316:
                                                                                return 317;
                                                                            default:
                                                                                return 0;
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                            }
                            return 306;
                        }
                        return 15001;
                    }
                    return 313;
                }
                return 303;
            }
            return 301;
        }
        return 201;
    }

    public static int P(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
            default:
                return 0;
            case Barcode.PRODUCT /* 5 */:
                return 6;
            case Barcode.SMS /* 6 */:
                return 7;
            case Barcode.TEXT /* 7 */:
                return 8;
            case 8:
                return 9;
            case Barcode.WIFI /* 9 */:
                return 10;
            case Barcode.GEO /* 10 */:
                return 11;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return 12;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return 13;
            case Barcode.BOARDING_PASS /* 13 */:
                return 14;
            case 14:
                return 15;
            case 15:
                return 16;
            case 16:
                return 17;
            case 17:
                return 18;
            case 18:
                return 19;
            case 19:
                return 20;
            case 20:
                return 21;
            case 21:
                return 22;
            case 22:
                return 23;
            case 23:
                return 24;
            case 24:
                return 25;
            case 25:
                return 26;
            case 26:
                return 27;
            case 27:
                return 28;
            case 28:
                return 29;
            case 29:
                return 30;
            case 30:
                return 31;
            case 31:
                return 32;
            case 32:
                return 33;
            case 33:
                return 34;
            case 34:
                return 35;
            case 35:
                return 36;
            case 36:
                return 37;
            case 37:
                return 38;
            case 38:
                return 39;
            case 39:
                return 40;
            case 40:
                return 41;
            case 41:
                return 42;
            case 42:
                return 43;
            case 43:
                return 44;
            case 44:
                return 45;
            case 45:
                return 46;
        }
    }

    public static mpk Q(Parcel parcel, mpk mpkVar, mnl mnlVar) {
        ProtoParsers$InternalDontUse protoParsers$InternalDontUse = (ProtoParsers$InternalDontUse) parcel.readTypedObject(ProtoParsers$InternalDontUse.CREATOR);
        mpk defaultInstanceForType = mpkVar.getDefaultInstanceForType();
        if (protoParsers$InternalDontUse.b == null) {
            protoParsers$InternalDontUse.b = defaultInstanceForType.toBuilder().e(protoParsers$InternalDontUse.a, mnlVar).m();
        }
        return protoParsers$InternalDontUse.b;
    }

    public static void R(Parcel parcel, mpk mpkVar) {
        parcel.writeTypedObject(new ProtoParsers$InternalDontUse(null, mpkVar), 0);
    }

    public static String S(ByteBuffer byteBuffer, int i, int i2) {
        int i3;
        if ((((byteBuffer.limit() - i) - i2) | i | i2) >= 0) {
            int i4 = i + i2;
            char[] cArr = new char[i2];
            int i5 = 0;
            while (i < i4) {
                byte b = byteBuffer.get(i);
                if (!Y(b)) {
                    break;
                }
                i++;
                V(b, cArr, i5);
                i5++;
            }
            int i6 = i5;
            while (i < i4) {
                int i7 = i + 1;
                byte b2 = byteBuffer.get(i);
                if (Y(b2)) {
                    V(b2, cArr, i6);
                    i6++;
                    i = i7;
                    while (i < i4) {
                        byte b3 = byteBuffer.get(i);
                        if (Y(b3)) {
                            i++;
                            V(b3, cArr, i6);
                            i6++;
                        }
                    }
                } else {
                    if (aa(b2)) {
                        if (i7 < i4) {
                            i3 = i6 + 1;
                            i += 2;
                            X(b2, byteBuffer.get(i7), cArr, i6);
                        } else {
                            throw new mor("Protocol message had invalid UTF-8.");
                        }
                    } else if (Z(b2)) {
                        if (i7 < i4 - 1) {
                            i3 = i6 + 1;
                            int i8 = i + 2;
                            i += 3;
                            W(b2, byteBuffer.get(i7), byteBuffer.get(i8), cArr, i6);
                        } else {
                            throw new mor("Protocol message had invalid UTF-8.");
                        }
                    } else if (i7 < i4 - 2) {
                        byte b4 = byteBuffer.get(i7);
                        int i9 = i + 3;
                        i += 4;
                        U(b2, b4, byteBuffer.get(i + 2), byteBuffer.get(i9), cArr, i6);
                        i6 += 2;
                    } else {
                        throw new mor("Protocol message had invalid UTF-8.");
                    }
                    i6 = i3;
                }
            }
            return new String(cArr, 0, i6);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static String T(byte[] bArr, int i, int i2) {
        int i3;
        int length = bArr.length;
        if ((((length - i) - i2) | i | i2) >= 0) {
            int i4 = i + i2;
            char[] cArr = new char[i2];
            int i5 = 0;
            while (i < i4) {
                byte b = bArr[i];
                if (!Y(b)) {
                    break;
                }
                i++;
                V(b, cArr, i5);
                i5++;
            }
            int i6 = i5;
            while (i < i4) {
                int i7 = i + 1;
                byte b2 = bArr[i];
                if (Y(b2)) {
                    V(b2, cArr, i6);
                    i6++;
                    i = i7;
                    while (i < i4) {
                        byte b3 = bArr[i];
                        if (Y(b3)) {
                            i++;
                            V(b3, cArr, i6);
                            i6++;
                        }
                    }
                } else {
                    if (aa(b2)) {
                        if (i7 < i4) {
                            i3 = i6 + 1;
                            i += 2;
                            X(b2, bArr[i7], cArr, i6);
                        } else {
                            throw new mor("Protocol message had invalid UTF-8.");
                        }
                    } else if (Z(b2)) {
                        if (i7 < i4 - 1) {
                            i3 = i6 + 1;
                            int i8 = i + 2;
                            i += 3;
                            W(b2, bArr[i7], bArr[i8], cArr, i6);
                        } else {
                            throw new mor("Protocol message had invalid UTF-8.");
                        }
                    } else if (i7 < i4 - 2) {
                        byte b4 = bArr[i7];
                        int i9 = i + 3;
                        i += 4;
                        U(b2, b4, bArr[i + 2], bArr[i9], cArr, i6);
                        i6 += 2;
                    } else {
                        throw new mor("Protocol message had invalid UTF-8.");
                    }
                    i6 = i3;
                }
            }
            return new String(cArr, 0, i6);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void U(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) {
        if (!ae(b2) && (((b << 28) + (b2 + 112)) >> 30) == 0 && !ae(b3) && !ae(b4)) {
            int ad = ((b & 7) << 18) | (ad(b2) << 12) | (ad(b3) << 6) | ad(b4);
            cArr[i] = (char) ((ad >>> 10) + 55232);
            cArr[i + 1] = (char) ((ad & 1023) + 56320);
            return;
        }
        throw new mor("Protocol message had invalid UTF-8.");
    }

    public static void V(byte b, char[] cArr, int i) {
        cArr[i] = (char) b;
    }

    public static void W(byte b, byte b2, byte b3, char[] cArr, int i) {
        if (!ae(b2)) {
            if (b == -32) {
                if (b2 >= -96) {
                    b = -32;
                }
            }
            if (b == -19) {
                if (b2 < -96) {
                    b = -19;
                }
            }
            if (!ae(b3)) {
                cArr[i] = (char) (((b & 15) << 12) | (ad(b2) << 6) | ad(b3));
                return;
            }
        }
        throw new mor("Protocol message had invalid UTF-8.");
    }

    public static void X(byte b, byte b2, char[] cArr, int i) {
        if (b >= -62 && !ae(b2)) {
            cArr[i] = (char) (((b & 31) << 6) | ad(b2));
            return;
        }
        throw new mor("Protocol message had invalid UTF-8.");
    }

    public static boolean Y(byte b) {
        if (b >= 0) {
            return true;
        }
        return false;
    }

    public static boolean Z(byte b) {
        if (b < -16) {
            return true;
        }
        return false;
    }

    public static Pair a(mii miiVar) {
        Intent intent;
        String str = null;
        if (miiVar.c == null) {
            return null;
        }
        Intent intent2 = (Intent) miiVar.e.getParcelable("action-intent");
        if (intent2 != null) {
            intent = new Intent(intent2);
        } else {
            intent = null;
        }
        ComponentName component = intent.getComponent();
        if (component != null) {
            str = component.getPackageName();
        }
        return new Pair(miiVar.c.b.toString(), str);
    }

    public static boolean aa(byte b) {
        if (b < -32) {
            return true;
        }
        return false;
    }

    public static String ab(mmy mmyVar) {
        StringBuilder sb = new StringBuilder(mmyVar.d());
        for (int i = 0; i < mmyVar.d(); i++) {
            byte a = mmyVar.a(i);
            if (a != 34) {
                if (a != 39) {
                    if (a != 92) {
                        switch (a) {
                            case Barcode.TEXT /* 7 */:
                                sb.append("\\a");
                                continue;
                            case 8:
                                sb.append("\\b");
                                continue;
                            case Barcode.WIFI /* 9 */:
                                sb.append("\\t");
                                continue;
                            case Barcode.GEO /* 10 */:
                                sb.append("\\n");
                                continue;
                            case Barcode.CALENDAR_EVENT /* 11 */:
                                sb.append("\\v");
                                continue;
                            case Barcode.DRIVER_LICENSE /* 12 */:
                                sb.append("\\f");
                                continue;
                            case Barcode.BOARDING_PASS /* 13 */:
                                sb.append("\\r");
                                continue;
                            default:
                                if (a >= 32 && a <= 126) {
                                    sb.append((char) a);
                                    continue;
                                } else {
                                    sb.append('\\');
                                    sb.append((char) (((a >>> 6) & 3) + 48));
                                    sb.append((char) (((a >>> 3) & 7) + 48));
                                    sb.append((char) ((a & 7) + 48));
                                    break;
                                }
                                break;
                        }
                    } else {
                        sb.append("\\\\");
                    }
                } else {
                    sb.append("\\'");
                }
            } else {
                sb.append("\\\"");
            }
        }
        return sb.toString();
    }

    public static void ac(mmy mmyVar, ArrayDeque arrayDeque) {
        if (mmyVar.h()) {
            int af = af(mmyVar.d());
            int c = mpy.c(af + 1);
            if (!arrayDeque.isEmpty() && ((mmy) arrayDeque.peek()).d() < c) {
                int c2 = mpy.c(af);
                mmy mmyVar2 = (mmy) arrayDeque.pop();
                while (!arrayDeque.isEmpty() && ((mmy) arrayDeque.peek()).d() < c2) {
                    mmyVar2 = new mpy((mmy) arrayDeque.pop(), mmyVar2);
                }
                mpy mpyVar = new mpy(mmyVar2, mmyVar);
                while (!arrayDeque.isEmpty()) {
                    if (((mmy) arrayDeque.peek()).d() >= mpy.c(af(mpyVar.d) + 1)) {
                        break;
                    }
                    mpyVar = new mpy((mmy) arrayDeque.pop(), mpyVar);
                }
                arrayDeque.push(mpyVar);
                return;
            }
            arrayDeque.push(mmyVar);
        } else if (mmyVar instanceof mpy) {
            mpy mpyVar2 = (mpy) mmyVar;
            int[] iArr = mpy.a;
            ac(mpyVar2.e, arrayDeque);
            ac(mpyVar2.f, arrayDeque);
        } else {
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(String.valueOf(mmyVar.getClass()))));
        }
    }

    private static int ad(byte b) {
        return b & 63;
    }

    private static boolean ae(byte b) {
        if (b > -65) {
            return true;
        }
        return false;
    }

    private static int af(int i) {
        int binarySearch = Arrays.binarySearch(mpy.a, i);
        if (binarySearch < 0) {
            return (-(binarySearch + 1)) - 1;
        }
        return binarySearch;
    }

    public static String b(ParcelFileDescriptor parcelFileDescriptor) {
        return ((Uri) hfc.E(parcelFileDescriptor).first).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int c(mhw mhwVar) {
        char c;
        mho mhoVar = mhwVar.h;
        if (mhoVar == null) {
            return 0;
        }
        String str = mhoVar.b;
        switch (str.hashCode()) {
            case -2146344726:
                if (str.equals("nosel-customview")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -1906007642:
                if (str.equals("nosel-textview")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1600397930:
                if (str.equals("clipboard")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -1581197061:
                if (str.equals("customedit")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1580685930:
                if (str.equals("customview")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -1002626734:
                if (str.equals("textview")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -284840886:
                if (str.equals("unknown")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 522052406:
                if (str.equals("edit-webview")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 595233003:
                if (str.equals("notification")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1224424441:
                if (str.equals("webview")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1602985527:
                if (str.equals("edittext")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case Barcode.PRODUCT /* 5 */:
                return 5;
            case Barcode.SMS /* 6 */:
                return 6;
            case Barcode.TEXT /* 7 */:
                return 7;
            case '\b':
                return 8;
            case Barcode.WIFI /* 9 */:
                return 9;
            case Barcode.GEO /* 10 */:
                return 10;
            default:
                return 0;
        }
    }

    public static lgq d(mhw mhwVar) {
        String str = mhwVar.l;
        if (str != null) {
            return lgq.m(str);
        }
        return mhn.a(mhwVar.i);
    }

    public static Object e(Object[] objArr, int i) {
        if (objArr != null && i < objArr.length) {
            return objArr[i];
        }
        return null;
    }

    public static String f(mhw mhwVar) {
        mho mhoVar = mhwVar.h;
        if (mhoVar == null) {
            return null;
        }
        return mhoVar.a;
    }

    public static float g(float[] fArr) {
        if (fArr != null && fArr.length > 0) {
            return fArr[0];
        }
        return 0.0f;
    }

    public static Object h(List list, int i) {
        if (list != null && i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    public static void i(TextClassifierEvent textClassifierEvent, mhq mhqVar) {
        mho mhoVar;
        int[] actionIndices = textClassifierEvent.getActionIndices();
        int length = actionIndices.length;
        mhqVar.i = new int[length];
        System.arraycopy(actionIndices, 0, mhqVar.i, 0, length);
        TextClassificationContext eventContext = textClassifierEvent.getEventContext();
        if (eventContext == null) {
            mhoVar = null;
        } else {
            String packageName = eventContext.getPackageName();
            String widgetType = eventContext.getWidgetType();
            hgz.at(packageName);
            hgz.at(widgetType);
            mhoVar = new mho(packageName, widgetType, eventContext.getWidgetVersion());
        }
        mhqVar.d = mhoVar;
        String[] entityTypes = textClassifierEvent.getEntityTypes();
        hgz.at(entityTypes);
        int length2 = entityTypes.length;
        mhqVar.c = new String[length2];
        System.arraycopy(entityTypes, 0, mhqVar.c, 0, length2);
        mhqVar.f = textClassifierEvent.getEventIndex();
        Bundle extras = textClassifierEvent.getExtras();
        hgz.at(extras);
        mhqVar.j = extras;
        if (textClassifierEvent.getLocale() != null) {
            textClassifierEvent.getLocale().toLocale();
        }
        mhqVar.h = textClassifierEvent.getModelName();
        mhqVar.e = textClassifierEvent.getResultId();
        float[] scores = textClassifierEvent.getScores();
        hgz.at(scores);
        int length3 = scores.length;
        mhqVar.g = new float[length3];
        System.arraycopy(scores, 0, mhqVar.g, 0, length3);
    }

    public static int j(int i) {
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        i2 = 5;
                        if (i != 5) {
                            if (i != 200) {
                                if (i != 201) {
                                    switch (i) {
                                        case 100:
                                            return 8;
                                        case 101:
                                            return 9;
                                        case 102:
                                            return 10;
                                        case 103:
                                            return 11;
                                        case 104:
                                            return 12;
                                        case 105:
                                            return 13;
                                        case 106:
                                            return 14;
                                        case 107:
                                            return 15;
                                        case 108:
                                            return 16;
                                        default:
                                            return 0;
                                    }
                                }
                                return 18;
                            }
                            return 17;
                        }
                    }
                }
            }
        }
        return i2;
    }

    public static Bundle k(NamedVariant[] namedVariantArr) {
        if (namedVariantArr == null) {
            return Bundle.EMPTY;
        }
        Bundle bundle = new Bundle();
        for (NamedVariant namedVariant : namedVariantArr) {
            if (namedVariant != null) {
                switch (namedVariant.b) {
                    case 1:
                        bundle.putInt(namedVariant.a, namedVariant.c);
                        continue;
                    case 2:
                        bundle.putLong(namedVariant.a, namedVariant.d);
                        continue;
                    case 3:
                        bundle.putFloat(namedVariant.a, namedVariant.e);
                        continue;
                    case 4:
                        bundle.putDouble(namedVariant.a, namedVariant.f);
                        continue;
                    case Barcode.PRODUCT /* 5 */:
                        bundle.putBoolean(namedVariant.a, namedVariant.g);
                        continue;
                    case Barcode.SMS /* 6 */:
                        bundle.putString(namedVariant.a, namedVariant.h);
                        continue;
                    case Barcode.TEXT /* 7 */:
                        bundle.putStringArray(namedVariant.a, namedVariant.i);
                        continue;
                    case 8:
                        bundle.putFloatArray(namedVariant.a, namedVariant.j);
                        continue;
                    case Barcode.WIFI /* 9 */:
                        bundle.putIntArray(namedVariant.a, namedVariant.k);
                        continue;
                    default:
                        bundle.putBundle(namedVariant.a, k(namedVariant.l));
                        continue;
                }
            }
        }
        return bundle;
    }

    public static lgq l(RemoteActionTemplate[] remoteActionTemplateArr) {
        Uri normalizeScheme;
        int intValue;
        int intValue2;
        if (remoteActionTemplateArr.length == 0) {
            int i = lgq.d;
            return lmc.a;
        }
        int i2 = lgq.d;
        lgl lglVar = new lgl();
        for (RemoteActionTemplate remoteActionTemplate : remoteActionTemplateArr) {
            if (remoteActionTemplate == null) {
                m("Invalid RemoteActionTemplate: is null");
            } else if (TextUtils.isEmpty(remoteActionTemplate.b) && TextUtils.isEmpty(remoteActionTemplate.a)) {
                m("Invalid RemoteActionTemplate: title is null");
            } else if (TextUtils.isEmpty(remoteActionTemplate.c)) {
                m("Invalid RemoteActionTemplate: description is null");
            } else if (!TextUtils.isEmpty(remoteActionTemplate.j)) {
                m("Invalid RemoteActionTemplate: package name is set");
            } else if (TextUtils.isEmpty(remoteActionTemplate.e)) {
                m("Invalid RemoteActionTemplate: intent action not set");
            } else {
                String str = remoteActionTemplate.a;
                String str2 = remoteActionTemplate.b;
                String str3 = remoteActionTemplate.c;
                String str4 = remoteActionTemplate.d;
                Intent intent = new Intent(remoteActionTemplate.e);
                String str5 = null;
                if (TextUtils.isEmpty(remoteActionTemplate.f)) {
                    normalizeScheme = null;
                } else {
                    normalizeScheme = Uri.parse(remoteActionTemplate.f).normalizeScheme();
                }
                if (!TextUtils.isEmpty(remoteActionTemplate.g)) {
                    str5 = Intent.normalizeMimeType(remoteActionTemplate.g);
                }
                intent.setDataAndType(normalizeScheme, str5);
                Integer num = remoteActionTemplate.h;
                if (num == null) {
                    intValue = 0;
                } else {
                    intValue = num.intValue();
                }
                intent.setFlags(intValue);
                if (!TextUtils.isEmpty(remoteActionTemplate.j)) {
                    intent.setPackage(remoteActionTemplate.j);
                }
                String[] strArr = remoteActionTemplate.i;
                if (strArr != null) {
                    for (String str6 : strArr) {
                        if (str6 != null) {
                            intent.addCategory(str6);
                        }
                    }
                }
                intent.putExtras(k(remoteActionTemplate.k));
                if (!intent.hasExtra("android.view.textclassifier.extra.FROM_TEXT_CLASSIFIER")) {
                    intent.putExtra("android.view.textclassifier.extra.FROM_TEXT_CLASSIFIER", Bundle.EMPTY);
                }
                Integer num2 = remoteActionTemplate.l;
                if (num2 == null) {
                    intValue2 = 0;
                } else {
                    intValue2 = num2.intValue();
                }
                lglVar.h(new mhl(str, str2, str3, str4, intent, intValue2));
            }
            m("Invalid RemoteActionTemplate skipped.");
        }
        return lglVar.f();
    }

    public static void m(String str) {
        Log.w("androidtc", str);
    }

    public static String n(Context context) {
        return context.getResources().getConfiguration().getLocales().toLanguageTags();
    }

    public static mpe o(Object obj) {
        return (mpe) ((nzl) obj).a;
    }

    public static boolean p(Object obj) {
        if (!((mpf) obj).b) {
            return true;
        }
        return false;
    }

    public static Object q(Object obj, Object obj2) {
        mpf mpfVar = (mpf) obj;
        mpf mpfVar2 = (mpf) obj2;
        if (!mpfVar2.isEmpty()) {
            if (!mpfVar.b) {
                mpfVar = mpfVar.a();
            }
            mpfVar.b();
            if (!mpfVar2.isEmpty()) {
                mpfVar.putAll(mpfVar2);
            }
        }
        return mpfVar;
    }

    public static Object r() {
        return mpf.a.a();
    }

    public static moo s(Object obj, long j) {
        return (moo) mqo.h(obj, j);
    }

    public static List t(Object obj, long j) {
        int i;
        moo s = s(obj, j);
        if (!s.c()) {
            int size = s.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size + size;
            }
            moo d = s.d(i);
            mqo.u(obj, j, d);
            return d;
        }
        return s;
    }

    public static mnn u(Object obj) {
        return ((mnv) obj).i;
    }

    public static mnn v(Object obj) {
        return ((mnv) obj).b();
    }

    public static void w(mnd mndVar, Object obj, mnl mnlVar, mnn mnnVar) {
        mnx mnxVar = (mnx) obj;
        mnnVar.m(mnxVar.d, mndVar.t(mnxVar.c.getClass(), mnlVar));
    }

    public static void x(Object obj) {
        u(obj).e();
    }

    public static mmy y(mnh mnhVar, byte[] bArr) {
        mnhVar.ag();
        return new mmx(bArr);
    }

    public static uu z(LocaleList localeList) {
        if (localeList == null) {
            return null;
        }
        return uu.c(localeList);
    }

    public String[] getElements() {
        throw null;
    }

    public mic(byte[] bArr) {
    }
}
