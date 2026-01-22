.class public final synthetic Lhwy;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Z

.field public final synthetic c:Lmns;

.field public final synthetic d:Lnzn;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;ZLnzn;Lmns;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhwy;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-boolean p2, p0, Lhwy;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lhwy;->d:Lnzn;

    .line 9
    .line 10
    iput-object p4, p0, Lhwy;->c:Lmns;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 14

    .line 1
    iget-object v0, p0, Lhwy;->d:Lnzn;

    .line 2
    .line 3
    iget-object v1, p0, Lhwy;->a:Ljava/util/List;

    .line 4
    .line 5
    check-cast p1, Llgy;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_6

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lhvh;

    .line 22
    .line 23
    invoke-virtual {p1, v2}, Llgy;->containsKey(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-nez v3, :cond_1

    .line 28
    .line 29
    invoke-static {}, Lhuu;->a()Lkob;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    sget-object p1, Lhut;->A:Lhut;

    .line 34
    .line 35
    iput-object p1, p0, Lkob;->d:Ljava/lang/Object;

    .line 36
    .line 37
    const-string p1, "getDataFileUris() resolved to null"

    .line 38
    .line 39
    iput-object p1, p0, Lkob;->c:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {p0}, Lkob;->a()Lhuu;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    goto/16 :goto_2

    .line 50
    .line 51
    :cond_1
    invoke-virtual {p1, v2}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Landroid/net/Uri;

    .line 56
    .line 57
    :try_start_0
    invoke-static {v2}, Lhjl;->m(Lhvh;)Z

    .line 58
    .line 59
    .line 60
    move-result v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    iget-object v5, p0, Lhwy;->c:Lmns;

    .line 62
    .line 63
    if-eqz v4, :cond_3

    .line 64
    .line 65
    iget-boolean v4, p0, Lhwy;->b:Z

    .line 66
    .line 67
    if-nez v4, :cond_3

    .line 68
    .line 69
    :try_start_1
    invoke-virtual {v0, v3}, Lnzn;->p(Landroid/net/Uri;)Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-eqz v4, :cond_3

    .line 74
    .line 75
    invoke-virtual {v3}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    if-eqz v2, :cond_0

    .line 80
    .line 81
    invoke-static {v0, v3, v2}, Lhxj;->q(Lnzn;Landroid/net/Uri;Ljava/lang/String;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    iget-object v4, v5, Lmns;->b:Lmnz;

    .line 86
    .line 87
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    if-nez v4, :cond_2

    .line 92
    .line 93
    invoke-virtual {v5}, Lmns;->o()V

    .line 94
    .line 95
    .line 96
    :cond_2
    iget-object v4, v5, Lmns;->b:Lmnz;

    .line 97
    .line 98
    check-cast v4, Lhug;

    .line 99
    .line 100
    sget-object v5, Lhug;->a:Lhug;

    .line 101
    .line 102
    invoke-virtual {v4}, Lhug;->a()V

    .line 103
    .line 104
    .line 105
    iget-object v4, v4, Lhug;->h:Lmoo;

    .line 106
    .line 107
    invoke-static {v2, v4}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_3
    iget-object v6, v2, Lhvh;->c:Ljava/lang/String;

    .line 112
    .line 113
    iget-wide v7, v2, Lhvh;->e:J

    .line 114
    .line 115
    iget-wide v9, v2, Lhvh;->j:J

    .line 116
    .line 117
    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v11

    .line 121
    iget v4, v2, Lhvh;->b:I

    .line 122
    .line 123
    and-int/lit16 v4, v4, 0x2000

    .line 124
    .line 125
    if-eqz v4, :cond_4

    .line 126
    .line 127
    iget-object v2, v2, Lhvh;->q:Lmmm;

    .line 128
    .line 129
    if-nez v2, :cond_5

    .line 130
    .line 131
    sget-object v2, Lmmm;->a:Lmmm;

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_4
    const/4 v2, 0x0

    .line 135
    :cond_5
    :goto_1
    move-object v12, v2

    .line 136
    const/4 v13, 0x1

    .line 137
    invoke-static/range {v6 .. v13}, Lhxj;->k(Ljava/lang/String;JJLjava/lang/String;Lmmm;Z)Lhue;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v5, v2}, Lmns;->R(Lhue;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 142
    .line 143
    .line 144
    goto/16 :goto_0

    .line 145
    .line 146
    :catch_0
    move-exception v2

    .line 147
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    const-string v4, "Failed to list files under directory:"

    .line 156
    .line 157
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    invoke-static {v2, v3}, Liey;->k(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    goto/16 :goto_0

    .line 165
    .line 166
    :cond_6
    sget-object p0, Lmai;->a:Lman;

    .line 167
    .line 168
    :goto_2
    return-object p0
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
