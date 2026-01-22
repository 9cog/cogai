package io.flutter.plugins;

import androidx.annotation.Keep;
import com.mr.flutter.plugin.filepicker.FilePickerPlugin;
import com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin;
import io.flutter.embedding.engine.a;
import io.flutter.plugins.imagepicker.ImagePickerPlugin;
import io.flutter.plugins.inapppurchase.d;
import io.flutter.plugins.localauth.e;
import io.flutter.plugins.pathprovider.j;
import j6.i;
import k7.e0;
import l6.c;
import n6.b0;
import s8.b;
@Keep
/* loaded from: classes.dex */
public final class GeneratedPluginRegistrant {
    private static final String TAG = "GeneratedPluginRegistrant";

    public static void registerWith(a aVar) {
        try {
            aVar.q().g(new b());
        } catch (Exception e10) {
            r6.b.c(TAG, "Error registering plugin awesome_notifications, me.carda.awesome_notifications.AwesomeNotificationsPlugin", e10);
        }
        try {
            aVar.q().g(new l9.a());
        } catch (Exception e11) {
            r6.b.c(TAG, "Error registering plugin awesome_notifications_core, me.carda.awesome_notifications_core.awesome_notifications_core.AwesomeNotificationsCorePlugin", e11);
        }
        try {
            aVar.q().g(new k6.a());
        } catch (Exception e12) {
            r6.b.c(TAG, "Error registering plugin cryptography_flutter, dev.dint.cryptography_flutter.CryptographyFlutterPlugin", e12);
        }
        try {
            aVar.q().g(new p9.b());
        } catch (Exception e13) {
            r6.b.c(TAG, "Error registering plugin desktop_drop, one.mixin.desktop.drop.DesktopDropPlugin", e13);
        }
        try {
            aVar.q().g(new FilePickerPlugin());
        } catch (Exception e14) {
            r6.b.c(TAG, "Error registering plugin file_picker, com.mr.flutter.plugin.filepicker.FilePickerPlugin", e14);
        }
        try {
            aVar.q().g(new InAppWebViewFlutterPlugin());
        } catch (Exception e15) {
            r6.b.c(TAG, "Error registering plugin flutter_inappwebview_android, com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin", e15);
        }
        try {
            aVar.q().g(new i6.a());
        } catch (Exception e16) {
            r6.b.c(TAG, "Error registering plugin flutter_localization, com.mastertipsy.flutter_localization.FlutterLocalizationPlugin", e16);
        }
        try {
            aVar.q().g(new j7.a());
        } catch (Exception e17) {
            r6.b.c(TAG, "Error registering plugin flutter_plugin_android_lifecycle, io.flutter.plugins.flutter_plugin_android_lifecycle.FlutterAndroidLifecyclePlugin", e17);
        }
        try {
            aVar.q().g(new i());
        } catch (Exception e18) {
            r6.b.c(TAG, "Error registering plugin flutter_tts, com.tundralabs.fluttertts.FlutterTtsPlugin", e18);
        }
        try {
            aVar.q().g(new com.baseflow.geolocator.a());
        } catch (Exception e19) {
            r6.b.c(TAG, "Error registering plugin geolocator_android, com.baseflow.geolocator.GeolocatorPlugin", e19);
        }
        try {
            aVar.q().g(new ImagePickerPlugin());
        } catch (Exception e20) {
            r6.b.c(TAG, "Error registering plugin image_picker_android, io.flutter.plugins.imagepicker.ImagePickerPlugin", e20);
        }
        try {
            aVar.q().g(new d());
        } catch (Exception e21) {
            r6.b.c(TAG, "Error registering plugin in_app_purchase_android, io.flutter.plugins.inapppurchase.InAppPurchasePlugin", e21);
        }
        try {
            aVar.q().g(new e());
        } catch (Exception e22) {
            r6.b.c(TAG, "Error registering plugin local_auth_android, io.flutter.plugins.localauth.LocalAuthPlugin", e22);
        }
        try {
            aVar.q().g(new b0());
        } catch (Exception e23) {
            r6.b.c(TAG, "Error registering plugin mobile_scanner, dev.steenbakker.mobile_scanner.MobileScannerPlugin", e23);
        }
        try {
            aVar.q().g(new c());
        } catch (Exception e24) {
            r6.b.c(TAG, "Error registering plugin package_info_plus, dev.fluttercommunity.plus.packageinfo.PackageInfoPlugin", e24);
        }
        try {
            aVar.q().g(new j());
        } catch (Exception e25) {
            r6.b.c(TAG, "Error registering plugin path_provider_android, io.flutter.plugins.pathprovider.PathProviderPlugin", e25);
        }
        try {
            aVar.q().g(new h6.c());
        } catch (Exception e26) {
            r6.b.c(TAG, "Error registering plugin receive_sharing_intent, com.kasem.receive_sharing_intent.ReceiveSharingIntentPlugin", e26);
        }
        try {
            aVar.q().g(new m6.d());
        } catch (Exception e27) {
            r6.b.c(TAG, "Error registering plugin share_plus, dev.fluttercommunity.plus.share.SharePlusPlugin", e27);
        }
        try {
            aVar.q().g(new e0());
        } catch (Exception e28) {
            r6.b.c(TAG, "Error registering plugin shared_preferences_android, io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", e28);
        }
        try {
            aVar.q().g(new q6.a());
        } catch (Exception e29) {
            r6.b.c(TAG, "Error registering plugin sqlite3_flutter_libs, eu.simonbinder.sqlite3_flutter_libs.Sqlite3FlutterLibsPlugin", e29);
        }
        try {
            aVar.q().g(new l7.j());
        } catch (Exception e30) {
            r6.b.c(TAG, "Error registering plugin url_launcher_android, io.flutter.plugins.urllauncher.UrlLauncherPlugin", e30);
        }
    }
}
