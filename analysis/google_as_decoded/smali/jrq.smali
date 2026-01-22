.class public final Ljrq;
.super Ljrm;
.source "PG"


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Lj$/util/concurrent/ConcurrentHashMap;

.field private final c:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Llph;->q()Llph;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Ljrq;->a:Llph;

    .line 6
    .line 7
    return-void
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

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljrm;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lj$/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ljrq;->b:Lj$/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    iput-object p1, p0, Ljrq;->c:Landroid/content/Context;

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
.method public final a(Ljrs;Lobe;)V
    .locals 5

    .line 1
    sget-object v0, Ljrq;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "DownloadActivityStarterServiceImpl.java"

    .line 10
    .line 11
    const-string v2, "com/google/android/libraries/speech/modelmanager/languagepack/ui/grpc/DownloadActivityStarterServiceImpl"

    .line 12
    .line 13
    const-string v3, "showDownloadDialog"

    .line 14
    .line 15
    const/16 v4, 0x25

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "#showDownloadDialog"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    int-to-long v0, v0

    .line 33
    iget-object v2, p0, Ljrq;->b:Lj$/util/concurrent/ConcurrentHashMap;

    .line 34
    .line 35
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v2, v3, p2}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    iget-object p2, p1, Ljrs;->c:Ljava/lang/String;

    .line 43
    .line 44
    iget-wide v2, p1, Ljrs;->d:J

    .line 45
    .line 46
    new-instance p1, Landroid/content/Intent;

    .line 47
    .line 48
    iget-object p0, p0, Ljrq;->c:Landroid/content/Context;

    .line 49
    .line 50
    const-class v4, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;

    .line 51
    .line 52
    invoke-direct {p1, p0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 53
    .line 54
    .line 55
    const/high16 v4, 0x10000000

    .line 56
    .line 57
    invoke-virtual {p1, v4}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    const-string v4, "com.google.recognition.extra.DISPLAY_NAME"

    .line 61
    .line 62
    invoke-virtual {p1, v4, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 63
    .line 64
    .line 65
    const-string p2, "com.google.recognition.extra.DOWNLOAD_SIZE"

    .line 66
    .line 67
    invoke-virtual {p1, p2, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 68
    .line 69
    .line 70
    const-string p2, "com.google.recognition.extra.REQUEST_ID"

    .line 71
    .line 72
    invoke-virtual {p1, p2, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 73
    .line 74
    .line 75
    sget-wide v0, Lkwy;->a:J

    .line 76
    .line 77
    const-string p2, "context"

    .line 78
    .line 79
    invoke-static {p0, p2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    new-instance p2, Landroid/content/Intent;

    .line 83
    .line 84
    invoke-direct {p2, p1}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 85
    .line 86
    .line 87
    sget-object p1, Lkxa;->a:Lkxa;

    .line 88
    .line 89
    const-string v0, "restricted"

    .line 90
    .line 91
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-static {}, Lkvr;->b()Lkwl;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-static {}, Lkvr;->a()Lkwl;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    if-eqz v0, :cond_0

    .line 103
    .line 104
    sget-object v1, Lkvg;->a:Lknj;

    .line 105
    .line 106
    sget-object v1, Lkvg;->a:Lknj;

    .line 107
    .line 108
    invoke-interface {v0, v1}, Lkwl;->h(Lknj;)Lkwd;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    iget v1, v1, Lkwd;->a:I

    .line 113
    .line 114
    const/4 v2, 0x1

    .line 115
    if-eq v1, v2, :cond_0

    .line 116
    .line 117
    monitor-enter v0

    .line 118
    :try_start_0
    sget-object v1, Lkvg;->a:Lknj;

    .line 119
    .line 120
    invoke-interface {v0, v1}, Lkwl;->h(Lknj;)Lkwd;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 121
    .line 122
    .line 123
    monitor-exit v0

    .line 124
    goto :goto_0

    .line 125
    :catchall_0
    move-exception p0

    .line 126
    monitor-exit v0

    .line 127
    throw p0

    .line 128
    :cond_0
    :goto_0
    sget-object v0, Lkwy;->b:Ljava/util/HashMap;

    .line 129
    .line 130
    monitor-enter v0

    .line 131
    :try_start_1
    sget-wide v1, Lkwy;->a:J

    .line 132
    .line 133
    const-wide/16 v3, 0x1

    .line 134
    .line 135
    add-long/2addr v3, v1

    .line 136
    sput-wide v3, Lkwy;->a:J

    .line 137
    .line 138
    sget-object v3, Lkwy;->b:Ljava/util/HashMap;

    .line 139
    .line 140
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    invoke-virtual {v3, v4, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    check-cast p1, Lkwl;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 149
    .line 150
    monitor-exit v0

    .line 151
    const-string p1, "tracing_intent_id"

    .line 152
    .line 153
    invoke-virtual {p2, p1, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 154
    .line 155
    .line 156
    new-instance p1, Lkwr;

    .line 157
    .line 158
    invoke-direct {p1, v1, v2}, Lkwr;-><init>(J)V

    .line 159
    .line 160
    .line 161
    :try_start_2
    invoke-virtual {p0, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 162
    .line 163
    .line 164
    const/4 p0, 0x0

    .line 165
    invoke-static {p1, p0}, Logl;->B(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :catchall_1
    move-exception p0

    .line 170
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 171
    :catchall_2
    move-exception p2

    .line 172
    invoke-static {p1, p0}, Logl;->B(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 173
    .line 174
    .line 175
    throw p2

    .line 176
    :catchall_3
    move-exception p0

    .line 177
    monitor-exit v0

    .line 178
    throw p0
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

.method public final b(Ljru;Lobe;)V
    .locals 5

    .line 1
    sget-object v0, Ljrq;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "updateDownloadConfirmation"

    .line 10
    .line 11
    const/16 v2, 0x31

    .line 12
    .line 13
    const-string v3, "com/google/android/libraries/speech/modelmanager/languagepack/ui/grpc/DownloadActivityStarterServiceImpl"

    .line 14
    .line 15
    const-string v4, "DownloadActivityStarterServiceImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "#updateDownloadConfirmation"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-wide v0, p1, Ljru;->c:J

    .line 29
    .line 30
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, Ljrq;->b:Lj$/util/concurrent/ConcurrentHashMap;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    iget-object v1, p0, Ljrq;->b:Lj$/util/concurrent/ConcurrentHashMap;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lobe;

    .line 49
    .line 50
    invoke-static {v1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Lobe;

    .line 55
    .line 56
    sget-object v2, Ljrt;->a:Ljrt;

    .line 57
    .line 58
    invoke-virtual {v2}, Lmnz;->createBuilder()Lmns;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    iget p1, p1, Ljru;->d:I

    .line 63
    .line 64
    invoke-static {p1}, La;->C(I)I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    const/4 v3, 0x1

    .line 69
    if-nez p1, :cond_0

    .line 70
    .line 71
    move p1, v3

    .line 72
    :cond_0
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 73
    .line 74
    invoke-virtual {v4}, Lmnz;->isMutable()Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-nez v4, :cond_1

    .line 79
    .line 80
    invoke-virtual {v2}, Lmns;->o()V

    .line 81
    .line 82
    .line 83
    :cond_1
    iget-object v4, v2, Lmns;->b:Lmnz;

    .line 84
    .line 85
    check-cast v4, Ljrt;

    .line 86
    .line 87
    add-int/lit8 p1, p1, -0x1

    .line 88
    .line 89
    iput p1, v4, Ljrt;->c:I

    .line 90
    .line 91
    iget p1, v4, Ljrt;->b:I

    .line 92
    .line 93
    or-int/2addr p1, v3

    .line 94
    iput p1, v4, Ljrt;->b:I

    .line 95
    .line 96
    invoke-virtual {v2}, Lmns;->j()Lmnz;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    check-cast p1, Ljrt;

    .line 101
    .line 102
    invoke-interface {v1, p1}, Lobe;->d(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, Ljrq;->b:Lj$/util/concurrent/ConcurrentHashMap;

    .line 106
    .line 107
    invoke-virtual {p1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, Lobe;

    .line 112
    .line 113
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Lobe;

    .line 118
    .line 119
    invoke-interface {p1}, Lobe;->b()V

    .line 120
    .line 121
    .line 122
    sget-object p1, Ljrv;->a:Ljrv;

    .line 123
    .line 124
    invoke-interface {p2, p1}, Lobe;->d(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    invoke-interface {p2}, Lobe;->b()V

    .line 128
    .line 129
    .line 130
    iget-object p0, p0, Ljrq;->b:Lj$/util/concurrent/ConcurrentHashMap;

    .line 131
    .line 132
    invoke-virtual {p0, v0}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_2
    new-instance p0, Ljava/lang/Throwable;

    .line 137
    .line 138
    const-string p1, "No matching request"

    .line 139
    .line 140
    invoke-direct {p0, p1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-interface {p2, p0}, Lobe;->c(Ljava/lang/Throwable;)V

    .line 144
    .line 145
    .line 146
    return-void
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
