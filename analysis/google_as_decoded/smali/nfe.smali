.class public final Lnfe;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljio;


# instance fields
.field private final a:Ljin;

.field private b:Lnff;


# direct methods
.method public constructor <init>(Ljin;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lnff;

    .line 5
    .line 6
    invoke-direct {v0}, Lnff;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lnfe;->b:Lnff;

    .line 10
    .line 11
    iput-object p1, p0, Lnfe;->a:Ljin;

    .line 12
    .line 13
    return-void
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
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 2
    .line 3
    new-instance v1, Lnff;

    .line 4
    .line 5
    invoke-direct {v1}, Lnff;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v1, p0, Lnfe;->b:Lnff;

    .line 9
    .line 10
    return-object v0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "People"

    .line 2
    .line 3
    return-object p0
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

.method public final c()[Ljava/lang/String;
    .locals 38

    .line 1
    const-string v36, "People__use_flow_for_callback"

    .line 2
    .line 3
    const-string v37, "People__use_people_db_entities"

    .line 4
    .line 5
    const-string v0, "People__cached_shortcuts_disabled_packages"

    .line 6
    .line 7
    const-string v1, "People__enable_app_search_people_indexing"

    .line 8
    .line 9
    const-string v2, "People__enable_call_log_signals"

    .line 10
    .line 11
    const-string v3, "People__enable_contact_only_contacts"

    .line 12
    .line 13
    const-string v4, "People__enable_contacts"

    .line 14
    .line 15
    const-string v5, "People__enable_contacts_birthday"

    .line 16
    .line 17
    const-string v6, "People__enable_dictation_client"

    .line 18
    .line 19
    const-string v7, "People__enable_hybrid_hotseat_client"

    .line 20
    .line 21
    const-string v8, "People__enable_notification_common"

    .line 22
    .line 23
    const-string v9, "People__enable_notification_signals"

    .line 24
    .line 25
    const-string v10, "People__enable_package_tracker"

    .line 26
    .line 27
    const-string v11, "People__enable_pecan_persistence"

    .line 28
    .line 29
    const-string v12, "People__enable_people_pecan"

    .line 30
    .line 31
    const-string v13, "People__enable_people_search_content"

    .line 32
    .line 33
    const-string v14, "People__enable_priority_suggestion_client"

    .line 34
    .line 35
    const-string v15, "People__enable_profile_signals"

    .line 36
    .line 37
    const-string v16, "People__enable_pwm_contact_info"

    .line 38
    .line 39
    const-string v17, "People__enable_query_scorer"

    .line 40
    .line 41
    const-string v18, "People__enable_sharesheet_client"

    .line 42
    .line 43
    const-string v19, "People__enable_sms_signals"

    .line 44
    .line 45
    const-string v20, "People__event_throttle_seconds"

    .line 46
    .line 47
    const-string v21, "People__hourly_bucket_expiration_days"

    .line 48
    .line 49
    const-string v22, "People__max_contact_count"

    .line 50
    .line 51
    const-string v23, "People__max_per_contact_event_count"

    .line 52
    .line 53
    const-string v24, "People__max_shortcut_count"

    .line 54
    .line 55
    const-string v25, "People__pecan_cell_disabled_packages"

    .line 56
    .line 57
    const-string v26, "People__people_relevance_score_threshold_high"

    .line 58
    .line 59
    const-string v27, "People__people_relevance_score_threshold_medium"

    .line 60
    .line 61
    const-string v28, "People__people_shortcuts_disabled_packages"

    .line 62
    .line 63
    const-string v29, "People__person_rfscore_decay_constant"

    .line 64
    .line 65
    const-string v30, "People__query_app_search_for_contacts"

    .line 66
    .line 67
    const-string v31, "People__query_scorer_jaccard_sim_score_coeff"

    .line 68
    .line 69
    const-string v32, "People__query_scorer_matched_index_penalty_coeff"

    .line 70
    .line 71
    const-string v33, "People__query_scorer_matched_index_score_coeff"

    .line 72
    .line 73
    const-string v34, "People__search_max_people_count"

    .line 74
    .line 75
    const-string v35, "People__use_common_store_for_search"

    .line 76
    .line 77
    filled-new-array/range {v0 .. v37}, [Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    return-object v0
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
.end method

.method public final bridge synthetic d()V
    .locals 11

    .line 1
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 2
    .line 3
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 4
    .line 5
    const-string v2, "People__cached_shortcuts_disabled_packages"

    .line 6
    .line 7
    const-string v3, "com.kakao.talk"

    .line 8
    .line 9
    invoke-interface {v0, v2, v3}, Ljin;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, v1, Lnff;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v0, v1, Lnff;->a:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 18
    .line 19
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 20
    .line 21
    const-string v2, "People__enable_app_search_people_indexing"

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput-boolean v0, v1, Lnff;->b:Z

    .line 29
    .line 30
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 31
    .line 32
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 33
    .line 34
    const-string v2, "People__enable_call_log_signals"

    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    invoke-interface {v0, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    iput-boolean v0, v1, Lnff;->c:Z

    .line 42
    .line 43
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 44
    .line 45
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 46
    .line 47
    const-string v2, "People__enable_contact_only_contacts"

    .line 48
    .line 49
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput-boolean v0, v1, Lnff;->d:Z

    .line 54
    .line 55
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 56
    .line 57
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 58
    .line 59
    const-string v2, "People__enable_contacts"

    .line 60
    .line 61
    invoke-interface {v0, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iput-boolean v0, v1, Lnff;->e:Z

    .line 66
    .line 67
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 68
    .line 69
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 70
    .line 71
    const-string v2, "People__enable_contacts_birthday"

    .line 72
    .line 73
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    iput-boolean v0, v1, Lnff;->f:Z

    .line 78
    .line 79
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 80
    .line 81
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 82
    .line 83
    const-string v2, "People__enable_dictation_client"

    .line 84
    .line 85
    invoke-interface {v0, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    iput-boolean v0, v1, Lnff;->g:Z

    .line 90
    .line 91
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 92
    .line 93
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 94
    .line 95
    const-string v2, "People__enable_hybrid_hotseat_client"

    .line 96
    .line 97
    invoke-interface {v0, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iput-boolean v0, v1, Lnff;->h:Z

    .line 102
    .line 103
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 104
    .line 105
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 106
    .line 107
    const-string v2, "People__enable_notification_common"

    .line 108
    .line 109
    invoke-interface {v0, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    iput-boolean v0, v1, Lnff;->i:Z

    .line 114
    .line 115
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 116
    .line 117
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 118
    .line 119
    const-string v2, "People__enable_notification_signals"

    .line 120
    .line 121
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    iput-boolean v0, v1, Lnff;->j:Z

    .line 126
    .line 127
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 128
    .line 129
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 130
    .line 131
    const-string v2, "People__enable_package_tracker"

    .line 132
    .line 133
    invoke-interface {v0, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    iput-boolean v0, v1, Lnff;->k:Z

    .line 138
    .line 139
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 140
    .line 141
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 142
    .line 143
    const-string v2, "People__enable_pecan_persistence"

    .line 144
    .line 145
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    iput-boolean v0, v1, Lnff;->l:Z

    .line 150
    .line 151
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 152
    .line 153
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 154
    .line 155
    const-string v2, "People__enable_people_pecan"

    .line 156
    .line 157
    invoke-interface {v0, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    iput-boolean v0, v1, Lnff;->m:Z

    .line 162
    .line 163
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 164
    .line 165
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 166
    .line 167
    const-string v2, "People__enable_people_search_content"

    .line 168
    .line 169
    invoke-interface {v0, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    iput-boolean v0, v1, Lnff;->n:Z

    .line 174
    .line 175
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 176
    .line 177
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 178
    .line 179
    const-string v2, "People__enable_priority_suggestion_client"

    .line 180
    .line 181
    invoke-interface {v0, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    iput-boolean v0, v1, Lnff;->o:Z

    .line 186
    .line 187
    iget-object v0, p0, Lnfe;->a:Ljin;

    .line 188
    .line 189
    iget-object v1, p0, Lnfe;->b:Lnff;

    .line 190
    .line 191
    const-string v2, "People__enable_profile_signals"

    .line 192
    .line 193
    invoke-interface {v0, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    iput-boolean v0, v1, Lnff;->p:Z

    .line 198
    .line 199
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 200
    .line 201
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 202
    .line 203
    const-string v2, "People__enable_pwm_contact_info"

    .line 204
    .line 205
    invoke-interface {v1, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    iput-boolean v1, v0, Lnff;->q:Z

    .line 210
    .line 211
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 212
    .line 213
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 214
    .line 215
    const-string v2, "People__enable_query_scorer"

    .line 216
    .line 217
    invoke-interface {v1, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    iput-boolean v1, v0, Lnff;->r:Z

    .line 222
    .line 223
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 224
    .line 225
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 226
    .line 227
    const-string v2, "People__enable_sharesheet_client"

    .line 228
    .line 229
    invoke-interface {v1, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    iput-boolean v1, v0, Lnff;->s:Z

    .line 234
    .line 235
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 236
    .line 237
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 238
    .line 239
    const-string v2, "People__enable_sms_signals"

    .line 240
    .line 241
    invoke-interface {v1, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    iput-boolean v1, v0, Lnff;->t:Z

    .line 246
    .line 247
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 248
    .line 249
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 250
    .line 251
    const-string v2, "People__event_throttle_seconds"

    .line 252
    .line 253
    const-wide/16 v5, 0x12c

    .line 254
    .line 255
    invoke-interface {v1, v2, v5, v6}, Ljin;->d(Ljava/lang/String;J)J

    .line 256
    .line 257
    .line 258
    move-result-wide v1

    .line 259
    iput-wide v1, v0, Lnff;->u:J

    .line 260
    .line 261
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 262
    .line 263
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 264
    .line 265
    const-string v2, "People__hourly_bucket_expiration_days"

    .line 266
    .line 267
    const-wide/16 v7, 0xe

    .line 268
    .line 269
    invoke-interface {v1, v2, v7, v8}, Ljin;->d(Ljava/lang/String;J)J

    .line 270
    .line 271
    .line 272
    move-result-wide v1

    .line 273
    iput-wide v1, v0, Lnff;->v:J

    .line 274
    .line 275
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 276
    .line 277
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 278
    .line 279
    const-string v2, "People__max_contact_count"

    .line 280
    .line 281
    const-wide/16 v7, 0x3e8

    .line 282
    .line 283
    invoke-interface {v1, v2, v7, v8}, Ljin;->d(Ljava/lang/String;J)J

    .line 284
    .line 285
    .line 286
    move-result-wide v1

    .line 287
    iput-wide v1, v0, Lnff;->w:J

    .line 288
    .line 289
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 290
    .line 291
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 292
    .line 293
    const-string v2, "People__max_per_contact_event_count"

    .line 294
    .line 295
    const-wide/16 v7, 0x64

    .line 296
    .line 297
    invoke-interface {v1, v2, v7, v8}, Ljin;->d(Ljava/lang/String;J)J

    .line 298
    .line 299
    .line 300
    move-result-wide v1

    .line 301
    iput-wide v1, v0, Lnff;->x:J

    .line 302
    .line 303
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 304
    .line 305
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 306
    .line 307
    const-string v2, "People__max_shortcut_count"

    .line 308
    .line 309
    invoke-interface {v1, v2, v5, v6}, Ljin;->d(Ljava/lang/String;J)J

    .line 310
    .line 311
    .line 312
    move-result-wide v1

    .line 313
    iput-wide v1, v0, Lnff;->y:J

    .line 314
    .line 315
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 316
    .line 317
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 318
    .line 319
    const-string v2, "People__pecan_cell_disabled_packages"

    .line 320
    .line 321
    const-string v5, "com.snapchat.android,org.thoughtcrime.securesms"

    .line 322
    .line 323
    invoke-interface {v1, v2, v5}, Ljin;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    iput-object v1, v0, Lnff;->z:Ljava/lang/String;

    .line 328
    .line 329
    iget-object v0, v0, Lnff;->z:Ljava/lang/String;

    .line 330
    .line 331
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 332
    .line 333
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 334
    .line 335
    const-string v2, "People__people_relevance_score_threshold_high"

    .line 336
    .line 337
    const-wide v5, 0x3fd999999999999aL    # 0.4

    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    invoke-interface {v1, v2, v5, v6}, Ljin;->c(Ljava/lang/String;D)D

    .line 343
    .line 344
    .line 345
    move-result-wide v1

    .line 346
    iput-wide v1, v0, Lnff;->A:D

    .line 347
    .line 348
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 349
    .line 350
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 351
    .line 352
    const-string v2, "People__people_relevance_score_threshold_medium"

    .line 353
    .line 354
    const-wide v7, 0x3fc999999999999aL    # 0.2

    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    invoke-interface {v1, v2, v7, v8}, Ljin;->c(Ljava/lang/String;D)D

    .line 360
    .line 361
    .line 362
    move-result-wide v1

    .line 363
    iput-wide v1, v0, Lnff;->B:D

    .line 364
    .line 365
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 366
    .line 367
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 368
    .line 369
    const-string v2, "People__people_shortcuts_disabled_packages"

    .line 370
    .line 371
    const-string v9, "com.nextdoor,com.hotelscombined.mobile,com.spotify.music,com.ebay.mobile"

    .line 372
    .line 373
    invoke-interface {v1, v2, v9}, Ljin;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v1

    .line 377
    iput-object v1, v0, Lnff;->C:Ljava/lang/String;

    .line 378
    .line 379
    iget-object v0, v0, Lnff;->C:Ljava/lang/String;

    .line 380
    .line 381
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 382
    .line 383
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 384
    .line 385
    const-string v2, "People__person_rfscore_decay_constant"

    .line 386
    .line 387
    const-wide v9, 0x3feffffbce4217d3L    # 0.999998

    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    invoke-interface {v1, v2, v9, v10}, Ljin;->c(Ljava/lang/String;D)D

    .line 393
    .line 394
    .line 395
    move-result-wide v1

    .line 396
    iput-wide v1, v0, Lnff;->D:D

    .line 397
    .line 398
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 399
    .line 400
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 401
    .line 402
    const-string v2, "People__query_app_search_for_contacts"

    .line 403
    .line 404
    invoke-interface {v1, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    iput-boolean v1, v0, Lnff;->E:Z

    .line 409
    .line 410
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 411
    .line 412
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 413
    .line 414
    const-string v2, "People__query_scorer_jaccard_sim_score_coeff"

    .line 415
    .line 416
    invoke-interface {v1, v2, v5, v6}, Ljin;->c(Ljava/lang/String;D)D

    .line 417
    .line 418
    .line 419
    move-result-wide v1

    .line 420
    iput-wide v1, v0, Lnff;->F:D

    .line 421
    .line 422
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 423
    .line 424
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 425
    .line 426
    const-string v2, "People__query_scorer_matched_index_penalty_coeff"

    .line 427
    .line 428
    const-wide v5, 0x3fb999999999999aL    # 0.1

    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    invoke-interface {v1, v2, v5, v6}, Ljin;->c(Ljava/lang/String;D)D

    .line 434
    .line 435
    .line 436
    move-result-wide v1

    .line 437
    iput-wide v1, v0, Lnff;->G:D

    .line 438
    .line 439
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 440
    .line 441
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 442
    .line 443
    const-string v2, "People__query_scorer_matched_index_score_coeff"

    .line 444
    .line 445
    invoke-interface {v1, v2, v7, v8}, Ljin;->c(Ljava/lang/String;D)D

    .line 446
    .line 447
    .line 448
    move-result-wide v1

    .line 449
    iput-wide v1, v0, Lnff;->H:D

    .line 450
    .line 451
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 452
    .line 453
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 454
    .line 455
    const-string v2, "People__search_max_people_count"

    .line 456
    .line 457
    const-wide/16 v5, 0x5

    .line 458
    .line 459
    invoke-interface {v1, v2, v5, v6}, Ljin;->d(Ljava/lang/String;J)J

    .line 460
    .line 461
    .line 462
    move-result-wide v1

    .line 463
    iput-wide v1, v0, Lnff;->I:J

    .line 464
    .line 465
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 466
    .line 467
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 468
    .line 469
    const-string v2, "People__use_common_store_for_search"

    .line 470
    .line 471
    invoke-interface {v1, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 472
    .line 473
    .line 474
    move-result v1

    .line 475
    iput-boolean v1, v0, Lnff;->J:Z

    .line 476
    .line 477
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 478
    .line 479
    iget-object v1, p0, Lnfe;->a:Ljin;

    .line 480
    .line 481
    const-string v2, "People__use_flow_for_callback"

    .line 482
    .line 483
    invoke-interface {v1, v2, v4}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 484
    .line 485
    .line 486
    move-result v1

    .line 487
    iput-boolean v1, v0, Lnff;->K:Z

    .line 488
    .line 489
    iget-object v0, p0, Lnfe;->b:Lnff;

    .line 490
    .line 491
    iget-object p0, p0, Lnfe;->a:Ljin;

    .line 492
    .line 493
    const-string v1, "People__use_people_db_entities"

    .line 494
    .line 495
    invoke-interface {p0, v1, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 496
    .line 497
    .line 498
    move-result p0

    .line 499
    iput-boolean p0, v0, Lnff;->L:Z

    .line 500
    .line 501
    return-void
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
.end method
