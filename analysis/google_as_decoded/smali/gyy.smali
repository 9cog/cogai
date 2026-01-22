.class public final Lgyy;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbrk;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Llhz;

.field private final c:Ljava/util/Set;

.field private final d:Lgzc;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflh;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgyy;->a:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Ljava/util/Set;Lgzc;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lgyy;->c:Ljava/util/Set;

    .line 10
    .line 11
    invoke-static {p1}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lgyy;->b:Llhz;

    .line 16
    .line 17
    iput-object p2, p0, Lgyy;->d:Lgzc;

    .line 18
    .line 19
    return-void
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

.method private final c(Lgvp;Ljava/lang/String;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lgyy;->c:Ljava/util/Set;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lgyy;->c:Ljava/util/Set;

    .line 5
    .line 6
    iget-object v2, p1, Lgvp;->b:Ljava/lang/String;

    .line 7
    .line 8
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    sget-object v0, Lgyy;->a:Llph;

    .line 13
    .line 14
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Llpe;

    .line 19
    .line 20
    const-string v1, "MessageActivityBroadcaster.java"

    .line 21
    .line 22
    const-string v2, "com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/broadcasters/MessageActivityBroadcaster"

    .line 23
    .line 24
    const-string v3, "onConversationEntered"

    .line 25
    .line 26
    const/16 v4, 0xa7

    .line 27
    .line 28
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Llpe;

    .line 33
    .line 34
    iget-object v1, p1, Lgvp;->a:Landroid/content/ComponentName;

    .line 35
    .line 36
    iget-object v2, p1, Lgvp;->b:Ljava/lang/String;

    .line 37
    .line 38
    const-string v3, "[MessageActivityBroadcaster][component=%s][sessionId=%s][taskLocusId=%s] Enter Conversation"

    .line 39
    .line 40
    invoke-interface {v0, v3, v1, v2, p2}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, Lgyy;->b:Llhz;

    .line 44
    .line 45
    invoke-virtual {p0}, Llhz;->br()Llnq;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    if-eqz p2, :cond_0

    .line 54
    .line 55
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    check-cast p2, Lgvu;

    .line 60
    .line 61
    invoke-interface {p2, p1}, Lgvu;->e(Lgvp;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    return-void

    .line 66
    :catchall_0
    move-exception p0

    .line 67
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    throw p0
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
.end method

.method private final d(Lgvp;Lgvw;Z)V
    .locals 7

    .line 1
    iget-object v0, p0, Lgyy;->c:Ljava/util/Set;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lgyy;->c:Ljava/util/Set;

    .line 5
    .line 6
    iget-object v2, p1, Lgvp;->b:Ljava/lang/String;

    .line 7
    .line 8
    invoke-interface {v1, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    sget-object v0, Lgyy;->a:Llph;

    .line 13
    .line 14
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Llpe;

    .line 19
    .line 20
    const-string v1, "MessageActivityBroadcaster.java"

    .line 21
    .line 22
    const-string v2, "com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/broadcasters/MessageActivityBroadcaster"

    .line 23
    .line 24
    const-string v3, "onConversationExited"

    .line 25
    .line 26
    const/16 v4, 0xb5

    .line 27
    .line 28
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    move-object v1, v0

    .line 33
    check-cast v1, Llpe;

    .line 34
    .line 35
    iget-object v3, p1, Lgvp;->a:Landroid/content/ComponentName;

    .line 36
    .line 37
    iget-object v4, p1, Lgvp;->b:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    const-string v2, "[MessageActivityBroadcaster][component=%s][sessionId=%s][exitReason=%s][requiresDeletion=%s] Exit Conversation"

    .line 44
    .line 45
    move-object v5, p2

    .line 46
    invoke-interface/range {v1 .. v6}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, Lgyy;->b:Llhz;

    .line 50
    .line 51
    invoke-virtual {p0}, Llhz;->br()Llnq;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_0

    .line 60
    .line 61
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Lgvu;

    .line 66
    .line 67
    invoke-interface {v0, p1, p2, p3}, Lgvu;->f(Lgvp;Lgvw;Z)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    return-void

    .line 72
    :catchall_0
    move-exception p0

    .line 73
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    throw p0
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
.end method

.method private final e(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lgyy;->c:Ljava/util/Set;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lgyy;->c:Ljava/util/Set;

    .line 5
    .line 6
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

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

.method private static final f(Ljava/lang/String;Lj$/util/Optional;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lj$/util/Optional;->isPresent()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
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
.method public final synthetic a(Lbqq;Lbqj;Ldyt;)V
    .locals 10

    .line 1
    sget-object p3, Lgza;->a:Ldyt;

    .line 2
    .line 3
    invoke-interface {p1, p3}, Lbqq;->b(Ldyt;)Ldyw;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    check-cast p3, Lgza;

    .line 8
    .line 9
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Lbrc;->d()Lbqu;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v0, v0, Lbqu;->b:Landroid/content/ComponentName;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v1}, Lbrc;->d()Lbqu;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v1, v1, Lbqu;->b:Landroid/content/ComponentName;

    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-interface {v2}, Lbrc;->k()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    if-eqz p3, :cond_12

    .line 46
    .line 47
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-nez v3, :cond_12

    .line 52
    .line 53
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_0

    .line 58
    .line 59
    goto/16 :goto_6

    .line 60
    .line 61
    :cond_0
    check-cast p2, Lbqx;

    .line 62
    .line 63
    iget-object v3, p2, Lbqx;->a:Lbqw;

    .line 64
    .line 65
    iget-object p3, p3, Lgza;->b:Lmfe;

    .line 66
    .line 67
    sget-object v4, Lmfe;->b:Lmfe;

    .line 68
    .line 69
    invoke-virtual {p3, v4}, Lmfe;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p3

    .line 73
    if-eqz p3, :cond_12

    .line 74
    .line 75
    invoke-static {v3}, Lbqx;->b(Lbqw;)Z

    .line 76
    .line 77
    .line 78
    move-result p3

    .line 79
    if-nez p3, :cond_1

    .line 80
    .line 81
    sget-object p3, Lbqw;->q:Lbqw;

    .line 82
    .line 83
    invoke-virtual {v3, p3}, Lbqw;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p3

    .line 87
    if-eqz p3, :cond_12

    .line 88
    .line 89
    :cond_1
    iget-object p3, p0, Lgyy;->d:Lgzc;

    .line 90
    .line 91
    invoke-virtual {p3, v0, v1}, Lgzc;->c(Ljava/lang/String;Ljava/lang/String;)Lj$/util/Optional;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    const/4 v4, 0x0

    .line 96
    invoke-virtual {p3, v4}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p3

    .line 100
    check-cast p3, Lmfp;

    .line 101
    .line 102
    const-string v4, "annotate"

    .line 103
    .line 104
    const-string v5, "com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/broadcasters/MessageActivityBroadcaster"

    .line 105
    .line 106
    const-string v6, "MessageActivityBroadcaster.java"

    .line 107
    .line 108
    if-nez p3, :cond_2

    .line 109
    .line 110
    sget-object p0, Lgyy;->a:Llph;

    .line 111
    .line 112
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    check-cast p0, Llpe;

    .line 117
    .line 118
    const/16 p1, 0x47

    .line 119
    .line 120
    invoke-interface {p0, v5, v4, p1, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    check-cast p0, Llpe;

    .line 125
    .line 126
    const-string p1, "[MessageActivityBroadcaster] No rules match package %s, activity %s."

    .line 127
    .line 128
    invoke-interface {p0, p1, v0, v1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_2
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    iget-wide v7, p2, Lbqx;->b:J

    .line 137
    .line 138
    invoke-static {v7, v8}, Lj$/time/Instant;->ofEpochMilli(J)Lj$/time/Instant;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    iget-object v1, p3, Lmfp;->i:Ljava/lang/String;

    .line 143
    .line 144
    const/4 v7, 0x0

    .line 145
    invoke-static {v0, p2, v7, v7, v1}, Lgvp;->a(Lbrc;Lj$/time/Instant;ZZLjava/lang/String;)Lgvp;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-static {p1}, Lgzg;->a(Lbqq;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    iget v0, p3, Lmfp;->b:I

    .line 154
    .line 155
    and-int/lit8 v0, v0, 0x20

    .line 156
    .line 157
    if-eqz v0, :cond_3

    .line 158
    .line 159
    iget-object v0, p3, Lmfp;->i:Ljava/lang/String;

    .line 160
    .line 161
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    goto :goto_0

    .line 166
    :cond_3
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    :goto_0
    iget v1, p3, Lmfp;->b:I

    .line 171
    .line 172
    const/high16 v8, 0x20000

    .line 173
    .line 174
    and-int/2addr v1, v8

    .line 175
    if-eqz v1, :cond_5

    .line 176
    .line 177
    iget-object v1, p3, Lmfp;->t:Lmfi;

    .line 178
    .line 179
    if-nez v1, :cond_4

    .line 180
    .line 181
    sget-object v1, Lmfi;->a:Lmfi;

    .line 182
    .line 183
    :cond_4
    invoke-static {v1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    goto :goto_1

    .line 188
    :cond_5
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    :goto_1
    iget v8, p3, Lmfp;->b:I

    .line 193
    .line 194
    const v9, 0x8000

    .line 195
    .line 196
    .line 197
    and-int/2addr v8, v9

    .line 198
    const/4 v9, 0x1

    .line 199
    if-eqz v8, :cond_6

    .line 200
    .line 201
    iget-boolean p3, p3, Lmfp;->q:Z

    .line 202
    .line 203
    if-eqz p3, :cond_6

    .line 204
    .line 205
    move p3, v9

    .line 206
    goto :goto_2

    .line 207
    :cond_6
    move p3, v7

    .line 208
    :goto_2
    invoke-virtual {v1}, Lj$/util/Optional;->isPresent()Z

    .line 209
    .line 210
    .line 211
    move-result v8

    .line 212
    if-eqz v8, :cond_8

    .line 213
    .line 214
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    check-cast v1, Lmfi;

    .line 219
    .line 220
    iget v8, v1, Lmfi;->b:I

    .line 221
    .line 222
    and-int/2addr v8, v9

    .line 223
    if-eqz v8, :cond_8

    .line 224
    .line 225
    iget-object v1, v1, Lmfi;->c:Ljava/lang/String;

    .line 226
    .line 227
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    if-nez v1, :cond_7

    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_7
    sget-object p0, Lgyy;->a:Llph;

    .line 235
    .line 236
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    const/16 p2, 0x63

    .line 241
    .line 242
    invoke-interface {p0, v5, v4, p2, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    check-cast p0, Llpe;

    .line 247
    .line 248
    const-string p2, "[MessageActivityBroadcaster] Ignore deletionLocus %s"

    .line 249
    .line 250
    invoke-interface {p0, p2, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    return-void

    .line 254
    :cond_8
    :goto_3
    sget-object v1, Lbqw;->h:Lbqw;

    .line 255
    .line 256
    invoke-virtual {v3, v1}, Lbqw;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-nez v1, :cond_11

    .line 261
    .line 262
    sget-object v1, Lbqw;->j:Lbqw;

    .line 263
    .line 264
    invoke-virtual {v3, v1}, Lbqw;->equals(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result v1

    .line 268
    if-eqz v1, :cond_9

    .line 269
    .line 270
    goto :goto_5

    .line 271
    :cond_9
    sget-object v1, Lbqw;->k:Lbqw;

    .line 272
    .line 273
    invoke-virtual {v3, v1}, Lbqw;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v1

    .line 277
    if-nez v1, :cond_a

    .line 278
    .line 279
    sget-object v1, Lbqw;->i:Lbqw;

    .line 280
    .line 281
    invoke-virtual {v3, v1}, Lbqw;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-eqz v1, :cond_e

    .line 286
    .line 287
    :cond_a
    invoke-direct {p0, v2}, Lgyy;->e(Ljava/lang/String;)Z

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    if-eqz v1, :cond_b

    .line 292
    .line 293
    sget-object v1, Lbqw;->i:Lbqw;

    .line 294
    .line 295
    invoke-virtual {v3, v1}, Lbqw;->equals(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    if-nez v1, :cond_c

    .line 300
    .line 301
    :cond_b
    invoke-direct {p0, v2}, Lgyy;->e(Ljava/lang/String;)Z

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    if-nez v1, :cond_d

    .line 306
    .line 307
    if-eqz p3, :cond_d

    .line 308
    .line 309
    sget-object v1, Lbqw;->i:Lbqw;

    .line 310
    .line 311
    invoke-virtual {v3, v1}, Lbqw;->equals(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v1

    .line 315
    if-nez v1, :cond_c

    .line 316
    .line 317
    goto :goto_4

    .line 318
    :cond_c
    sget-object p1, Lgvw;->c:Lgvw;

    .line 319
    .line 320
    invoke-direct {p0, p2, p1, p3}, Lgyy;->d(Lgvp;Lgvw;Z)V

    .line 321
    .line 322
    .line 323
    return-void

    .line 324
    :cond_d
    :goto_4
    invoke-direct {p0, v2}, Lgyy;->e(Ljava/lang/String;)Z

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    if-nez v1, :cond_10

    .line 329
    .line 330
    :cond_e
    sget-object v1, Lbqw;->q:Lbqw;

    .line 331
    .line 332
    invoke-virtual {v3, v1}, Lbqw;->equals(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v1

    .line 336
    if-eqz v1, :cond_12

    .line 337
    .line 338
    invoke-direct {p0, v2}, Lgyy;->e(Ljava/lang/String;)Z

    .line 339
    .line 340
    .line 341
    move-result v1

    .line 342
    if-nez v1, :cond_f

    .line 343
    .line 344
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    if-nez v1, :cond_f

    .line 349
    .line 350
    invoke-static {p1, v0}, Lgyy;->f(Ljava/lang/String;Lj$/util/Optional;)Z

    .line 351
    .line 352
    .line 353
    move-result v1

    .line 354
    if-nez v1, :cond_f

    .line 355
    .line 356
    invoke-direct {p0, p2, p1}, Lgyy;->c(Lgvp;Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    :cond_f
    invoke-static {p1, v0}, Lgyy;->f(Ljava/lang/String;Lj$/util/Optional;)Z

    .line 360
    .line 361
    .line 362
    move-result p1

    .line 363
    if-eqz p1, :cond_12

    .line 364
    .line 365
    sget-object p1, Lgvw;->b:Lgvw;

    .line 366
    .line 367
    invoke-direct {p0, p2, p1, p3}, Lgyy;->d(Lgvp;Lgvw;Z)V

    .line 368
    .line 369
    .line 370
    return-void

    .line 371
    :cond_10
    sget-object p1, Lgvw;->a:Lgvw;

    .line 372
    .line 373
    invoke-direct {p0, p2, p1, v7}, Lgyy;->d(Lgvp;Lgvw;Z)V

    .line 374
    .line 375
    .line 376
    return-void

    .line 377
    :cond_11
    :goto_5
    invoke-direct {p0, v2}, Lgyy;->e(Ljava/lang/String;)Z

    .line 378
    .line 379
    .line 380
    move-result p3

    .line 381
    if-nez p3, :cond_12

    .line 382
    .line 383
    invoke-direct {p0, p2, p1}, Lgyy;->c(Lgvp;Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    :cond_12
    :goto_6
    return-void
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
.end method

.method public final synthetic b()V
    .locals 0

    .line 1
    invoke-static {p0}, Lwr;->u(Lbre;)V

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
.end method
