package defpackage;

import com.google.android.apps.miphone.aiai.echo.cell.room.helpers.CellDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
/* compiled from: PG */
/* renamed from: evw  reason: default package */
/* loaded from: classes.dex */
public final class evw extends agt {
    final /* synthetic */ CellDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public evw(CellDatabase_Impl cellDatabase_Impl) {
        super(8, "309a54bfbc41eb0a7c8af5018a934589", "70bbd08a2cd61048610a023649c656bf");
        this.d = cellDatabase_Impl;
    }

    @Override // defpackage.agt
    public final void c(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `echo_app_target` (`echo_app_target_id` INTEGER PRIMARY KEY AUTOINCREMENT, `package_name` TEXT NOT NULL, `class_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `app_target_type` INTEGER NOT NULL, `shortcut_metadata_id` INTEGER, `shortcut_id` TEXT, `component_name` TEXT, `short_label` TEXT)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `conversation_id_entity` (`conversation_id_entity_id` INTEGER PRIMARY KEY AUTOINCREMENT, `package_name` TEXT NOT NULL, `shortcut_id` TEXT NOT NULL, `user_id` INTEGER NOT NULL)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `shortcut_metadata` (`shortcut_metadata_id` INTEGER PRIMARY KEY AUTOINCREMENT, `shortcut_id` TEXT, `component_name` TEXT, `short_label` TEXT)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `echo_app_target_event` (`echo_app_target_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `action_type` INTEGER NOT NULL, `launch_location` TEXT NOT NULL, `trigger_time` INTEGER NOT NULL, `posture` INTEGER NOT NULL, `echo_app_target_id` INTEGER, `package_name` TEXT NOT NULL, `class_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `app_target_type` INTEGER NOT NULL, `shortcut_metadata_id` INTEGER, `shortcut_id` TEXT, `component_name` TEXT, `short_label` TEXT)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `echo_blocked_app_event` (`echo_blocked_app_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `echo_app_target_id` INTEGER, `package_name` TEXT NOT NULL, `class_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `app_target_type` INTEGER NOT NULL, `shortcut_metadata_id` INTEGER, `shortcut_id` TEXT, `component_name` TEXT, `short_label` TEXT)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `echo_notification_event` (`echo_notification_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `metrics_event_type` INTEGER NOT NULL, `importance` INTEGER NOT NULL, `reason` INTEGER NOT NULL, `conversation_shortcut_id` TEXT, `echo_app_target_id` INTEGER, `package_name` TEXT NOT NULL, `class_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `app_target_type` INTEGER NOT NULL, `shortcut_metadata_id` INTEGER, `shortcut_id` TEXT, `component_name` TEXT, `short_label` TEXT)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `echo_priority_suggestion_event` (`echo_priority_suggestion_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `notification_key` TEXT NOT NULL, `status` INTEGER NOT NULL, `conversation_id_entity_id` INTEGER, `package_name` TEXT NOT NULL, `shortcut_id` TEXT NOT NULL, `user_id` INTEGER NOT NULL)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `echo_priority_suggestion_opt_out_event` (`echo_priority_suggestion_opt_out_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `conversation_id_entity_id` INTEGER, `package_name` TEXT NOT NULL, `shortcut_id` TEXT NOT NULL, `user_id` INTEGER NOT NULL)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `echo_screenshot_event` (`echo_screenshot_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `screenshot_uri` TEXT NOT NULL, `package_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `trigger_time` INTEGER NOT NULL)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `echo_search_event` (`echo_search_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `query` TEXT NOT NULL, `action_type` INTEGER NOT NULL, `trigger_time` INTEGER NOT NULL, `result_id` TEXT NOT NULL, `result_type_name` TEXT NOT NULL, `package_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `location` TEXT NOT NULL)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `echo_sharesheet_event` (`echo_sharesheet_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `sharesheet_event_type` INTEGER NOT NULL, `trigger_time` INTEGER NOT NULL, `mime_type` TEXT, `content_uri` TEXT NOT NULL, `surfaced_direct_share_app_target_id` TEXT NOT NULL, `echo_app_target_id` INTEGER, `package_name` TEXT NOT NULL, `class_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `app_target_type` INTEGER NOT NULL, `shortcut_metadata_id` INTEGER, `shortcut_id` TEXT, `component_name` TEXT, `short_label` TEXT)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `echo_smartspace_event` (`echo_smartspace_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `target_id` TEXT NOT NULL, `event_type` INTEGER NOT NULL, `ui_surface` TEXT NOT NULL, `card_creation_timestamp` INTEGER NOT NULL, `card_expiry_timestamp` INTEGER NOT NULL, `feature_type` INTEGER NOT NULL, `package_name` TEXT NOT NULL, `class_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `trigger_time` INTEGER NOT NULL)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `pnb_aggregation_event` (`pnb_aggregation_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `query` TEXT NOT NULL, `search_counts` INTEGER NOT NULL, `week_number` INTEGER NOT NULL, `day_of_week` INTEGER NOT NULL, `docId` TEXT NOT NULL, `docType` TEXT NOT NULL, `clicks` INTEGER NOT NULL, `position_adjusted_impressions` REAL NOT NULL)");
        wp.x(bdxVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_pnb_aggregation_event_query_week_number_day_of_week_docId_docType` ON `pnb_aggregation_event` (`query`, `week_number`, `day_of_week`, `docId`, `docType`)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `fa_score_p_corpus` (`fa_score_p_corpus_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `result_type` INTEGER NOT NULL, `query_length` INTEGER NOT NULL, `probability` REAL NOT NULL)");
        wp.x(bdxVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_fa_score_p_corpus_result_type_query_length` ON `fa_score_p_corpus` (`result_type`, `query_length`)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `fa_score_p_query` (`fa_score_p_query_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `result_type` INTEGER NOT NULL, `query` TEXT NOT NULL, `probability` REAL NOT NULL)");
        wp.x(bdxVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_fa_score_p_query_result_type_query` ON `fa_score_p_query` (`result_type`, `query`)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `echo_in_app_interaction_event` (`echo_in_app_interaction_event_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `trigger_time` INTEGER NOT NULL, `package_name` TEXT NOT NULL, `conversation_title` TEXT NOT NULL, `chat_event_type` INTEGER NOT NULL, `pecan_conversation_thread_id` TEXT NOT NULL)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `zero_state_blocked_target` (`zero_state_blocked_target_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `docId` TEXT NOT NULL)");
        wp.x(bdxVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_zero_state_blocked_target_docId` ON `zero_state_blocked_target` (`docId`)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `chat_message_event` (`chat_message_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `package_name` TEXT NOT NULL, `shortcut_id` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `trigger_time` INTEGER NOT NULL, `message_type` INTEGER NOT NULL)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        wp.x(bdxVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '309a54bfbc41eb0a7c8af5018a934589')");
    }

    @Override // defpackage.agt
    public final void d(bdx bdxVar) {
        wp.x(bdxVar, "DROP TABLE IF EXISTS `echo_app_target`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `conversation_id_entity`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `shortcut_metadata`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `echo_app_target_event`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `echo_blocked_app_event`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `echo_notification_event`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `echo_priority_suggestion_event`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `echo_priority_suggestion_opt_out_event`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `echo_screenshot_event`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `echo_search_event`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `echo_sharesheet_event`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `echo_smartspace_event`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `pnb_aggregation_event`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `fa_score_p_corpus`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `fa_score_p_query`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `echo_in_app_interaction_event`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `zero_state_blocked_target`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `chat_message_event`");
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
        ogo.e(bdxVar, "connection");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("echo_app_target_id", new aiw("echo_app_target_id", "INTEGER", false, 1, null, 1));
        linkedHashMap.put("package_name", new aiw("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap.put("class_name", new aiw("class_name", "TEXT", true, 0, null, 1));
        linkedHashMap.put("user_id", new aiw("user_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("app_target_type", new aiw("app_target_type", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("shortcut_metadata_id", new aiw("shortcut_metadata_id", "INTEGER", false, 0, null, 1));
        linkedHashMap.put("shortcut_id", new aiw("shortcut_id", "TEXT", false, 0, null, 1));
        linkedHashMap.put("component_name", new aiw("component_name", "TEXT", false, 0, null, 1));
        linkedHashMap.put("short_label", new aiw("short_label", "TEXT", false, 0, null, 1));
        aiz aizVar = new aiz("echo_app_target", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        aiz w = wo.w(bdxVar, "echo_app_target");
        if (!aizVar.equals(w)) {
            return new ngw(false, a.ao(w, aizVar, "echo_app_target(com.google.android.apps.miphone.aiai.echo.cell.room.EchoAppTargetEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("conversation_id_entity_id", new aiw("conversation_id_entity_id", "INTEGER", false, 1, null, 1));
        linkedHashMap2.put("package_name", new aiw("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("shortcut_id", new aiw("shortcut_id", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("user_id", new aiw("user_id", "INTEGER", true, 0, null, 1));
        aiz aizVar2 = new aiz("conversation_id_entity", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
        aiz w2 = wo.w(bdxVar, "conversation_id_entity");
        if (!aizVar2.equals(w2)) {
            return new ngw(false, a.ao(w2, aizVar2, "conversation_id_entity(com.google.android.apps.miphone.aiai.echo.cell.room.ConversationIdEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("shortcut_metadata_id", new aiw("shortcut_metadata_id", "INTEGER", false, 1, null, 1));
        linkedHashMap3.put("shortcut_id", new aiw("shortcut_id", "TEXT", false, 0, null, 1));
        linkedHashMap3.put("component_name", new aiw("component_name", "TEXT", false, 0, null, 1));
        linkedHashMap3.put("short_label", new aiw("short_label", "TEXT", false, 0, null, 1));
        aiz aizVar3 = new aiz("shortcut_metadata", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
        aiz w3 = wo.w(bdxVar, "shortcut_metadata");
        if (!aizVar3.equals(w3)) {
            return new ngw(false, a.ao(w3, aizVar3, "shortcut_metadata(com.google.android.apps.miphone.aiai.echo.cell.room.ShortcutMetadataEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("echo_app_target_event_id", new aiw("echo_app_target_event_id", "INTEGER", false, 1, null, 1));
        linkedHashMap4.put("action_type", new aiw("action_type", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("launch_location", new aiw("launch_location", "TEXT", true, 0, null, 1));
        linkedHashMap4.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("posture", new aiw("posture", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("echo_app_target_id", new aiw("echo_app_target_id", "INTEGER", false, 0, null, 1));
        linkedHashMap4.put("package_name", new aiw("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap4.put("class_name", new aiw("class_name", "TEXT", true, 0, null, 1));
        linkedHashMap4.put("user_id", new aiw("user_id", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("app_target_type", new aiw("app_target_type", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("shortcut_metadata_id", new aiw("shortcut_metadata_id", "INTEGER", false, 0, null, 1));
        linkedHashMap4.put("shortcut_id", new aiw("shortcut_id", "TEXT", false, 0, null, 1));
        linkedHashMap4.put("component_name", new aiw("component_name", "TEXT", false, 0, null, 1));
        linkedHashMap4.put("short_label", new aiw("short_label", "TEXT", false, 0, null, 1));
        aiz aizVar4 = new aiz("echo_app_target_event", linkedHashMap4, new LinkedHashSet(), new LinkedHashSet());
        aiz w4 = wo.w(bdxVar, "echo_app_target_event");
        if (!aizVar4.equals(w4)) {
            return new ngw(false, a.ao(w4, aizVar4, "echo_app_target_event(com.google.android.apps.miphone.aiai.echo.cell.room.AppTargetEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("echo_blocked_app_event_id", new aiw("echo_blocked_app_event_id", "INTEGER", false, 1, null, 1));
        linkedHashMap5.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap5.put("echo_app_target_id", new aiw("echo_app_target_id", "INTEGER", false, 0, null, 1));
        linkedHashMap5.put("package_name", new aiw("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap5.put("class_name", new aiw("class_name", "TEXT", true, 0, null, 1));
        linkedHashMap5.put("user_id", new aiw("user_id", "INTEGER", true, 0, null, 1));
        linkedHashMap5.put("app_target_type", new aiw("app_target_type", "INTEGER", true, 0, null, 1));
        linkedHashMap5.put("shortcut_metadata_id", new aiw("shortcut_metadata_id", "INTEGER", false, 0, null, 1));
        linkedHashMap5.put("shortcut_id", new aiw("shortcut_id", "TEXT", false, 0, null, 1));
        linkedHashMap5.put("component_name", new aiw("component_name", "TEXT", false, 0, null, 1));
        linkedHashMap5.put("short_label", new aiw("short_label", "TEXT", false, 0, null, 1));
        aiz aizVar5 = new aiz("echo_blocked_app_event", linkedHashMap5, new LinkedHashSet(), new LinkedHashSet());
        aiz w5 = wo.w(bdxVar, "echo_blocked_app_event");
        if (!aizVar5.equals(w5)) {
            return new ngw(false, a.ao(w5, aizVar5, "echo_blocked_app_event(com.google.android.apps.miphone.aiai.echo.cell.room.BlockedEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("echo_notification_event_id", new aiw("echo_notification_event_id", "INTEGER", false, 1, null, 1));
        linkedHashMap6.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap6.put("metrics_event_type", new aiw("metrics_event_type", "INTEGER", true, 0, null, 1));
        linkedHashMap6.put("importance", new aiw("importance", "INTEGER", true, 0, null, 1));
        linkedHashMap6.put("reason", new aiw("reason", "INTEGER", true, 0, null, 1));
        linkedHashMap6.put("conversation_shortcut_id", new aiw("conversation_shortcut_id", "TEXT", false, 0, null, 1));
        linkedHashMap6.put("echo_app_target_id", new aiw("echo_app_target_id", "INTEGER", false, 0, null, 1));
        linkedHashMap6.put("package_name", new aiw("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap6.put("class_name", new aiw("class_name", "TEXT", true, 0, null, 1));
        linkedHashMap6.put("user_id", new aiw("user_id", "INTEGER", true, 0, null, 1));
        linkedHashMap6.put("app_target_type", new aiw("app_target_type", "INTEGER", true, 0, null, 1));
        linkedHashMap6.put("shortcut_metadata_id", new aiw("shortcut_metadata_id", "INTEGER", false, 0, null, 1));
        linkedHashMap6.put("shortcut_id", new aiw("shortcut_id", "TEXT", false, 0, null, 1));
        linkedHashMap6.put("component_name", new aiw("component_name", "TEXT", false, 0, null, 1));
        linkedHashMap6.put("short_label", new aiw("short_label", "TEXT", false, 0, null, 1));
        aiz aizVar6 = new aiz("echo_notification_event", linkedHashMap6, new LinkedHashSet(), new LinkedHashSet());
        aiz w6 = wo.w(bdxVar, "echo_notification_event");
        if (!aizVar6.equals(w6)) {
            return new ngw(false, a.ao(w6, aizVar6, "echo_notification_event(com.google.android.apps.miphone.aiai.echo.cell.room.NotificationEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("echo_priority_suggestion_event_id", new aiw("echo_priority_suggestion_event_id", "INTEGER", false, 1, null, 1));
        linkedHashMap7.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap7.put("notification_key", new aiw("notification_key", "TEXT", true, 0, null, 1));
        linkedHashMap7.put("status", new aiw("status", "INTEGER", true, 0, null, 1));
        linkedHashMap7.put("conversation_id_entity_id", new aiw("conversation_id_entity_id", "INTEGER", false, 0, null, 1));
        linkedHashMap7.put("package_name", new aiw("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap7.put("shortcut_id", new aiw("shortcut_id", "TEXT", true, 0, null, 1));
        linkedHashMap7.put("user_id", new aiw("user_id", "INTEGER", true, 0, null, 1));
        aiz aizVar7 = new aiz("echo_priority_suggestion_event", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
        aiz w7 = wo.w(bdxVar, "echo_priority_suggestion_event");
        if (!aizVar7.equals(w7)) {
            return new ngw(false, a.ao(w7, aizVar7, "echo_priority_suggestion_event(com.google.android.apps.miphone.aiai.echo.cell.room.PrioritySuggestionEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        linkedHashMap8.put("echo_priority_suggestion_opt_out_event_id", new aiw("echo_priority_suggestion_opt_out_event_id", "INTEGER", false, 1, null, 1));
        linkedHashMap8.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap8.put("conversation_id_entity_id", new aiw("conversation_id_entity_id", "INTEGER", false, 0, null, 1));
        linkedHashMap8.put("package_name", new aiw("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap8.put("shortcut_id", new aiw("shortcut_id", "TEXT", true, 0, null, 1));
        linkedHashMap8.put("user_id", new aiw("user_id", "INTEGER", true, 0, null, 1));
        aiz aizVar8 = new aiz("echo_priority_suggestion_opt_out_event", linkedHashMap8, new LinkedHashSet(), new LinkedHashSet());
        aiz w8 = wo.w(bdxVar, "echo_priority_suggestion_opt_out_event");
        if (!aizVar8.equals(w8)) {
            return new ngw(false, a.ao(w8, aizVar8, "echo_priority_suggestion_opt_out_event(com.google.android.apps.miphone.aiai.echo.cell.room.PrioritySuggestionOptOutEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap9 = new LinkedHashMap();
        linkedHashMap9.put("echo_screenshot_event_id", new aiw("echo_screenshot_event_id", "INTEGER", false, 1, null, 1));
        linkedHashMap9.put("screenshot_uri", new aiw("screenshot_uri", "TEXT", true, 0, null, 1));
        linkedHashMap9.put("package_name", new aiw("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap9.put("user_id", new aiw("user_id", "INTEGER", true, 0, null, 1));
        linkedHashMap9.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        aiz aizVar9 = new aiz("echo_screenshot_event", linkedHashMap9, new LinkedHashSet(), new LinkedHashSet());
        aiz w9 = wo.w(bdxVar, "echo_screenshot_event");
        if (!aizVar9.equals(w9)) {
            return new ngw(false, a.ao(w9, aizVar9, "echo_screenshot_event(com.google.android.apps.miphone.aiai.echo.cell.room.ScreenshotEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap10 = new LinkedHashMap();
        linkedHashMap10.put("echo_search_event_id", new aiw("echo_search_event_id", "INTEGER", false, 1, null, 1));
        linkedHashMap10.put("query", new aiw("query", "TEXT", true, 0, null, 1));
        linkedHashMap10.put("action_type", new aiw("action_type", "INTEGER", true, 0, null, 1));
        linkedHashMap10.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap10.put("result_id", new aiw("result_id", "TEXT", true, 0, null, 1));
        linkedHashMap10.put("result_type_name", new aiw("result_type_name", "TEXT", true, 0, null, 1));
        linkedHashMap10.put("package_name", new aiw("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap10.put("user_id", new aiw("user_id", "INTEGER", true, 0, null, 1));
        linkedHashMap10.put("location", new aiw("location", "TEXT", true, 0, null, 1));
        aiz aizVar10 = new aiz("echo_search_event", linkedHashMap10, new LinkedHashSet(), new LinkedHashSet());
        aiz w10 = wo.w(bdxVar, "echo_search_event");
        if (!aizVar10.equals(w10)) {
            return new ngw(false, a.ao(w10, aizVar10, "echo_search_event(com.google.android.apps.miphone.aiai.echo.cell.room.SearchEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap11 = new LinkedHashMap();
        linkedHashMap11.put("echo_sharesheet_event_id", new aiw("echo_sharesheet_event_id", "INTEGER", false, 1, null, 1));
        linkedHashMap11.put("sharesheet_event_type", new aiw("sharesheet_event_type", "INTEGER", true, 0, null, 1));
        linkedHashMap11.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap11.put("mime_type", new aiw("mime_type", "TEXT", false, 0, null, 1));
        linkedHashMap11.put("content_uri", new aiw("content_uri", "TEXT", true, 0, null, 1));
        linkedHashMap11.put("surfaced_direct_share_app_target_id", new aiw("surfaced_direct_share_app_target_id", "TEXT", true, 0, null, 1));
        linkedHashMap11.put("echo_app_target_id", new aiw("echo_app_target_id", "INTEGER", false, 0, null, 1));
        linkedHashMap11.put("package_name", new aiw("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap11.put("class_name", new aiw("class_name", "TEXT", true, 0, null, 1));
        linkedHashMap11.put("user_id", new aiw("user_id", "INTEGER", true, 0, null, 1));
        linkedHashMap11.put("app_target_type", new aiw("app_target_type", "INTEGER", true, 0, null, 1));
        linkedHashMap11.put("shortcut_metadata_id", new aiw("shortcut_metadata_id", "INTEGER", false, 0, null, 1));
        linkedHashMap11.put("shortcut_id", new aiw("shortcut_id", "TEXT", false, 0, null, 1));
        linkedHashMap11.put("component_name", new aiw("component_name", "TEXT", false, 0, null, 1));
        linkedHashMap11.put("short_label", new aiw("short_label", "TEXT", false, 0, null, 1));
        aiz aizVar11 = new aiz("echo_sharesheet_event", linkedHashMap11, new LinkedHashSet(), new LinkedHashSet());
        aiz w11 = wo.w(bdxVar, "echo_sharesheet_event");
        if (!aizVar11.equals(w11)) {
            return new ngw(false, a.ao(w11, aizVar11, "echo_sharesheet_event(com.google.android.apps.miphone.aiai.echo.cell.room.SharesheetEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap12 = new LinkedHashMap();
        linkedHashMap12.put("echo_smartspace_event_id", new aiw("echo_smartspace_event_id", "INTEGER", false, 1, null, 1));
        linkedHashMap12.put("target_id", new aiw("target_id", "TEXT", true, 0, null, 1));
        linkedHashMap12.put("event_type", new aiw("event_type", "INTEGER", true, 0, null, 1));
        linkedHashMap12.put("ui_surface", new aiw("ui_surface", "TEXT", true, 0, null, 1));
        linkedHashMap12.put("card_creation_timestamp", new aiw("card_creation_timestamp", "INTEGER", true, 0, null, 1));
        linkedHashMap12.put("card_expiry_timestamp", new aiw("card_expiry_timestamp", "INTEGER", true, 0, null, 1));
        linkedHashMap12.put("feature_type", new aiw("feature_type", "INTEGER", true, 0, null, 1));
        linkedHashMap12.put("package_name", new aiw("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap12.put("class_name", new aiw("class_name", "TEXT", true, 0, null, 1));
        linkedHashMap12.put("user_id", new aiw("user_id", "INTEGER", true, 0, null, 1));
        linkedHashMap12.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        aiz aizVar12 = new aiz("echo_smartspace_event", linkedHashMap12, new LinkedHashSet(), new LinkedHashSet());
        aiz w12 = wo.w(bdxVar, "echo_smartspace_event");
        if (!aizVar12.equals(w12)) {
            return new ngw(false, a.ao(w12, aizVar12, "echo_smartspace_event(com.google.android.apps.miphone.aiai.echo.cell.room.SmartspaceEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap13 = new LinkedHashMap();
        linkedHashMap13.put("pnb_aggregation_event_id", new aiw("pnb_aggregation_event_id", "INTEGER", false, 1, null, 1));
        linkedHashMap13.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap13.put("query", new aiw("query", "TEXT", true, 0, null, 1));
        linkedHashMap13.put("search_counts", new aiw("search_counts", "INTEGER", true, 0, null, 1));
        linkedHashMap13.put("week_number", new aiw("week_number", "INTEGER", true, 0, null, 1));
        linkedHashMap13.put("day_of_week", new aiw("day_of_week", "INTEGER", true, 0, null, 1));
        linkedHashMap13.put("docId", new aiw("docId", "TEXT", true, 0, null, 1));
        linkedHashMap13.put("docType", new aiw("docType", "TEXT", true, 0, null, 1));
        linkedHashMap13.put("clicks", new aiw("clicks", "INTEGER", true, 0, null, 1));
        linkedHashMap13.put("position_adjusted_impressions", new aiw("position_adjusted_impressions", "REAL", true, 0, null, 1));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new aiy("index_pnb_aggregation_event_query_week_number_day_of_week_docId_docType", true, obr.P("query", "week_number", "day_of_week", "docId", "docType"), obr.P("ASC", "ASC", "ASC", "ASC", "ASC")));
        aiz aizVar13 = new aiz("pnb_aggregation_event", linkedHashMap13, linkedHashSet, linkedHashSet2);
        aiz w13 = wo.w(bdxVar, "pnb_aggregation_event");
        if (!aizVar13.equals(w13)) {
            return new ngw(false, a.ao(w13, aizVar13, "pnb_aggregation_event(com.google.android.apps.miphone.aiai.echo.cell.room.PnbAggregationEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap14 = new LinkedHashMap();
        linkedHashMap14.put("fa_score_p_corpus_id", new aiw("fa_score_p_corpus_id", "INTEGER", false, 1, null, 1));
        linkedHashMap14.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap14.put("result_type", new aiw("result_type", "INTEGER", true, 0, null, 1));
        linkedHashMap14.put("query_length", new aiw("query_length", "INTEGER", true, 0, null, 1));
        linkedHashMap14.put("probability", new aiw("probability", "REAL", true, 0, null, 1));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new aiy("index_fa_score_p_corpus_result_type_query_length", true, obr.P("result_type", "query_length"), obr.P("ASC", "ASC")));
        aiz aizVar14 = new aiz("fa_score_p_corpus", linkedHashMap14, linkedHashSet3, linkedHashSet4);
        aiz w14 = wo.w(bdxVar, "fa_score_p_corpus");
        if (!aizVar14.equals(w14)) {
            return new ngw(false, a.ao(w14, aizVar14, "fa_score_p_corpus(com.google.android.apps.miphone.aiai.echo.cell.room.FaScorePCorpusEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap15 = new LinkedHashMap();
        linkedHashMap15.put("fa_score_p_query_id", new aiw("fa_score_p_query_id", "INTEGER", false, 1, null, 1));
        linkedHashMap15.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap15.put("result_type", new aiw("result_type", "INTEGER", true, 0, null, 1));
        linkedHashMap15.put("query", new aiw("query", "TEXT", true, 0, null, 1));
        linkedHashMap15.put("probability", new aiw("probability", "REAL", true, 0, null, 1));
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        linkedHashSet6.add(new aiy("index_fa_score_p_query_result_type_query", true, obr.P("result_type", "query"), obr.P("ASC", "ASC")));
        aiz aizVar15 = new aiz("fa_score_p_query", linkedHashMap15, linkedHashSet5, linkedHashSet6);
        aiz w15 = wo.w(bdxVar, "fa_score_p_query");
        if (!aizVar15.equals(w15)) {
            return new ngw(false, a.ao(w15, aizVar15, "fa_score_p_query(com.google.android.apps.miphone.aiai.echo.cell.room.FaScorePQueryEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap16 = new LinkedHashMap();
        linkedHashMap16.put("echo_in_app_interaction_event_id", new aiw("echo_in_app_interaction_event_id", "INTEGER", true, 1, null, 1));
        linkedHashMap16.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap16.put("package_name", new aiw("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap16.put("conversation_title", new aiw("conversation_title", "TEXT", true, 0, null, 1));
        linkedHashMap16.put("chat_event_type", new aiw("chat_event_type", "INTEGER", true, 0, null, 1));
        linkedHashMap16.put("pecan_conversation_thread_id", new aiw("pecan_conversation_thread_id", "TEXT", true, 0, null, 1));
        aiz aizVar16 = new aiz("echo_in_app_interaction_event", linkedHashMap16, new LinkedHashSet(), new LinkedHashSet());
        aiz w16 = wo.w(bdxVar, "echo_in_app_interaction_event");
        if (!aizVar16.equals(w16)) {
            return new ngw(false, a.ao(w16, aizVar16, "echo_in_app_interaction_event(com.google.android.apps.miphone.aiai.echo.cell.room.InAppInteractionEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap17 = new LinkedHashMap();
        linkedHashMap17.put("zero_state_blocked_target_id", new aiw("zero_state_blocked_target_id", "INTEGER", false, 1, null, 1));
        linkedHashMap17.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap17.put("docId", new aiw("docId", "TEXT", true, 0, null, 1));
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        linkedHashSet8.add(new aiy("index_zero_state_blocked_target_docId", true, obr.N("docId"), obr.N("ASC")));
        aiz aizVar17 = new aiz("zero_state_blocked_target", linkedHashMap17, linkedHashSet7, linkedHashSet8);
        aiz w17 = wo.w(bdxVar, "zero_state_blocked_target");
        if (!aizVar17.equals(w17)) {
            return new ngw(false, a.ao(w17, aizVar17, "zero_state_blocked_target(com.google.android.apps.miphone.aiai.echo.cell.room.SearchZeroStateBlockedTargetEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap18 = new LinkedHashMap();
        linkedHashMap18.put("chat_message_event_id", new aiw("chat_message_event_id", "INTEGER", false, 1, null, 1));
        linkedHashMap18.put("package_name", new aiw("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap18.put("shortcut_id", new aiw("shortcut_id", "TEXT", true, 0, null, 1));
        linkedHashMap18.put("user_id", new aiw("user_id", "INTEGER", true, 0, null, 1));
        linkedHashMap18.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap18.put("message_type", new aiw("message_type", "INTEGER", true, 0, null, 1));
        aiz aizVar18 = new aiz("chat_message_event", linkedHashMap18, new LinkedHashSet(), new LinkedHashSet());
        aiz w18 = wo.w(bdxVar, "chat_message_event");
        return !aizVar18.equals(w18) ? new ngw(false, a.ao(w18, aizVar18, "chat_message_event(com.google.android.apps.miphone.aiai.echo.cell.room.ChatMessageEntity).\n Expected:\n", "\n Found:\n")) : new ngw(true, (String) null);
    }

    @Override // defpackage.agt
    public final void a() {
    }

    @Override // defpackage.agt
    public final void b() {
    }
}
