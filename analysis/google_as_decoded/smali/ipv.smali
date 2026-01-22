.class public final Lipv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Limj;


# instance fields
.field public final a:Ljava/util/Map;

.field private final b:Lkza;

.field private final d:Lpac;


# direct methods
.method public constructor <init>(Lpac;Lkza;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lipv;->a:Ljava/util/Map;

    .line 10
    .line 11
    iput-object p1, p0, Lipv;->d:Lpac;

    .line 12
    .line 13
    iput-object p2, p0, Lipv;->b:Lkza;

    .line 14
    .line 15
    return-void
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
.end method


# virtual methods
.method public final a(Ljava/io/File;I)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget v2, Lily;->c:I

    .line 17
    .line 18
    new-instance v2, Likq;

    .line 19
    .line 20
    invoke-direct {v2, v0, v1}, Likq;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lipv;->d:Lpac;

    .line 24
    .line 25
    :try_start_0
    iget-object v0, p0, Lpac;->a:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lips;

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Lips;->c(Lily;)Linc;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    check-cast v0, Likw;

    .line 36
    .line 37
    iget-object v0, v0, Likw;->a:Ljava/lang/String;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v0, 0x0

    .line 41
    :goto_0
    iget-object v1, p0, Lpac;->a:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, Lips;

    .line 44
    .line 45
    iget-object v1, v1, Lips;->n:Likh;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Likh;->a(Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    const/4 v1, 0x2

    .line 52
    if-ne v0, v1, :cond_1

    .line 53
    .line 54
    iget-object v0, p0, Lpac;->a:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, Lips;

    .line 57
    .line 58
    iget-object v0, v0, Lips;->i:Lipv;

    .line 59
    .line 60
    invoke-virtual {v0, p1}, Lipv;->b(Ljava/io/File;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_1

    .line 65
    .line 66
    iget-object v0, p0, Lpac;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Lips;

    .line 69
    .line 70
    iget-object v0, v0, Lips;->e:Lioh;

    .line 71
    .line 72
    invoke-interface {v0, v2}, Lioh;->a(Lily;)Liog;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Linz;

    .line 77
    .line 78
    iget v0, v0, Linz;->d:I

    .line 79
    .line 80
    if-nez v0, :cond_1

    .line 81
    .line 82
    iget-object v0, p0, Lpac;->a:Ljava/lang/Object;

    .line 83
    .line 84
    sget-object v1, Lits;->i:Lits;

    .line 85
    .line 86
    check-cast v0, Lips;

    .line 87
    .line 88
    const/4 v3, 0x1

    .line 89
    invoke-virtual {v0, v2, v1, v3}, Lips;->r(Lily;Lits;Z)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :catch_0
    move-exception v0

    .line 94
    sget-object v1, Lilj;->a:Llph;

    .line 95
    .line 96
    invoke-virtual {v1}, Llns;->g()Lloq;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    check-cast v1, Llpe;

    .line 101
    .line 102
    invoke-interface {v1, v0}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Llpe;

    .line 107
    .line 108
    const-string v1, "onFileRefChanged"

    .line 109
    .line 110
    const/16 v3, 0x5d8

    .line 111
    .line 112
    const-string v4, "com/google/android/libraries/micore/superpacks/gc/FileManager$FileRefTableListener"

    .line 113
    .line 114
    const-string v5, "FileManager.java"

    .line 115
    .line 116
    invoke-interface {v0, v4, v1, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Llpe;

    .line 121
    .line 122
    const-string v1, "Failed to delete released file %s"

    .line 123
    .line 124
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_1
    :goto_1
    iget-object p0, p0, Lpac;->a:Ljava/lang/Object;

    .line 128
    .line 129
    new-instance p1, Lipr;

    .line 130
    .line 131
    invoke-direct {p1, v2, p2}, Lipr;-><init>(Lily;I)V

    .line 132
    .line 133
    .line 134
    check-cast p0, Lips;

    .line 135
    .line 136
    iget-object p0, p0, Lips;->j:Lilm;

    .line 137
    .line 138
    invoke-virtual {p0, p1}, Lilm;->c(Lihn;)V

    .line 139
    .line 140
    .line 141
    return-void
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
.end method

.method public final b(Ljava/io/File;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lipv;->a:Ljava/util/Map;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lipv;->a:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    monitor-exit v0

    .line 11
    return p0

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    throw p0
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

.method public final v(Ljava/io/PrintWriter;Z)V
    .locals 8

    .line 1
    invoke-static {}, Limq;->a()Limp;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x7c

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Limp;->b(C)V

    .line 8
    .line 9
    .line 10
    const-string v1, "## Referenced files"

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "namespace"

    .line 16
    .line 17
    invoke-static {}, Lina;->a()Limo;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iput-object v1, v0, Limp;->a:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0}, Limp;->a()Limq;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v2, v1}, Limo;->b(Limq;)V

    .line 28
    .line 29
    .line 30
    const-string v1, "file name"

    .line 31
    .line 32
    iput-object v1, v0, Limp;->a:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0}, Limp;->a()Limq;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v2, v1}, Limo;->b(Limq;)V

    .line 39
    .line 40
    .line 41
    const-string v1, "ref count"

    .line 42
    .line 43
    iput-object v1, v0, Limp;->a:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0}, Limp;->a()Limq;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v2, v0}, Limo;->b(Limq;)V

    .line 50
    .line 51
    .line 52
    const-string v0, "-There are no referenced files-"

    .line 53
    .line 54
    iput-object v0, v2, Limo;->b:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v0, p0, Lipv;->a:Ljava/util/Map;

    .line 57
    .line 58
    monitor-enter v0

    .line 59
    :try_start_0
    iget-object v1, p0, Lipv;->a:Ljava/util/Map;

    .line 60
    .line 61
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_2

    .line 74
    .line 75
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    check-cast v3, Lipu;

    .line 80
    .line 81
    iget-object v4, v3, Lipu;->b:Ljava/lang/Object;

    .line 82
    .line 83
    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 84
    :try_start_1
    iget-object v5, v3, Lipu;->a:Ljava/io/File;

    .line 85
    .line 86
    invoke-virtual {v5}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    iget-object v7, p0, Lipv;->b:Lkza;

    .line 91
    .line 92
    invoke-interface {v7, v5}, Lkza;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    if-nez v5, :cond_0

    .line 97
    .line 98
    const-string v5, ""

    .line 99
    .line 100
    :cond_0
    if-eqz p2, :cond_1

    .line 101
    .line 102
    move-object v7, v5

    .line 103
    check-cast v7, Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {v7, v6}, Lina;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    :cond_1
    iget v3, v3, Lipu;->c:I

    .line 110
    .line 111
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    filled-new-array {v5, v6, v3}, [Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-virtual {v2, v3}, Limo;->c([Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    monitor-exit v4

    .line 123
    goto :goto_0

    .line 124
    :catchall_0
    move-exception p0

    .line 125
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 126
    :try_start_2
    throw p0

    .line 127
    :cond_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 128
    invoke-virtual {v2}, Limo;->a()Limt;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-virtual {p0, p1}, Limt;->m(Ljava/io/PrintWriter;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :catchall_1
    move-exception p0

    .line 137
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 138
    throw p0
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
.end method
