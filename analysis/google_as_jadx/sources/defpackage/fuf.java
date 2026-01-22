package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: fuf  reason: default package */
/* loaded from: classes.dex */
public final class fuf implements fto {
    public static final /* synthetic */ int a = 0;
    private static final lph b = flr.a;
    private static final lgq c;
    private final fuh d;
    private final nco e;
    private final ekz f;
    private final hdy g;
    private final float h;
    private final fqf i;

    static {
        int i = lgq.d;
        c = lgq.m(new fpn("", lmc.a));
    }

    public fuf(Context context, fuh fuhVar, nco ncoVar, ekz ekzVar, hdy hdyVar, fqf fqfVar) {
        this.d = fuhVar;
        this.e = ncoVar;
        this.f = ekzVar;
        this.g = hdyVar;
        this.i = fqfVar;
        if (context != null && context.getResources() != null) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            if (displayMetrics != null) {
                this.h = displayMetrics.densityDpi / 160.0f;
                return;
            } else {
                this.h = 1.0f;
                return;
            }
        }
        this.h = 1.0f;
    }

    private static void c(foo fooVar, hqg hqgVar, Bitmap bitmap) {
        int i;
        if (fooVar.e) {
            fpg fpgVar = fooVar.d;
            if (fpgVar == null) {
                fpgVar = fpg.a;
            }
            mns builder = dor.P(fpgVar).toBuilder();
            int i2 = 400;
            if ((fooVar.b & 8) != 0 && (i = fooVar.f) > 0) {
                i2 = i;
            }
            if (!builder.b.isMutable()) {
                builder.o();
            }
            mnz mnzVar = builder.b;
            mlk mlkVar = (mlk) mnzVar;
            mlkVar.b |= 1;
            mlkVar.c = 0;
            int i3 = mlkVar.d - i2;
            if (!mnzVar.isMutable()) {
                builder.o();
            }
            mnz mnzVar2 = builder.b;
            mlk mlkVar2 = (mlk) mnzVar2;
            mlkVar2.b |= 2;
            mlkVar2.d = i3;
            int i4 = mlkVar2.f + i2 + i2;
            if (!mnzVar2.isMutable()) {
                builder.o();
            }
            mlk mlkVar3 = (mlk) builder.b;
            mlkVar3.b |= 8;
            mlkVar3.f = i4;
            int width = bitmap.getWidth();
            if (!builder.b.isMutable()) {
                builder.o();
            }
            mlk mlkVar4 = (mlk) builder.b;
            mlkVar4.b |= 4;
            mlkVar4.e = width;
            hqgVar.c = (mlk) builder.m();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0409 A[Catch: IllegalStateException -> 0x0610, TryCatch #1 {IllegalStateException -> 0x0610, blocks: (B:58:0x01dc, B:60:0x01df, B:61:0x0206, B:63:0x020c, B:65:0x0229, B:67:0x0248, B:69:0x0251, B:71:0x0257, B:72:0x0263, B:73:0x0268, B:75:0x026e, B:77:0x027c, B:78:0x027e, B:80:0x0286, B:81:0x0288, B:83:0x0294, B:85:0x029a, B:86:0x029c, B:89:0x02aa, B:91:0x02bd, B:93:0x02c9, B:95:0x02cd, B:96:0x02cf, B:98:0x02d6, B:100:0x02e2, B:102:0x02ea, B:103:0x02ec, B:105:0x02f0, B:107:0x02fc, B:109:0x0300, B:110:0x0302, B:112:0x031a, B:113:0x031d, B:115:0x0333, B:116:0x0336, B:118:0x0349, B:119:0x034c, B:121:0x035f, B:122:0x0362, B:124:0x0376, B:125:0x0379, B:127:0x038c, B:128:0x038f, B:130:0x03a2, B:131:0x03a5, B:143:0x03f8, B:145:0x0409, B:147:0x040d, B:149:0x0411, B:151:0x0415, B:153:0x0419, B:154:0x041b, B:156:0x0433, B:157:0x0436, B:159:0x044c, B:160:0x044f, B:162:0x0462, B:163:0x0465, B:165:0x047b, B:166:0x047e, B:168:0x0492, B:169:0x0495, B:171:0x04a8, B:172:0x04ab, B:174:0x04be, B:175:0x04c1, B:132:0x03bb, B:134:0x03d1, B:135:0x03d3, B:137:0x03d9, B:139:0x03dd, B:140:0x03df, B:176:0x04ee, B:178:0x0515, B:66:0x0239, B:179:0x052d, B:181:0x0558, B:182:0x055b, B:184:0x057a, B:185:0x057d, B:186:0x05af, B:188:0x05c6, B:189:0x05e5, B:191:0x05ec), top: B:205:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0411 A[Catch: IllegalStateException -> 0x0610, TryCatch #1 {IllegalStateException -> 0x0610, blocks: (B:58:0x01dc, B:60:0x01df, B:61:0x0206, B:63:0x020c, B:65:0x0229, B:67:0x0248, B:69:0x0251, B:71:0x0257, B:72:0x0263, B:73:0x0268, B:75:0x026e, B:77:0x027c, B:78:0x027e, B:80:0x0286, B:81:0x0288, B:83:0x0294, B:85:0x029a, B:86:0x029c, B:89:0x02aa, B:91:0x02bd, B:93:0x02c9, B:95:0x02cd, B:96:0x02cf, B:98:0x02d6, B:100:0x02e2, B:102:0x02ea, B:103:0x02ec, B:105:0x02f0, B:107:0x02fc, B:109:0x0300, B:110:0x0302, B:112:0x031a, B:113:0x031d, B:115:0x0333, B:116:0x0336, B:118:0x0349, B:119:0x034c, B:121:0x035f, B:122:0x0362, B:124:0x0376, B:125:0x0379, B:127:0x038c, B:128:0x038f, B:130:0x03a2, B:131:0x03a5, B:143:0x03f8, B:145:0x0409, B:147:0x040d, B:149:0x0411, B:151:0x0415, B:153:0x0419, B:154:0x041b, B:156:0x0433, B:157:0x0436, B:159:0x044c, B:160:0x044f, B:162:0x0462, B:163:0x0465, B:165:0x047b, B:166:0x047e, B:168:0x0492, B:169:0x0495, B:171:0x04a8, B:172:0x04ab, B:174:0x04be, B:175:0x04c1, B:132:0x03bb, B:134:0x03d1, B:135:0x03d3, B:137:0x03d9, B:139:0x03dd, B:140:0x03df, B:176:0x04ee, B:178:0x0515, B:66:0x0239, B:179:0x052d, B:181:0x0558, B:182:0x055b, B:184:0x057a, B:185:0x057d, B:186:0x05af, B:188:0x05c6, B:189:0x05e5, B:191:0x05ec), top: B:205:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0419 A[Catch: IllegalStateException -> 0x0610, TryCatch #1 {IllegalStateException -> 0x0610, blocks: (B:58:0x01dc, B:60:0x01df, B:61:0x0206, B:63:0x020c, B:65:0x0229, B:67:0x0248, B:69:0x0251, B:71:0x0257, B:72:0x0263, B:73:0x0268, B:75:0x026e, B:77:0x027c, B:78:0x027e, B:80:0x0286, B:81:0x0288, B:83:0x0294, B:85:0x029a, B:86:0x029c, B:89:0x02aa, B:91:0x02bd, B:93:0x02c9, B:95:0x02cd, B:96:0x02cf, B:98:0x02d6, B:100:0x02e2, B:102:0x02ea, B:103:0x02ec, B:105:0x02f0, B:107:0x02fc, B:109:0x0300, B:110:0x0302, B:112:0x031a, B:113:0x031d, B:115:0x0333, B:116:0x0336, B:118:0x0349, B:119:0x034c, B:121:0x035f, B:122:0x0362, B:124:0x0376, B:125:0x0379, B:127:0x038c, B:128:0x038f, B:130:0x03a2, B:131:0x03a5, B:143:0x03f8, B:145:0x0409, B:147:0x040d, B:149:0x0411, B:151:0x0415, B:153:0x0419, B:154:0x041b, B:156:0x0433, B:157:0x0436, B:159:0x044c, B:160:0x044f, B:162:0x0462, B:163:0x0465, B:165:0x047b, B:166:0x047e, B:168:0x0492, B:169:0x0495, B:171:0x04a8, B:172:0x04ab, B:174:0x04be, B:175:0x04c1, B:132:0x03bb, B:134:0x03d1, B:135:0x03d3, B:137:0x03d9, B:139:0x03dd, B:140:0x03df, B:176:0x04ee, B:178:0x0515, B:66:0x0239, B:179:0x052d, B:181:0x0558, B:182:0x055b, B:184:0x057a, B:185:0x057d, B:186:0x05af, B:188:0x05c6, B:189:0x05e5, B:191:0x05ec), top: B:205:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0433 A[Catch: IllegalStateException -> 0x0610, TryCatch #1 {IllegalStateException -> 0x0610, blocks: (B:58:0x01dc, B:60:0x01df, B:61:0x0206, B:63:0x020c, B:65:0x0229, B:67:0x0248, B:69:0x0251, B:71:0x0257, B:72:0x0263, B:73:0x0268, B:75:0x026e, B:77:0x027c, B:78:0x027e, B:80:0x0286, B:81:0x0288, B:83:0x0294, B:85:0x029a, B:86:0x029c, B:89:0x02aa, B:91:0x02bd, B:93:0x02c9, B:95:0x02cd, B:96:0x02cf, B:98:0x02d6, B:100:0x02e2, B:102:0x02ea, B:103:0x02ec, B:105:0x02f0, B:107:0x02fc, B:109:0x0300, B:110:0x0302, B:112:0x031a, B:113:0x031d, B:115:0x0333, B:116:0x0336, B:118:0x0349, B:119:0x034c, B:121:0x035f, B:122:0x0362, B:124:0x0376, B:125:0x0379, B:127:0x038c, B:128:0x038f, B:130:0x03a2, B:131:0x03a5, B:143:0x03f8, B:145:0x0409, B:147:0x040d, B:149:0x0411, B:151:0x0415, B:153:0x0419, B:154:0x041b, B:156:0x0433, B:157:0x0436, B:159:0x044c, B:160:0x044f, B:162:0x0462, B:163:0x0465, B:165:0x047b, B:166:0x047e, B:168:0x0492, B:169:0x0495, B:171:0x04a8, B:172:0x04ab, B:174:0x04be, B:175:0x04c1, B:132:0x03bb, B:134:0x03d1, B:135:0x03d3, B:137:0x03d9, B:139:0x03dd, B:140:0x03df, B:176:0x04ee, B:178:0x0515, B:66:0x0239, B:179:0x052d, B:181:0x0558, B:182:0x055b, B:184:0x057a, B:185:0x057d, B:186:0x05af, B:188:0x05c6, B:189:0x05e5, B:191:0x05ec), top: B:205:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x044c A[Catch: IllegalStateException -> 0x0610, TryCatch #1 {IllegalStateException -> 0x0610, blocks: (B:58:0x01dc, B:60:0x01df, B:61:0x0206, B:63:0x020c, B:65:0x0229, B:67:0x0248, B:69:0x0251, B:71:0x0257, B:72:0x0263, B:73:0x0268, B:75:0x026e, B:77:0x027c, B:78:0x027e, B:80:0x0286, B:81:0x0288, B:83:0x0294, B:85:0x029a, B:86:0x029c, B:89:0x02aa, B:91:0x02bd, B:93:0x02c9, B:95:0x02cd, B:96:0x02cf, B:98:0x02d6, B:100:0x02e2, B:102:0x02ea, B:103:0x02ec, B:105:0x02f0, B:107:0x02fc, B:109:0x0300, B:110:0x0302, B:112:0x031a, B:113:0x031d, B:115:0x0333, B:116:0x0336, B:118:0x0349, B:119:0x034c, B:121:0x035f, B:122:0x0362, B:124:0x0376, B:125:0x0379, B:127:0x038c, B:128:0x038f, B:130:0x03a2, B:131:0x03a5, B:143:0x03f8, B:145:0x0409, B:147:0x040d, B:149:0x0411, B:151:0x0415, B:153:0x0419, B:154:0x041b, B:156:0x0433, B:157:0x0436, B:159:0x044c, B:160:0x044f, B:162:0x0462, B:163:0x0465, B:165:0x047b, B:166:0x047e, B:168:0x0492, B:169:0x0495, B:171:0x04a8, B:172:0x04ab, B:174:0x04be, B:175:0x04c1, B:132:0x03bb, B:134:0x03d1, B:135:0x03d3, B:137:0x03d9, B:139:0x03dd, B:140:0x03df, B:176:0x04ee, B:178:0x0515, B:66:0x0239, B:179:0x052d, B:181:0x0558, B:182:0x055b, B:184:0x057a, B:185:0x057d, B:186:0x05af, B:188:0x05c6, B:189:0x05e5, B:191:0x05ec), top: B:205:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0462 A[Catch: IllegalStateException -> 0x0610, TryCatch #1 {IllegalStateException -> 0x0610, blocks: (B:58:0x01dc, B:60:0x01df, B:61:0x0206, B:63:0x020c, B:65:0x0229, B:67:0x0248, B:69:0x0251, B:71:0x0257, B:72:0x0263, B:73:0x0268, B:75:0x026e, B:77:0x027c, B:78:0x027e, B:80:0x0286, B:81:0x0288, B:83:0x0294, B:85:0x029a, B:86:0x029c, B:89:0x02aa, B:91:0x02bd, B:93:0x02c9, B:95:0x02cd, B:96:0x02cf, B:98:0x02d6, B:100:0x02e2, B:102:0x02ea, B:103:0x02ec, B:105:0x02f0, B:107:0x02fc, B:109:0x0300, B:110:0x0302, B:112:0x031a, B:113:0x031d, B:115:0x0333, B:116:0x0336, B:118:0x0349, B:119:0x034c, B:121:0x035f, B:122:0x0362, B:124:0x0376, B:125:0x0379, B:127:0x038c, B:128:0x038f, B:130:0x03a2, B:131:0x03a5, B:143:0x03f8, B:145:0x0409, B:147:0x040d, B:149:0x0411, B:151:0x0415, B:153:0x0419, B:154:0x041b, B:156:0x0433, B:157:0x0436, B:159:0x044c, B:160:0x044f, B:162:0x0462, B:163:0x0465, B:165:0x047b, B:166:0x047e, B:168:0x0492, B:169:0x0495, B:171:0x04a8, B:172:0x04ab, B:174:0x04be, B:175:0x04c1, B:132:0x03bb, B:134:0x03d1, B:135:0x03d3, B:137:0x03d9, B:139:0x03dd, B:140:0x03df, B:176:0x04ee, B:178:0x0515, B:66:0x0239, B:179:0x052d, B:181:0x0558, B:182:0x055b, B:184:0x057a, B:185:0x057d, B:186:0x05af, B:188:0x05c6, B:189:0x05e5, B:191:0x05ec), top: B:205:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x047b A[Catch: IllegalStateException -> 0x0610, TryCatch #1 {IllegalStateException -> 0x0610, blocks: (B:58:0x01dc, B:60:0x01df, B:61:0x0206, B:63:0x020c, B:65:0x0229, B:67:0x0248, B:69:0x0251, B:71:0x0257, B:72:0x0263, B:73:0x0268, B:75:0x026e, B:77:0x027c, B:78:0x027e, B:80:0x0286, B:81:0x0288, B:83:0x0294, B:85:0x029a, B:86:0x029c, B:89:0x02aa, B:91:0x02bd, B:93:0x02c9, B:95:0x02cd, B:96:0x02cf, B:98:0x02d6, B:100:0x02e2, B:102:0x02ea, B:103:0x02ec, B:105:0x02f0, B:107:0x02fc, B:109:0x0300, B:110:0x0302, B:112:0x031a, B:113:0x031d, B:115:0x0333, B:116:0x0336, B:118:0x0349, B:119:0x034c, B:121:0x035f, B:122:0x0362, B:124:0x0376, B:125:0x0379, B:127:0x038c, B:128:0x038f, B:130:0x03a2, B:131:0x03a5, B:143:0x03f8, B:145:0x0409, B:147:0x040d, B:149:0x0411, B:151:0x0415, B:153:0x0419, B:154:0x041b, B:156:0x0433, B:157:0x0436, B:159:0x044c, B:160:0x044f, B:162:0x0462, B:163:0x0465, B:165:0x047b, B:166:0x047e, B:168:0x0492, B:169:0x0495, B:171:0x04a8, B:172:0x04ab, B:174:0x04be, B:175:0x04c1, B:132:0x03bb, B:134:0x03d1, B:135:0x03d3, B:137:0x03d9, B:139:0x03dd, B:140:0x03df, B:176:0x04ee, B:178:0x0515, B:66:0x0239, B:179:0x052d, B:181:0x0558, B:182:0x055b, B:184:0x057a, B:185:0x057d, B:186:0x05af, B:188:0x05c6, B:189:0x05e5, B:191:0x05ec), top: B:205:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0492 A[Catch: IllegalStateException -> 0x0610, TryCatch #1 {IllegalStateException -> 0x0610, blocks: (B:58:0x01dc, B:60:0x01df, B:61:0x0206, B:63:0x020c, B:65:0x0229, B:67:0x0248, B:69:0x0251, B:71:0x0257, B:72:0x0263, B:73:0x0268, B:75:0x026e, B:77:0x027c, B:78:0x027e, B:80:0x0286, B:81:0x0288, B:83:0x0294, B:85:0x029a, B:86:0x029c, B:89:0x02aa, B:91:0x02bd, B:93:0x02c9, B:95:0x02cd, B:96:0x02cf, B:98:0x02d6, B:100:0x02e2, B:102:0x02ea, B:103:0x02ec, B:105:0x02f0, B:107:0x02fc, B:109:0x0300, B:110:0x0302, B:112:0x031a, B:113:0x031d, B:115:0x0333, B:116:0x0336, B:118:0x0349, B:119:0x034c, B:121:0x035f, B:122:0x0362, B:124:0x0376, B:125:0x0379, B:127:0x038c, B:128:0x038f, B:130:0x03a2, B:131:0x03a5, B:143:0x03f8, B:145:0x0409, B:147:0x040d, B:149:0x0411, B:151:0x0415, B:153:0x0419, B:154:0x041b, B:156:0x0433, B:157:0x0436, B:159:0x044c, B:160:0x044f, B:162:0x0462, B:163:0x0465, B:165:0x047b, B:166:0x047e, B:168:0x0492, B:169:0x0495, B:171:0x04a8, B:172:0x04ab, B:174:0x04be, B:175:0x04c1, B:132:0x03bb, B:134:0x03d1, B:135:0x03d3, B:137:0x03d9, B:139:0x03dd, B:140:0x03df, B:176:0x04ee, B:178:0x0515, B:66:0x0239, B:179:0x052d, B:181:0x0558, B:182:0x055b, B:184:0x057a, B:185:0x057d, B:186:0x05af, B:188:0x05c6, B:189:0x05e5, B:191:0x05ec), top: B:205:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04a8 A[Catch: IllegalStateException -> 0x0610, TryCatch #1 {IllegalStateException -> 0x0610, blocks: (B:58:0x01dc, B:60:0x01df, B:61:0x0206, B:63:0x020c, B:65:0x0229, B:67:0x0248, B:69:0x0251, B:71:0x0257, B:72:0x0263, B:73:0x0268, B:75:0x026e, B:77:0x027c, B:78:0x027e, B:80:0x0286, B:81:0x0288, B:83:0x0294, B:85:0x029a, B:86:0x029c, B:89:0x02aa, B:91:0x02bd, B:93:0x02c9, B:95:0x02cd, B:96:0x02cf, B:98:0x02d6, B:100:0x02e2, B:102:0x02ea, B:103:0x02ec, B:105:0x02f0, B:107:0x02fc, B:109:0x0300, B:110:0x0302, B:112:0x031a, B:113:0x031d, B:115:0x0333, B:116:0x0336, B:118:0x0349, B:119:0x034c, B:121:0x035f, B:122:0x0362, B:124:0x0376, B:125:0x0379, B:127:0x038c, B:128:0x038f, B:130:0x03a2, B:131:0x03a5, B:143:0x03f8, B:145:0x0409, B:147:0x040d, B:149:0x0411, B:151:0x0415, B:153:0x0419, B:154:0x041b, B:156:0x0433, B:157:0x0436, B:159:0x044c, B:160:0x044f, B:162:0x0462, B:163:0x0465, B:165:0x047b, B:166:0x047e, B:168:0x0492, B:169:0x0495, B:171:0x04a8, B:172:0x04ab, B:174:0x04be, B:175:0x04c1, B:132:0x03bb, B:134:0x03d1, B:135:0x03d3, B:137:0x03d9, B:139:0x03dd, B:140:0x03df, B:176:0x04ee, B:178:0x0515, B:66:0x0239, B:179:0x052d, B:181:0x0558, B:182:0x055b, B:184:0x057a, B:185:0x057d, B:186:0x05af, B:188:0x05c6, B:189:0x05e5, B:191:0x05ec), top: B:205:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04be A[Catch: IllegalStateException -> 0x0610, TryCatch #1 {IllegalStateException -> 0x0610, blocks: (B:58:0x01dc, B:60:0x01df, B:61:0x0206, B:63:0x020c, B:65:0x0229, B:67:0x0248, B:69:0x0251, B:71:0x0257, B:72:0x0263, B:73:0x0268, B:75:0x026e, B:77:0x027c, B:78:0x027e, B:80:0x0286, B:81:0x0288, B:83:0x0294, B:85:0x029a, B:86:0x029c, B:89:0x02aa, B:91:0x02bd, B:93:0x02c9, B:95:0x02cd, B:96:0x02cf, B:98:0x02d6, B:100:0x02e2, B:102:0x02ea, B:103:0x02ec, B:105:0x02f0, B:107:0x02fc, B:109:0x0300, B:110:0x0302, B:112:0x031a, B:113:0x031d, B:115:0x0333, B:116:0x0336, B:118:0x0349, B:119:0x034c, B:121:0x035f, B:122:0x0362, B:124:0x0376, B:125:0x0379, B:127:0x038c, B:128:0x038f, B:130:0x03a2, B:131:0x03a5, B:143:0x03f8, B:145:0x0409, B:147:0x040d, B:149:0x0411, B:151:0x0415, B:153:0x0419, B:154:0x041b, B:156:0x0433, B:157:0x0436, B:159:0x044c, B:160:0x044f, B:162:0x0462, B:163:0x0465, B:165:0x047b, B:166:0x047e, B:168:0x0492, B:169:0x0495, B:171:0x04a8, B:172:0x04ab, B:174:0x04be, B:175:0x04c1, B:132:0x03bb, B:134:0x03d1, B:135:0x03d3, B:137:0x03d9, B:139:0x03dd, B:140:0x03df, B:176:0x04ee, B:178:0x0515, B:66:0x0239, B:179:0x052d, B:181:0x0558, B:182:0x055b, B:184:0x057a, B:185:0x057d, B:186:0x05af, B:188:0x05c6, B:189:0x05e5, B:191:0x05ec), top: B:205:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04c1 A[SYNTHETIC] */
    @Override // defpackage.fto
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List a(Bitmap bitmap, fon fonVar) {
        float f;
        lgq lgqVar;
        IllegalStateException illegalStateException;
        final boolean z;
        int i;
        List list;
        float f2;
        fqf fqfVar;
        boolean z2;
        lgl lglVar;
        SparseArray sparseArray;
        boolean z3;
        int i2;
        int i3;
        List list2;
        mlo mloVar;
        boolean z4;
        lgl lglVar2;
        SparseArray sparseArray2;
        boolean z5;
        int i4;
        mlk mlkVar;
        mlk mlkVar2;
        mlk mlkVar3;
        mns createBuilder;
        mnz mnzVar;
        mnz mnzVar2;
        mnz mnzVar3;
        mnz mnzVar4;
        mnz mnzVar5;
        mnz mnzVar6;
        mlk mlkVar4;
        mlk mlkVar5;
        mlk mlkVar6;
        List list3;
        fuf fufVar = this;
        String str = "ImageParserUtils.java";
        String str2 = "convertTextImageToContentGroup";
        String str3 = "com/google/android/apps/miphone/aiai/matchmaker/parser/ImageParserUtils";
        if (fufVar.d.a) {
            hqg hqgVar = new hqg((char[]) null);
            foo fooVar = fonVar.a;
            if ((fooVar.b & 2) != 0) {
                fpg fpgVar = fooVar.d;
                if (fpgVar == null) {
                    fpgVar = fpg.a;
                }
                hqgVar.d = dor.P(fpgVar);
            } else {
                mns createBuilder2 = mlk.a.createBuilder();
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                mnz mnzVar7 = createBuilder2.b;
                mlk mlkVar7 = (mlk) mnzVar7;
                mlkVar7.b |= 2;
                mlkVar7.d = 0;
                if (!mnzVar7.isMutable()) {
                    createBuilder2.o();
                }
                mlk mlkVar8 = (mlk) createBuilder2.b;
                mlkVar8.b |= 1;
                mlkVar8.c = 0;
                int width = bitmap.getWidth();
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                mlk mlkVar9 = (mlk) createBuilder2.b;
                mlkVar9.b |= 4;
                mlkVar9.e = width;
                int height = bitmap.getHeight();
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                mlk mlkVar10 = (mlk) createBuilder2.b;
                mlkVar10.b |= 8;
                mlkVar10.f = height;
                hqgVar.d = (mlk) createBuilder2.m();
            }
            c(fonVar.a, hqgVar, bitmap);
            hqgVar.a = Integer.valueOf(((fuq) fufVar.f.d()).e);
            if (fonVar.a()) {
                f = ((fuq) fufVar.f.d()).d;
            } else {
                f = ((fuq) fufVar.f.d()).c;
            }
            hqgVar.b = Float.valueOf(f);
            int i5 = lgq.d;
            lgq lgqVar2 = lmc.a;
            try {
                lph lphVar = b;
                ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/ImageParserVkpImpl", "parse", 193, "ImageParserVkpImpl.java")).s("Running ocrEngine#recognize");
                mls b2 = fufVar.d.b(bitmap, hqgVar.d());
                ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/ImageParserVkpImpl", "parse", 196, "ImageParserVkpImpl.java")).s("ocrEngine#recognize finished");
                float f3 = fufVar.h;
                fqf fqfVar2 = fufVar.i;
                boolean z6 = ((fte) fufVar.g.f()).h;
                lph lphVar2 = ftr.a;
                lgl lglVar3 = new lgl();
                final SparseArray sparseArray3 = new SparseArray();
                SparseArray sparseArray4 = new SparseArray();
                ((lpe) ftr.a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/ImageParserUtils", "convertTextImageToContentGroup", 82, "ImageParserUtils.java")).s("--- Gathering line boxes");
                Iterator it = b2.d.iterator();
                while (it.hasNext()) {
                    try {
                        mlo mloVar2 = (mlo) it.next();
                        mlk mlkVar11 = mloVar2.d;
                        if (mlkVar11 == null) {
                            mlkVar11 = mlk.a;
                        }
                        Rect W = dor.W(mlkVar11);
                        int a2 = ftr.a(mloVar2);
                        Iterator it2 = it;
                        Rect rect = (Rect) sparseArray3.get(a2);
                        List list4 = (List) sparseArray4.get(a2);
                        if (rect == null) {
                            sparseArray3.put(a2, W);
                            list3 = new ArrayList();
                            sparseArray4.put(a2, list3);
                        } else {
                            rect.union(W);
                            list3 = list4;
                        }
                        hgz.at(list3);
                        list3.add(mloVar2);
                        ftr.f(mloVar2);
                        it = it2;
                    } catch (IllegalStateException e) {
                        illegalStateException = e;
                        lgqVar = lgqVar2;
                        ((egv) fufVar.e.a()).b("ImageParser.parse.IllegalStateException");
                        ((lpe) ((lpe) ((lpe) b.h()).i(illegalStateException)).j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/ImageParserVkpImpl", "parse", (char) 208, "ImageParserVkpImpl.java")).s("ImageParserVkpImpl#extract: OCR failed.");
                        return lgqVar;
                    }
                }
                if (fooVar != null && (fooVar.b & 128) != 0 && fooVar.j) {
                    z = true;
                } else {
                    z = false;
                }
                int size = sparseArray3.size();
                Integer[] numArr = new Integer[size];
                for (int i6 = 0; i6 < size; i6++) {
                    numArr[i6] = Integer.valueOf(i6);
                }
                Arrays.sort(numArr, new Comparator() { // from class: ftp
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        lph lphVar3 = ftr.a;
                        return a.w(sparseArray3, z, (Integer) obj, (Integer) obj2);
                    }
                });
                if (z6) {
                    numArr = ftr.g(z, sparseArray3, sparseArray4, numArr);
                }
                ((lpe) ftr.a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/ImageParserUtils", "convertTextImageToContentGroup", 134, "ImageParserUtils.java")).s("--- Now emitting words");
                lgqVar = lgqVar2;
                int i7 = 0;
                mlo mloVar3 = null;
                int i8 = 0;
                while (i7 < numArr.length) {
                    try {
                        List list5 = (List) sparseArray4.get(numArr[i7].intValue());
                        Integer[] numArr2 = numArr;
                        lgl lglVar4 = new lgl();
                        SparseArray sparseArray5 = sparseArray4;
                        int size2 = list5.size();
                        StringBuilder sb = new StringBuilder(size2 + size2);
                        String str4 = str;
                        mloVar3 = mloVar3;
                        int i9 = 0;
                        while (i9 < list5.size()) {
                            mlo mloVar4 = (mlo) list5.get(i9);
                            String str5 = str2;
                            int i10 = i7;
                            String str6 = str3;
                            List j = ftr.j((mlt[]) mloVar4.c.toArray(new mlt[0]));
                            if (z6) {
                                ftr.e(z, sparseArray3, i9, list5, j, f3);
                            } else {
                                ftr.d(z, sparseArray3, i9, list5, j, f3);
                            }
                            ftr.f(mloVar4);
                            if (!j.isEmpty()) {
                                if (sb.length() > 0) {
                                    sb.append(new fqe(fqfVar2).a(list5, mloVar3, mloVar4));
                                }
                                Iterator it3 = j.iterator();
                                mlt mltVar = null;
                                while (it3.hasNext()) {
                                    mlt mltVar2 = (mlt) it3.next();
                                    String str7 = mltVar2.e;
                                    Iterator it4 = it3;
                                    mlk mlkVar12 = mltVar2.d;
                                    if (mlkVar12 == null) {
                                        mlkVar12 = mlk.a;
                                    }
                                    int i11 = mlkVar12.c;
                                    float f4 = f3;
                                    mlk mlkVar13 = mltVar2.d;
                                    if (mlkVar13 == null) {
                                        mlkVar13 = mlk.a;
                                    }
                                    int c2 = ftr.c(mlkVar13);
                                    fqf fqfVar3 = fqfVar2;
                                    int a3 = ftr.a(mloVar4);
                                    if (mltVar != null) {
                                        z4 = z6;
                                        mlk mlkVar14 = mltVar.d;
                                        if (mlkVar14 == null) {
                                            mlkVar14 = mlk.a;
                                        }
                                        sparseArray2 = sparseArray3;
                                        int i12 = i11 - 1;
                                        i2 = i11;
                                        if (ftr.c(mlkVar14) < i12) {
                                            int length = sb.length();
                                            sb.append(" ");
                                            int length2 = sb.length();
                                            z5 = z;
                                            mlk mlkVar15 = mltVar.d;
                                            if (mlkVar15 == null) {
                                                lglVar2 = lglVar3;
                                                mlkVar4 = mlk.a;
                                            } else {
                                                lglVar2 = lglVar3;
                                                mlkVar4 = mlkVar15;
                                            }
                                            int i13 = mlkVar4.c;
                                            if (mlkVar15 == null) {
                                                mlkVar15 = mlk.a;
                                            }
                                            int i14 = i13 + mlkVar15.e;
                                            mlk mlkVar16 = mloVar4.d;
                                            if (mlkVar16 == null) {
                                                mloVar = mloVar4;
                                                mlkVar5 = mlk.a;
                                            } else {
                                                mloVar = mloVar4;
                                                mlkVar5 = mlkVar16;
                                            }
                                            int i15 = mlkVar5.d;
                                            list2 = list5;
                                            mlk mlkVar17 = mltVar2.d;
                                            if (mlkVar17 == null) {
                                                mlkVar17 = mlk.a;
                                            }
                                            int i16 = mlkVar17.c;
                                            if (mlkVar16 == null) {
                                                i3 = i9;
                                                mlkVar6 = mlk.a;
                                            } else {
                                                i3 = i9;
                                                mlkVar6 = mlkVar16;
                                            }
                                            int i17 = mlkVar6.f;
                                            if (mlkVar16 == null) {
                                                mlkVar16 = mlk.a;
                                            }
                                            Rect rect2 = new Rect(i14, i15, i16, i17 + mlkVar16.d);
                                            mns createBuilder3 = fow.a.createBuilder();
                                            fpg X = dor.X(rect2);
                                            if (!createBuilder3.b.isMutable()) {
                                                createBuilder3.o();
                                            }
                                            mnz mnzVar8 = createBuilder3.b;
                                            fow fowVar = (fow) mnzVar8;
                                            X.getClass();
                                            fowVar.c = X;
                                            fowVar.b |= 1;
                                            if (!mnzVar8.isMutable()) {
                                                createBuilder3.o();
                                            }
                                            mnz mnzVar9 = createBuilder3.b;
                                            fow fowVar2 = (fow) mnzVar9;
                                            fowVar2.b |= 8;
                                            fowVar2.f = i8;
                                            if (!mnzVar9.isMutable()) {
                                                createBuilder3.o();
                                            }
                                            mnz mnzVar10 = createBuilder3.b;
                                            fow fowVar3 = (fow) mnzVar10;
                                            fowVar3.b |= 2;
                                            fowVar3.d = " ";
                                            if (!mnzVar10.isMutable()) {
                                                createBuilder3.o();
                                            }
                                            mnz mnzVar11 = createBuilder3.b;
                                            fow fowVar4 = (fow) mnzVar11;
                                            fowVar4.e = 1;
                                            fowVar4.b |= 4;
                                            if (!mnzVar11.isMutable()) {
                                                createBuilder3.o();
                                            }
                                            mnz mnzVar12 = createBuilder3.b;
                                            fow fowVar5 = (fow) mnzVar12;
                                            fowVar5.b |= 32;
                                            fowVar5.h = a3;
                                            if (!mnzVar12.isMutable()) {
                                                createBuilder3.o();
                                            }
                                            mnz mnzVar13 = createBuilder3.b;
                                            fow fowVar6 = (fow) mnzVar13;
                                            fowVar6.b |= 64;
                                            fowVar6.i = length;
                                            if (!mnzVar13.isMutable()) {
                                                createBuilder3.o();
                                            }
                                            fow fowVar7 = (fow) createBuilder3.b;
                                            fowVar7.b |= 128;
                                            fowVar7.j = length2;
                                            lglVar4.h((fow) createBuilder3.m());
                                        } else {
                                            i3 = i9;
                                            list2 = list5;
                                            mloVar = mloVar4;
                                            lglVar2 = lglVar3;
                                            z5 = z;
                                            str7 = " ".concat(String.valueOf(str7));
                                            mlk mlkVar18 = mltVar.d;
                                            if (mlkVar18 == null) {
                                                mlkVar18 = mlk.a;
                                            }
                                            if (ftr.c(mlkVar18) < i12) {
                                                mlk mlkVar19 = mltVar.d;
                                                if (mlkVar19 == null) {
                                                    mlkVar19 = mlk.a;
                                                }
                                                i4 = ftr.c(mlkVar19) + 1;
                                                int length3 = sb.length();
                                                sb.append(str7);
                                                int length4 = sb.length();
                                                mlkVar = mltVar2.d;
                                                if (mlkVar != null) {
                                                    mlkVar2 = mlk.a;
                                                } else {
                                                    mlkVar2 = mlkVar;
                                                }
                                                int i18 = mlkVar2.d;
                                                if (mlkVar != null) {
                                                    mlkVar3 = mlk.a;
                                                } else {
                                                    mlkVar3 = mlkVar;
                                                }
                                                int i19 = mlkVar3.f;
                                                if (mlkVar == null) {
                                                    mlkVar = mlk.a;
                                                }
                                                Rect rect3 = new Rect(i4, i18, c2, i19 + mlkVar.d);
                                                createBuilder = fow.a.createBuilder();
                                                fpg X2 = dor.X(rect3);
                                                if (!createBuilder.b.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                mnzVar = createBuilder.b;
                                                fow fowVar8 = (fow) mnzVar;
                                                X2.getClass();
                                                fowVar8.c = X2;
                                                fowVar8.b |= 1;
                                                if (!mnzVar.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                mnzVar2 = createBuilder.b;
                                                fow fowVar9 = (fow) mnzVar2;
                                                fowVar9.b |= 8;
                                                fowVar9.f = i8;
                                                if (!mnzVar2.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                mnzVar3 = createBuilder.b;
                                                fow fowVar10 = (fow) mnzVar3;
                                                str7.getClass();
                                                fowVar10.b |= 2;
                                                fowVar10.d = str7;
                                                if (!mnzVar3.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                mnzVar4 = createBuilder.b;
                                                fow fowVar11 = (fow) mnzVar4;
                                                fowVar11.e = 1;
                                                fowVar11.b |= 4;
                                                if (!mnzVar4.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                mnzVar5 = createBuilder.b;
                                                fow fowVar12 = (fow) mnzVar5;
                                                fowVar12.b |= 32;
                                                fowVar12.h = a3;
                                                if (!mnzVar5.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                mnzVar6 = createBuilder.b;
                                                fow fowVar13 = (fow) mnzVar6;
                                                fowVar13.b |= 64;
                                                fowVar13.i = length3;
                                                if (mnzVar6.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                fow fowVar14 = (fow) createBuilder.b;
                                                fowVar14.b |= 128;
                                                fowVar14.j = length4;
                                                lglVar4.h((fow) createBuilder.m());
                                                mltVar = mltVar2;
                                                it3 = it4;
                                                f3 = f4;
                                                fqfVar2 = fqfVar3;
                                                z6 = z4;
                                                sparseArray3 = sparseArray2;
                                                z = z5;
                                                lglVar3 = lglVar2;
                                                mloVar4 = mloVar;
                                                list5 = list2;
                                                i9 = i3;
                                            }
                                        }
                                    } else {
                                        i2 = i11;
                                        i3 = i9;
                                        list2 = list5;
                                        mloVar = mloVar4;
                                        z4 = z6;
                                        lglVar2 = lglVar3;
                                        sparseArray2 = sparseArray3;
                                        z5 = z;
                                    }
                                    i4 = i2;
                                    int length32 = sb.length();
                                    sb.append(str7);
                                    int length42 = sb.length();
                                    mlkVar = mltVar2.d;
                                    if (mlkVar != null) {
                                    }
                                    int i182 = mlkVar2.d;
                                    if (mlkVar != null) {
                                    }
                                    int i192 = mlkVar3.f;
                                    if (mlkVar == null) {
                                    }
                                    Rect rect32 = new Rect(i4, i182, c2, i192 + mlkVar.d);
                                    createBuilder = fow.a.createBuilder();
                                    fpg X22 = dor.X(rect32);
                                    if (!createBuilder.b.isMutable()) {
                                    }
                                    mnzVar = createBuilder.b;
                                    fow fowVar82 = (fow) mnzVar;
                                    X22.getClass();
                                    fowVar82.c = X22;
                                    fowVar82.b |= 1;
                                    if (!mnzVar.isMutable()) {
                                    }
                                    mnzVar2 = createBuilder.b;
                                    fow fowVar92 = (fow) mnzVar2;
                                    fowVar92.b |= 8;
                                    fowVar92.f = i8;
                                    if (!mnzVar2.isMutable()) {
                                    }
                                    mnzVar3 = createBuilder.b;
                                    fow fowVar102 = (fow) mnzVar3;
                                    str7.getClass();
                                    fowVar102.b |= 2;
                                    fowVar102.d = str7;
                                    if (!mnzVar3.isMutable()) {
                                    }
                                    mnzVar4 = createBuilder.b;
                                    fow fowVar112 = (fow) mnzVar4;
                                    fowVar112.e = 1;
                                    fowVar112.b |= 4;
                                    if (!mnzVar4.isMutable()) {
                                    }
                                    mnzVar5 = createBuilder.b;
                                    fow fowVar122 = (fow) mnzVar5;
                                    fowVar122.b |= 32;
                                    fowVar122.h = a3;
                                    if (!mnzVar5.isMutable()) {
                                    }
                                    mnzVar6 = createBuilder.b;
                                    fow fowVar132 = (fow) mnzVar6;
                                    fowVar132.b |= 64;
                                    fowVar132.i = length32;
                                    if (mnzVar6.isMutable()) {
                                    }
                                    fow fowVar142 = (fow) createBuilder.b;
                                    fowVar142.b |= 128;
                                    fowVar142.j = length42;
                                    lglVar4.h((fow) createBuilder.m());
                                    mltVar = mltVar2;
                                    it3 = it4;
                                    f3 = f4;
                                    fqfVar2 = fqfVar3;
                                    z6 = z4;
                                    sparseArray3 = sparseArray2;
                                    z = z5;
                                    lglVar3 = lglVar2;
                                    mloVar4 = mloVar;
                                    list5 = list2;
                                    i9 = i3;
                                }
                                i = i9;
                                list = list5;
                                f2 = f3;
                                fqfVar = fqfVar2;
                                z2 = z6;
                                lglVar = lglVar3;
                                sparseArray = sparseArray3;
                                z3 = z;
                                i8++;
                                mloVar3 = mloVar4;
                            } else {
                                i = i9;
                                list = list5;
                                f2 = f3;
                                fqfVar = fqfVar2;
                                z2 = z6;
                                lglVar = lglVar3;
                                sparseArray = sparseArray3;
                                z3 = z;
                            }
                            i9 = i + 1;
                            f3 = f2;
                            fqfVar2 = fqfVar;
                            z6 = z2;
                            sparseArray3 = sparseArray;
                            i7 = i10;
                            str2 = str5;
                            str3 = str6;
                            z = z3;
                            lglVar3 = lglVar;
                            list5 = list;
                        }
                        int i20 = i7;
                        List list6 = list5;
                        String str8 = str2;
                        String str9 = str3;
                        float f5 = f3;
                        fqf fqfVar4 = fqfVar2;
                        boolean z7 = z6;
                        lgl lglVar5 = lglVar3;
                        SparseArray sparseArray6 = sparseArray3;
                        boolean z8 = z;
                        sb.append('\n');
                        mns createBuilder4 = fnp.a.createBuilder();
                        String sb2 = sb.toString();
                        if (!createBuilder4.b.isMutable()) {
                            createBuilder4.o();
                        }
                        fnp fnpVar = (fnp) createBuilder4.b;
                        fnpVar.b |= 1;
                        fnpVar.e = sb2;
                        createBuilder4.t(lglVar4.f());
                        int size3 = list6.size();
                        if (!createBuilder4.b.isMutable()) {
                            createBuilder4.o();
                        }
                        fnp fnpVar2 = (fnp) createBuilder4.b;
                        fnpVar2.b |= 2;
                        fnpVar2.f = size3;
                        lglVar5.h((fnp) createBuilder4.m());
                        i7 = i20 + 1;
                        numArr = numArr2;
                        lglVar3 = lglVar5;
                        f3 = f5;
                        fqfVar2 = fqfVar4;
                        z6 = z7;
                        sparseArray3 = sparseArray6;
                        sparseArray4 = sparseArray5;
                        str = str4;
                        str2 = str8;
                        str3 = str9;
                        z = z8;
                    } catch (IllegalStateException e2) {
                        e = e2;
                        fufVar = this;
                        illegalStateException = e;
                        ((egv) fufVar.e.a()).b("ImageParser.parse.IllegalStateException");
                        ((lpe) ((lpe) ((lpe) b.h()).i(illegalStateException)).j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/ImageParserVkpImpl", "parse", (char) 208, "ImageParserVkpImpl.java")).s("ImageParserVkpImpl#extract: OCR failed.");
                        return lgqVar;
                    }
                }
                String str10 = str;
                String str11 = str2;
                String str12 = str3;
                lgq f6 = lglVar3.f();
                if (ftr.a.l().S()) {
                    ((lpe) ftr.a.l().j(str12, str11, 203, str10)).t("--- Produced %d ContentGroups", ((lmc) f6).c);
                    for (int i21 = 0; i21 < ((lmc) f6).c; i21++) {
                        ((lpe) ftr.a.l().j(str12, str11, 205, str10)).z("contentGroups[%d]: %s", i21, ((fnp) f6.get(i21)).e.trim());
                    }
                }
                return f6;
            } catch (IllegalStateException e3) {
                e = e3;
                lgqVar = lgqVar2;
            }
        } else {
            ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/ImageParserVkpImpl", "parse", 162, "ImageParserVkpImpl.java")).s("ImageParserVkpImpl#extract: OCR engine not initialized.");
            int i22 = lgq.d;
            return lmc.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0333 A[Catch: IllegalStateException -> 0x041a, TryCatch #2 {IllegalStateException -> 0x041a, blocks: (B:61:0x01c4, B:62:0x01cb, B:64:0x01d1, B:72:0x022b, B:74:0x0234, B:79:0x0251, B:80:0x0256, B:82:0x025c, B:85:0x026c, B:88:0x0276, B:90:0x0280, B:93:0x0288, B:96:0x0296, B:101:0x02ad, B:104:0x02b3, B:109:0x02be, B:112:0x02c8, B:117:0x02d2, B:119:0x02d6, B:120:0x02d8, B:134:0x0322, B:136:0x0333, B:138:0x0337, B:140:0x033b, B:142:0x033f, B:144:0x0343, B:145:0x0345, B:121:0x02ef, B:123:0x02fd, B:124:0x02ff, B:126:0x0305, B:128:0x0309, B:129:0x030b, B:146:0x036c, B:148:0x0381, B:71:0x021c, B:149:0x0391, B:150:0x03c4, B:152:0x03d6, B:153:0x03ed, B:155:0x03f4), top: B:172:0x01c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x033b A[Catch: IllegalStateException -> 0x041a, TryCatch #2 {IllegalStateException -> 0x041a, blocks: (B:61:0x01c4, B:62:0x01cb, B:64:0x01d1, B:72:0x022b, B:74:0x0234, B:79:0x0251, B:80:0x0256, B:82:0x025c, B:85:0x026c, B:88:0x0276, B:90:0x0280, B:93:0x0288, B:96:0x0296, B:101:0x02ad, B:104:0x02b3, B:109:0x02be, B:112:0x02c8, B:117:0x02d2, B:119:0x02d6, B:120:0x02d8, B:134:0x0322, B:136:0x0333, B:138:0x0337, B:140:0x033b, B:142:0x033f, B:144:0x0343, B:145:0x0345, B:121:0x02ef, B:123:0x02fd, B:124:0x02ff, B:126:0x0305, B:128:0x0309, B:129:0x030b, B:146:0x036c, B:148:0x0381, B:71:0x021c, B:149:0x0391, B:150:0x03c4, B:152:0x03d6, B:153:0x03ed, B:155:0x03f4), top: B:172:0x01c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0343 A[Catch: IllegalStateException -> 0x041a, TryCatch #2 {IllegalStateException -> 0x041a, blocks: (B:61:0x01c4, B:62:0x01cb, B:64:0x01d1, B:72:0x022b, B:74:0x0234, B:79:0x0251, B:80:0x0256, B:82:0x025c, B:85:0x026c, B:88:0x0276, B:90:0x0280, B:93:0x0288, B:96:0x0296, B:101:0x02ad, B:104:0x02b3, B:109:0x02be, B:112:0x02c8, B:117:0x02d2, B:119:0x02d6, B:120:0x02d8, B:134:0x0322, B:136:0x0333, B:138:0x0337, B:140:0x033b, B:142:0x033f, B:144:0x0343, B:145:0x0345, B:121:0x02ef, B:123:0x02fd, B:124:0x02ff, B:126:0x0305, B:128:0x0309, B:129:0x030b, B:146:0x036c, B:148:0x0381, B:71:0x021c, B:149:0x0391, B:150:0x03c4, B:152:0x03d6, B:153:0x03ed, B:155:0x03f4), top: B:172:0x01c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0345 A[SYNTHETIC] */
    @Override // defpackage.fto
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List b(Bitmap bitmap, fon fonVar) {
        float f;
        lgq lgqVar;
        IllegalStateException illegalStateException;
        final boolean z;
        mlo mloVar;
        int i;
        List list;
        SparseArray sparseArray;
        boolean z2;
        List list2;
        SparseArray sparseArray2;
        mlo mloVar2;
        List list3;
        int i2;
        SparseArray sparseArray3;
        mlo mloVar3;
        List list4;
        int i3;
        mlk mlkVar;
        mlk mlkVar2;
        mlk mlkVar3;
        mlk mlkVar4;
        mlk mlkVar5;
        mlk mlkVar6;
        List list5;
        fuf fufVar = this;
        if (fufVar.d.a) {
            hqg hqgVar = new hqg((char[]) null);
            foo fooVar = fonVar.a;
            if ((fooVar.b & 2) != 0) {
                fpg fpgVar = fooVar.d;
                if (fpgVar == null) {
                    fpgVar = fpg.a;
                }
                hqgVar.d = dor.P(fpgVar);
            } else {
                mns createBuilder = mlk.a.createBuilder();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar = createBuilder.b;
                mlk mlkVar7 = (mlk) mnzVar;
                mlkVar7.b |= 2;
                mlkVar7.d = 0;
                if (!mnzVar.isMutable()) {
                    createBuilder.o();
                }
                mlk mlkVar8 = (mlk) createBuilder.b;
                mlkVar8.b |= 1;
                mlkVar8.c = 0;
                int width = bitmap.getWidth();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mlk mlkVar9 = (mlk) createBuilder.b;
                mlkVar9.b |= 4;
                mlkVar9.e = width;
                int height = bitmap.getHeight();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mlk mlkVar10 = (mlk) createBuilder.b;
                mlkVar10.b |= 8;
                mlkVar10.f = height;
                hqgVar.d = (mlk) createBuilder.m();
            }
            c(fonVar.a, hqgVar, bitmap);
            hqgVar.a = Integer.valueOf(((fuq) fufVar.f.d()).e);
            if (fonVar.a()) {
                f = ((fuq) fufVar.f.d()).d;
            } else {
                f = ((fuq) fufVar.f.d()).c;
            }
            hqgVar.b = Float.valueOf(f);
            int i4 = lgq.d;
            lgq lgqVar2 = lmc.a;
            try {
                mls b2 = fufVar.d.b(bitmap, hqgVar.d());
                lgl lglVar = new lgl();
                final SparseArray sparseArray4 = new SparseArray();
                SparseArray sparseArray5 = new SparseArray();
                ((lpe) b.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/ImageParserVkpImpl", "convertTextImageToScreenText", 439, "ImageParserVkpImpl.java")).s("--- Gathering line boxes");
                for (mlo mloVar4 : b2.d) {
                    try {
                        mlk mlkVar11 = mloVar4.d;
                        if (mlkVar11 == null) {
                            mlkVar11 = mlk.a;
                        }
                        Rect W = dor.W(mlkVar11);
                        int a2 = ftr.a(mloVar4);
                        Rect rect = (Rect) sparseArray4.get(a2);
                        List list6 = (List) sparseArray5.get(a2);
                        if (rect == null) {
                            sparseArray4.put(a2, W);
                            list5 = new ArrayList();
                            sparseArray5.put(a2, list5);
                        } else {
                            rect.union(W);
                            list5 = list6;
                        }
                        hgz.at(list5);
                        list5.add(mloVar4);
                        ftr.f(mloVar4);
                    } catch (IllegalStateException e) {
                        illegalStateException = e;
                        lgqVar = lgqVar2;
                        ((egv) fufVar.e.a()).b("ImageParser.parse.IllegalStateException");
                        ((lpe) ((lpe) ((lpe) b.h()).i(illegalStateException)).j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/ImageParserVkpImpl", "parseDeprecated", (char) 135, "ImageParserVkpImpl.java")).s("ImageParserVkpImpl#extract: OCR failed.");
                        return lgqVar;
                    }
                }
                if (fooVar != null && (fooVar.b & 128) != 0 && fooVar.j) {
                    z = true;
                } else {
                    z = false;
                }
                int size = sparseArray4.size();
                Integer[] numArr = new Integer[size];
                for (int i5 = 0; i5 < size; i5++) {
                    numArr[i5] = Integer.valueOf(i5);
                }
                Arrays.sort(numArr, new Comparator() { // from class: fue
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        int i6 = fuf.a;
                        return a.w(sparseArray4, z, (Integer) obj, (Integer) obj2);
                    }
                });
                if (((fte) fufVar.g.f()).h) {
                    numArr = ftr.g(z, sparseArray4, sparseArray5, numArr);
                }
                ((lpe) b.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/ImageParserVkpImpl", "convertTextImageToScreenText", 491, "ImageParserVkpImpl.java")).s("--- Now emitting words");
                int i6 = 0;
                int i7 = 0;
                mlo mloVar5 = null;
                while (i6 < numArr.length) {
                    List list7 = (List) sparseArray5.get(numArr[i6].intValue());
                    lgl lglVar2 = new lgl();
                    int size2 = list7.size();
                    lgqVar = lgqVar2;
                    try {
                        StringBuilder sb = new StringBuilder(size2 + size2);
                        mlo mloVar6 = mloVar5;
                        int i8 = i7;
                        int i9 = 0;
                        while (i9 < list7.size()) {
                            mlo mloVar7 = (mlo) list7.get(i9);
                            Integer[] numArr2 = numArr;
                            moo mooVar = mloVar7.c;
                            List j = ftr.j((mlt[]) mooVar.toArray(new mlt[mooVar.size()]));
                            if (((fte) fufVar.g.f()).h) {
                                try {
                                    mloVar = mloVar7;
                                    i = i9;
                                    list = list7;
                                    sparseArray = sparseArray5;
                                    ftr.e(z, sparseArray4, i, list, j, fufVar.h);
                                } catch (IllegalStateException e2) {
                                    e = e2;
                                    illegalStateException = e;
                                    ((egv) fufVar.e.a()).b("ImageParser.parse.IllegalStateException");
                                    ((lpe) ((lpe) ((lpe) b.h()).i(illegalStateException)).j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/ImageParserVkpImpl", "parseDeprecated", (char) 135, "ImageParserVkpImpl.java")).s("ImageParserVkpImpl#extract: OCR failed.");
                                    return lgqVar;
                                }
                            } else {
                                i = i9;
                                list = list7;
                                sparseArray = sparseArray5;
                                mloVar = mloVar7;
                                ftr.d(z, sparseArray4, i, list, j, fufVar.h);
                            }
                            ftr.f(mloVar);
                            if (!j.isEmpty()) {
                                if (sb.length() > 0) {
                                    mloVar2 = mloVar;
                                    list3 = list;
                                    sb.append(new fqe(fufVar.i).a(list3, mloVar6, mloVar2));
                                } else {
                                    mloVar2 = mloVar;
                                    list3 = list;
                                }
                                Iterator it = j.iterator();
                                mlt mltVar = null;
                                while (it.hasNext()) {
                                    mlt mltVar2 = (mlt) it.next();
                                    String str = mltVar2.e;
                                    boolean z3 = z;
                                    mlk mlkVar12 = mltVar2.d;
                                    if (mlkVar12 == null) {
                                        mlkVar12 = mlk.a;
                                    }
                                    int i10 = mlkVar12.c;
                                    Iterator it2 = it;
                                    mlk mlkVar13 = mltVar2.d;
                                    if (mlkVar13 == null) {
                                        mlkVar13 = mlk.a;
                                    }
                                    int c2 = ftr.c(mlkVar13);
                                    int a3 = ftr.a(mloVar2);
                                    if (mltVar != null) {
                                        sparseArray3 = sparseArray4;
                                        mlk mlkVar14 = mltVar.d;
                                        if (mlkVar14 == null) {
                                            mlkVar14 = mlk.a;
                                        }
                                        list4 = list3;
                                        int i11 = i10 - 1;
                                        i2 = i10;
                                        if (ftr.c(mlkVar14) < i11) {
                                            int length = sb.length();
                                            sb.append(" ");
                                            int length2 = sb.length();
                                            mlk mlkVar15 = mltVar.d;
                                            if (mlkVar15 == null) {
                                                mlkVar4 = mlk.a;
                                            } else {
                                                mlkVar4 = mlkVar15;
                                            }
                                            int i12 = mlkVar4.c;
                                            if (mlkVar15 == null) {
                                                mlkVar15 = mlk.a;
                                            }
                                            int i13 = i12 + mlkVar15.e;
                                            mlk mlkVar16 = mloVar2.d;
                                            if (mlkVar16 == null) {
                                                mlkVar5 = mlk.a;
                                            } else {
                                                mlkVar5 = mlkVar16;
                                            }
                                            int i14 = mlkVar5.d;
                                            mloVar3 = mloVar2;
                                            mlk mlkVar17 = mltVar2.d;
                                            if (mlkVar17 == null) {
                                                mlkVar17 = mlk.a;
                                            }
                                            int i15 = mlkVar17.c;
                                            if (mlkVar16 == null) {
                                                mlkVar6 = mlk.a;
                                            } else {
                                                mlkVar6 = mlkVar16;
                                            }
                                            int i16 = mlkVar6.f;
                                            if (mlkVar16 == null) {
                                                mlkVar16 = mlk.a;
                                            }
                                            lglVar2.h(new fpo(" ", new Rect(i13, i14, i15, i16 + mlkVar16.d), length, length2, i8, a3));
                                        } else {
                                            mloVar3 = mloVar2;
                                            String concat = " ".concat(String.valueOf(str));
                                            mlk mlkVar18 = mltVar.d;
                                            if (mlkVar18 == null) {
                                                mlkVar18 = mlk.a;
                                            }
                                            if (ftr.c(mlkVar18) < i11) {
                                                mlk mlkVar19 = mltVar.d;
                                                if (mlkVar19 == null) {
                                                    mlkVar19 = mlk.a;
                                                }
                                                str = concat;
                                                i3 = ftr.c(mlkVar19) + 1;
                                                int length3 = sb.length();
                                                sb.append(str);
                                                int length4 = sb.length();
                                                mlkVar = mltVar2.d;
                                                if (mlkVar == null) {
                                                    mlkVar2 = mlk.a;
                                                } else {
                                                    mlkVar2 = mlkVar;
                                                }
                                                int i17 = mlkVar2.d;
                                                if (mlkVar == null) {
                                                    mlkVar3 = mlk.a;
                                                } else {
                                                    mlkVar3 = mlkVar;
                                                }
                                                int i18 = mlkVar3.f;
                                                if (mlkVar == null) {
                                                    mlkVar = mlk.a;
                                                }
                                                lglVar2.h(new fpo(str, new Rect(i3, i17, c2, i18 + mlkVar.d), length3, length4, i8, a3));
                                                mltVar = mltVar2;
                                                z = z3;
                                                it = it2;
                                                sparseArray4 = sparseArray3;
                                                list3 = list4;
                                                mloVar2 = mloVar3;
                                            } else {
                                                str = concat;
                                                i3 = i2;
                                                int length32 = sb.length();
                                                sb.append(str);
                                                int length42 = sb.length();
                                                mlkVar = mltVar2.d;
                                                if (mlkVar == null) {
                                                }
                                                int i172 = mlkVar2.d;
                                                if (mlkVar == null) {
                                                }
                                                int i182 = mlkVar3.f;
                                                if (mlkVar == null) {
                                                }
                                                lglVar2.h(new fpo(str, new Rect(i3, i172, c2, i182 + mlkVar.d), length32, length42, i8, a3));
                                                mltVar = mltVar2;
                                                z = z3;
                                                it = it2;
                                                sparseArray4 = sparseArray3;
                                                list3 = list4;
                                                mloVar2 = mloVar3;
                                            }
                                        }
                                    } else {
                                        i2 = i10;
                                        sparseArray3 = sparseArray4;
                                        mloVar3 = mloVar2;
                                        list4 = list3;
                                    }
                                    i3 = i2;
                                    int length322 = sb.length();
                                    sb.append(str);
                                    int length422 = sb.length();
                                    mlkVar = mltVar2.d;
                                    if (mlkVar == null) {
                                    }
                                    int i1722 = mlkVar2.d;
                                    if (mlkVar == null) {
                                    }
                                    int i1822 = mlkVar3.f;
                                    if (mlkVar == null) {
                                    }
                                    lglVar2.h(new fpo(str, new Rect(i3, i1722, c2, i1822 + mlkVar.d), length322, length422, i8, a3));
                                    mltVar = mltVar2;
                                    z = z3;
                                    it = it2;
                                    sparseArray4 = sparseArray3;
                                    list3 = list4;
                                    mloVar2 = mloVar3;
                                }
                                z2 = z;
                                sparseArray2 = sparseArray4;
                                list2 = list3;
                                i8++;
                                mloVar6 = mloVar2;
                            } else {
                                z2 = z;
                                list2 = list;
                                sparseArray2 = sparseArray4;
                            }
                            i9 = i + 1;
                            fufVar = this;
                            numArr = numArr2;
                            z = z2;
                            sparseArray4 = sparseArray2;
                            sparseArray5 = sparseArray;
                            list7 = list2;
                        }
                        sb.append('\n');
                        lglVar.h(new fpn(sb.toString(), lglVar2.f()));
                        i6++;
                        fufVar = this;
                        mloVar5 = mloVar6;
                        z = z;
                        i7 = i8;
                        sparseArray4 = sparseArray4;
                        sparseArray5 = sparseArray5;
                        numArr = numArr;
                        lgqVar2 = lgqVar;
                    } catch (IllegalStateException e3) {
                        e = e3;
                        fufVar = this;
                        illegalStateException = e;
                        ((egv) fufVar.e.a()).b("ImageParser.parse.IllegalStateException");
                        ((lpe) ((lpe) ((lpe) b.h()).i(illegalStateException)).j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/ImageParserVkpImpl", "parseDeprecated", (char) 135, "ImageParserVkpImpl.java")).s("ImageParserVkpImpl#extract: OCR failed.");
                        return lgqVar;
                    }
                }
                lgqVar = lgqVar2;
                lgq f2 = lglVar.f();
                lph lphVar = b;
                if (lphVar.l().S()) {
                    ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/ImageParserVkpImpl", "convertTextImageToScreenText", 542, "ImageParserVkpImpl.java")).t("--- Produced %d ScreenText items", ((lmc) f2).c);
                    for (int i19 = 0; i19 < ((lmc) f2).c; i19++) {
                        ((lpe) b.l().j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/ImageParserVkpImpl", "convertTextImageToScreenText", 544, "ImageParserVkpImpl.java")).z("screenTexts[%d]: %s", i19, ((fpw) f2.get(i19)).b().trim());
                    }
                }
                return f2;
            } catch (IllegalStateException e4) {
                e = e4;
                lgqVar = lgqVar2;
            }
        } else {
            ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/matchmaker/parser/vkpimpl/ImageParserVkpImpl", "parseDeprecated", 100, "ImageParserVkpImpl.java")).s("ImageParserVkpImpl#extract: OCR engine not initialized.");
            return c;
        }
    }
}
