.class public final Licj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Licd;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lkzi;

.field private final c:Lhuz;

.field private final d:Lhgz;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lhgz;Lkzi;Lhuz;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Licj;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Licj;->d:Lhgz;

    .line 7
    .line 8
    iput-object p3, p0, Licj;->b:Lkzi;

    .line 9
    .line 10
    iput-object p4, p0, Licj;->c:Lhuz;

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
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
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
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method


# virtual methods
.method public final a()Lman;
    .locals 2

    .line 1
    iget-object v0, p0, Licj;->a:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "gms_icing_mdd_shared_files"

    .line 4
    .line 5
    iget-object p0, p0, Licj;->b:Lkzi;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lgsc;->r(Landroid/content/Context;Ljava/lang/String;Lkzi;)Landroid/content/SharedPreferences;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final c()Lman;
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Licj;->a:Landroid/content/Context;

    .line 7
    .line 8
    const-string v2, "gms_icing_mdd_shared_files"

    .line 9
    .line 10
    iget-object v3, p0, Licj;->b:Lkzi;

    .line 11
    .line 12
    invoke-static {v1, v2, v3}, Lgsc;->r(Landroid/content/Context;Ljava/lang/String;Lkzi;)Landroid/content/SharedPreferences;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const/4 v3, 0x0

    .line 29
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Ljava/lang/String;

    .line 40
    .line 41
    :try_start_0
    iget-object v5, p0, Licj;->a:Landroid/content/Context;

    .line 42
    .line 43
    invoke-static {v4, v5}, Lgsc;->D(Ljava/lang/String;Landroid/content/Context;)Lhvw;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lign; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catch_0
    move-exception v5

    .line 52
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    const-string v7, "Failed to deserialize newFileKey:"

    .line 57
    .line 58
    invoke-virtual {v7, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-static {v5, v6}, Liey;->k(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const-string v5, "|"

    .line 66
    .line 67
    invoke-static {v5}, Lmjx;->f(Ljava/lang/String;)Lmjx;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v5, v4}, Lmjx;->c(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 76
    .line 77
    .line 78
    if-nez v3, :cond_0

    .line 79
    .line 80
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    :cond_0
    invoke-interface {v3, v4}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    if-eqz v3, :cond_2

    .line 89
    .line 90
    invoke-interface {v3}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 91
    .line 92
    .line 93
    :cond_2
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0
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

.method public final d()Lman;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "Fail to set target version "

    .line 4
    .line 5
    const-string v3, "Failed to commit migration version to disk. Fail to set target version to "

    .line 6
    .line 7
    iget-object v0, v1, Licj;->a:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {v0}, Lhgz;->d(Landroid/content/Context;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_d

    .line 14
    .line 15
    iget-object v0, v1, Licj;->c:Lhuz;

    .line 16
    .line 17
    invoke-interface {v0}, Lhuz;->t()V

    .line 18
    .line 19
    .line 20
    iget-object v0, v1, Licj;->a:Landroid/content/Context;

    .line 21
    .line 22
    sget-object v5, Lian;->c:Lian;

    .line 23
    .line 24
    invoke-static {v0}, Lhgz;->g(Landroid/content/Context;)Lian;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget v6, v5, Lian;->d:I

    .line 29
    .line 30
    iget v7, v0, Lian;->d:I

    .line 31
    .line 32
    const/4 v8, 0x1

    .line 33
    if-ne v6, v7, :cond_0

    .line 34
    .line 35
    move v4, v8

    .line 36
    goto/16 :goto_6

    .line 37
    .line 38
    :cond_0
    const-string v9, "SharedFilesMetadata"

    .line 39
    .line 40
    const-string v10, "."

    .line 41
    .line 42
    if-ge v6, v7, :cond_2

    .line 43
    .line 44
    filled-new-array {v9, v0, v5}, [Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const-string v3, "%s Cannot migrate back from value %s to %s. Clear everything!"

    .line 49
    .line 50
    invoke-static {v3, v2}, Liey;->f(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance v2, Ljava/lang/Exception;

    .line 54
    .line 55
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    new-instance v6, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    const-string v7, "Downgraded file key from "

    .line 66
    .line 67
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v0, " to "

    .line 74
    .line 75
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-direct {v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    iget-object v0, v1, Licj;->a:Landroid/content/Context;

    .line 92
    .line 93
    invoke-static {v0, v5}, Lhgz;->e(Landroid/content/Context;Lian;)Z

    .line 94
    .line 95
    .line 96
    :cond_1
    :goto_0
    const/4 v4, 0x0

    .line 97
    goto/16 :goto_6

    .line 98
    .line 99
    :cond_2
    add-int/2addr v7, v8

    .line 100
    :goto_1
    :try_start_0
    iget v0, v5, Lian;->d:I

    .line 101
    .line 102
    if-gt v7, v0, :cond_a

    .line 103
    .line 104
    invoke-static {v7}, Lian;->a(I)Lian;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v0}, Lian;->ordinal()I

    .line 109
    .line 110
    .line 111
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 112
    const-string v11, "%s: Unable to read sharedFile from shared preferences."

    .line 113
    .line 114
    const-string v12, "%s Failed to deserialize file key %s, remove and continue."

    .line 115
    .line 116
    const-string v13, "Failed to commit migration metadata to disk"

    .line 117
    .line 118
    const-string v14, "gms_icing_mdd_shared_files"

    .line 119
    .line 120
    if-eq v6, v8, :cond_6

    .line 121
    .line 122
    const/4 v15, 0x2

    .line 123
    if-ne v6, v15, :cond_5

    .line 124
    .line 125
    :try_start_1
    sget v0, Liey;->a:I

    .line 126
    .line 127
    iget-object v0, v1, Licj;->a:Landroid/content/Context;

    .line 128
    .line 129
    iget-object v6, v1, Licj;->b:Lkzi;

    .line 130
    .line 131
    invoke-static {v0, v14, v6}, Lgsc;->r(Landroid/content/Context;Ljava/lang/String;Lkzi;)Landroid/content/SharedPreferences;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    invoke-interface {v0}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    .line 140
    .line 141
    .line 142
    move-result-object v14

    .line 143
    invoke-interface {v14}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 144
    .line 145
    .line 146
    move-result-object v14

    .line 147
    invoke-interface {v14}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object v14

    .line 151
    :goto_2
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v15

    .line 155
    if-eqz v15, :cond_4

    .line 156
    .line 157
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v15

    .line 161
    check-cast v15, Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 162
    .line 163
    :try_start_2
    iget-object v8, v1, Licj;->a:Landroid/content/Context;

    .line 164
    .line 165
    invoke-static {v15, v8}, Lgsc;->D(Ljava/lang/String;Landroid/content/Context;)Lhvw;

    .line 166
    .line 167
    .line 168
    move-result-object v8
    :try_end_2
    .catch Lign; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 169
    :try_start_3
    sget-object v16, Lhvy;->a:Lhvy;

    .line 170
    .line 171
    invoke-virtual/range {v16 .. v16}, Lmnz;->getParserForType()Lmpr;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    invoke-static {v0, v15, v4}, Lgsc;->t(Landroid/content/SharedPreferences;Ljava/lang/String;Lmpr;)Lmpk;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    check-cast v4, Lhvy;

    .line 180
    .line 181
    if-nez v4, :cond_3

    .line 182
    .line 183
    invoke-static {v11, v9}, Liey;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v6, v15}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 187
    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_3
    invoke-static {v6, v15}, Lgsc;->w(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-static {v8}, Lgsc;->B(Lhvw;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v8

    .line 197
    invoke-static {v6, v8, v4}, Lgsc;->x(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Lmpk;)V

    .line 198
    .line 199
    .line 200
    goto :goto_3

    .line 201
    :catch_0
    invoke-static {v12, v9, v15}, Liey;->e(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    invoke-interface {v6, v15}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 205
    .line 206
    .line 207
    :goto_3
    const/4 v8, 0x1

    .line 208
    goto :goto_2

    .line 209
    :cond_4
    invoke-interface {v6}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-nez v0, :cond_9

    .line 214
    .line 215
    invoke-static {v13}, Liey;->c(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    new-instance v0, Ljava/lang/Exception;

    .line 219
    .line 220
    const-string v4, "Migrate to ChecksumOnly failed."

    .line 221
    .line 222
    invoke-direct {v0, v4}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    goto/16 :goto_5

    .line 226
    .line 227
    :cond_5
    new-instance v4, Ljava/lang/UnsupportedOperationException;

    .line 228
    .line 229
    invoke-virtual {v0}, Lian;->name()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    new-instance v6, Ljava/lang/StringBuilder;

    .line 234
    .line 235
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 236
    .line 237
    .line 238
    const-string v7, "Upgrade to version "

    .line 239
    .line 240
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    const-string v0, "not supported!"

    .line 247
    .line 248
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-direct {v4, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    throw v4

    .line 259
    :cond_6
    sget v0, Liey;->a:I

    .line 260
    .line 261
    iget-object v0, v1, Licj;->a:Landroid/content/Context;

    .line 262
    .line 263
    iget-object v4, v1, Licj;->b:Lkzi;

    .line 264
    .line 265
    invoke-static {v0, v14, v4}, Lgsc;->r(Landroid/content/Context;Ljava/lang/String;Lkzi;)Landroid/content/SharedPreferences;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    invoke-interface {v0}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    .line 274
    .line 275
    .line 276
    move-result-object v6

    .line 277
    invoke-interface {v6}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 282
    .line 283
    .line 284
    move-result-object v6

    .line 285
    :goto_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 286
    .line 287
    .line 288
    move-result v8

    .line 289
    if-eqz v8, :cond_8

    .line 290
    .line 291
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v8

    .line 295
    check-cast v8, Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 296
    .line 297
    :try_start_4
    iget-object v14, v1, Licj;->a:Landroid/content/Context;

    .line 298
    .line 299
    invoke-static {v8, v14}, Lgsc;->D(Ljava/lang/String;Landroid/content/Context;)Lhvw;

    .line 300
    .line 301
    .line 302
    move-result-object v14
    :try_end_4
    .catch Lign; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 303
    :try_start_5
    sget-object v15, Lhvy;->a:Lhvy;

    .line 304
    .line 305
    invoke-virtual {v15}, Lmnz;->getParserForType()Lmpr;

    .line 306
    .line 307
    .line 308
    move-result-object v15

    .line 309
    invoke-static {v0, v8, v15}, Lgsc;->t(Landroid/content/SharedPreferences;Ljava/lang/String;Lmpr;)Lmpk;

    .line 310
    .line 311
    .line 312
    move-result-object v15

    .line 313
    check-cast v15, Lhvy;

    .line 314
    .line 315
    if-nez v15, :cond_7

    .line 316
    .line 317
    invoke-static {v11, v9}, Liey;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    invoke-interface {v4, v8}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 321
    .line 322
    .line 323
    goto :goto_4

    .line 324
    :cond_7
    invoke-static {v4, v8}, Lgsc;->w(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    invoke-static {v14}, Lgsc;->C(Lhvw;)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v8

    .line 331
    invoke-static {v4, v8, v15}, Lgsc;->x(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Lmpk;)V

    .line 332
    .line 333
    .line 334
    goto :goto_4

    .line 335
    :catch_1
    invoke-static {v12, v9, v8}, Liey;->e(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 336
    .line 337
    .line 338
    invoke-interface {v4, v8}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 339
    .line 340
    .line 341
    goto :goto_4

    .line 342
    :cond_8
    invoke-interface {v4}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 343
    .line 344
    .line 345
    move-result v0

    .line 346
    if-nez v0, :cond_9

    .line 347
    .line 348
    invoke-static {v13}, Liey;->c(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    new-instance v0, Ljava/lang/Exception;

    .line 352
    .line 353
    const-string v4, "Migrate to DownloadTransform failed."

    .line 354
    .line 355
    invoke-direct {v0, v4}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 356
    .line 357
    .line 358
    :goto_5
    iget-object v0, v1, Licj;->a:Landroid/content/Context;

    .line 359
    .line 360
    invoke-static {v0}, Lhgz;->g(Landroid/content/Context;)Lian;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    iget v0, v0, Lian;->d:I

    .line 365
    .line 366
    iget v4, v5, Lian;->d:I

    .line 367
    .line 368
    if-eq v0, v4, :cond_1

    .line 369
    .line 370
    iget-object v0, v1, Licj;->a:Landroid/content/Context;

    .line 371
    .line 372
    invoke-static {v0, v5}, Lhgz;->e(Landroid/content/Context;Lian;)Z

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    if-nez v0, :cond_1

    .line 377
    .line 378
    invoke-static {v5, v3, v10}, Lbfn;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    invoke-static {v0}, Liey;->c(Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    new-instance v0, Ljava/lang/Exception;

    .line 386
    .line 387
    invoke-static {v5, v2, v10}, Lbfn;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    goto/16 :goto_0

    .line 395
    .line 396
    :cond_9
    :try_start_6
    iget-object v0, v1, Licj;->a:Landroid/content/Context;

    .line 397
    .line 398
    invoke-static {v7}, Lian;->a(I)Lian;

    .line 399
    .line 400
    .line 401
    move-result-object v4

    .line 402
    invoke-static {v0, v4}, Lhgz;->e(Landroid/content/Context;Lian;)Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 403
    .line 404
    .line 405
    add-int/lit8 v7, v7, 0x1

    .line 406
    .line 407
    const/4 v8, 0x1

    .line 408
    goto/16 :goto_1

    .line 409
    .line 410
    :cond_a
    iget-object v0, v1, Licj;->a:Landroid/content/Context;

    .line 411
    .line 412
    invoke-static {v0}, Lhgz;->g(Landroid/content/Context;)Lian;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    iget v0, v0, Lian;->d:I

    .line 417
    .line 418
    iget v4, v5, Lian;->d:I

    .line 419
    .line 420
    if-eq v0, v4, :cond_b

    .line 421
    .line 422
    iget-object v0, v1, Licj;->a:Landroid/content/Context;

    .line 423
    .line 424
    invoke-static {v0, v5}, Lhgz;->e(Landroid/content/Context;Lian;)Z

    .line 425
    .line 426
    .line 427
    move-result v0

    .line 428
    if-nez v0, :cond_b

    .line 429
    .line 430
    invoke-static {v5, v3, v10}, Lbfn;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    invoke-static {v0}, Liey;->c(Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    new-instance v0, Ljava/lang/Exception;

    .line 438
    .line 439
    invoke-static {v5, v2, v10}, Lbfn;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    :cond_b
    const/4 v4, 0x1

    .line 447
    :goto_6
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 448
    .line 449
    .line 450
    move-result-object v0

    .line 451
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    return-object v0

    .line 456
    :catchall_0
    move-exception v0

    .line 457
    iget-object v4, v1, Licj;->a:Landroid/content/Context;

    .line 458
    .line 459
    invoke-static {v4}, Lhgz;->g(Landroid/content/Context;)Lian;

    .line 460
    .line 461
    .line 462
    move-result-object v4

    .line 463
    iget v4, v4, Lian;->d:I

    .line 464
    .line 465
    iget v6, v5, Lian;->d:I

    .line 466
    .line 467
    if-eq v4, v6, :cond_c

    .line 468
    .line 469
    iget-object v1, v1, Licj;->a:Landroid/content/Context;

    .line 470
    .line 471
    invoke-static {v1, v5}, Lhgz;->e(Landroid/content/Context;Lian;)Z

    .line 472
    .line 473
    .line 474
    move-result v1

    .line 475
    if-nez v1, :cond_c

    .line 476
    .line 477
    invoke-static {v5, v3, v10}, Lbfn;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v1

    .line 481
    invoke-static {v1}, Liey;->c(Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    new-instance v1, Ljava/lang/Exception;

    .line 485
    .line 486
    invoke-static {v5, v2, v10}, Lbfn;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v2

    .line 490
    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 491
    .line 492
    .line 493
    :cond_c
    throw v0

    .line 494
    :cond_d
    sget v0, Liey;->a:I

    .line 495
    .line 496
    iget-object v0, v1, Licj;->a:Landroid/content/Context;

    .line 497
    .line 498
    invoke-static {v0}, Lhgz;->f(Landroid/content/Context;)V

    .line 499
    .line 500
    .line 501
    iget-object v0, v1, Licj;->a:Landroid/content/Context;

    .line 502
    .line 503
    iget-object v1, v1, Licj;->c:Lhuz;

    .line 504
    .line 505
    invoke-interface {v1}, Lhuz;->t()V

    .line 506
    .line 507
    .line 508
    sget-object v1, Lian;->c:Lian;

    .line 509
    .line 510
    invoke-static {v0, v1}, Lhgz;->e(Landroid/content/Context;Lian;)Z

    .line 511
    .line 512
    .line 513
    const/4 v0, 0x0

    .line 514
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    return-object v0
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

.method public final e(Lhvw;)Lman;
    .locals 1

    .line 1
    new-instance v0, Llmy;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Llmy;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Licj;->f(Llhz;)Lman;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance v0, Lici;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Lici;-><init>(Lhvw;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, Llzj;->a:Llzj;

    .line 16
    .line 17
    invoke-static {p0, v0, p1}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final f(Llhz;)Lman;
    .locals 5

    .line 1
    iget-object v0, p0, Licj;->a:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "gms_icing_mdd_shared_files"

    .line 4
    .line 5
    iget-object v2, p0, Licj;->b:Lkzi;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lgsc;->r(Landroid/content/Context;Ljava/lang/String;Lkzi;)Landroid/content/SharedPreferences;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Llgu;

    .line 12
    .line 13
    invoke-direct {v1}, Llgu;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Llhz;->br()Llnq;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lhvw;

    .line 31
    .line 32
    iget-object v3, p0, Licj;->a:Landroid/content/Context;

    .line 33
    .line 34
    invoke-static {v2, v3}, Lgsc;->E(Lhvw;Landroid/content/Context;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    sget-object v4, Lhvy;->a:Lhvy;

    .line 39
    .line 40
    invoke-virtual {v4}, Lmnz;->getParserForType()Lmpr;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-static {v0, v3, v4}, Lgsc;->t(Landroid/content/SharedPreferences;Ljava/lang/String;Lmpr;)Lmpk;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Lhvy;

    .line 49
    .line 50
    if-eqz v3, :cond_0

    .line 51
    .line 52
    invoke-virtual {v1, v2, v3}, Llgu;->h(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {v1}, Llgu;->d()Llgy;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final g(Lhvw;)Lman;
    .locals 2

    .line 1
    iget-object v0, p0, Licj;->a:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, Licj;->b:Lkzi;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lgsc;->E(Lhvw;Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v1, "gms_icing_mdd_shared_files"

    .line 10
    .line 11
    invoke-static {v0, v1, p0}, Lgsc;->r(Landroid/content/Context;Ljava/lang/String;Lkzi;)Landroid/content/SharedPreferences;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0, p1}, Lgsc;->y(Landroid/content/SharedPreferences;Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final h(Lhvw;Lhvy;)Lman;
    .locals 2

    .line 1
    iget-object v0, p0, Licj;->a:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p0, p0, Licj;->b:Lkzi;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lgsc;->E(Lhvw;Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v1, "gms_icing_mdd_shared_files"

    .line 10
    .line 11
    invoke-static {v0, v1, p0}, Lgsc;->r(Landroid/content/Context;Ljava/lang/String;Lkzi;)Landroid/content/SharedPreferences;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0, p1, p2}, Lgsc;->z(Landroid/content/SharedPreferences;Ljava/lang/String;Lmpk;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method
