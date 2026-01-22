.class public final Lghx;
.super Lagt;
.source "PG"


# instance fields
.field final synthetic d:Lcom/google/android/apps/miphone/aiai/smartrec/pixelsearch/db/PixelSearchDatabase_Impl;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/smartrec/pixelsearch/db/PixelSearchDatabase_Impl;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lghx;->d:Lcom/google/android/apps/miphone/aiai/smartrec/pixelsearch/db/PixelSearchDatabase_Impl;

    .line 2
    .line 3
    const-string p1, "b81c8d91fdeb0af85675f01aa90b9ce3"

    .line 4
    .line 5
    const-string v0, "82b38fc8417d316d06b04df214a1c118"

    .line 6
    .line 7
    const/16 v1, 0x2c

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
    const-string p0, "CREATE TABLE IF NOT EXISTS `screenshot` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uri` TEXT, `ocr_text` TEXT, `ica_labels` TEXT, `app_name` TEXT, `thumbnail` BLOB)"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE TABLE IF NOT EXISTS `appaction` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `pkg_name` TEXT, `title` TEXT, `key_words` TEXT, `deep_link` TEXT, `app_name` TEXT, `popularity_score` REAL NOT NULL)"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "CREATE TABLE IF NOT EXISTS `app_info` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT, `package_name` TEXT, `user_id` INTEGER NOT NULL, `class_name` TEXT, `categories` TEXT, `keywords` TEXT, `title_breakpoint_info` TEXT, `keywords_breakpoint_info` TEXT, `categories_breakpoint_info` TEXT, `title_tokens` TEXT, `category_tokens` TEXT, `keyword_tokens` TEXT, `foreground_usage_score` REAL NOT NULL)"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "CREATE INDEX IF NOT EXISTS `index_app_info_title_keywords_categories` ON `app_info` (`title`, `keywords`, `categories`)"

    .line 17
    .line 18
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_app_info_user_id_package_name_class_name_title` ON `app_info` (`user_id`, `package_name`, `class_name`, `title`)"

    .line 22
    .line 23
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "CREATE TABLE IF NOT EXISTS `device_content` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `created_at` INTEGER NOT NULL, `modified_at` INTEGER NOT NULL, `uri` TEXT, `title` TEXT, `subtitles` TEXT, `type` TEXT, `artist` TEXT, `album` TEXT, `metadata` TEXT, `display_text` TEXT, `app_based_indexed_terms` TEXT, `entity_based_indexed_terms` TEXT)"

    .line 27
    .line 28
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "CREATE TABLE IF NOT EXISTS `entity_info` (`mid` TEXT NOT NULL, `entity_title` TEXT, `type` TEXT, PRIMARY KEY(`mid`))"

    .line 32
    .line 33
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string p0, "CREATE TABLE IF NOT EXISTS `chrome_tab` (`url` TEXT NOT NULL, `tab_text` TEXT, `created_timestamp` INTEGER NOT NULL, `title` TEXT, `hostname` TEXT, PRIMARY KEY(`url`))"

    .line 37
    .line 38
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string p0, "CREATE TABLE IF NOT EXISTS `navigationalsite` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `site_url` TEXT, `site_domain` TEXT)"

    .line 42
    .line 43
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string p0, "CREATE TABLE IF NOT EXISTS `settings` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `data_key` TEXT, `title` TEXT, `normalized_title` TEXT, `package_name` TEXT, `intent_uri` TEXT, `slice_uri` TEXT, `breadcrumbs` TEXT, `click_score` REAL NOT NULL, `settings_home_click_ratio` REAL NOT NULL, `indexing_terms` TEXT, `is_active` INTEGER NOT NULL, `is_bc_feature` INTEGER NOT NULL, `is_onboarding_feature` INTEGER NOT NULL)"

    .line 47
    .line 48
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string p0, "CREATE TABLE IF NOT EXISTS `pixel_tip` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tip_label` TEXT, `intent_uri` TEXT, `title` TEXT, `description` TEXT, `body` TEXT, `indexed_terms` TEXT, `impression_score` REAL NOT NULL, `is_active` INTEGER NOT NULL)"

    .line 52
    .line 53
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const-string p0, "CREATE TABLE IF NOT EXISTS `play_app` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT, `package_name` TEXT, `avg_rating` REAL, `installs` INTEGER, `developer_name` TEXT, `encoded_image` BLOB, `mdp_queries` TEXT, `mdp_impressions` TEXT)"

    .line 57
    .line 58
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const-string p0, "CREATE TABLE IF NOT EXISTS `appterm` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `pkg_name` TEXT, `class_name` TEXT, `categories` TEXT, `key_words` TEXT)"

    .line 62
    .line 63
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string p0, "CREATE TABLE IF NOT EXISTS `pack_indexing_status` (`pack_name` TEXT NOT NULL, `status` TEXT, `created_timestamp` INTEGER NOT NULL, `version` TEXT, PRIMARY KEY(`pack_name`))"

    .line 67
    .line 68
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string p0, "CREATE TABLE IF NOT EXISTS `q2d` (`query` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `week_nbr` INTEGER NOT NULL, `day_of_week` INTEGER NOT NULL, `query_feature` BLOB, `doc_features` BLOB, PRIMARY KEY(`query`, `user_id`, `week_nbr`, `day_of_week`))"

    .line 72
    .line 73
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const-string p0, "CREATE TABLE IF NOT EXISTS `media` (`uri` TEXT NOT NULL, `thumbnail` BLOB, `type` TEXT, PRIMARY KEY(`uri`))"

    .line 77
    .line 78
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string p0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    .line 82
    .line 83
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string p0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'b81c8d91fdeb0af85675f01aa90b9ce3\')"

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

