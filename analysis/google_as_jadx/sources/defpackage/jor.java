package defpackage;

import android.net.Uri;
import j$.nio.channels.DesugarChannels;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: jor  reason: default package */
/* loaded from: classes.dex */
public final class jor {
    private static final lph b = lph.q();
    public static final Pattern a = Pattern.compile(String.format(Locale.US, "%s%s_%s_zipfile", "langpack-domain_", "([^_]*)", "([0-9]+)"));

    public static String a(String str, int i) {
        return String.format(Locale.US, "%s%s_%s_zipfile", "langpack-domain_", str, Integer.toString(i));
    }

    public static jkw b(hug hugVar, nzn nznVar) {
        boolean z;
        Matcher matcher = a.matcher(hugVar.c);
        hgz.af(matcher.matches(), "ClientFileGroup name %s does not fit the pattern of a zipfile-based LanguagePack! The caller should carefully check the name.", hugVar);
        String group = matcher.group(1);
        hgz.at(group);
        String group2 = matcher.group(2);
        hgz.at(group2);
        int parseInt = Integer.parseInt(group2);
        int B = dor.B(hugVar.g);
        if (B != 0 && B == 2) {
            try {
                Uri parse = Uri.parse(c(hugVar).d + "/metadata");
                jyq jyqVar = new jyq();
                jyqVar.b();
                File file = (File) nznVar.j(parse, jyqVar);
                try {
                    hgz.at(file);
                    lub lubVar = new lub();
                    FileInputStream fileInputStream = new FileInputStream(file);
                    lubVar.c(fileInputStream);
                    long size = DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(fileInputStream.getChannel()).size();
                    int i = ltz.a;
                    if (size >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hgz.ae(z, "expectedSize (%s) must be non-negative", size);
                    if (size <= 2147483639) {
                        int i2 = (int) size;
                        byte[] bArr = new byte[i2];
                        int i3 = i2;
                        while (true) {
                            if (i3 > 0) {
                                int i4 = i2 - i3;
                                int read = fileInputStream.read(bArr, i4, i3);
                                if (read == -1) {
                                    bArr = Arrays.copyOf(bArr, i4);
                                    break;
                                }
                                i3 -= read;
                            } else {
                                int read2 = fileInputStream.read();
                                if (read2 != -1) {
                                    ArrayDeque arrayDeque = new ArrayDeque(22);
                                    arrayDeque.add(bArr);
                                    arrayDeque.add(new byte[]{(byte) read2});
                                    bArr = ltz.b(fileInputStream, arrayDeque, i2 + 1);
                                }
                            }
                        }
                        lubVar.close();
                        mdc c = jna.c((mdc) mnz.parseFrom(mdc.b, bArr, mnl.a()));
                        if (c.k.size() == 0) {
                            ((lpe) ((lpe) b.h()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackParser", "toLanguagePackDescriptor", 129, "MddLanguagePackParser.java")).E("The metadata proto for [%s, %d] is depending on the legacy SupportedDomainIds list. Please migrate to the DomainToRecognizer map.", group, parseInt);
                        }
                        return jkw.e(group, parseInt, jna.b(c), jna.a(c), c.g * 1000);
                    }
                    throw new OutOfMemoryError(size + " bytes is too large to fit in a byte array");
                } catch (IOException e) {
                    ((lpe) ((lpe) ((lpe) b.h()).i(e)).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackParser", "toLanguagePackDescriptor", 122, "MddLanguagePackParser.java")).v("LanguagePack did not have valid metadata file at path %s", file.getAbsolutePath());
                    return d(group, parseInt, 0L);
                }
            } catch (IOException | NoSuchElementException e2) {
                ((lpe) ((lpe) ((lpe) b.g()).i(e2)).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackParser", "toLanguagePackDescriptor", 108, "MddLanguagePackParser.java")).E("LanguagePack %s-v%d seemed to be downloaded, it did not have a metadata file. Undefined behavior may result.", group, parseInt);
                return d(group, parseInt, 0L);
            }
        }
        ((lpe) ((lpe) b.b()).j("com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/MddLanguagePackParser", "toLanguagePackDescriptor", 92, "MddLanguagePackParser.java")).E("LanguagePack %s-v%d is not yet completely downloaded. Returning descriptor without full metadata.", group, parseInt);
        return d(group, parseInt, c(hugVar).e);
    }

    private static hue c(hug hugVar) {
        return (hue) Collection.EL.stream(hugVar.h).filter(new Predicate() { // from class: joq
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
                Pattern pattern = jor.a;
                return ((hue) obj).c.equals("zipfile");
            }
        }).collect(llg.c);
    }

    private static jkw d(String str, int i, long j) {
        return jkw.e(str, i, lmi.a, lmh.a, j);
    }
}
