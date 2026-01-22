package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import j$.nio.channels.DesugarChannels;
import j$.util.function.BiFunction$CC;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: PG */
/* renamed from: fqd  reason: default package */
/* loaded from: classes.dex */
public final class fqd implements ned {
    public static fqb b(Context context) {
        lph lphVar = fqc.a;
        try {
            AssetManager assets = context.getAssets();
            AssetFileDescriptor openFd = assets.openFd("line_model.tflite");
            int i = fqk.b;
            FileInputStream createInputStream = openFd.createInputStream();
            MappedByteBuffer map = DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(createInputStream.getChannel()).map(FileChannel.MapMode.READ_ONLY, openFd.getStartOffset(), openFd.getLength());
            if (createInputStream != null) {
                createInputStream.close();
            }
            paq bi = obr.bi(map, new pap());
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(assets.open("line_model_config.json")));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
            }
            JSONObject jSONObject = new JSONObject(sb.toString());
            lgu lguVar = new lgu();
            JSONArray jSONArray = jSONObject.getJSONArray("feature_names");
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                lguVar.h(jSONArray.getString(i2), Integer.valueOf(i2));
            }
            return new fqk(bi, new fqm(fqm.a(jSONObject, "means", new BiFunction() { // from class: fql
                public final /* synthetic */ BiFunction andThen(Function function) {
                    if (r1 != 0) {
                        return BiFunction$CC.$default$andThen(this, function);
                    }
                    return BiFunction$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    if (r1 != 0) {
                        return Double.valueOf(((JSONArray) obj).optDouble(((Integer) obj2).intValue()));
                    }
                    return ((JSONArray) obj).optString(((Integer) obj2).intValue());
                }
            }), fqm.a(jSONObject, "scales", new BiFunction() { // from class: fql
                public final /* synthetic */ BiFunction andThen(Function function) {
                    if (r1 != 0) {
                        return BiFunction$CC.$default$andThen(this, function);
                    }
                    return BiFunction$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    if (r1 != 0) {
                        return Double.valueOf(((JSONArray) obj).optDouble(((Integer) obj2).intValue()));
                    }
                    return ((JSONArray) obj).optString(((Integer) obj2).intValue());
                }
            }), lguVar.b(), fqm.a(jSONObject, "output_labels", new BiFunction() { // from class: fql
                public final /* synthetic */ BiFunction andThen(Function function) {
                    if (r1 != 0) {
                        return BiFunction$CC.$default$andThen(this, function);
                    }
                    return BiFunction$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    if (r1 != 0) {
                        return Double.valueOf(((JSONArray) obj).optDouble(((Integer) obj2).intValue()));
                    }
                    return ((JSONArray) obj).optString(((Integer) obj2).intValue());
                }
            })));
        } catch (IOException | JSONException e) {
            ((lpe) ((lpe) ((lpe) fqc.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/matchmaker/linejoiner/impl/LineJoinerModule", "provideLineJoiner", '*', "LineJoinerModule.java")).s("Failure loading TF-Lite linejoining model, falling back");
            return new fqn();
        }
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