.method public final d(Lbdx;)V
    .locals 0

    .line 1
    const-string p0, "DROP TABLE IF EXISTS `screenshot`"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "DROP TABLE IF EXISTS `appaction`"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "DROP TABLE IF EXISTS `app_info`"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "DROP TABLE IF EXISTS `device_content`"

    .line 17
    .line 18
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "DROP TABLE IF EXISTS `entity_info`"

    .line 22
    .line 23
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "DROP TABLE IF EXISTS `chrome_tab`"

    .line 27
    .line 28
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "DROP TABLE IF EXISTS `navigationalsite`"

    .line 32
    .line 33
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string p0, "DROP TABLE IF EXISTS `settings`"

    .line 37
    .line 38
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string p0, "DROP TABLE IF EXISTS `pixel_tip`"

    .line 42
    .line 43
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string p0, "DROP TABLE IF EXISTS `play_app`"

    .line 47
    .line 48
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string p0, "DROP TABLE IF EXISTS `appterm`"

    .line 52
    .line 53
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const-string p0, "DROP TABLE IF EXISTS `pack_indexing_status`"

    .line 57
    .line 58
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const-string p0, "DROP TABLE IF EXISTS `q2d`"

    .line 62
    .line 63
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string p0, "DROP TABLE IF EXISTS `media`"

    .line 67
    .line 68
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-void
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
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
    iget-object p0, p0, Lghx;->d:Lcom/google/android/apps/miphone/aiai/smartrec/pixelsearch/db/PixelSearchDatabase_Impl;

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
    .locals 35

    move-object/from16 v0, p1

    .line 1
    new-instance v1, Ljava/util/HashMap;

    const/4 v2, 0x6

    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    new-instance v10, Laiw;

    const/4 v8, 0x0

    const/4 v9, 0x1

    .line 2
    const-string v4, "id"

    const-string v5, "INTEGER"

    const/4 v6, 0x1

    const/4 v7, 0x1

    move-object v3, v10

    invoke-direct/range {v3 .. v9}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v3, "id"

    invoke-interface {v1, v3, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/16 v16, 0x0

    const/16 v17, 0x1

    .line 3
    const-string v12, "uri"

    const-string v13, "TEXT"

    const/4 v14, 0x0

    const/4 v15, 0x0

    move-object v11, v4

    invoke-direct/range {v11 .. v17}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v5, "uri"

    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/4 v11, 0x0

    const/4 v12, 0x1

    .line 4
    const-string v7, "ocr_text"

    const-string v8, "TEXT"

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v6, v4

    invoke-direct/range {v6 .. v12}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "ocr_text"

    invoke-interface {v1, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/4 v12, 0x0

    const/4 v13, 0x1

    .line 5
    const-string v8, "ica_labels"

    const-string v9, "TEXT"

    const/4 v11, 0x0

    move-object v7, v4

    invoke-direct/range {v7 .. v13}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "ica_labels"

    invoke-interface {v1, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    .line 6
    const-string v8, "app_name"

    const-string v9, "TEXT"

    move-object v7, v4

    invoke-direct/range {v7 .. v13}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "app_name"

    invoke-interface {v1, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    .line 7
    const-string v8, "thumbnail"

    const-string v9, "BLOB"

    move-object v7, v4

    invoke-direct/range {v7 .. v13}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "thumbnail"

    invoke-interface {v1, v7, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Ljava/util/HashSet;

    const/4 v8, 0x0

    .line 8
    invoke-direct {v4, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v9, Ljava/util/HashSet;

    .line 9
    invoke-direct {v9, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v10, Laiz;

    .line 10
    const-string v11, "screenshot"

    invoke-direct {v10, v11, v1, v4, v9}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 11
    invoke-static {v0, v11}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 12
    invoke-static {v10, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    new-instance v0, Lngw;

    .line 13
    const-string v2, "screenshot(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.Screenshot).\n Expected:\n"

    invoke-static {v1, v10, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v8, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_0
    new-instance v1, Ljava/util/HashMap;

    const/4 v4, 0x7

    .line 14
    invoke-direct {v1, v4}, Ljava/util/HashMap;-><init>(I)V

    new-instance v4, Laiw;

    const/4 v14, 0x0

    const/4 v15, 0x1

    .line 15
    const-string v10, "id"

    const-string v11, "INTEGER"

    const/4 v12, 0x1

    const/4 v13, 0x1

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/16 v21, 0x0

    const/16 v22, 0x1

    .line 16
    const-string v17, "pkg_name"

    const-string v18, "TEXT"

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object/from16 v16, v4

    invoke-direct/range {v16 .. v22}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v9, "pkg_name"

    invoke-interface {v1, v9, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/4 v15, 0x0

    const/16 v16, 0x1

    .line 17
    const-string v11, "title"

    const-string v12, "TEXT"

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-object v10, v4

    invoke-direct/range {v10 .. v16}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v10, "title"

    invoke-interface {v1, v10, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/16 v16, 0x0

    const/16 v17, 0x1

    .line 18
    const-string v12, "key_words"

    const-string v13, "TEXT"

    const/4 v15, 0x0

    move-object v11, v4

    invoke-direct/range {v11 .. v17}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v11, "key_words"

    invoke-interface {v1, v11, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/16 v17, 0x0

    const/16 v18, 0x1

    .line 19
    const-string v13, "deep_link"

    const-string v14, "TEXT"

    const/16 v16, 0x0

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v12, "deep_link"

    invoke-interface {v1, v12, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/16 v18, 0x0

    const/16 v19, 0x1

    .line 20
    const-string v14, "app_name"

    const-string v15, "TEXT"

    const/16 v17, 0x0

    move-object v13, v4

    invoke-direct/range {v13 .. v19}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/16 v25, 0x0

    const/16 v26, 0x1

    .line 21
    const-string v21, "popularity_score"

    const-string v22, "REAL"

    const/16 v23, 0x1

    const/16 v24, 0x0

    move-object/from16 v20, v4

    invoke-direct/range {v20 .. v26}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "popularity_score"

    invoke-interface {v1, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Ljava/util/HashSet;

    .line 22
    invoke-direct {v4, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v6, Ljava/util/HashSet;

    .line 23
    invoke-direct {v6, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v12, Laiz;

    .line 24
    const-string v13, "appaction"

    invoke-direct {v12, v13, v1, v4, v6}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 25
    invoke-static {v0, v13}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 26
    invoke-static {v12, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    new-instance v0, Lngw;

    .line 27
    const-string v2, "appaction(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.AppAction).\n Expected:\n"

    invoke-static {v1, v12, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v8, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_1
    new-instance v1, Ljava/util/HashMap;

    const/16 v4, 0xe

    .line 28
    invoke-direct {v1, v4}, Ljava/util/HashMap;-><init>(I)V

    new-instance v4, Laiw;

    const/16 v17, 0x0

    const/16 v18, 0x1

    const/4 v15, 0x1

    const/16 v16, 0x1

    .line 29
    const-string v13, "id"

    const-string v14, "INTEGER"

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/16 v24, 0x0

    const/16 v25, 0x1

    const/16 v22, 0x0

    const/16 v23, 0x0

    .line 30
    const-string v20, "title"

    const-string v21, "TEXT"

    move-object/from16 v19, v4

    invoke-direct/range {v19 .. v25}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v10, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/4 v15, 0x0

    const/16 v16, 0x0

    .line 31
    const-string v13, "package_name"

    const-string v14, "TEXT"

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "package_name"

    invoke-interface {v1, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/4 v15, 0x1

    .line 32
    const-string v13, "user_id"

    const-string v14, "INTEGER"

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v12, "user_id"

    invoke-interface {v1, v12, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v17, 0x0

    .line 33
    const-string v14, "class_name"

    const-string v15, "TEXT"

    move-object v13, v4

    invoke-direct/range {v13 .. v19}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v13, "class_name"

    invoke-interface {v1, v13, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/16 v19, 0x0

    const/16 v20, 0x1

    const/16 v18, 0x0

    .line 34
    const-string v15, "categories"

    const-string v16, "TEXT"

    move-object v14, v4

    invoke-direct/range {v14 .. v20}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v14, "categories"

    invoke-interface {v1, v14, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/16 v20, 0x0

    const/16 v21, 0x1

    const/16 v19, 0x0

    .line 35
    const-string v16, "keywords"

    const-string v17, "TEXT"

    move-object v15, v4

    invoke-direct/range {v15 .. v21}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v15, "keywords"

    invoke-interface {v1, v15, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Laiw;

    const/16 v21, 0x0

    const/16 v22, 0x1

    const/16 v20, 0x0

    .line 36
    const-string v17, "title_breakpoint_info"

    const-string v18, "TEXT"

    move-object/from16 v16, v4

    invoke-direct/range {v16 .. v22}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v2, "title_breakpoint_info"

    invoke-interface {v1, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 37
    const-string v17, "keywords_breakpoint_info"

    const-string v18, "TEXT"

    move-object/from16 v16, v2

    invoke-direct/range {v16 .. v22}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v4, "keywords_breakpoint_info"

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 38
    const-string v17, "categories_breakpoint_info"

    const-string v18, "TEXT"

    move-object/from16 v16, v2

    invoke-direct/range {v16 .. v22}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v4, "categories_breakpoint_info"

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 39
    const-string v17, "title_tokens"

    const-string v18, "TEXT"

    move-object/from16 v16, v2

    invoke-direct/range {v16 .. v22}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v4, "title_tokens"

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 40
    const-string v17, "category_tokens"

    const-string v18, "TEXT"

    move-object/from16 v16, v2

    invoke-direct/range {v16 .. v22}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v4, "category_tokens"

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 41
    const-string v17, "keyword_tokens"

    const-string v18, "TEXT"

    move-object/from16 v16, v2

    invoke-direct/range {v16 .. v22}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v4, "keyword_tokens"

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v19, 0x1

    .line 42
    const-string v17, "foreground_usage_score"

    const-string v18, "REAL"

    move-object/from16 v16, v2

    invoke-direct/range {v16 .. v22}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v4, "foreground_usage_score"

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/HashSet;

    .line 43
    invoke-direct {v2, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v4, Ljava/util/HashSet;

    const/4 v8, 0x2

    .line 44
    invoke-direct {v4, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v8, Laiy;

    filled-new-array {v10, v15, v14}, [Ljava/lang/String;

    move-result-object v15

    .line 45
    invoke-static {v15}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v15

    move-object/from16 v17, v7

    const-string v7, "ASC"

    filled-new-array {v7, v7, v7}, [Ljava/lang/String;

    move-result-object v18

    move-object/from16 v19, v11

    invoke-static/range {v18 .. v18}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    move-object/from16 v18, v14

    const-string v14, "index_app_info_title_keywords_categories"

    move-object/from16 v20, v9

    const/4 v9, 0x0

    invoke-direct {v8, v14, v9, v15, v11}, Laiy;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    invoke-interface {v4, v8}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    new-instance v8, Laiy;

    filled-new-array {v12, v6, v13, v10}, [Ljava/lang/String;

    move-result-object v9

    .line 46
    invoke-static {v9}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    filled-new-array {v7, v7, v7, v7}, [Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    const-string v11, "index_app_info_user_id_package_name_class_name_title"

    const/4 v14, 0x1

    invoke-direct {v8, v11, v14, v9, v7}, Laiy;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    invoke-interface {v4, v8}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    new-instance v7, Laiz;

    .line 47
    const-string v8, "app_info"

    invoke-direct {v7, v8, v1, v2, v4}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 48
    invoke-static {v0, v8}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 49
    invoke-static {v7, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    new-instance v0, Lngw;

    .line 50
    const-string v2, "app_info(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.AppInfo).\n Expected:\n"

    invoke-static {v1, v7, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_2
    new-instance v1, Ljava/util/HashMap;

    const/16 v2, 0xd

    .line 51
    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    new-instance v2, Laiw;

    const/16 v26, 0x0

    const/16 v27, 0x1

    const/16 v24, 0x1

    const/16 v25, 0x1

    .line 52
    const-string v22, "id"

    const-string v23, "INTEGER"

    move-object/from16 v21, v2

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v33, 0x0

    const/16 v34, 0x1

    const/16 v31, 0x1

    const/16 v32, 0x0

    .line 53
    const-string v29, "created_at"

    const-string v30, "INTEGER"

    move-object/from16 v28, v2

    invoke-direct/range {v28 .. v34}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v4, "created_at"

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v25, 0x0

    .line 54
    const-string v22, "modified_at"

    const-string v23, "INTEGER"

    move-object/from16 v21, v2

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v4, "modified_at"

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v24, 0x0

    .line 55
    const-string v22, "uri"

    const-string v23, "TEXT"

    move-object/from16 v21, v2

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v31, 0x0

    .line 56
    const-string v29, "title"

    const-string v30, "TEXT"

    move-object/from16 v28, v2

    invoke-direct/range {v28 .. v34}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v10, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 57
    const-string v22, "subtitles"

    const-string v23, "TEXT"

    move-object/from16 v21, v2

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v4, "subtitles"

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 58
    const-string v22, "type"

    const-string v23, "TEXT"

    move-object/from16 v21, v2

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v4, "type"

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 59
    const-string v22, "artist"

    const-string v23, "TEXT"

    move-object/from16 v21, v2

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "artist"

    invoke-interface {v1, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 60
    const-string v22, "album"

    const-string v23, "TEXT"

    move-object/from16 v21, v2

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "album"

    invoke-interface {v1, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 61
    const-string v22, "metadata"

    const-string v23, "TEXT"

    move-object/from16 v21, v2

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "metadata"

    invoke-interface {v1, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 62
    const-string v22, "display_text"

    const-string v23, "TEXT"

    move-object/from16 v21, v2

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "display_text"

    invoke-interface {v1, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 63
    const-string v22, "app_based_indexed_terms"

    const-string v23, "TEXT"

    move-object/from16 v21, v2

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "app_based_indexed_terms"

    invoke-interface {v1, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    .line 64
    const-string v22, "entity_based_indexed_terms"

    const-string v23, "TEXT"

    move-object/from16 v21, v2

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "entity_based_indexed_terms"

    invoke-interface {v1, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/HashSet;

    const/4 v7, 0x0

    .line 65
    invoke-direct {v2, v7}, Ljava/util/HashSet;-><init>(I)V

    new-instance v8, Ljava/util/HashSet;

    .line 66
    invoke-direct {v8, v7}, Ljava/util/HashSet;-><init>(I)V

    new-instance v9, Laiz;

    const-string v11, "device_content"

    .line 67
    invoke-direct {v9, v11, v1, v2, v8}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "device_content"

    .line 68
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 69
    invoke-static {v9, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    new-instance v0, Lngw;

    .line 70
    const-string v2, "device_content(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.DeviceContent).\n Expected:\n"

    invoke-static {v1, v9, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v7, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_3
    new-instance v1, Ljava/util/HashMap;

    const/4 v2, 0x3

    .line 71
    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    new-instance v7, Laiw;

    const/16 v26, 0x0

    const/16 v27, 0x1

    .line 72
    const-string v22, "mid"

    const-string v23, "TEXT"

    const/16 v24, 0x1

    const/16 v25, 0x1

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "mid"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 73
    const-string v22, "entity_title"

    const-string v23, "TEXT"

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "entity_title"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 74
    const-string v22, "type"

    const-string v23, "TEXT"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v4, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Ljava/util/HashSet;

    const/4 v8, 0x0

    .line 75
    invoke-direct {v7, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v9, Ljava/util/HashSet;

    .line 76
    invoke-direct {v9, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v11, Laiz;

    const-string v14, "entity_info"

    .line 77
    invoke-direct {v11, v14, v1, v7, v9}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "entity_info"

    .line 78
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 79
    invoke-static {v11, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_4

    new-instance v0, Lngw;

    .line 80
    const-string v2, "entity_info(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.EntityInfo).\n Expected:\n"

    invoke-static {v1, v11, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v8, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_4
    new-instance v1, Ljava/util/HashMap;

    const/4 v7, 0x5

    .line 81
    invoke-direct {v1, v7}, Ljava/util/HashMap;-><init>(I)V

    new-instance v7, Laiw;

    const/16 v26, 0x0

    const/16 v27, 0x1

    .line 82
    const-string v22, "url"

    const-string v23, "TEXT"

    const/16 v24, 0x1

    const/16 v25, 0x1

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "url"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 83
    const-string v22, "tab_text"

    const-string v23, "TEXT"

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "tab_text"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 84
    const-string v22, "created_timestamp"

    const-string v23, "INTEGER"

    const/16 v24, 0x1

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "created_timestamp"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 85
    const-string v22, "title"

    const-string v23, "TEXT"

    const/16 v24, 0x0

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v10, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    const/16 v33, 0x0

    const/16 v34, 0x1

    .line 86
    const-string v29, "hostname"

    const-string v30, "TEXT"

    const/16 v31, 0x0

    const/16 v32, 0x0

    move-object/from16 v28, v7

    invoke-direct/range {v28 .. v34}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "hostname"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Ljava/util/HashSet;

    const/4 v8, 0x0

    .line 87
    invoke-direct {v7, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v9, Ljava/util/HashSet;

    .line 88
    invoke-direct {v9, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v11, Laiz;

    const-string v14, "chrome_tab"

    .line 89
    invoke-direct {v11, v14, v1, v7, v9}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "chrome_tab"

    .line 90
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 91
    invoke-static {v11, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_5

    new-instance v0, Lngw;

    .line 92
    const-string v2, "chrome_tab(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.ChromeTab).\n Expected:\n"

    invoke-static {v1, v11, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v8, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_5
    new-instance v1, Ljava/util/HashMap;

    .line 93
    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    new-instance v7, Laiw;

    const/16 v26, 0x0

    const/16 v27, 0x1

    .line 94
    const-string v22, "id"

    const-string v23, "INTEGER"

    const/16 v24, 0x1

    const/16 v25, 0x1

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v3, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    const/16 v33, 0x0

    const/16 v34, 0x1

    .line 95
    const-string v29, "site_url"

    const-string v30, "TEXT"

    const/16 v31, 0x0

    const/16 v32, 0x0

    move-object/from16 v28, v7

    invoke-direct/range {v28 .. v34}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "site_url"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 96
    const-string v22, "site_domain"

    const-string v23, "TEXT"

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "site_domain"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Ljava/util/HashSet;

    const/4 v8, 0x0

    .line 97
    invoke-direct {v7, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v9, Ljava/util/HashSet;

    .line 98
    invoke-direct {v9, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v11, Laiz;

    const-string v14, "navigationalsite"

    .line 99
    invoke-direct {v11, v14, v1, v7, v9}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "navigationalsite"

    .line 100
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 101
    invoke-static {v11, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_6

    new-instance v0, Lngw;

    .line 102
    const-string v2, "navigationalsite(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.NavigationalSite).\n Expected:\n"

    invoke-static {v1, v11, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v8, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_6
    new-instance v1, Ljava/util/HashMap;

    const/16 v7, 0xe

    .line 103
    invoke-direct {v1, v7}, Ljava/util/HashMap;-><init>(I)V

    new-instance v7, Laiw;

    const/16 v26, 0x0

    const/16 v27, 0x1

    const/16 v24, 0x1

    const/16 v25, 0x1

    .line 104
    const-string v22, "id"

    const-string v23, "INTEGER"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v3, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    const/16 v33, 0x0

    const/16 v34, 0x1

    const/16 v31, 0x0

    const/16 v32, 0x0

    .line 105
    const-string v29, "data_key"

    const-string v30, "TEXT"

    move-object/from16 v28, v7

    invoke-direct/range {v28 .. v34}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "data_key"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    const/16 v24, 0x0

    const/16 v25, 0x0

    .line 106
    const-string v22, "title"

    const-string v23, "TEXT"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v10, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 107
    const-string v29, "normalized_title"

    const-string v30, "TEXT"

    move-object/from16 v28, v7

    invoke-direct/range {v28 .. v34}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "normalized_title"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 108
    const-string v22, "package_name"

    const-string v23, "TEXT"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 109
    const-string v29, "intent_uri"

    const-string v30, "TEXT"

    move-object/from16 v28, v7

    invoke-direct/range {v28 .. v34}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "intent_uri"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 110
    const-string v22, "slice_uri"

    const-string v23, "TEXT"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "slice_uri"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 111
    const-string v22, "breadcrumbs"

    const-string v23, "TEXT"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "breadcrumbs"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    const/16 v24, 0x1

    .line 112
    const-string v22, "click_score"

    const-string v23, "REAL"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "click_score"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 113
    const-string v22, "settings_home_click_ratio"

    const-string v23, "REAL"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "settings_home_click_ratio"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    const/16 v24, 0x0

    .line 114
    const-string v22, "indexing_terms"

    const-string v23, "TEXT"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "indexing_terms"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    const/16 v24, 0x1

    .line 115
    const-string v22, "is_active"

    const-string v23, "INTEGER"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "is_active"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 116
    const-string v22, "is_bc_feature"

    const-string v23, "INTEGER"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "is_bc_feature"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 117
    const-string v22, "is_onboarding_feature"

    const-string v23, "INTEGER"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "is_onboarding_feature"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Ljava/util/HashSet;

    const/4 v8, 0x0

    .line 118
    invoke-direct {v7, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v9, Ljava/util/HashSet;

    .line 119
    invoke-direct {v9, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v11, Laiz;

    const-string v14, "settings"

    .line 120
    invoke-direct {v11, v14, v1, v7, v9}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "settings"

    .line 121
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 122
    invoke-static {v11, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_7

    new-instance v0, Lngw;

    .line 123
    const-string v2, "settings(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.Settings).\n Expected:\n"

    invoke-static {v1, v11, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v8, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_7
    new-instance v1, Ljava/util/HashMap;

    const/16 v7, 0x9

    .line 124
    invoke-direct {v1, v7}, Ljava/util/HashMap;-><init>(I)V

    new-instance v7, Laiw;

    const/16 v26, 0x0

    const/16 v27, 0x1

    .line 125
    const-string v22, "id"

    const-string v23, "INTEGER"

    const/16 v24, 0x1

    const/16 v25, 0x1

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v3, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    const/16 v33, 0x0

    const/16 v34, 0x1

    .line 126
    const-string v29, "tip_label"

    const-string v30, "TEXT"

    const/16 v31, 0x0

    const/16 v32, 0x0

    move-object/from16 v28, v7

    invoke-direct/range {v28 .. v34}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "tip_label"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 127
    const-string v22, "intent_uri"

    const-string v23, "TEXT"

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "intent_uri"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 128
    const-string v22, "title"

    const-string v23, "TEXT"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v10, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 129
    const-string v29, "description"

    const-string v30, "TEXT"

    move-object/from16 v28, v7

    invoke-direct/range {v28 .. v34}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "description"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 130
    const-string v22, "body"

    const-string v23, "TEXT"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "body"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 131
    const-string v22, "indexed_terms"

    const-string v23, "TEXT"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "indexed_terms"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 132
    const-string v22, "impression_score"

    const-string v23, "REAL"

    const/16 v24, 0x1

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "impression_score"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 133
    const-string v22, "is_active"

    const-string v23, "INTEGER"

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v8, "is_active"

    invoke-interface {v1, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Ljava/util/HashSet;

    const/4 v8, 0x0

    .line 134
    invoke-direct {v7, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v9, Ljava/util/HashSet;

    .line 135
    invoke-direct {v9, v8}, Ljava/util/HashSet;-><init>(I)V

    new-instance v11, Laiz;

    const-string v14, "pixel_tip"

    .line 136
    invoke-direct {v11, v14, v1, v7, v9}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "pixel_tip"

    .line 137
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 138
    invoke-static {v11, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_8

    new-instance v0, Lngw;

    .line 139
    const-string v2, "pixel_tip(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.PixelTip).\n Expected:\n"

    invoke-static {v1, v11, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v8, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_8
    new-instance v1, Ljava/util/HashMap;

    const/16 v7, 0x9

    .line 140
    invoke-direct {v1, v7}, Ljava/util/HashMap;-><init>(I)V

    new-instance v7, Laiw;

    const/16 v26, 0x0

    const/16 v27, 0x1

    .line 141
    const-string v22, "id"

    const-string v23, "INTEGER"

    const/16 v24, 0x1

    const/16 v25, 0x1

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v3, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    const/16 v33, 0x0

    const/16 v34, 0x1

    .line 142
    const-string v29, "title"

    const-string v30, "TEXT"

    const/16 v31, 0x0

    const/16 v32, 0x0

    move-object/from16 v28, v7

    invoke-direct/range {v28 .. v34}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v10, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v7, Laiw;

    .line 143
    const-string v22, "package_name"

    const-string v23, "TEXT"

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v21, v7

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Laiw;

    .line 144
    const-string v29, "avg_rating"

    const-string v30, "REAL"

    move-object/from16 v28, v6

    invoke-direct/range {v28 .. v34}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "avg_rating"

    invoke-interface {v1, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Laiw;

    .line 145
    const-string v22, "installs"

    const-string v23, "INTEGER"

    move-object/from16 v21, v6

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "installs"

    invoke-interface {v1, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Laiw;

    .line 146
    const-string v22, "developer_name"

    const-string v23, "TEXT"

    move-object/from16 v21, v6

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "developer_name"

    invoke-interface {v1, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Laiw;

    .line 147
    const-string v22, "encoded_image"

    const-string v23, "BLOB"

    move-object/from16 v21, v6

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "encoded_image"

    invoke-interface {v1, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Laiw;

    .line 148
    const-string v22, "mdp_queries"

    const-string v23, "TEXT"

    move-object/from16 v21, v6

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "mdp_queries"

    invoke-interface {v1, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Laiw;

    .line 149
    const-string v22, "mdp_impressions"

    const-string v23, "TEXT"

    move-object/from16 v21, v6

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v7, "mdp_impressions"

    invoke-interface {v1, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Ljava/util/HashSet;

    const/4 v7, 0x0

    .line 150
    invoke-direct {v6, v7}, Ljava/util/HashSet;-><init>(I)V

    new-instance v8, Ljava/util/HashSet;

    .line 151
    invoke-direct {v8, v7}, Ljava/util/HashSet;-><init>(I)V

    new-instance v9, Laiz;

    const-string v10, "play_app"

    .line 152
    invoke-direct {v9, v10, v1, v6, v8}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "play_app"

    .line 153
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 154
    invoke-static {v9, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_9

    new-instance v0, Lngw;

    .line 155
    const-string v2, "play_app(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.PlayApp).\n Expected:\n"

    invoke-static {v1, v9, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v7, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_9
    new-instance v1, Ljava/util/HashMap;

    const/4 v6, 0x5

    .line 156
    invoke-direct {v1, v6}, Ljava/util/HashMap;-><init>(I)V

    new-instance v6, Laiw;

    const/16 v26, 0x0

    const/16 v27, 0x1

    .line 157
    const-string v22, "id"

    const-string v23, "INTEGER"

    const/16 v24, 0x1

    const/16 v25, 0x1

    move-object/from16 v21, v6

    invoke-direct/range {v21 .. v27}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v3, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v33, 0x0

    const/16 v34, 0x1

    .line 158
    const-string v29, "pkg_name"

    const-string v30, "TEXT"

    const/16 v31, 0x0

    const/16 v32, 0x0

    move-object/from16 v28, v3

    invoke-direct/range {v28 .. v34}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    move-object/from16 v6, v20

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v25, 0x0

    const/16 v26, 0x1

    .line 159
    const-string v21, "class_name"

    const-string v22, "TEXT"

    const/16 v23, 0x0

    const/16 v24, 0x0

    move-object/from16 v20, v3

    invoke-direct/range {v20 .. v26}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v13, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v32, 0x0

    const/16 v33, 0x1

    .line 160
    const-string v28, "categories"

    const-string v29, "TEXT"

    const/16 v30, 0x0

    move-object/from16 v27, v3

    invoke-direct/range {v27 .. v33}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    move-object/from16 v6, v18

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 161
    const-string v21, "key_words"

    const-string v22, "TEXT"

    move-object/from16 v20, v3

    invoke-direct/range {v20 .. v26}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    move-object/from16 v6, v19

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/HashSet;

    const/4 v6, 0x0

    .line 162
    invoke-direct {v3, v6}, Ljava/util/HashSet;-><init>(I)V

    new-instance v7, Ljava/util/HashSet;

    .line 163
    invoke-direct {v7, v6}, Ljava/util/HashSet;-><init>(I)V

    new-instance v8, Laiz;

    const-string v9, "appterm"

    .line 164
    invoke-direct {v8, v9, v1, v3, v7}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "appterm"

    .line 165
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 166
    invoke-static {v8, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    new-instance v0, Lngw;

    .line 167
    const-string v2, "appterm(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.AppTerm).\n Expected:\n"

    invoke-static {v1, v8, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v6, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_a
    new-instance v1, Ljava/util/HashMap;

    const/4 v3, 0x4

    .line 168
    invoke-direct {v1, v3}, Ljava/util/HashMap;-><init>(I)V

    new-instance v3, Laiw;

    const/16 v23, 0x0

    const/16 v24, 0x1

    .line 169
    const-string v19, "pack_name"

    const-string v20, "TEXT"

    const/16 v21, 0x1

    const/16 v22, 0x1

    move-object/from16 v18, v3

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "pack_name"

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 170
    const-string v19, "status"

    const-string v20, "TEXT"

    const/16 v21, 0x0

    const/16 v22, 0x0

    move-object/from16 v18, v3

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "status"

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 171
    const-string v19, "created_timestamp"

    const-string v20, "INTEGER"

    const/16 v21, 0x1

    move-object/from16 v18, v3

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "created_timestamp"

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 172
    const-string v19, "version"

    const-string v20, "TEXT"

    const/16 v21, 0x0

    move-object/from16 v18, v3

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "version"

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/HashSet;

    const/4 v6, 0x0

    .line 173
    invoke-direct {v3, v6}, Ljava/util/HashSet;-><init>(I)V

    new-instance v7, Ljava/util/HashSet;

    .line 174
    invoke-direct {v7, v6}, Ljava/util/HashSet;-><init>(I)V

    new-instance v8, Laiz;

    const-string v9, "pack_indexing_status"

    .line 175
    invoke-direct {v8, v9, v1, v3, v7}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "pack_indexing_status"

    .line 176
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 177
    invoke-static {v8, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_b

    new-instance v0, Lngw;

    .line 178
    const-string v2, "pack_indexing_status(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.PackIndexingStatus).\n Expected:\n"

    invoke-static {v1, v8, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v6, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_b
    new-instance v1, Ljava/util/HashMap;

    const/4 v3, 0x6

    .line 179
    invoke-direct {v1, v3}, Ljava/util/HashMap;-><init>(I)V

    new-instance v3, Laiw;

    const/16 v23, 0x0

    const/16 v24, 0x1

    .line 180
    const-string v19, "query"

    const-string v20, "TEXT"

    const/16 v21, 0x1

    const/16 v22, 0x1

    move-object/from16 v18, v3

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "query"

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 181
    const-string v19, "user_id"

    const-string v20, "INTEGER"

    const/16 v22, 0x2

    move-object/from16 v18, v3

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v12, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/16 v30, 0x0

    const/16 v31, 0x1

    .line 182
    const-string v26, "week_nbr"

    const-string v27, "INTEGER"

    const/16 v28, 0x1

    const/16 v29, 0x3

    move-object/from16 v25, v3

    invoke-direct/range {v25 .. v31}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "week_nbr"

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    const/4 v12, 0x0

    const/4 v13, 0x1

    .line 183
    const-string v8, "day_of_week"

    const-string v9, "INTEGER"

    const/4 v10, 0x1

    const/4 v11, 0x4

    move-object v7, v3

    invoke-direct/range {v7 .. v13}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "day_of_week"

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 184
    const-string v8, "query_feature"

    const-string v9, "BLOB"

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v7, v3

    invoke-direct/range {v7 .. v13}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "query_feature"

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Laiw;

    .line 185
    const-string v8, "doc_features"

    const-string v9, "BLOB"

    move-object v7, v3

    invoke-direct/range {v7 .. v13}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    const-string v6, "doc_features"

    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/HashSet;

    const/4 v6, 0x0

    .line 186
    invoke-direct {v3, v6}, Ljava/util/HashSet;-><init>(I)V

    new-instance v7, Ljava/util/HashSet;

    .line 187
    invoke-direct {v7, v6}, Ljava/util/HashSet;-><init>(I)V

    new-instance v8, Laiz;

    const-string v9, "q2d"

    .line 188
    invoke-direct {v8, v9, v1, v3, v7}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "q2d"

    .line 189
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v1

    .line 190
    invoke-static {v8, v1}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_c

    new-instance v0, Lngw;

    .line 191
    const-string v2, "q2d(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.QueryDocInfo).\n Expected:\n"

    invoke-static {v1, v8, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v6, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0

    :cond_c
    new-instance v1, Ljava/util/HashMap;

    .line 192
    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    new-instance v2, Laiw;

    const/4 v11, 0x0

    const/4 v12, 0x1

    .line 193
    const-string v7, "uri"

    const-string v8, "TEXT"

    const/4 v9, 0x1

    const/4 v10, 0x1

    move-object v6, v2

    invoke-direct/range {v6 .. v12}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/16 v23, 0x0

    const/16 v24, 0x1

    .line 194
    const-string v19, "thumbnail"

    const-string v20, "BLOB"

    const/16 v21, 0x0

    const/16 v22, 0x0

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v24}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    move-object/from16 v3, v17

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Laiw;

    const/4 v10, 0x0

    const/4 v11, 0x1

    .line 195
    const-string v6, "type"

    const-string v7, "TEXT"

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v5, v2

    invoke-direct/range {v5 .. v11}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/HashSet;

    const/4 v3, 0x0

    .line 196
    invoke-direct {v2, v3}, Ljava/util/HashSet;-><init>(I)V

    new-instance v4, Ljava/util/HashSet;

    .line 197
    invoke-direct {v4, v3}, Ljava/util/HashSet;-><init>(I)V

    new-instance v5, Laiz;

    const-string v6, "media"

    .line 198
    invoke-direct {v5, v6, v1, v2, v4}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    const-string v1, "media"

    .line 199
    invoke-static {v0, v1}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    move-result-object v0

    .line 200
    invoke-static {v5, v0}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    new-instance v1, Lngw;

    .line 201
    const-string v2, "media(com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.Media).\n Expected:\n"

    invoke-static {v0, v5, v2}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v3, v0}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v1

    :cond_d
    new-instance v0, Lngw;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v2, v1}, Lngw;-><init>(ZLjava/lang/String;)V

    return-object v0
.end method
