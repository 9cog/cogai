package defpackage;

import android.text.TextUtils;
import j$.nio.channels.DesugarChannels;
import j$.nio.file.Files;
import j$.nio.file.Paths;
import j$.util.Optional;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cqw  reason: default package */
/* loaded from: classes.dex */
public final class cqw implements cqn {
    public static final /* synthetic */ int e = 0;
    private static final lph f = flc.a;
    public final mar a;
    public final crk b;
    public int c;
    public final cqp d;
    private final ihp g = ihp.a(cqw.class);
    private Optional h = Optional.empty();
    private volatile boolean i = false;

    public cqw(crk crkVar, mar marVar, cqp cqpVar) {
        this.b = crkVar;
        this.a = marVar;
        this.d = cqpVar;
    }

    private static String c(String str) {
        return str.substring(0, Math.max(0, str.lastIndexOf(32)));
    }

    private static boolean d(String str, String str2, int i) {
        return str.substring(0, i).toLowerCase(Locale.US).equals(str2.substring(0, i).toLowerCase(Locale.getDefault()));
    }

    @Override // defpackage.cqn
    public final man a() {
        ((lpe) ((lpe) f.f()).j("com/google/android/apps/miphone/aiai/captions/punctuation/impl/TextPunctuationSessionImpl", "initialize", 54, "TextPunctuationSessionImpl.java")).s("Starting to initialize TextPunctuationSessionImpl");
        return this.g.b(new lab() { // from class: cqt
            @Override // defpackage.lab
            public final Object a() {
                final cqw cqwVar = cqw.this;
                return lys.h(lxz.h(cqwVar.b.c(Locale.US), IOException.class, new lzc() { // from class: cqr
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        int i = cqw.e;
                        return mgb.H(new cql((IOException) obj));
                    }
                }, cqwVar.a), new lzc() { // from class: cqs
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        cqw cqwVar2 = cqw.this;
                        String str = (String) obj;
                        try {
                            cqp cqpVar = cqwVar2.d;
                            FileInputStream fileInputStream = new FileInputStream(String.valueOf(str).concat("/model_120input.tflite"));
                            FileChannel convertMaybeLegacyFileChannelFromLibrary = DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(fileInputStream.getChannel());
                            MappedByteBuffer map = convertMaybeLegacyFileChannelFromLibrary.map(FileChannel.MapMode.READ_ONLY, 0L, convertMaybeLegacyFileChannelFromLibrary.size());
                            fileInputStream.close();
                            cqpVar.g = obr.bi(map, null);
                            paq paqVar = cqpVar.g;
                            paqVar.a();
                            int i = paqVar.a.a().b[1];
                            cqpVar.e = new String(Files.readAllBytes(Paths.get(String.valueOf(str).concat("/vocab"), new String[0])), StandardCharsets.UTF_8).replaceAll("[\r\n]", "").toCharArray();
                            lgu lguVar = new lgu();
                            int i2 = 0;
                            while (true) {
                                char[] cArr = cqpVar.e;
                                if (i2 >= cArr.length) {
                                    break;
                                }
                                lguVar.h(Character.valueOf(cArr[i2]), Integer.valueOf(i2));
                                i2++;
                            }
                            cqpVar.d = lguVar.b();
                            cqpVar.b = (float[][][]) Array.newInstance(Float.TYPE, 1, i, 7);
                            cqpVar.c = new int[i];
                            Integer num = (Integer) cqpVar.d.get('*');
                            if (num != null) {
                                cqpVar.f = num.intValue();
                                cqwVar2.c = cqwVar2.d.c.length - 1;
                                return mgb.I(null);
                            }
                            throw new IllegalStateException("The special 'unknown' character not in vocabulary");
                        } catch (IOException e2) {
                            return mgb.H(new cql(e2));
                        }
                    }
                }, cqwVar.a);
            }
        });
    }

    @Override // defpackage.cqn
    public final String b(String str, boolean z) {
        Optional empty;
        int i;
        cqv cqvVar;
        cqv cqvVar2;
        String concat;
        Object obj;
        int i2;
        if (!this.g.f() || TextUtils.isEmpty(str)) {
            return str;
        }
        if (z && !this.h.isEmpty()) {
            if (!c(str).equals(c(((cqu) this.h.get()).a))) {
                empty = Optional.empty();
            } else {
                String trim = ((cqu) this.h.get()).b.trim();
                char charAt = trim.charAt(trim.length() - 1);
                String substring = str.substring(Math.max(0, str.lastIndexOf(" ")));
                String valueOf = String.valueOf(c(trim.trim()));
                String valueOf2 = String.valueOf(substring);
                boolean contains = cqo.a.contains(Character.valueOf(charAt));
                String concat2 = valueOf.concat(valueOf2);
                if (contains) {
                    concat2 = concat2 + charAt;
                }
                empty = Optional.of(concat2);
            }
        } else {
            empty = Optional.empty();
        }
        if (empty.isPresent()) {
            obj = empty.get();
        } else {
            int max = Math.max(0, str.length() - this.c);
            if (max == 0) {
                cqvVar2 = new cqv("", str);
            } else {
                if (this.h.isEmpty()) {
                    cqvVar = new cqv(str.substring(0, max), str.substring(max));
                } else {
                    String trim2 = ((cqu) this.h.get()).b.trim();
                    int length = trim2.length() - 3;
                    while (true) {
                        if (length >= max) {
                            if (cqo.b.contains(Character.valueOf(trim2.charAt(length)))) {
                                i = length + 2;
                                break;
                            }
                            length--;
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    String str2 = ((cqu) this.h.get()).a;
                    if (i > 0) {
                        int i3 = 0;
                        for (int i4 = 0; i4 < i && i4 < trim2.length(); i4++) {
                            if (cqo.a.contains(Character.valueOf(trim2.charAt(i4)))) {
                                i3++;
                            }
                        }
                        int i5 = i - i3;
                        if (i5 >= max && d(str2, str, i5)) {
                            cqvVar = new cqv(trim2.substring(0, i), Character.toUpperCase(str.charAt(i5)) + str.substring(i5 + 1));
                        }
                    }
                    if (str2.length() >= max && d(str2, str, max)) {
                        String str3 = ((cqu) this.h.get()).b;
                        int i6 = 0;
                        for (int i7 = 0; i7 < max; i7++) {
                            if (cqo.a.contains(Character.valueOf(str3.charAt(i7 + i6)))) {
                                i6++;
                            }
                        }
                        cqvVar = new cqv(str3.substring(0, i6 + max), str.substring(max));
                    } else {
                        cqvVar = new cqv(str.substring(0, max), str.substring(max));
                    }
                }
                cqvVar2 = cqvVar;
            }
            cqp cqpVar = this.d;
            int i8 = 0;
            while (true) {
                concat = cqvVar2.b.concat(" ");
                if (i8 >= concat.length()) {
                    break;
                }
                cqpVar.c[i8] = ((Integer) cqpVar.d.getOrDefault(Character.valueOf(concat.charAt(i8)), Integer.valueOf(cqpVar.f))).intValue();
                i8++;
            }
            int[] iArr = cqpVar.c;
            int length2 = iArr.length;
            if (length2 > concat.length()) {
                Arrays.fill(iArr, concat.length(), length2, 0);
            }
            synchronized (cqpVar.a) {
                cqpVar.g.b(cqpVar.c, cqpVar.b);
            }
            StringBuilder sb = new StringBuilder();
            int i9 = 0;
            while (i9 < concat.length()) {
                if (concat.charAt(i9) == ' ') {
                    char[] cArr = cqpVar.e;
                    float[] fArr = cqpVar.b[0][i9];
                    float f2 = -1.0f;
                    int i10 = 0;
                    for (int i11 = 0; i11 < fArr.length; i11++) {
                        float f3 = fArr[i11];
                        int i12 = (f3 > f2 ? 1 : (f3 == f2 ? 0 : -1));
                        if (i12 > 0) {
                            i10 = i11;
                        }
                        if (i12 > 0) {
                            f2 = f3;
                        }
                    }
                    char c = cArr[i10];
                    sb.append(c);
                    lhz lhzVar = cqo.a;
                    Character valueOf3 = Character.valueOf(c);
                    if (lhzVar.contains(valueOf3)) {
                        sb.append(' ');
                    }
                    if (cqo.b.contains(valueOf3) && (i2 = i9 + 1) < concat.length()) {
                        sb.append(Character.toUpperCase(concat.charAt(i2)));
                        i9 = i2;
                    }
                } else {
                    sb.append(concat.charAt(i9));
                }
                i9++;
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(cqvVar2.a)) {
                obj = cqvVar2.a.concat(sb2);
            } else {
                obj = sb2;
            }
        }
        String trim3 = ((String) obj).trim();
        if (z && !TextUtils.isEmpty(trim3)) {
            if (cqo.a.contains(Character.valueOf(trim3.charAt(trim3.length() - 1)))) {
                trim3 = trim3.substring(0, trim3.length() - 1);
            }
        }
        if (z) {
            this.h = Optional.of(new cqu(str, trim3));
        } else {
            this.h = Optional.empty();
        }
        return trim3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.i) {
            ((lpe) ((lpe) f.f()).j("com/google/android/apps/miphone/aiai/captions/punctuation/impl/TextPunctuationSessionImpl", "close", 107, "TextPunctuationSessionImpl.java")).s("close(): Already closed punctuation session");
            return;
        }
        ((lpe) ((lpe) f.f()).j("com/google/android/apps/miphone/aiai/captions/punctuation/impl/TextPunctuationSessionImpl", "close", 110, "TextPunctuationSessionImpl.java")).s("close(): closing punctuation session");
        this.i = true;
        try {
            this.d.close();
        } catch (IOException e2) {
            ((lpe) ((lpe) ((lpe) f.h()).i(e2)).j("com/google/android/apps/miphone/aiai/captions/punctuation/impl/TextPunctuationSessionImpl", "close", 't', "TextPunctuationSessionImpl.java")).s("close(): Failed to close punctuation predictor.");
        }
    }
}
