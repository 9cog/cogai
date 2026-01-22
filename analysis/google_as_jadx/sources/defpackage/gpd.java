package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileNotFoundException;
/* compiled from: PG */
/* renamed from: gpd  reason: default package */
/* loaded from: classes.dex */
public final class gpd {
    private static final lph a = fmf.a;

    public static AssetFileDescriptor a(String str) {
        ParcelFileDescriptor parcelFileDescriptor;
        File file = new File(str);
        try {
            parcelFileDescriptor = ParcelFileDescriptor.open(file, 268435456);
        } catch (FileNotFoundException e) {
            ((lpe) ((lpe) ((lpe) a.h()).i(e)).j("com/google/android/apps/miphone/aiai/textclassifier/model/common/AssetFileDescriptorOpener", "openFileDescriptorOrNull", 57, "AssetFileDescriptorOpener.java")).v("[AssetFileDescriptorOpener]: Failed to open file at %s", file.getAbsolutePath());
            parcelFileDescriptor = null;
        }
        ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptor;
        if (parcelFileDescriptor2 != null) {
            return mig.a(new AssetFileDescriptor(parcelFileDescriptor2, 0L, parcelFileDescriptor2.getStatSize()));
        }
        throw new FileNotFoundException(String.format("[AssetFileDescriptorOpener]: getAssetFileDescriptorFromPath: Model file: %s was not found.", str));
    }

    public static AssetFileDescriptor b(String str, String str2, Context context) {
        try {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/model/common/AssetFileDescriptorOpener", "getModelAssetFileDescriptorFromBackup", 70, "AssetFileDescriptorOpener.java")).v("[AssetFileDescriptorOpener]: getModelAssetFileDescriptorFromBackup: Loads backup model from: %s.", str);
            return context.createPackageContext("com.google.android.ext.services", 0).getAssets().openFd(str);
        } catch (Exception unused) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/textclassifier/model/common/AssetFileDescriptorOpener", "getModelAssetFileDescriptorFromBackup", 78, "AssetFileDescriptorOpener.java")).G("[AssetFileDescriptorOpener]: getModelAssetFileDescriptorFromBackup: Error while getting com.google.android.ext.services context, or model path: %s was not found. Trying to get model from: %s.", str, str2);
            return a(str2);
        }
    }
}
