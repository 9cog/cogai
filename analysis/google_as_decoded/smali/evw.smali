.class public final Levw;
.super Lagt;
.source "PG"


# instance fields
.field final synthetic d:Lcom/google/android/apps/miphone/aiai/echo/cell/room/helpers/CellDatabase_Impl;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/echo/cell/room/helpers/CellDatabase_Impl;)V
    .locals 2

    .line 1
    iput-object p1, p0, Levw;->d:Lcom/google/android/apps/miphone/aiai/echo/cell/room/helpers/CellDatabase_Impl;

    .line 2
    .line 3
    const-string p1, "309a54bfbc41eb0a7c8af5018a934589"

    .line 4
    .line 5
    const-string v0, "70bbd08a2cd61048610a023649c656bf"

    .line 6
    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    invoke-direct {p0, v1, p1, v0}, Lagt;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final c(Lbdx;)V
    .locals 0

    .line 1
    const-string p0, "CREATE TABLE IF NOT EXISTS `echo_app_target` (`echo_app_target_id` INTEGER PRIMARY KEY AUTOINCREMENT, `package_name` TEXT NOT NULL, `class_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `app_target_type` INTEGER NOT NULL, `shortcut_metadata_id` INTEGER, `shortcut_id` TEXT, `component_name` TEXT, `short_label` TEXT)"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE TABLE IF NOT EXISTS `conversation_id_entity` (`conversation_id_entity_id` INTEGER PRIMARY KEY AUTOINCREMENT, `package_name` TEXT NOT NULL, `shortcut_id` TEXT NOT NULL, `user_id` INTEGER NOT NULL)"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "CREATE TABLE IF NOT EXISTS `shortcut_metadata` (`shortcut_metadata_id` INTEGER PRIMARY KEY AUTOINCREMENT, `shortcut_id` TEXT, `component_name` TEXT, `short_label` TEXT)"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "CREATE TABLE IF NOT EXISTS `echo_app_target_event` (`echo_app_target_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `action_type` INTEGER NOT NULL, `launch_location` TEXT NOT NULL, `trigger_time` INTEGER NOT NULL, `posture` INTEGER NOT NULL, `echo_app_target_id` INTEGER, `package_name` TEXT NOT NULL, `class_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `app_target_type` INTEGER NOT NULL, `shortcut_metadata_id` INTEGER, `shortcut_id` TEXT, `component_name` TEXT, `short_label` TEXT)"

    .line 17
    .line 18
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "CREATE TABLE IF NOT EXISTS `echo_blocked_app_event` (`echo_blocked_app_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `echo_app_target_id` INTEGER, `package_name` TEXT NOT NULL, `class_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `app_target_type` INTEGER NOT NULL, `shortcut_metadata_id` INTEGER, `shortcut_id` TEXT, `component_name` TEXT, `short_label` TEXT)"

    .line 22
    .line 23
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "CREATE TABLE IF NOT EXISTS `echo_notification_event` (`echo_notification_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `metrics_event_type` INTEGER NOT NULL, `importance` INTEGER NOT NULL, `reason` INTEGER NOT NULL, `conversation_shortcut_id` TEXT, `echo_app_target_id` INTEGER, `package_name` TEXT NOT NULL, `class_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `app_target_type` INTEGER NOT NULL, `shortcut_metadata_id` INTEGER, `shortcut_id` TEXT, `component_name` TEXT, `short_label` TEXT)"

    .line 27
    .line 28
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "CREATE TABLE IF NOT EXISTS `echo_priority_suggestion_event` (`echo_priority_suggestion_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `notification_key` TEXT NOT NULL, `status` INTEGER NOT NULL, `conversation_id_entity_id` INTEGER, `package_name` TEXT NOT NULL, `shortcut_id` TEXT NOT NULL, `user_id` INTEGER NOT NULL)"

    .line 32
    .line 33
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string p0, "CREATE TABLE IF NOT EXISTS `echo_priority_suggestion_opt_out_event` (`echo_priority_suggestion_opt_out_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `conversation_id_entity_id` INTEGER, `package_name` TEXT NOT NULL, `shortcut_id` TEXT NOT NULL, `user_id` INTEGER NOT NULL)"

    .line 37
    .line 38
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string p0, "CREATE TABLE IF NOT EXISTS `echo_screenshot_event` (`echo_screenshot_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `screenshot_uri` TEXT NOT NULL, `package_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `trigger_time` INTEGER NOT NULL)"

    .line 42
    .line 43
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string p0, "CREATE TABLE IF NOT EXISTS `echo_search_event` (`echo_search_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `query` TEXT NOT NULL, `action_type` INTEGER NOT NULL, `trigger_time` INTEGER NOT NULL, `result_id` TEXT NOT NULL, `result_type_name` TEXT NOT NULL, `package_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `location` TEXT NOT NULL)"

    .line 47
    .line 48
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string p0, "CREATE TABLE IF NOT EXISTS `echo_sharesheet_event` (`echo_sharesheet_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `sharesheet_event_type` INTEGER NOT NULL, `trigger_time` INTEGER NOT NULL, `mime_type` TEXT, `content_uri` TEXT NOT NULL, `surfaced_direct_share_app_target_id` TEXT NOT NULL, `echo_app_target_id` INTEGER, `package_name` TEXT NOT NULL, `class_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `app_target_type` INTEGER NOT NULL, `shortcut_metadata_id` INTEGER, `shortcut_id` TEXT, `component_name` TEXT, `short_label` TEXT)"

    .line 52
    .line 53
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const-string p0, "CREATE TABLE IF NOT EXISTS `echo_smartspace_event` (`echo_smartspace_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `target_id` TEXT NOT NULL, `event_type` INTEGER NOT NULL, `ui_surface` TEXT NOT NULL, `card_creation_timestamp` INTEGER NOT NULL, `card_expiry_timestamp` INTEGER NOT NULL, `feature_type` INTEGER NOT NULL, `package_name` TEXT NOT NULL, `class_name` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `trigger_time` INTEGER NOT NULL)"

    .line 57
    .line 58
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const-string p0, "CREATE TABLE IF NOT EXISTS `pnb_aggregation_event` (`pnb_aggregation_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `query` TEXT NOT NULL, `search_counts` INTEGER NOT NULL, `week_number` INTEGER NOT NULL, `day_of_week` INTEGER NOT NULL, `docId` TEXT NOT NULL, `docType` TEXT NOT NULL, `clicks` INTEGER NOT NULL, `position_adjusted_impressions` REAL NOT NULL)"

    .line 62
    .line 63
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string p0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_pnb_aggregation_event_query_week_number_day_of_week_docId_docType` ON `pnb_aggregation_event` (`query`, `week_number`, `day_of_week`, `docId`, `docType`)"

    .line 67
    .line 68
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string p0, "CREATE TABLE IF NOT EXISTS `fa_score_p_corpus` (`fa_score_p_corpus_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `result_type` INTEGER NOT NULL, `query_length` INTEGER NOT NULL, `probability` REAL NOT NULL)"

    .line 72
    .line 73
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const-string p0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_fa_score_p_corpus_result_type_query_length` ON `fa_score_p_corpus` (`result_type`, `query_length`)"

    .line 77
    .line 78
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string p0, "CREATE TABLE IF NOT EXISTS `fa_score_p_query` (`fa_score_p_query_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `result_type` INTEGER NOT NULL, `query` TEXT NOT NULL, `probability` REAL NOT NULL)"

    .line 82
    .line 83
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string p0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_fa_score_p_query_result_type_query` ON `fa_score_p_query` (`result_type`, `query`)"

    .line 87
    .line 88
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const-string p0, "CREATE TABLE IF NOT EXISTS `echo_in_app_interaction_event` (`echo_in_app_interaction_event_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `trigger_time` INTEGER NOT NULL, `package_name` TEXT NOT NULL, `conversation_title` TEXT NOT NULL, `chat_event_type` INTEGER NOT NULL, `pecan_conversation_thread_id` TEXT NOT NULL)"

    .line 92
    .line 93
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    const-string p0, "CREATE TABLE IF NOT EXISTS `zero_state_blocked_target` (`zero_state_blocked_target_id` INTEGER PRIMARY KEY AUTOINCREMENT, `trigger_time` INTEGER NOT NULL, `docId` TEXT NOT NULL)"

    .line 97
    .line 98
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const-string p0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_zero_state_blocked_target_docId` ON `zero_state_blocked_target` (`docId`)"

    .line 102
    .line 103
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const-string p0, "CREATE TABLE IF NOT EXISTS `chat_message_event` (`chat_message_event_id` INTEGER PRIMARY KEY AUTOINCREMENT, `package_name` TEXT NOT NULL, `shortcut_id` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `trigger_time` INTEGER NOT NULL, `message_type` INTEGER NOT NULL)"

    .line 107
    .line 108
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    const-string p0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    .line 112
    .line 113
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    const-string p0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'309a54bfbc41eb0a7c8af5018a934589\')"

    .line 117
    .line 118
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    return-void
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final d(Lbdx;)V
    .locals 0

    .line 1
    const-string p0, "DROP TABLE IF EXISTS `echo_app_target`"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "DROP TABLE IF EXISTS `conversation_id_entity`"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "DROP TABLE IF EXISTS `shortcut_metadata`"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "DROP TABLE IF EXISTS `echo_app_target_event`"

    .line 17
    .line 18
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "DROP TABLE IF EXISTS `echo_blocked_app_event`"

    .line 22
    .line 23
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "DROP TABLE IF EXISTS `echo_notification_event`"

    .line 27
    .line 28
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "DROP TABLE IF EXISTS `echo_priority_suggestion_event`"

    .line 32
    .line 33
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string p0, "DROP TABLE IF EXISTS `echo_priority_suggestion_opt_out_event`"

    .line 37
    .line 38
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string p0, "DROP TABLE IF EXISTS `echo_screenshot_event`"

    .line 42
    .line 43
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string p0, "DROP TABLE IF EXISTS `echo_search_event`"

    .line 47
    .line 48
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string p0, "DROP TABLE IF EXISTS `echo_sharesheet_event`"

    .line 52
    .line 53
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const-string p0, "DROP TABLE IF EXISTS `echo_smartspace_event`"

    .line 57
    .line 58
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const-string p0, "DROP TABLE IF EXISTS `pnb_aggregation_event`"

    .line 62
    .line 63
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string p0, "DROP TABLE IF EXISTS `fa_score_p_corpus`"

    .line 67
    .line 68
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string p0, "DROP TABLE IF EXISTS `fa_score_p_query`"

    .line 72
    .line 73
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const-string p0, "DROP TABLE IF EXISTS `echo_in_app_interaction_event`"

    .line 77
    .line 78
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string p0, "DROP TABLE IF EXISTS `zero_state_blocked_target`"

    .line 82
    .line 83
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string p0, "DROP TABLE IF EXISTS `chat_message_event`"

    .line 87
    .line 88
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    return-void
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final e(Lbdx;)V
    .locals 0

    .line 1
    iget-object p0, p0, Levw;->d:Lcom/google/android/apps/miphone/aiai/echo/cell/room/helpers/CellDatabase_Impl;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lagp;->y(Lbdx;)V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final f(Lbdx;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lwl;->A(Lbdx;)V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final g(Lbdx;)Lngw;
    .locals 33

    move-object/from16 v0, p1

    const-string v1, "connection"

    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v9, Laiw;

    const/4 v7, 0x0

    const/4 v8, 0x1

    .line 2
    const-string v3, "echo_app_target_id"

    const-string v4, "INTEGER"

    const/4 v5, 0x0

    const/4 v6, 0x1

    move-object v2, v9

    invoke-direct/range {v2 .. v8}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v2, "echo_app_target_id"

    invoke-interface {v1, v2, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/4 v15, 0x0

    const/16 v16, 0x1

    .line 3
    const-string v11, "package_name"

    const-string v12, "TEXT"

    const/4 v13, 0x1

    const/4 v14, 0x0

    move-object v10, v3

    invoke-direct/range {v10 .. v16}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v4, "package_name"

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/4 v10, 0x0

    const/4 v11, 0x1

    .line 4
    const-string v6, "class_name"

    const-string v7, "TEXT"

    const/4 v9, 0x0

    move-object v5, v3

    invoke-direct/range {v5 .. v11}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v5, "class_name"

    invoke-interface {v1, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/4 v11, 0x0

    const/4 v12, 0x1

    .line 5
    const-string v7, "user_id"

    const-string v8, "INTEGER"

    const/4 v9, 0x1

    const/4 v10, 0x0

    move-object v6, v3

    invoke-direct/range {v6 .. v12}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "user_id"

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/4 v12, 0x0

    .line 6
    const-string v8, "app_target_type"

    const-string v9, "INTEGER"

    const/4 v10, 0x1

    const/4 v11, 0x0

    move-object v7, v3

    invoke-direct/range {v7 .. v13}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "app_target_type"

    invoke-interface {v1, v7, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/4 v13, 0x0

    const/4 v14, 0x1

    .line 7
    const-string v9, "shortcut_metadata_id"

    const-string v10, "INTEGER"

    const/4 v12, 0x0

    move-object v8, v3

    invoke-direct/range {v8 .. v14}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "shortcut_metadata_id"

    invoke-interface {v1, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/4 v14, 0x0

    const/4 v15, 0x1

    .line 8
    const-string v10, "shortcut_id"

    const-string v11, "TEXT"

    const/4 v13, 0x0

    move-object v9, v3

    invoke-direct/range {v9 .. v15}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v9, "shortcut_id"

    invoke-interface {v1, v9, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/4 v15, 0x0

    .line 9
    const-string v11, "component_name"

    const-string v12, "TEXT"

    const/4 v14, 0x0

    move-object v10, v3

    invoke-direct/range {v10 .. v16}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v10, "component_name"

    invoke-interface {v1, v10, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v16, 0x0

    const/16 v17, 0x1

    .line 10
    const-string v12, "short_label"

    const-string v13, "TEXT"

    const/4 v15, 0x0

    move-object v11, v3

    invoke-direct/range {v11 .. v17}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "short_label"

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/LinkedHashSet;

    .line 11
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v12, Ljava/util/LinkedHashSet;

    .line 12
    invoke-direct {v12}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v13, Laiz;

    .line 13
    const-string v14, "echo_app_target"

    invoke-direct {v13, v14, v1, v3, v12}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 14
    invoke-static {v0, v14}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 15
    invoke-virtual {v13, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v3

    const/4 v12, 0x0

    const-string v14, "\n Found:\n"

    if-nez v3, :cond_0

    new-instance v0, Lngw;

    .line 16
    const-string v2, "echo_app_target(com.google.android.apps.miphone.aiai.echo.cell.room.EchoAppTargetEntity).\n Expected:\n"

    invoke-static {v1, v13, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v12, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_0
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 17
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v3, Laiw;

    const/16 v20, 0x0

    const/16 v21, 0x1

    .line 18
    const-string v16, "conversation_id_entity_id"

    const-string v17, "INTEGER"

    const/16 v18, 0x0

    const/16 v19, 0x1

    move-object v15, v3

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 19
    const-string v13, "conversation_id_entity_id"

    invoke-interface {v1, v13, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 20
    const-string v16, "package_name"

    const-string v17, "TEXT"

    const/16 v18, 0x1

    const/16 v19, 0x0

    move-object v15, v3

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v27, 0x0

    const/16 v28, 0x1

    .line 21
    const-string v23, "shortcut_id"

    const-string v24, "TEXT"

    const/16 v25, 0x1

    const/16 v26, 0x0

    move-object/from16 v22, v3

    invoke-direct/range {v22 .. v28}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v9, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 22
    const-string v16, "user_id"

    const-string v17, "INTEGER"

    move-object v15, v3

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/LinkedHashSet;

    .line 23
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v15, Ljava/util/LinkedHashSet;

    .line 24
    invoke-direct {v15}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v12, Laiz;

    move-object/from16 v16, v13

    .line 25
    const-string v13, "conversation_id_entity"

    invoke-direct {v12, v13, v1, v3, v15}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 26
    invoke-static {v0, v13}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 27
    invoke-virtual {v12, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    new-instance v0, Lngw;

    .line 28
    const-string v2, "conversation_id_entity(com.google.android.apps.miphone.aiai.echo.cell.room.ConversationIdEntity).\n Expected:\n"

    invoke-static {v1, v12, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_1
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 29
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v3, Laiw;

    const/16 v22, 0x0

    const/16 v23, 0x1

    .line 30
    const-string v18, "shortcut_metadata_id"

    const-string v19, "INTEGER"

    const/16 v20, 0x0

    const/16 v21, 0x1

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 31
    invoke-interface {v1, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v29, 0x0

    const/16 v30, 0x1

    .line 32
    const-string v25, "shortcut_id"

    const-string v26, "TEXT"

    const/16 v27, 0x0

    const/16 v28, 0x0

    move-object/from16 v24, v3

    invoke-direct/range {v24 .. v30}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v9, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 33
    const-string v18, "component_name"

    const-string v19, "TEXT"

    const/16 v21, 0x0

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v10, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 34
    const-string v25, "short_label"

    const-string v26, "TEXT"

    move-object/from16 v24, v3

    invoke-direct/range {v24 .. v30}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/LinkedHashSet;

    .line 35
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v12, Ljava/util/LinkedHashSet;

    .line 36
    invoke-direct {v12}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v13, Laiz;

    .line 37
    const-string v15, "shortcut_metadata"

    invoke-direct {v13, v15, v1, v3, v12}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 38
    invoke-static {v0, v15}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 39
    invoke-virtual {v13, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    new-instance v0, Lngw;

    .line 40
    const-string v2, "shortcut_metadata(com.google.android.apps.miphone.aiai.echo.cell.room.ShortcutMetadataEntity).\n Expected:\n"

    invoke-static {v1, v13, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_2
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 41
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v3, Laiw;

    const/16 v22, 0x0

    const/16 v23, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x1

    .line 42
    const-string v18, "echo_app_target_event_id"

    const-string v19, "INTEGER"

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v12, "echo_app_target_event_id"

    .line 43
    invoke-interface {v1, v12, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v20, 0x1

    const/16 v21, 0x0

    .line 44
    const-string v18, "action_type"

    const-string v19, "INTEGER"

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v12, "action_type"

    invoke-interface {v1, v12, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 45
    const-string v18, "launch_location"

    const-string v19, "TEXT"

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v13, "launch_location"

    invoke-interface {v1, v13, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 46
    const-string v18, "trigger_time"

    const-string v19, "INTEGER"

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v13, "trigger_time"

    invoke-interface {v1, v13, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 47
    const-string v18, "posture"

    const-string v19, "INTEGER"

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v15, "posture"

    invoke-interface {v1, v15, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v20, 0x0

    .line 48
    const-string v18, "echo_app_target_id"

    const-string v19, "INTEGER"

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v29, 0x0

    const/16 v30, 0x1

    const/16 v27, 0x1

    const/16 v28, 0x0

    .line 49
    const-string v25, "package_name"

    const-string v26, "TEXT"

    move-object/from16 v24, v3

    invoke-direct/range {v24 .. v30}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v20, 0x1

    .line 50
    const-string v18, "class_name"

    const-string v19, "TEXT"

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 51
    const-string v25, "user_id"

    const-string v26, "INTEGER"

    move-object/from16 v24, v3

    invoke-direct/range {v24 .. v30}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 52
    const-string v18, "app_target_type"

    const-string v19, "INTEGER"

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v7, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v27, 0x0

    .line 53
    const-string v25, "shortcut_metadata_id"

    const-string v26, "INTEGER"

    move-object/from16 v24, v3

    invoke-direct/range {v24 .. v30}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 54
    invoke-interface {v1, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v20, 0x0

    .line 55
    const-string v18, "shortcut_id"

    const-string v19, "TEXT"

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v9, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 56
    const-string v25, "component_name"

    const-string v26, "TEXT"

    move-object/from16 v24, v3

    invoke-direct/range {v24 .. v30}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v10, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 57
    const-string v18, "short_label"

    const-string v19, "TEXT"

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/LinkedHashSet;

    .line 58
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v15, Ljava/util/LinkedHashSet;

    .line 59
    invoke-direct {v15}, Ljava/util/LinkedHashSet;-><init>()V

    move-object/from16 v17, v12

    new-instance v12, Laiz;

    move-object/from16 v18, v11

    const-string v11, "echo_app_target_event"

    .line 60
    invoke-direct {v12, v11, v1, v3, v15}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "echo_app_target_event"

    .line 61
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 62
    invoke-virtual {v12, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    new-instance v0, Lngw;

    .line 63
    const-string v2, "echo_app_target_event(com.google.android.apps.miphone.aiai.echo.cell.room.AppTargetEntity).\n Expected:\n"

    invoke-static {v1, v12, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_3
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 64
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v3, Laiw;

    const/16 v24, 0x0

    const/16 v25, 0x1

    .line 65
    const-string v20, "echo_blocked_app_event_id"

    const-string v21, "INTEGER"

    const/16 v22, 0x0

    const/16 v23, 0x1

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "echo_blocked_app_event_id"

    .line 66
    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 67
    const-string v20, "trigger_time"

    const-string v21, "INTEGER"

    const/16 v22, 0x1

    const/16 v23, 0x0

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v31, 0x0

    const/16 v32, 0x1

    .line 68
    const-string v27, "echo_app_target_id"

    const-string v28, "INTEGER"

    const/16 v29, 0x0

    const/16 v30, 0x0

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 69
    const-string v20, "package_name"

    const-string v21, "TEXT"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 70
    const-string v27, "class_name"

    const-string v28, "TEXT"

    const/16 v29, 0x1

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 71
    const-string v20, "user_id"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 72
    const-string v27, "app_target_type"

    const-string v28, "INTEGER"

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v7, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 73
    const-string v20, "shortcut_metadata_id"

    const-string v21, "INTEGER"

    const/16 v22, 0x0

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 74
    invoke-interface {v1, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 75
    const-string v27, "shortcut_id"

    const-string v28, "TEXT"

    const/16 v29, 0x0

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v9, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 76
    const-string v20, "component_name"

    const-string v21, "TEXT"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v10, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 77
    const-string v27, "short_label"

    const-string v28, "TEXT"

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    move-object/from16 v11, v18

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/LinkedHashSet;

    .line 78
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v12, Ljava/util/LinkedHashSet;

    .line 79
    invoke-direct {v12}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v15, Laiz;

    const-string v11, "echo_blocked_app_event"

    .line 80
    invoke-direct {v15, v11, v1, v3, v12}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "echo_blocked_app_event"

    .line 81
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 82
    invoke-virtual {v15, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    new-instance v0, Lngw;

    .line 83
    const-string v2, "echo_blocked_app_event(com.google.android.apps.miphone.aiai.echo.cell.room.BlockedEntity).\n Expected:\n"

    invoke-static {v1, v15, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_4
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 84
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v3, Laiw;

    const/16 v24, 0x0

    const/16 v25, 0x1

    const/16 v22, 0x0

    const/16 v23, 0x1

    .line 85
    const-string v20, "echo_notification_event_id"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "echo_notification_event_id"

    .line 86
    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v22, 0x1

    const/16 v23, 0x0

    .line 87
    const-string v20, "trigger_time"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v31, 0x0

    const/16 v32, 0x1

    const/16 v29, 0x1

    const/16 v30, 0x0

    .line 88
    const-string v27, "metrics_event_type"

    const-string v28, "INTEGER"

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "metrics_event_type"

    .line 89
    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 90
    const-string v20, "importance"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "importance"

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 91
    const-string v20, "reason"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "reason"

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v22, 0x0

    .line 92
    const-string v20, "conversation_shortcut_id"

    const-string v21, "TEXT"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "conversation_shortcut_id"

    .line 93
    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 94
    const-string v20, "echo_app_target_id"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 95
    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 96
    const-string v27, "package_name"

    const-string v28, "TEXT"

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v22, 0x1

    .line 97
    const-string v20, "class_name"

    const-string v21, "TEXT"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 98
    const-string v27, "user_id"

    const-string v28, "INTEGER"

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 99
    const-string v20, "app_target_type"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v7, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v29, 0x0

    .line 100
    const-string v27, "shortcut_metadata_id"

    const-string v28, "INTEGER"

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 101
    invoke-interface {v1, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v22, 0x0

    .line 102
    const-string v20, "shortcut_id"

    const-string v21, "TEXT"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v9, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 103
    const-string v27, "component_name"

    const-string v28, "TEXT"

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v10, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 104
    const-string v20, "short_label"

    const-string v21, "TEXT"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    move-object/from16 v11, v18

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/LinkedHashSet;

    .line 105
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v12, Ljava/util/LinkedHashSet;

    .line 106
    invoke-direct {v12}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v15, Laiz;

    const-string v11, "echo_notification_event"

    .line 107
    invoke-direct {v15, v11, v1, v3, v12}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "echo_notification_event"

    .line 108
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 109
    invoke-virtual {v15, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    new-instance v0, Lngw;

    .line 110
    const-string v2, "echo_notification_event(com.google.android.apps.miphone.aiai.echo.cell.room.NotificationEntity).\n Expected:\n"

    invoke-static {v1, v15, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_5
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 111
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v3, Laiw;

    const/16 v24, 0x0

    const/16 v25, 0x1

    .line 112
    const-string v20, "echo_priority_suggestion_event_id"

    const-string v21, "INTEGER"

    const/16 v22, 0x0

    const/16 v23, 0x1

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "echo_priority_suggestion_event_id"

    .line 113
    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 114
    const-string v20, "trigger_time"

    const-string v21, "INTEGER"

    const/16 v22, 0x1

    const/16 v23, 0x0

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v31, 0x0

    const/16 v32, 0x1

    .line 115
    const-string v27, "notification_key"

    const-string v28, "TEXT"

    const/16 v29, 0x1

    const/16 v30, 0x0

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "notification_key"

    .line 116
    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 117
    const-string v20, "status"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "status"

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 118
    const-string v20, "conversation_id_entity_id"

    const-string v21, "INTEGER"

    const/16 v22, 0x0

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    move-object/from16 v11, v16

    .line 119
    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 120
    const-string v20, "package_name"

    const-string v21, "TEXT"

    const/16 v22, 0x1

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 121
    const-string v27, "shortcut_id"

    const-string v28, "TEXT"

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v9, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 122
    const-string v20, "user_id"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/LinkedHashSet;

    .line 123
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v12, Ljava/util/LinkedHashSet;

    .line 124
    invoke-direct {v12}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v15, Laiz;

    move-object/from16 v16, v10

    const-string v10, "echo_priority_suggestion_event"

    .line 125
    invoke-direct {v15, v10, v1, v3, v12}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "echo_priority_suggestion_event"

    .line 126
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 127
    invoke-virtual {v15, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    new-instance v0, Lngw;

    .line 128
    const-string v2, "echo_priority_suggestion_event(com.google.android.apps.miphone.aiai.echo.cell.room.PrioritySuggestionEntity).\n Expected:\n"

    invoke-static {v1, v15, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_6
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 129
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v3, Laiw;

    const/16 v24, 0x0

    const/16 v25, 0x1

    .line 130
    const-string v20, "echo_priority_suggestion_opt_out_event_id"

    const-string v21, "INTEGER"

    const/16 v22, 0x0

    const/16 v23, 0x1

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v10, "echo_priority_suggestion_opt_out_event_id"

    .line 131
    invoke-interface {v1, v10, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 132
    const-string v20, "trigger_time"

    const-string v21, "INTEGER"

    const/16 v22, 0x1

    const/16 v23, 0x0

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 133
    invoke-interface {v1, v13, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v31, 0x0

    const/16 v32, 0x1

    .line 134
    const-string v27, "conversation_id_entity_id"

    const-string v28, "INTEGER"

    const/16 v29, 0x0

    const/16 v30, 0x0

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 135
    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 136
    const-string v20, "package_name"

    const-string v21, "TEXT"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 137
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 138
    const-string v27, "shortcut_id"

    const-string v28, "TEXT"

    const/16 v29, 0x1

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v9, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 139
    const-string v20, "user_id"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/LinkedHashSet;

    .line 140
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v10, Ljava/util/LinkedHashSet;

    .line 141
    invoke-direct {v10}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v11, Laiz;

    const-string v12, "echo_priority_suggestion_opt_out_event"

    .line 142
    invoke-direct {v11, v12, v1, v3, v10}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "echo_priority_suggestion_opt_out_event"

    .line 143
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 144
    invoke-virtual {v11, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    new-instance v0, Lngw;

    .line 145
    const-string v2, "echo_priority_suggestion_opt_out_event(com.google.android.apps.miphone.aiai.echo.cell.room.PrioritySuggestionOptOutEntity).\n Expected:\n"

    invoke-static {v1, v11, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_7
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 146
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v3, Laiw;

    const/16 v24, 0x0

    const/16 v25, 0x1

    .line 147
    const-string v20, "echo_screenshot_event_id"

    const-string v21, "INTEGER"

    const/16 v22, 0x0

    const/16 v23, 0x1

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v10, "echo_screenshot_event_id"

    .line 148
    invoke-interface {v1, v10, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 149
    const-string v20, "screenshot_uri"

    const-string v21, "TEXT"

    const/16 v22, 0x1

    const/16 v23, 0x0

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v10, "screenshot_uri"

    invoke-interface {v1, v10, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 150
    const-string v20, "package_name"

    const-string v21, "TEXT"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v31, 0x0

    const/16 v32, 0x1

    .line 151
    const-string v27, "user_id"

    const-string v28, "INTEGER"

    const/16 v29, 0x1

    const/16 v30, 0x0

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 152
    const-string v20, "trigger_time"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/LinkedHashSet;

    .line 153
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v10, Ljava/util/LinkedHashSet;

    .line 154
    invoke-direct {v10}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v11, Laiz;

    const-string v12, "echo_screenshot_event"

    .line 155
    invoke-direct {v11, v12, v1, v3, v10}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "echo_screenshot_event"

    .line 156
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 157
    invoke-virtual {v11, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    new-instance v0, Lngw;

    .line 158
    const-string v2, "echo_screenshot_event(com.google.android.apps.miphone.aiai.echo.cell.room.ScreenshotEntity).\n Expected:\n"

    invoke-static {v1, v11, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_8
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 159
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v3, Laiw;

    const/16 v24, 0x0

    const/16 v25, 0x1

    .line 160
    const-string v20, "echo_search_event_id"

    const-string v21, "INTEGER"

    const/16 v22, 0x0

    const/16 v23, 0x1

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v10, "echo_search_event_id"

    invoke-interface {v1, v10, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 161
    const-string v20, "query"

    const-string v21, "TEXT"

    const/16 v22, 0x1

    const/16 v23, 0x0

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v10, "query"

    invoke-interface {v1, v10, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 162
    const-string v20, "action_type"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    move-object/from16 v11, v17

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 163
    const-string v20, "trigger_time"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v31, 0x0

    const/16 v32, 0x1

    .line 164
    const-string v27, "result_id"

    const-string v28, "TEXT"

    const/16 v29, 0x1

    const/16 v30, 0x0

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "result_id"

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 165
    const-string v20, "result_type_name"

    const-string v21, "TEXT"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "result_type_name"

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 166
    const-string v20, "package_name"

    const-string v21, "TEXT"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 167
    const-string v27, "user_id"

    const-string v28, "INTEGER"

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 168
    const-string v20, "location"

    const-string v21, "TEXT"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "location"

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/LinkedHashSet;

    .line 169
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v11, Ljava/util/LinkedHashSet;

    .line 170
    invoke-direct {v11}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v12, Laiz;

    const-string v15, "echo_search_event"

    .line 171
    invoke-direct {v12, v15, v1, v3, v11}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "echo_search_event"

    .line 172
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 173
    invoke-virtual {v12, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    new-instance v0, Lngw;

    .line 174
    const-string v2, "echo_search_event(com.google.android.apps.miphone.aiai.echo.cell.room.SearchEntity).\n Expected:\n"

    invoke-static {v1, v12, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_9
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 175
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v3, Laiw;

    const/16 v24, 0x0

    const/16 v25, 0x1

    const/16 v22, 0x0

    const/16 v23, 0x1

    .line 176
    const-string v20, "echo_sharesheet_event_id"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "echo_sharesheet_event_id"

    .line 177
    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v22, 0x1

    const/16 v23, 0x0

    .line 178
    const-string v20, "sharesheet_event_type"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "sharesheet_event_type"

    .line 179
    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 180
    const-string v20, "trigger_time"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v31, 0x0

    const/16 v32, 0x1

    const/16 v29, 0x0

    const/16 v30, 0x0

    .line 181
    const-string v27, "mime_type"

    const-string v28, "TEXT"

    move-object/from16 v26, v3

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "mime_type"

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 182
    const-string v20, "content_uri"

    const-string v21, "TEXT"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "content_uri"

    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 183
    const-string v20, "surfaced_direct_share_app_target_id"

    const-string v21, "TEXT"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "surfaced_direct_share_app_target_id"

    .line 184
    invoke-interface {v1, v11, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v22, 0x0

    .line 185
    const-string v20, "echo_app_target_id"

    const-string v21, "INTEGER"

    move-object/from16 v19, v3

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v29, 0x1

    .line 186
    const-string v27, "package_name"

    const-string v28, "TEXT"

    move-object/from16 v26, v2

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v22, 0x1

    .line 187
    const-string v20, "class_name"

    const-string v21, "TEXT"

    move-object/from16 v19, v2

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 188
    const-string v27, "user_id"

    const-string v28, "INTEGER"

    move-object/from16 v26, v2

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v6, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 189
    const-string v20, "app_target_type"

    const-string v21, "INTEGER"

    move-object/from16 v19, v2

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v29, 0x0

    .line 190
    const-string v27, "shortcut_metadata_id"

    const-string v28, "INTEGER"

    move-object/from16 v26, v2

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 191
    invoke-interface {v1, v8, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v22, 0x0

    .line 192
    const-string v20, "shortcut_id"

    const-string v21, "TEXT"

    move-object/from16 v19, v2

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v9, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 193
    const-string v27, "component_name"

    const-string v28, "TEXT"

    move-object/from16 v26, v2

    invoke-direct/range {v26 .. v32}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    move-object/from16 v3, v16

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 194
    const-string v20, "short_label"

    const-string v21, "TEXT"

    move-object/from16 v19, v2

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    move-object/from16 v3, v18

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/LinkedHashSet;

    .line 195
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v3, Ljava/util/LinkedHashSet;

    .line 196
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v7, Laiz;

    const-string v8, "echo_sharesheet_event"

    .line 197
    invoke-direct {v7, v8, v1, v2, v3}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "echo_sharesheet_event"

    .line 198
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 199
    invoke-virtual {v7, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a

    new-instance v0, Lngw;

    .line 200
    const-string v2, "echo_sharesheet_event(com.google.android.apps.miphone.aiai.echo.cell.room.SharesheetEntity).\n Expected:\n"

    invoke-static {v1, v7, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_a
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 201
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v2, Laiw;

    const/16 v20, 0x0

    const/16 v21, 0x1

    .line 202
    const-string v16, "echo_smartspace_event_id"

    const-string v17, "INTEGER"

    const/16 v18, 0x0

    const/16 v19, 0x1

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "echo_smartspace_event_id"

    .line 203
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 204
    const-string v16, "target_id"

    const-string v17, "TEXT"

    const/16 v18, 0x1

    const/16 v19, 0x0

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "target_id"

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 205
    const-string v16, "event_type"

    const-string v17, "INTEGER"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "event_type"

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 206
    const-string v16, "ui_surface"

    const-string v17, "TEXT"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "ui_surface"

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 207
    const-string v16, "card_creation_timestamp"

    const-string v17, "INTEGER"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "card_creation_timestamp"

    .line 208
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 209
    const-string v16, "card_expiry_timestamp"

    const-string v17, "INTEGER"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "card_expiry_timestamp"

    .line 210
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 211
    const-string v16, "feature_type"

    const-string v17, "INTEGER"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "feature_type"

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 212
    const-string v16, "package_name"

    const-string v17, "TEXT"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v27, 0x0

    const/16 v28, 0x1

    .line 213
    const-string v23, "class_name"

    const-string v24, "TEXT"

    const/16 v25, 0x1

    const/16 v26, 0x0

    move-object/from16 v22, v2

    invoke-direct/range {v22 .. v28}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 214
    const-string v16, "user_id"

    const-string v17, "INTEGER"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v6, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 215
    const-string v23, "trigger_time"

    const-string v24, "INTEGER"

    move-object/from16 v22, v2

    invoke-direct/range {v22 .. v28}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/LinkedHashSet;

    .line 216
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v3, Ljava/util/LinkedHashSet;

    .line 217
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v5, Laiz;

    const-string v7, "echo_smartspace_event"

    .line 218
    invoke-direct {v5, v7, v1, v2, v3}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "echo_smartspace_event"

    .line 219
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 220
    invoke-virtual {v5, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_b

    new-instance v0, Lngw;

    .line 221
    const-string v2, "echo_smartspace_event(com.google.android.apps.miphone.aiai.echo.cell.room.SmartspaceEntity).\n Expected:\n"

    invoke-static {v1, v5, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_b
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 222
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v2, Laiw;

    const/16 v20, 0x0

    const/16 v21, 0x1

    .line 223
    const-string v16, "pnb_aggregation_event_id"

    const-string v17, "INTEGER"

    const/16 v18, 0x0

    const/16 v19, 0x1

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "pnb_aggregation_event_id"

    .line 224
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 225
    const-string v16, "trigger_time"

    const-string v17, "INTEGER"

    const/16 v18, 0x1

    const/16 v19, 0x0

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v27, 0x0

    const/16 v28, 0x1

    .line 226
    const-string v23, "query"

    const-string v24, "TEXT"

    const/16 v25, 0x1

    const/16 v26, 0x0

    move-object/from16 v22, v2

    invoke-direct/range {v22 .. v28}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v10, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 227
    const-string v16, "search_counts"

    const-string v17, "INTEGER"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "search_counts"

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 228
    const-string v16, "week_number"

    const-string v17, "INTEGER"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "week_number"

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 229
    const-string v16, "day_of_week"

    const-string v17, "INTEGER"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "day_of_week"

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 230
    const-string v16, "docId"

    const-string v17, "TEXT"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "docId"

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 231
    const-string v16, "docType"

    const-string v17, "TEXT"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v5, "docType"

    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 232
    const-string v16, "clicks"

    const-string v17, "INTEGER"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v5, "clicks"

    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 233
    const-string v16, "position_adjusted_impressions"

    const-string v17, "REAL"

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v5, "position_adjusted_impressions"

    .line 234
    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/LinkedHashSet;

    .line 235
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v5, Ljava/util/LinkedHashSet;

    .line 236
    invoke-direct {v5}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v7, Laiy;

    const-string v8, "day_of_week"

    const-string v11, "docType"

    const-string v12, "week_number"

    filled-new-array {v10, v12, v8, v3, v11}, [Ljava/lang/String;

    move-result-object v8

    .line 237
    invoke-static {v8}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    const-string v11, "ASC"

    filled-new-array {v11, v11, v11, v11, v11}, [Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    const-string v15, "index_pnb_aggregation_event_query_week_number_day_of_week_docId_docType"

    move-object/from16 v16, v6

    const/4 v6, 0x1

    .line 238
    invoke-direct {v7, v15, v6, v8, v12}, Laiy;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    invoke-interface {v5, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    new-instance v7, Laiz;

    const-string v8, "pnb_aggregation_event"

    .line 239
    invoke-direct {v7, v8, v1, v2, v5}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "pnb_aggregation_event"

    .line 240
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 241
    invoke-virtual {v7, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_c

    new-instance v0, Lngw;

    .line 242
    const-string v2, "pnb_aggregation_event(com.google.android.apps.miphone.aiai.echo.cell.room.PnbAggregationEntity).\n Expected:\n"

    invoke-static {v1, v7, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_c
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 243
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v2, Laiw;

    const/16 v22, 0x0

    const/16 v23, 0x1

    .line 244
    const-string v18, "fa_score_p_corpus_id"

    const-string v19, "INTEGER"

    const/16 v20, 0x0

    const/16 v21, 0x1

    move-object/from16 v17, v2

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v5, "fa_score_p_corpus_id"

    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 245
    const-string v18, "trigger_time"

    const-string v19, "INTEGER"

    const/16 v20, 0x1

    const/16 v21, 0x0

    move-object/from16 v17, v2

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v29, 0x0

    const/16 v30, 0x1

    .line 246
    const-string v25, "result_type"

    const-string v26, "INTEGER"

    const/16 v27, 0x1

    const/16 v28, 0x0

    move-object/from16 v24, v2

    invoke-direct/range {v24 .. v30}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v5, "result_type"

    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 247
    const-string v18, "query_length"

    const-string v19, "INTEGER"

    move-object/from16 v17, v2

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "query_length"

    invoke-interface {v1, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 248
    const-string v18, "probability"

    const-string v19, "REAL"

    move-object/from16 v17, v2

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "probability"

    invoke-interface {v1, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/LinkedHashSet;

    .line 249
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v7, Ljava/util/LinkedHashSet;

    .line 250
    invoke-direct {v7}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v8, Laiy;

    const-string v12, "query_length"

    filled-new-array {v5, v12}, [Ljava/lang/String;

    move-result-object v12

    .line 251
    invoke-static {v12}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    filled-new-array {v11, v11}, [Ljava/lang/String;

    move-result-object v15

    invoke-static {v15}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v15

    move-object/from16 v17, v9

    const-string v9, "index_fa_score_p_corpus_result_type_query_length"

    .line 252
    invoke-direct {v8, v9, v6, v12, v15}, Laiy;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    invoke-interface {v7, v8}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    new-instance v8, Laiz;

    const-string v9, "fa_score_p_corpus"

    .line 253
    invoke-direct {v8, v9, v1, v2, v7}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "fa_score_p_corpus"

    .line 254
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 255
    invoke-virtual {v8, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    new-instance v0, Lngw;

    .line 256
    const-string v2, "fa_score_p_corpus(com.google.android.apps.miphone.aiai.echo.cell.room.FaScorePCorpusEntity).\n Expected:\n"

    invoke-static {v1, v8, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_d
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 257
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v2, Laiw;

    const/16 v23, 0x0

    const/16 v24, 0x1

    .line 258
    const-string v19, "fa_score_p_query_id"

    const-string v20, "INTEGER"

    const/16 v21, 0x0

    const/16 v22, 0x1

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "fa_score_p_query_id"

    invoke-interface {v1, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 259
    const-string v19, "trigger_time"

    const-string v20, "INTEGER"

    const/16 v21, 0x1

    const/16 v22, 0x0

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v30, 0x0

    const/16 v31, 0x1

    .line 260
    const-string v26, "result_type"

    const-string v27, "INTEGER"

    const/16 v28, 0x1

    const/16 v29, 0x0

    move-object/from16 v25, v2

    invoke-direct/range {v25 .. v31}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 261
    const-string v19, "query"

    const-string v20, "TEXT"

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v10, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 262
    const-string v26, "probability"

    const-string v27, "REAL"

    move-object/from16 v25, v2

    invoke-direct/range {v25 .. v31}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "probability"

    invoke-interface {v1, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/LinkedHashSet;

    .line 263
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v7, Ljava/util/LinkedHashSet;

    .line 264
    invoke-direct {v7}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v8, Laiy;

    filled-new-array {v5, v10}, [Ljava/lang/String;

    move-result-object v5

    .line 265
    invoke-static {v5}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    filled-new-array {v11, v11}, [Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    const-string v10, "index_fa_score_p_query_result_type_query"

    .line 266
    invoke-direct {v8, v10, v6, v5, v9}, Laiy;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    invoke-interface {v7, v8}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    new-instance v5, Laiz;

    const-string v8, "fa_score_p_query"

    .line 267
    invoke-direct {v5, v8, v1, v2, v7}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "fa_score_p_query"

    .line 268
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 269
    invoke-virtual {v5, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_e

    new-instance v0, Lngw;

    .line 270
    const-string v2, "fa_score_p_query(com.google.android.apps.miphone.aiai.echo.cell.room.FaScorePQueryEntity).\n Expected:\n"

    invoke-static {v1, v5, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_e
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 271
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v2, Laiw;

    const/16 v23, 0x0

    const/16 v24, 0x1

    .line 272
    const-string v19, "echo_in_app_interaction_event_id"

    const-string v20, "INTEGER"

    const/16 v21, 0x1

    const/16 v22, 0x1

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v5, "echo_in_app_interaction_event_id"

    .line 273
    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 274
    const-string v19, "trigger_time"

    const-string v20, "INTEGER"

    const/16 v22, 0x0

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v30, 0x0

    const/16 v31, 0x1

    .line 275
    const-string v26, "package_name"

    const-string v27, "TEXT"

    const/16 v28, 0x1

    const/16 v29, 0x0

    move-object/from16 v25, v2

    invoke-direct/range {v25 .. v31}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 276
    const-string v19, "conversation_title"

    const-string v20, "TEXT"

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v5, "conversation_title"

    .line 277
    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 278
    const-string v19, "chat_event_type"

    const-string v20, "INTEGER"

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v5, "chat_event_type"

    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 279
    const-string v19, "pecan_conversation_thread_id"

    const-string v20, "TEXT"

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v5, "pecan_conversation_thread_id"

    .line 280
    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/LinkedHashSet;

    .line 281
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v5, Ljava/util/LinkedHashSet;

    .line 282
    invoke-direct {v5}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v7, Laiz;

    const-string v8, "echo_in_app_interaction_event"

    .line 283
    invoke-direct {v7, v8, v1, v2, v5}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "echo_in_app_interaction_event"

    .line 284
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 285
    invoke-virtual {v7, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_f

    new-instance v0, Lngw;

    .line 286
    const-string v2, "echo_in_app_interaction_event(com.google.android.apps.miphone.aiai.echo.cell.room.InAppInteractionEntity).\n Expected:\n"

    invoke-static {v1, v7, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_f
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 287
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v2, Laiw;

    const/16 v23, 0x0

    const/16 v24, 0x1

    .line 288
    const-string v19, "zero_state_blocked_target_id"

    const-string v20, "INTEGER"

    const/16 v21, 0x0

    const/16 v22, 0x1

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v5, "zero_state_blocked_target_id"

    .line 289
    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 290
    const-string v19, "trigger_time"

    const-string v20, "INTEGER"

    const/16 v21, 0x1

    const/16 v22, 0x0

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v30, 0x0

    const/16 v31, 0x1

    .line 291
    const-string v26, "docId"

    const-string v27, "TEXT"

    const/16 v28, 0x1

    const/16 v29, 0x0

    move-object/from16 v25, v2

    invoke-direct/range {v25 .. v31}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/LinkedHashSet;

    .line 292
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v5, Ljava/util/LinkedHashSet;

    .line 293
    invoke-direct {v5}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v7, Laiy;

    .line 294
    invoke-static {v3}, Lobr;->N(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-static {v11}, Lobr;->N(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    const-string v9, "index_zero_state_blocked_target_docId"

    .line 295
    invoke-direct {v7, v9, v6, v3, v8}, Laiy;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    invoke-interface {v5, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    new-instance v3, Laiz;

    const-string v7, "zero_state_blocked_target"

    .line 296
    invoke-direct {v3, v7, v1, v2, v5}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "zero_state_blocked_target"

    .line 297
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 298
    invoke-virtual {v3, v1}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    new-instance v0, Lngw;

    .line 299
    const-string v2, "zero_state_blocked_target(com.google.android.apps.miphone.aiai.echo.cell.room.SearchZeroStateBlockedTargetEntity).\n Expected:\n"

    invoke-static {v1, v3, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_10
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 300
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v2, Laiw;

    const/16 v23, 0x0

    const/16 v24, 0x1

    .line 301
    const-string v19, "chat_message_event_id"

    const-string v20, "INTEGER"

    const/16 v21, 0x0

    const/16 v22, 0x1

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "chat_message_event_id"

    .line 302
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 303
    const-string v19, "package_name"

    const-string v20, "TEXT"

    const/16 v21, 0x1

    const/16 v22, 0x0

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v30, 0x0

    const/16 v31, 0x1

    .line 304
    const-string v26, "shortcut_id"

    const-string v27, "TEXT"

    const/16 v28, 0x1

    const/16 v29, 0x0

    move-object/from16 v25, v2

    invoke-direct/range {v25 .. v31}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    move-object/from16 v3, v17

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v22, 0x0

    const/16 v23, 0x1

    .line 305
    const-string v18, "user_id"

    const-string v19, "INTEGER"

    const/16 v20, 0x1

    const/16 v21, 0x0

    move-object/from16 v17, v2

    invoke-direct/range {v17 .. v23}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    move-object/from16 v3, v16

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v20, 0x0

    const/16 v21, 0x1

    .line 306
    const-string v16, "trigger_time"

    const-string v17, "INTEGER"

    const/16 v18, 0x1

    const/16 v19, 0x0

    move-object v15, v2

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v27, 0x0

    .line 307
    const-string v23, "message_type"

    const-string v24, "INTEGER"

    const/16 v25, 0x1

    const/16 v26, 0x0

    move-object/from16 v22, v2

    invoke-direct/range {v22 .. v28}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "message_type"

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/LinkedHashSet;

    .line 308
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v3, Ljava/util/LinkedHashSet;

    .line 309
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v4, Laiz;

    const-string v5, "chat_message_event"

    .line 310
    invoke-direct {v4, v5, v1, v2, v3}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "chat_message_event"

    .line 311
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v0

    .line 312
    invoke-virtual {v4, v0}, Laiz;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    new-instance v1, Lngw;

    .line 313
    const-string v2, "chat_message_event(com.google.android.apps.miphone.aiai.echo.cell.room.ChatMessageEntity).\n Expected:\n"

    invoke-static {v0, v4, v2, v14}, La;->ao(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    invoke-direct {v1, v2, v0}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v1

    :cond_11
    new-instance v0, Lngw;

    const/4 v1, 0x0

    invoke-direct {v0, v6, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0
.end method
