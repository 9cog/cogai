package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.TwoStatePreference;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsactivity.CaptionsSettingsActivity;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Function$CC;
import j$.util.function.IntUnaryOperator$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.io.InputStream;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: dor */
/* loaded from: classes.dex */
public final class dor {
    public dor() {
    }

    public static /* synthetic */ int A(int i) {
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
            case 46:
                return 47;
            case 47:
                return 48;
            case 48:
                return 49;
            case 49:
                return 50;
            case 50:
                return 51;
            case 51:
                return 52;
            case 52:
                return 53;
            case 53:
                return 54;
            case 54:
                return 55;
            case 55:
                return 56;
            case 56:
                return 57;
            case 57:
                return 58;
            case 58:
                return 59;
            case 59:
                return 60;
            case 60:
                return 61;
            case 61:
                return 62;
            case 62:
                return 63;
            case 63:
                return 64;
            case 64:
                return 65;
            case 65:
                return 66;
            case 66:
                return 67;
            case 67:
                return 68;
            case 68:
                return 69;
            case 69:
                return 70;
            case 70:
                return 71;
            case 71:
                return 72;
            case 72:
                return 73;
            case 73:
                return 74;
            case 74:
                return 75;
            case 75:
                return 76;
            case 76:
                return 77;
            case 77:
                return 78;
            case 78:
                return 79;
            case 79:
                return 80;
            case 80:
                return 81;
            case 81:
                return 82;
            case 82:
                return 83;
            case 83:
                return 84;
            case 84:
                return 85;
            case 85:
                return 86;
            case 86:
                return 87;
            case 87:
                return 88;
            case 88:
                return 89;
            case 89:
                return 90;
            case 90:
                return 91;
            case 91:
                return 92;
            case 92:
                return 93;
            case 93:
                return 94;
            case 94:
                return 95;
            case 95:
                return 96;
            case 96:
                return 97;
            case 97:
                return 98;
            case 98:
                return 99;
            case 99:
                return 100;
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
            case 110:
                return 111;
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
            case 119:
                return 120;
            case 120:
                return 121;
            case 121:
                return 122;
            case 122:
                return 123;
            case 123:
                return 124;
            case 124:
                return 125;
            case 125:
                return 126;
            case 126:
                return 127;
            case 127:
                return 128;
            case 128:
                return 129;
            case 129:
                return 130;
            case 130:
                return 131;
            case 131:
                return 132;
            case 132:
                return 133;
            case 133:
                return 134;
            case 134:
                return 135;
            case 135:
                return 136;
            case 136:
                return 137;
            case 137:
                return 138;
            case 138:
                return 139;
            case 139:
                return 140;
            case 140:
                return 141;
            case 141:
                return 142;
            case 142:
                return 143;
            case 143:
                return 144;
            case 144:
                return 145;
            case 145:
                return 146;
            case 146:
                return 147;
            case 147:
                return 148;
            case 148:
                return 149;
            case 149:
                return 150;
            case 150:
                return 151;
            case 151:
                return 152;
            case 152:
                return 153;
            case 153:
                return 154;
            case 154:
                return 155;
            case 155:
                return 156;
            case 156:
                return 157;
            case 157:
                return 158;
            case 158:
                return 159;
            case 159:
                return 160;
            case 160:
                return 161;
            case 161:
                return 162;
            case 162:
                return 163;
            case 163:
                return 164;
            case 164:
                return 165;
            case 165:
                return 166;
            case 166:
                return 167;
            case 167:
                return 168;
            case 168:
                return 169;
            case 169:
                return 170;
            case 170:
                return 171;
            case 171:
                return 172;
            case 172:
                return 173;
            case 173:
                return 174;
            case 174:
                return 175;
            case 175:
                return 176;
            case 176:
                return 177;
            case 177:
                return 178;
            case 178:
                return 179;
            case 179:
                return 180;
            case 180:
                return 181;
            case 181:
                return 182;
            case 182:
                return 183;
            case 183:
                return 184;
            case 184:
                return 185;
            case 185:
                return 186;
            case 186:
                return 187;
            case 187:
                return 188;
            case 188:
                return 189;
            case 189:
                return 190;
            case 190:
                return 191;
            case 191:
                return 192;
            case 192:
                return 193;
            case 193:
                return 194;
            case 194:
                return 195;
            case 195:
                return 196;
            case 196:
                return 197;
            case 197:
                return 198;
            case 198:
                return 199;
            case 199:
                return 200;
            case 200:
                return 201;
            default:
                return 0;
        }
    }

    public static /* synthetic */ int B(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i != 3) {
            return 0;
        }
        return 4;
    }

    public static /* synthetic */ int C(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i != 2) {
            if (i != 3) {
                return 0;
            }
            return 5;
        }
        return 4;
    }

    public static /* synthetic */ int D(int i) {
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
            default:
                return 0;
        }
    }

    public static /* synthetic */ int E(int i) {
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
            default:
                return 0;
        }
    }

    public static /* synthetic */ int F(int i) {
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
                return 0;
        }
    }

    public static /* synthetic */ int G(int i) {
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
                return 0;
        }
    }

    public static /* synthetic */ Object H(Object obj) {
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("id", izx.c);
        return ocn.a;
    }

    public static /* synthetic */ Object I(Object obj) {
        Void r0 = (Void) obj;
        return true;
    }

    public static /* synthetic */ int J(int i) {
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
            default:
                return 0;
        }
    }

    public static int K(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (i == 5) {
            return 6;
        }
        if (i == 6) {
            return 7;
        }
        return 0;
    }

    public static int L(Bundle bundle) {
        return fss.c(bundle.getInt("value"));
    }

    public static int M(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (i == 5) {
            return 6;
        }
        if (i == 6) {
            return 7;
        }
        if (i == 7) {
            return 8;
        }
        if (i == 8) {
            return 9;
        }
        if (i == 9) {
            return 10;
        }
        if (i == 10) {
            return 11;
        }
        if (i == 11) {
            return 12;
        }
        return 0;
    }

    public static int N(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        return 0;
    }

    public static int O(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        return 0;
    }

    public static mlk P(fpg fpgVar) {
        mns createBuilder = mlk.a.createBuilder();
        int i = (int) fpgVar.c;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        mlk mlkVar = (mlk) mnzVar;
        mlkVar.b |= 1;
        mlkVar.c = i;
        int i2 = (int) fpgVar.d;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        mlk mlkVar2 = (mlk) mnzVar2;
        mlkVar2.b |= 2;
        mlkVar2.d = i2;
        int i3 = (int) fpgVar.e;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        mlk mlkVar3 = (mlk) mnzVar3;
        mlkVar3.b |= 4;
        mlkVar3.e = i3;
        int i4 = (int) fpgVar.f;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mlk mlkVar4 = (mlk) createBuilder.b;
        mlkVar4.b |= 8;
        mlkVar4.f = i4;
        return (mlk) createBuilder.m();
    }

    public static fpy Q(fpy fpyVar, String str, boolean z) {
        IntUnaryOperator intUnaryOperator;
        IntUnaryOperator intUnaryOperator2;
        int i;
        int i2;
        int i3;
        int i4;
        final BreakIterator wordInstance = BreakIterator.getWordInstance(Locale.getDefault());
        wordInstance.setText(str);
        if (z) {
            Objects.requireNonNull(wordInstance);
            intUnaryOperator = new IntUnaryOperator() { // from class: fpz
                public final /* synthetic */ IntUnaryOperator andThen(IntUnaryOperator intUnaryOperator3) {
                    if (r2 != 0) {
                        return IntUnaryOperator$CC.$default$andThen(this, intUnaryOperator3);
                    }
                    return IntUnaryOperator$CC.$default$andThen(this, intUnaryOperator3);
                }

                @Override // java.util.function.IntUnaryOperator
                public final int applyAsInt(int i5) {
                    int i6 = r2;
                    BreakIterator breakIterator = wordInstance;
                    if (i6 != 0) {
                        return breakIterator.following(i5);
                    }
                    return breakIterator.preceding(i5);
                }

                public final /* synthetic */ IntUnaryOperator compose(IntUnaryOperator intUnaryOperator3) {
                    if (r2 != 0) {
                        return IntUnaryOperator$CC.$default$compose(this, intUnaryOperator3);
                    }
                    return IntUnaryOperator$CC.$default$compose(this, intUnaryOperator3);
                }
            };
        } else {
            Objects.requireNonNull(wordInstance);
            intUnaryOperator = new IntUnaryOperator() { // from class: fpz
                public final /* synthetic */ IntUnaryOperator andThen(IntUnaryOperator intUnaryOperator3) {
                    if (r2 != 0) {
                        return IntUnaryOperator$CC.$default$andThen(this, intUnaryOperator3);
                    }
                    return IntUnaryOperator$CC.$default$andThen(this, intUnaryOperator3);
                }

                @Override // java.util.function.IntUnaryOperator
                public final int applyAsInt(int i5) {
                    int i6 = r2;
                    BreakIterator breakIterator = wordInstance;
                    if (i6 != 0) {
                        return breakIterator.following(i5);
                    }
                    return breakIterator.preceding(i5);
                }

                public final /* synthetic */ IntUnaryOperator compose(IntUnaryOperator intUnaryOperator3) {
                    if (r2 != 0) {
                        return IntUnaryOperator$CC.$default$compose(this, intUnaryOperator3);
                    }
                    return IntUnaryOperator$CC.$default$compose(this, intUnaryOperator3);
                }
            };
        }
        if (z) {
            Objects.requireNonNull(wordInstance);
            intUnaryOperator2 = new IntUnaryOperator() { // from class: fpz
                public final /* synthetic */ IntUnaryOperator andThen(IntUnaryOperator intUnaryOperator3) {
                    if (r2 != 0) {
                        return IntUnaryOperator$CC.$default$andThen(this, intUnaryOperator3);
                    }
                    return IntUnaryOperator$CC.$default$andThen(this, intUnaryOperator3);
                }

                @Override // java.util.function.IntUnaryOperator
                public final int applyAsInt(int i5) {
                    int i6 = r2;
                    BreakIterator breakIterator = wordInstance;
                    if (i6 != 0) {
                        return breakIterator.following(i5);
                    }
                    return breakIterator.preceding(i5);
                }

                public final /* synthetic */ IntUnaryOperator compose(IntUnaryOperator intUnaryOperator3) {
                    if (r2 != 0) {
                        return IntUnaryOperator$CC.$default$compose(this, intUnaryOperator3);
                    }
                    return IntUnaryOperator$CC.$default$compose(this, intUnaryOperator3);
                }
            };
        } else {
            Objects.requireNonNull(wordInstance);
            intUnaryOperator2 = new IntUnaryOperator() { // from class: fpz
                public final /* synthetic */ IntUnaryOperator andThen(IntUnaryOperator intUnaryOperator3) {
                    if (r2 != 0) {
                        return IntUnaryOperator$CC.$default$andThen(this, intUnaryOperator3);
                    }
                    return IntUnaryOperator$CC.$default$andThen(this, intUnaryOperator3);
                }

                @Override // java.util.function.IntUnaryOperator
                public final int applyAsInt(int i5) {
                    int i6 = r2;
                    BreakIterator breakIterator = wordInstance;
                    if (i6 != 0) {
                        return breakIterator.following(i5);
                    }
                    return breakIterator.preceding(i5);
                }

                public final /* synthetic */ IntUnaryOperator compose(IntUnaryOperator intUnaryOperator3) {
                    if (r2 != 0) {
                        return IntUnaryOperator$CC.$default$compose(this, intUnaryOperator3);
                    }
                    return IntUnaryOperator$CC.$default$compose(this, intUnaryOperator3);
                }
            };
        }
        if (z) {
            i = fpyVar.c;
        } else {
            i = fpyVar.b;
        }
        int applyAsInt = intUnaryOperator.applyAsInt(i);
        if (applyAsInt == -1) {
            if (z) {
                applyAsInt = fpyVar.c;
            } else {
                applyAsInt = fpyVar.b;
            }
        }
        int i5 = applyAsInt;
        loop0: while (i5 != -1) {
            int i6 = i5 - (z ? 1 : 0);
            if (z) {
                i2 = fpyVar.b;
            } else {
                i2 = fpyVar.c;
            }
            char charAt = str.charAt(i6);
            if (S(charAt)) {
                break;
            }
            int i7 = 21;
            if (true != z) {
                i3 = 21;
            } else {
                i3 = 22;
            }
            if (true != z) {
                i7 = 22;
            }
            if (Character.getType(charAt) == i3) {
                if (true != z) {
                    i4 = 1;
                } else {
                    i4 = -1;
                }
                int i8 = i6 + i4;
                int max = Math.max(i8, i2);
                for (int min = Math.min(i8, i2); min < max; min++) {
                    if (Character.getType(str.charAt(min)) == i7) {
                        break loop0;
                    }
                }
                continue;
            }
            i5 = intUnaryOperator2.applyAsInt(i5);
        }
        if (i5 != -1) {
            applyAsInt = i5;
        }
        if (z) {
            return new fpq(fpyVar.b, applyAsInt, false, 0);
        }
        return new fpq(applyAsInt, fpyVar.c, false, 0);
    }

    public static boolean R(fpy fpyVar, int i, int i2) {
        if (fpyVar.c > i && i2 > fpyVar.b) {
            return true;
        }
        return false;
    }

    public static boolean S(char c) {
        if (!Character.isLetter(c) && !Character.isDigit(c)) {
            return false;
        }
        return true;
    }

    public static fpt T(String str, Intent intent) {
        oto otoVar = new oto(null, null, null, null);
        otoVar.j(intent);
        return new fpm(str, lgq.m(otoVar.h()), false);
    }

    public static int U(int i) {
        switch (i - 1) {
            case 1:
            case 3:
            case Barcode.TEXT /* 7 */:
            case 8:
                return 2;
            case 2:
            case Barcode.SMS /* 6 */:
            case Barcode.WIFI /* 9 */:
                return 1;
            case 4:
            case Barcode.PRODUCT /* 5 */:
            default:
                return 0;
        }
    }

    public static double V(RectF rectF) {
        return rectF.width() * rectF.height();
    }

    public static Rect W(mlk mlkVar) {
        int i = mlkVar.c;
        int i2 = mlkVar.d;
        return new Rect(i, i2, mlkVar.e + i, mlkVar.f + i2);
    }

    public static fpg X(Rect rect) {
        mns createBuilder = fpg.a.createBuilder();
        float f = rect.left;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fpg fpgVar = (fpg) createBuilder.b;
        fpgVar.b |= 1;
        fpgVar.c = f;
        float f2 = rect.top;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fpg fpgVar2 = (fpg) createBuilder.b;
        fpgVar2.b |= 2;
        fpgVar2.d = f2;
        float width = rect.width();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fpg fpgVar3 = (fpg) createBuilder.b;
        fpgVar3.b |= 4;
        fpgVar3.e = width;
        float height = rect.height();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fpg fpgVar4 = (fpg) createBuilder.b;
        fpgVar4.b |= 8;
        fpgVar4.f = height;
        return (fpg) createBuilder.m();
    }

    public static void Y(fpg fpgVar, RectF rectF) {
        float f = fpgVar.c;
        float f2 = fpgVar.d;
        rectF.set(f, f2, fpgVar.e + f, fpgVar.f + f2);
    }

    public static boolean Z(double d, double d2, double d3) {
        if (d >= d2 && d <= d3) {
            return true;
        }
        return false;
    }

    public static void a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
            return;
        }
        lph lphVar = dwy.a;
        dvx.a.execute(runnable);
    }

    public static fna aa(String str, String str2) {
        List c = mjx.e('.').c(str);
        mns createBuilder = fna.a.createBuilder();
        String str3 = (String) c.get(0);
        if (!str3.isEmpty()) {
            String format = String.format("%s%s", str3, str2);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fna fnaVar = (fna) createBuilder.b;
            format.getClass();
            fnaVar.b |= 1;
            fnaVar.c = format;
        }
        if (c.size() > 1) {
            String str4 = (String) c.get(1);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fna fnaVar2 = (fna) createBuilder.b;
            str4.getClass();
            fnaVar2.b |= 2;
            fnaVar2.d = str4;
        }
        if (c.size() > 2 && ((String) c.get(2)).equals("local_slices_loaded")) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fna fnaVar3 = (fna) createBuilder.b;
            fnaVar3.b |= 4;
            fnaVar3.e = true;
        }
        return (fna) createBuilder.m();
    }

    public static String ab(String str) {
        return str.concat(String.valueOf(UUID.randomUUID().toString()));
    }

    public static int ac(int i) {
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
            default:
                return 0;
        }
    }

    public static int ad(int i) {
        if (i != 0) {
            switch (i) {
                case Barcode.SMS /* 6 */:
                    return 1;
                case Barcode.TEXT /* 7 */:
                    return 2;
                case 8:
                    return 3;
                case Barcode.WIFI /* 9 */:
                    return 4;
                case Barcode.GEO /* 10 */:
                    return 5;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    return 6;
                case Barcode.DRIVER_LICENSE /* 12 */:
                    return 7;
                default:
                    return 0;
            }
        }
        return 8;
    }

    public static lph ae() {
        return fli.a;
    }

    private static mns af(boq boqVar) {
        mns createBuilder = jcn.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        String str = boqVar.a;
        jcn jcnVar = (jcn) createBuilder.b;
        jcnVar.b |= 1;
        jcnVar.c = str;
        String str2 = boqVar.b;
        Objects.requireNonNull(createBuilder);
        p(str2, new ebc(createBuilder, 0));
        String str3 = boqVar.c;
        Objects.requireNonNull(createBuilder);
        p(str3, new ebc(createBuilder, 1));
        return createBuilder;
    }

    public static float b(Context context, Float f) {
        if (f == null) {
            f = Float.valueOf(1.0f);
        }
        return context.getResources().getDimensionPixelSize(R.dimen.captions_text_size) * f.floatValue();
    }

    public static Typeface c(Context context) {
        String str;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.themeFontFamilyContent, typedValue, true);
        if (typedValue.string != null) {
            str = typedValue.string.toString();
        } else {
            str = null;
        }
        return Typeface.create(str, 0);
    }

    public static final ImageView d(ViewGroup viewGroup) {
        return (ImageView) viewGroup.findViewWithTag(viewGroup.getContext().getString(R.string.ec_toggle_tag));
    }

    public static final Set e(Collection collection) {
        ecm a;
        ogo.e(collection, "contentSelectors");
        ArrayList arrayList = new ArrayList(obr.aC(collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            boq boqVar = (boq) it.next();
            String str = boqVar.a;
            String str2 = boqVar.b;
            if (str2 != null && str2.length() != 0) {
                a = ecm.b(odc.a, obr.N(new ComponentName(str, str2)));
            } else {
                a = ecm.a(obr.N(str));
            }
            arrayList.add(a);
        }
        return obr.ax(arrayList);
    }

    public static final Set f(Collection collection) {
        ogo.e(collection, "contentSelectors");
        ArrayList arrayList = new ArrayList(obr.aC(collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(boq.f((boq) it.next()));
        }
        return obr.ax(arrayList);
    }

    public static final Set g(Collection collection) {
        ogo.e(collection, "contentSelectors");
        ArrayList arrayList = new ArrayList(obr.aC(collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((boq) it.next()).a);
        }
        return obr.ax(arrayList);
    }

    public static boq h(gay gayVar) {
        return boq.b(gayVar.c, gayVar.d, gayVar.e);
    }

    public static gay i(String str) {
        mns createBuilder = gay.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        gay gayVar = (gay) createBuilder.b;
        str.getClass();
        gayVar.b |= 1;
        gayVar.c = str;
        return (gay) createBuilder.m();
    }

    public static gay j(String str, String str2) {
        mns createBuilder = gay.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        gay gayVar = (gay) mnzVar;
        gayVar.b |= 1;
        gayVar.c = str;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        gay gayVar2 = (gay) createBuilder.b;
        gayVar2.b |= 2;
        gayVar2.d = str2;
        return (gay) createBuilder.m();
    }

    public static gay k(String str, String str2, String str3) {
        mns createBuilder = gay.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        gay gayVar = (gay) mnzVar;
        gayVar.b |= 1;
        gayVar.c = str;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        gay gayVar2 = (gay) mnzVar2;
        gayVar2.b |= 2;
        gayVar2.d = str2;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        gay gayVar3 = (gay) createBuilder.b;
        gayVar3.b |= 4;
        gayVar3.e = str3;
        return (gay) createBuilder.m();
    }

    public static gay l(String str, String str2) {
        mns createBuilder = gay.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        gay gayVar = (gay) mnzVar;
        gayVar.b |= 1;
        gayVar.c = str;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        gay gayVar2 = (gay) createBuilder.b;
        gayVar2.b |= 4;
        gayVar2.e = str2;
        return (gay) createBuilder.m();
    }

    public static jcn m(boq boqVar) {
        return (jcn) af(boqVar).m();
    }

    public static jcn n(boq boqVar, String str) {
        mns af = af(boqVar);
        Objects.requireNonNull(af);
        p(str, new ebc(af, 1));
        return (jcn) af.m();
    }

    public static lhz o(Collection collection, final ede edeVar) {
        Stream distinct = Collection.EL.stream(collection).filter(new Predicate() { // from class: ebb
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
                gay gayVar = (gay) obj;
                return edd.a(ede.this, gayVar.c, gayVar.f, gayVar.g);
            }
        }).distinct();
        int i = lgq.d;
        return lhz.G((java.util.Collection) Collection.EL.stream((lgq) distinct.collect(led.a)).map(new Function() { // from class: eba
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return dor.h((gay) obj);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.toList()));
    }

    public static void p(Object obj, Consumer consumer) {
        if (obj != null) {
            consumer.accept(obj);
        }
    }

    public static lgq q(java.util.Collection collection, Function function) {
        Stream flatMap = Collection.EL.stream(collection).map(function).flatMap(new eax(0));
        int i = lgq.d;
        return (lgq) flatMap.collect(led.a);
    }

    public static /* synthetic */ String r(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "null";
                    }
                    return "INITIALIZATION_FAILED";
                }
                return "INITIALIZED";
            }
            return "INITIALIZING";
        }
        return "UNDEFINED";
    }

    public static byte[] s(InputStream inputStream) {
        byte[] bArr = new byte[inputStream.available()];
        inputStream.read(bArr);
        inputStream.close();
        return bArr;
    }

    public static final void t(boolean z) {
        ((lpe) ((lpe) CaptionsSettingsActivity.p.h()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity$1", "onSurveyCancelled", 793, "CaptionsSettingsActivity.java")).v("SettingActivity(): Survey cancelled, hasAnswer: %b", Boolean.valueOf(z));
    }

    public static int u(Preference preference) {
        if (preference instanceof TwoStatePreference) {
            if (((TwoStatePreference) preference).a) {
                return 1;
            }
            return 0;
        } else if (preference instanceof ListPreference) {
            ListPreference listPreference = (ListPreference) preference;
            return listPreference.j(listPreference.h);
        } else {
            return -1;
        }
    }

    public static boolean v(Context context) {
        if (!new cjg(context, cje.USER_LEVEL_PERMISSIONS).a().a) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ int w(long j) {
        if (j < 0) {
            return 1;
        }
        if (j <= cnw.a) {
            return 2;
        }
        if (j <= cnw.b) {
            return 3;
        }
        if (j <= cnw.c) {
            return 4;
        }
        if (j <= cnw.d) {
            return 5;
        }
        if (j <= cnw.e) {
            return 6;
        }
        if (j <= cnw.f) {
            return 7;
        }
        if (j <= cnw.g) {
            return 8;
        }
        if (j <= cnw.h) {
            return 9;
        }
        if (j <= cnw.i) {
            return 10;
        }
        if (j <= cnw.j) {
            return 11;
        }
        if (j <= cnw.k) {
            return 12;
        }
        if (j <= cnw.l) {
            return 13;
        }
        if (j <= cnw.m) {
            return 14;
        }
        if (j <= cnw.n) {
            return 15;
        }
        if (j <= cnw.o) {
            return 16;
        }
        if (j <= cnw.p) {
            return 17;
        }
        if (j <= cnw.q) {
            return 18;
        }
        if (j <= cnw.r) {
            return 19;
        }
        if (j <= cnw.s) {
            return 20;
        }
        if (j <= cnw.t) {
            return 21;
        }
        if (j <= cnw.u) {
            return 22;
        }
        if (j <= cnw.v) {
            return 23;
        }
        if (j <= cnw.w) {
            return 24;
        }
        if (j <= cnw.x) {
            return 25;
        }
        if (j <= cnw.y) {
            return 26;
        }
        return 27;
    }

    public static /* synthetic */ Object x(Object obj) {
        IBinder iBinder = (IBinder) obj;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.miphone.aiai.common.settings.service.ISettingsService");
        if (queryLocalInterface instanceof elq) {
            return (elq) queryLocalInterface;
        }
        return new elo(iBinder);
    }

    public static /* synthetic */ int z(int i) {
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
            default:
                return 0;
        }
    }

    public dor(String str, String str2, String str3, Instant instant) {
        ogo.e(str, "packageName");
        ogo.e(str2, "dataSource");
        ogo.e(str3, "userActivity");
        ogo.e(instant, "timestamp");
    }

    public dor(ebi... ebiVarArr) {
        lgq.l(ebiVarArr);
    }
}
