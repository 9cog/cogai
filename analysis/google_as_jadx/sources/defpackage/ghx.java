package defpackage;

import com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.PixelSearchDatabase_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
/* compiled from: PG */
/* renamed from: ghx  reason: default package */
/* loaded from: classes.dex */
public final class ghx extends agt {
    final /* synthetic */ PixelSearchDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ghx(PixelSearchDatabase_Impl pixelSearchDatabase_Impl) {
        super(44, "b81c8d91fdeb0af85675f01aa90b9ce3", "82b38fc8417d316d06b04df214a1c118");
        this.d = pixelSearchDatabase_Impl;
    }

    @Override // defpackage.agt
    public final void c(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `screenshot` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uri` TEXT, `ocr_text` TEXT, `ica_labels` TEXT, `app_name` TEXT, `thumbnail` BLOB)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `appaction` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `pkg_name` TEXT, `title` TEXT, `key_words` TEXT, `deep_link` TEXT, `app_name` TEXT, `popularity_score` REAL NOT NULL)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `app_info` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT, `package_name` TEXT, `user_id` INTEGER NOT NULL, `class_name` TEXT, `categories` TEXT, `keywords` TEXT, `title_breakpoint_info` TEXT, `keywords_breakpoint_info` TEXT, `categories_breakpoint_info` TEXT, `title_tokens` TEXT, `category_tokens` TEXT, `keyword_tokens` TEXT, `foreground_usage_score` REAL NOT NULL)");
        wp.x(bdxVar, "CREATE INDEX IF NOT EXISTS `index_app_info_title_keywords_categories` ON `app_info` (`title`, `keywords`, `categories`)");
        wp.x(bdxVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_app_info_user_id_package_name_class_name_title` ON `app_info` (`user_id`, `package_name`, `class_name`, `title`)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `device_content` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `created_at` INTEGER NOT NULL, `modified_at` INTEGER NOT NULL, `uri` TEXT, `title` TEXT, `subtitles` TEXT, `type` TEXT, `artist` TEXT, `album` TEXT, `metadata` TEXT, `display_text` TEXT, `app_based_indexed_terms` TEXT, `entity_based_indexed_terms` TEXT)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `entity_info` (`mid` TEXT NOT NULL, `entity_title` TEXT, `type` TEXT, PRIMARY KEY(`mid`))");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `chrome_tab` (`url` TEXT NOT NULL, `tab_text` TEXT, `created_timestamp` INTEGER NOT NULL, `title` TEXT, `hostname` TEXT, PRIMARY KEY(`url`))");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `navigationalsite` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `site_url` TEXT, `site_domain` TEXT)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `settings` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `data_key` TEXT, `title` TEXT, `normalized_title` TEXT, `package_name` TEXT, `intent_uri` TEXT, `slice_uri` TEXT, `breadcrumbs` TEXT, `click_score` REAL NOT NULL, `settings_home_click_ratio` REAL NOT NULL, `indexing_terms` TEXT, `is_active` INTEGER NOT NULL, `is_bc_feature` INTEGER NOT NULL, `is_onboarding_feature` INTEGER NOT NULL)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `pixel_tip` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tip_label` TEXT, `intent_uri` TEXT, `title` TEXT, `description` TEXT, `body` TEXT, `indexed_terms` TEXT, `impression_score` REAL NOT NULL, `is_active` INTEGER NOT NULL)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `play_app` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT, `package_name` TEXT, `avg_rating` REAL, `installs` INTEGER, `developer_name` TEXT, `encoded_image` BLOB, `mdp_queries` TEXT, `mdp_impressions` TEXT)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `appterm` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `pkg_name` TEXT, `class_name` TEXT, `categories` TEXT, `key_words` TEXT)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `pack_indexing_status` (`pack_name` TEXT NOT NULL, `status` TEXT, `created_timestamp` INTEGER NOT NULL, `version` TEXT, PRIMARY KEY(`pack_name`))");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `q2d` (`query` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `week_nbr` INTEGER NOT NULL, `day_of_week` INTEGER NOT NULL, `query_feature` BLOB, `doc_features` BLOB, PRIMARY KEY(`query`, `user_id`, `week_nbr`, `day_of_week`))");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `media` (`uri` TEXT NOT NULL, `thumbnail` BLOB, `type` TEXT, PRIMARY KEY(`uri`))");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        wp.x(bdxVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b81c8d91fdeb0af85675f01aa90b9ce3')");
    }

    @Override // defpackage.agt
    public final void d(bdx bdxVar) {
        wp.x(bdxVar, "DROP TABLE IF EXISTS `screenshot`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `appaction`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `app_info`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `device_content`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `entity_info`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `chrome_tab`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `navigationalsite`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `settings`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `pixel_tip`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `play_app`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `appterm`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `pack_indexing_status`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `q2d`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `media`");
    }

    @Override // defpackage.agt
    public final void e(bdx bdxVar) {
        this.d.y(bdxVar);
    }

    @Override // defpackage.agt
    public final void f(bdx bdxVar) {
        wl.A(bdxVar);
    }

    @Override // defpackage.agt
    public final ngw g(bdx bdxVar) {
        HashMap hashMap = new HashMap(6);
        hashMap.put("id", new aiw("id", "INTEGER", true, 1, null, 1));
        hashMap.put("uri", new aiw("uri", "TEXT", false, 0, null, 1));
        hashMap.put("ocr_text", new aiw("ocr_text", "TEXT", false, 0, null, 1));
        hashMap.put("ica_labels", new aiw("ica_labels", "TEXT", false, 0, null, 1));
        hashMap.put("app_name", new aiw("app_name", "TEXT", false, 0, null, 1));
        hashMap.put("thumbnail", new aiw("thumbnail", "BLOB", false, 0, null, 1));
        aiz aizVar = new aiz("screenshot", hashMap, new HashSet(0), new HashSet(0));
        aiz w = wo.w(bdxVar, "screenshot");
        if (!wo.m(aizVar, w)) {
            return new ngw(false, bfn.b(w, aizVar, "screenshot(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.Screenshot).\n Expected:\n"));
        }
        HashMap hashMap2 = new HashMap(7);
        hashMap2.put("id", new aiw("id", "INTEGER", true, 1, null, 1));
        hashMap2.put("pkg_name", new aiw("pkg_name", "TEXT", false, 0, null, 1));
        hashMap2.put("title", new aiw("title", "TEXT", false, 0, null, 1));
        hashMap2.put("key_words", new aiw("key_words", "TEXT", false, 0, null, 1));
        hashMap2.put("deep_link", new aiw("deep_link", "TEXT", false, 0, null, 1));
        hashMap2.put("app_name", new aiw("app_name", "TEXT", false, 0, null, 1));
        hashMap2.put("popularity_score", new aiw("popularity_score", "REAL", true, 0, null, 1));
        aiz aizVar2 = new aiz("appaction", hashMap2, new HashSet(0), new HashSet(0));
        aiz w2 = wo.w(bdxVar, "appaction");
        if (!wo.m(aizVar2, w2)) {
            return new ngw(false, bfn.b(w2, aizVar2, "appaction(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.AppAction).\n Expected:\n"));
        }
        HashMap hashMap3 = new HashMap(14);
        hashMap3.put("id", new aiw("id", "INTEGER", true, 1, null, 1));
        hashMap3.put("title", new aiw("title", "TEXT", false, 0, null, 1));
        hashMap3.put("package_name", new aiw("package_name", "TEXT", false, 0, null, 1));
        hashMap3.put("user_id", new aiw("user_id", "INTEGER", true, 0, null, 1));
        hashMap3.put("class_name", new aiw("class_name", "TEXT", false, 0, null, 1));
        hashMap3.put("categories", new aiw("categories", "TEXT", false, 0, null, 1));
        hashMap3.put("keywords", new aiw("keywords", "TEXT", false, 0, null, 1));
        hashMap3.put("title_breakpoint_info", new aiw("title_breakpoint_info", "TEXT", false, 0, null, 1));
        hashMap3.put("keywords_breakpoint_info", new aiw("keywords_breakpoint_info", "TEXT", false, 0, null, 1));
        hashMap3.put("categories_breakpoint_info", new aiw("categories_breakpoint_info", "TEXT", false, 0, null, 1));
        hashMap3.put("title_tokens", new aiw("title_tokens", "TEXT", false, 0, null, 1));
        hashMap3.put("category_tokens", new aiw("category_tokens", "TEXT", false, 0, null, 1));
        hashMap3.put("keyword_tokens", new aiw("keyword_tokens", "TEXT", false, 0, null, 1));
        hashMap3.put("foreground_usage_score", new aiw("foreground_usage_score", "REAL", true, 0, null, 1));
        HashSet hashSet = new HashSet(0);
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new aiy("index_app_info_title_keywords_categories", false, Arrays.asList("title", "keywords", "categories"), Arrays.asList("ASC", "ASC", "ASC")));
        hashSet2.add(new aiy("index_app_info_user_id_package_name_class_name_title", true, Arrays.asList("user_id", "package_name", "class_name", "title"), Arrays.asList("ASC", "ASC", "ASC", "ASC")));
        aiz aizVar3 = new aiz("app_info", hashMap3, hashSet, hashSet2);
        aiz w3 = wo.w(bdxVar, "app_info");
        if (!wo.m(aizVar3, w3)) {
            return new ngw(false, bfn.b(w3, aizVar3, "app_info(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.AppInfo).\n Expected:\n"));
        }
        HashMap hashMap4 = new HashMap(13);
        hashMap4.put("id", new aiw("id", "INTEGER", true, 1, null, 1));
        hashMap4.put("created_at", new aiw("created_at", "INTEGER", true, 0, null, 1));
        hashMap4.put("modified_at", new aiw("modified_at", "INTEGER", true, 0, null, 1));
        hashMap4.put("uri", new aiw("uri", "TEXT", false, 0, null, 1));
        hashMap4.put("title", new aiw("title", "TEXT", false, 0, null, 1));
        hashMap4.put("subtitles", new aiw("subtitles", "TEXT", false, 0, null, 1));
        hashMap4.put("type", new aiw("type", "TEXT", false, 0, null, 1));
        hashMap4.put("artist", new aiw("artist", "TEXT", false, 0, null, 1));
        hashMap4.put("album", new aiw("album", "TEXT", false, 0, null, 1));
        hashMap4.put("metadata", new aiw("metadata", "TEXT", false, 0, null, 1));
        hashMap4.put("display_text", new aiw("display_text", "TEXT", false, 0, null, 1));
        hashMap4.put("app_based_indexed_terms", new aiw("app_based_indexed_terms", "TEXT", false, 0, null, 1));
        hashMap4.put("entity_based_indexed_terms", new aiw("entity_based_indexed_terms", "TEXT", false, 0, null, 1));
        aiz aizVar4 = new aiz("device_content", hashMap4, new HashSet(0), new HashSet(0));
        aiz w4 = wo.w(bdxVar, "device_content");
        if (!wo.m(aizVar4, w4)) {
            return new ngw(false, bfn.b(w4, aizVar4, "device_content(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.DeviceContent).\n Expected:\n"));
        }
        HashMap hashMap5 = new HashMap(3);
        hashMap5.put("mid", new aiw("mid", "TEXT", true, 1, null, 1));
        hashMap5.put("entity_title", new aiw("entity_title", "TEXT", false, 0, null, 1));
        hashMap5.put("type", new aiw("type", "TEXT", false, 0, null, 1));
        aiz aizVar5 = new aiz("entity_info", hashMap5, new HashSet(0), new HashSet(0));
        aiz w5 = wo.w(bdxVar, "entity_info");
        if (!wo.m(aizVar5, w5)) {
            return new ngw(false, bfn.b(w5, aizVar5, "entity_info(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.EntityInfo).\n Expected:\n"));
        }
        HashMap hashMap6 = new HashMap(5);
        hashMap6.put("url", new aiw("url", "TEXT", true, 1, null, 1));
        hashMap6.put("tab_text", new aiw("tab_text", "TEXT", false, 0, null, 1));
        hashMap6.put("created_timestamp", new aiw("created_timestamp", "INTEGER", true, 0, null, 1));
        hashMap6.put("title", new aiw("title", "TEXT", false, 0, null, 1));
        hashMap6.put("hostname", new aiw("hostname", "TEXT", false, 0, null, 1));
        aiz aizVar6 = new aiz("chrome_tab", hashMap6, new HashSet(0), new HashSet(0));
        aiz w6 = wo.w(bdxVar, "chrome_tab");
        if (!wo.m(aizVar6, w6)) {
            return new ngw(false, bfn.b(w6, aizVar6, "chrome_tab(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.ChromeTab).\n Expected:\n"));
        }
        HashMap hashMap7 = new HashMap(3);
        hashMap7.put("id", new aiw("id", "INTEGER", true, 1, null, 1));
        hashMap7.put("site_url", new aiw("site_url", "TEXT", false, 0, null, 1));
        hashMap7.put("site_domain", new aiw("site_domain", "TEXT", false, 0, null, 1));
        aiz aizVar7 = new aiz("navigationalsite", hashMap7, new HashSet(0), new HashSet(0));
        aiz w7 = wo.w(bdxVar, "navigationalsite");
        if (!wo.m(aizVar7, w7)) {
            return new ngw(false, bfn.b(w7, aizVar7, "navigationalsite(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.NavigationalSite).\n Expected:\n"));
        }
        HashMap hashMap8 = new HashMap(14);
        hashMap8.put("id", new aiw("id", "INTEGER", true, 1, null, 1));
        hashMap8.put("data_key", new aiw("data_key", "TEXT", false, 0, null, 1));
        hashMap8.put("title", new aiw("title", "TEXT", false, 0, null, 1));
        hashMap8.put("normalized_title", new aiw("normalized_title", "TEXT", false, 0, null, 1));
        hashMap8.put("package_name", new aiw("package_name", "TEXT", false, 0, null, 1));
        hashMap8.put("intent_uri", new aiw("intent_uri", "TEXT", false, 0, null, 1));
        hashMap8.put("slice_uri", new aiw("slice_uri", "TEXT", false, 0, null, 1));
        hashMap8.put("breadcrumbs", new aiw("breadcrumbs", "TEXT", false, 0, null, 1));
        hashMap8.put("click_score", new aiw("click_score", "REAL", true, 0, null, 1));
        hashMap8.put("settings_home_click_ratio", new aiw("settings_home_click_ratio", "REAL", true, 0, null, 1));
        hashMap8.put("indexing_terms", new aiw("indexing_terms", "TEXT", false, 0, null, 1));
        hashMap8.put("is_active", new aiw("is_active", "INTEGER", true, 0, null, 1));
        hashMap8.put("is_bc_feature", new aiw("is_bc_feature", "INTEGER", true, 0, null, 1));
        hashMap8.put("is_onboarding_feature", new aiw("is_onboarding_feature", "INTEGER", true, 0, null, 1));
        aiz aizVar8 = new aiz("settings", hashMap8, new HashSet(0), new HashSet(0));
        aiz w8 = wo.w(bdxVar, "settings");
        if (!wo.m(aizVar8, w8)) {
            return new ngw(false, bfn.b(w8, aizVar8, "settings(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.Settings).\n Expected:\n"));
        }
        HashMap hashMap9 = new HashMap(9);
        hashMap9.put("id", new aiw("id", "INTEGER", true, 1, null, 1));
        hashMap9.put("tip_label", new aiw("tip_label", "TEXT", false, 0, null, 1));
        hashMap9.put("intent_uri", new aiw("intent_uri", "TEXT", false, 0, null, 1));
        hashMap9.put("title", new aiw("title", "TEXT", false, 0, null, 1));
        hashMap9.put("description", new aiw("description", "TEXT", false, 0, null, 1));
        hashMap9.put("body", new aiw("body", "TEXT", false, 0, null, 1));
        hashMap9.put("indexed_terms", new aiw("indexed_terms", "TEXT", false, 0, null, 1));
        hashMap9.put("impression_score", new aiw("impression_score", "REAL", true, 0, null, 1));
        hashMap9.put("is_active", new aiw("is_active", "INTEGER", true, 0, null, 1));
        aiz aizVar9 = new aiz("pixel_tip", hashMap9, new HashSet(0), new HashSet(0));
        aiz w9 = wo.w(bdxVar, "pixel_tip");
        if (!wo.m(aizVar9, w9)) {
            return new ngw(false, bfn.b(w9, aizVar9, "pixel_tip(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.PixelTip).\n Expected:\n"));
        }
        HashMap hashMap10 = new HashMap(9);
        hashMap10.put("id", new aiw("id", "INTEGER", true, 1, null, 1));
        hashMap10.put("title", new aiw("title", "TEXT", false, 0, null, 1));
        hashMap10.put("package_name", new aiw("package_name", "TEXT", false, 0, null, 1));
        hashMap10.put("avg_rating", new aiw("avg_rating", "REAL", false, 0, null, 1));
        hashMap10.put("installs", new aiw("installs", "INTEGER", false, 0, null, 1));
        hashMap10.put("developer_name", new aiw("developer_name", "TEXT", false, 0, null, 1));
        hashMap10.put("encoded_image", new aiw("encoded_image", "BLOB", false, 0, null, 1));
        hashMap10.put("mdp_queries", new aiw("mdp_queries", "TEXT", false, 0, null, 1));
        hashMap10.put("mdp_impressions", new aiw("mdp_impressions", "TEXT", false, 0, null, 1));
        aiz aizVar10 = new aiz("play_app", hashMap10, new HashSet(0), new HashSet(0));
        aiz w10 = wo.w(bdxVar, "play_app");
        if (!wo.m(aizVar10, w10)) {
            return new ngw(false, bfn.b(w10, aizVar10, "play_app(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.PlayApp).\n Expected:\n"));
        }
        HashMap hashMap11 = new HashMap(5);
        hashMap11.put("id", new aiw("id", "INTEGER", true, 1, null, 1));
        hashMap11.put("pkg_name", new aiw("pkg_name", "TEXT", false, 0, null, 1));
        hashMap11.put("class_name", new aiw("class_name", "TEXT", false, 0, null, 1));
        hashMap11.put("categories", new aiw("categories", "TEXT", false, 0, null, 1));
        hashMap11.put("key_words", new aiw("key_words", "TEXT", false, 0, null, 1));
        aiz aizVar11 = new aiz("appterm", hashMap11, new HashSet(0), new HashSet(0));
        aiz w11 = wo.w(bdxVar, "appterm");
        if (!wo.m(aizVar11, w11)) {
            return new ngw(false, bfn.b(w11, aizVar11, "appterm(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.AppTerm).\n Expected:\n"));
        }
        HashMap hashMap12 = new HashMap(4);
        hashMap12.put("pack_name", new aiw("pack_name", "TEXT", true, 1, null, 1));
        hashMap12.put("status", new aiw("status", "TEXT", false, 0, null, 1));
        hashMap12.put("created_timestamp", new aiw("created_timestamp", "INTEGER", true, 0, null, 1));
        hashMap12.put("version", new aiw("version", "TEXT", false, 0, null, 1));
        aiz aizVar12 = new aiz("pack_indexing_status", hashMap12, new HashSet(0), new HashSet(0));
        aiz w12 = wo.w(bdxVar, "pack_indexing_status");
        if (!wo.m(aizVar12, w12)) {
            return new ngw(false, bfn.b(w12, aizVar12, "pack_indexing_status(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.PackIndexingStatus).\n Expected:\n"));
        }
        HashMap hashMap13 = new HashMap(6);
        hashMap13.put("query", new aiw("query", "TEXT", true, 1, null, 1));
        hashMap13.put("user_id", new aiw("user_id", "INTEGER", true, 2, null, 1));
        hashMap13.put("week_nbr", new aiw("week_nbr", "INTEGER", true, 3, null, 1));
        hashMap13.put("day_of_week", new aiw("day_of_week", "INTEGER", true, 4, null, 1));
        hashMap13.put("query_feature", new aiw("query_feature", "BLOB", false, 0, null, 1));
        hashMap13.put("doc_features", new aiw("doc_features", "BLOB", false, 0, null, 1));
        aiz aizVar13 = new aiz("q2d", hashMap13, new HashSet(0), new HashSet(0));
        aiz w13 = wo.w(bdxVar, "q2d");
        if (!wo.m(aizVar13, w13)) {
            return new ngw(false, bfn.b(w13, aizVar13, "q2d(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.QueryDocInfo).\n Expected:\n"));
        }
        HashMap hashMap14 = new HashMap(3);
        hashMap14.put("uri", new aiw("uri", "TEXT", true, 1, null, 1));
        hashMap14.put("thumbnail", new aiw("thumbnail", "BLOB", false, 0, null, 1));
        hashMap14.put("type", new aiw("type", "TEXT", false, 0, null, 1));
        aiz aizVar14 = new aiz("media", hashMap14, new HashSet(0), new HashSet(0));
        aiz w14 = wo.w(bdxVar, "media");
        return !wo.m(aizVar14, w14) ? new ngw(false, bfn.b(w14, aizVar14, "media(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.Media).\n Expected:\n")) : new ngw(true, (String) null);
    }

    @Override // defpackage.agt
    public final void a() {
    }

    @Override // defpackage.agt
    public final void b() {
    }
}
