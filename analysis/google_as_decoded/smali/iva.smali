.class public final Liva;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Livr;


# static fields
.field public static final a:I

.field public static final b:I

.field public static final c:Lggp;


# instance fields
.field private final d:Liuw;

.field private final e:Landroid/app/job/JobScheduler;

.field private final f:Landroid/content/Context;

.field private final g:Ljava/lang/Class;

.field private final h:I

.field private final i:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    const-wide/16 v1, 0x4

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    long-to-int v0, v0

    .line 10
    sput v0, Liva;->a:I

    .line 11
    .line 12
    sget-object v0, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 13
    .line 14
    const-wide/16 v1, 0x1

    .line 15
    .line 16
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    long-to-int v0, v0

    .line 21
    sput v0, Liva;->b:I

    .line 22
    .line 23
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 24
    .line 25
    const-wide/16 v1, 0x5

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    new-instance v2, Liuy;

    .line 32
    .line 33
    invoke-direct {v2}, Liuy;-><init>()V

    .line 34
    .line 35
    .line 36
    new-instance v3, Lggp;

    .line 37
    .line 38
    invoke-direct {v3, v0, v1, v2}, Lggp;-><init>(JLihn;)V

    .line 39
    .line 40
    .line 41
    sput-object v3, Liva;->c:Lggp;

    .line 42
    .line 43
    return-void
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

.method public constructor <init>(Liuz;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Liuw;

    .line 5
    .line 6
    iget v1, p1, Liuz;->f:I

    .line 7
    .line 8
    iget v2, p1, Liuz;->g:I

    .line 9
    .line 10
    invoke-direct {v0, v1, v2}, Liuw;-><init>(II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Liva;->d:Liuw;

    .line 14
    .line 15
    iget-object v0, p1, Liuz;->a:Landroid/app/job/JobScheduler;

    .line 16
    .line 17
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Liva;->e:Landroid/app/job/JobScheduler;

    .line 21
    .line 22
    iget-object v0, p1, Liuz;->b:Landroid/content/Context;

    .line 23
    .line 24
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Liva;->f:Landroid/content/Context;

    .line 28
    .line 29
    iget-object v0, p1, Liuz;->c:Ljava/lang/Class;

    .line 30
    .line 31
    iput-object v0, p0, Liva;->g:Ljava/lang/Class;

    .line 32
    .line 33
    iget v0, p1, Liuz;->d:I

    .line 34
    .line 35
    iput v0, p0, Liva;->h:I

    .line 36
    .line 37
    iget p1, p1, Liuz;->e:I

    .line 38
    .line 39
    iput p1, p0, Liva;->i:I

    .line 40
    .line 41
    return-void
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


# virtual methods
.method public final a(Limh;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Limh;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    sget-object v0, Liva;->c:Lggp;

    .line 9
    .line 10
    invoke-virtual {p1}, Limh;->a()Limf;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lggp;->k(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Liva;->e:Landroid/app/job/JobScheduler;

    .line 18
    .line 19
    iget-object v1, p0, Liva;->d:Liuw;

    .line 20
    .line 21
    invoke-virtual {p1}, Limh;->a()Limf;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-virtual {v1, v2, v3}, Liuw;->a(Limf;I)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {v0, v1}, Landroid/app/job/JobScheduler;->cancel(I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Liva;->e:Landroid/app/job/JobScheduler;

    .line 34
    .line 35
    iget-object v1, p0, Liva;->d:Liuw;

    .line 36
    .line 37
    invoke-virtual {p1}, Limh;->a()Limf;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const/4 v3, 0x1

    .line 42
    invoke-virtual {v1, v2, v3}, Liuw;->a(Limf;I)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-virtual {v0, v1}, Landroid/app/job/JobScheduler;->cancel(I)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Liva;->e:Landroid/app/job/JobScheduler;

    .line 50
    .line 51
    iget-object p0, p0, Liva;->d:Liuw;

    .line 52
    .line 53
    invoke-virtual {p1}, Limh;->a()Limf;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const/4 v1, 0x2

    .line 58
    invoke-virtual {p0, p1, v1}, Liuw;->a(Limf;I)I

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    invoke-virtual {v0, p0}, Landroid/app/job/JobScheduler;->cancel(I)V

    .line 63
    .line 64
    .line 65
    return-void
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final synthetic b(Limh;)V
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final c(Limh;I)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Limh;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p1}, Limh;->a()Limf;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    sget-object p2, Liva;->c:Lggp;

    .line 14
    .line 15
    new-instance v0, Liux;

    .line 16
    .line 17
    invoke-direct {v0, p0, p1}, Liux;-><init>(Liva;Limf;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p1, v0}, Lggp;->l(Ljava/lang/Object;Liux;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    sget-object v0, Lilj;->a:Llph;

    .line 27
    .line 28
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "schedule"

    .line 33
    .line 34
    const/16 v2, 0x94

    .line 35
    .line 36
    const-string v3, "com/google/android/libraries/micore/superpacks/scheduling/JobTaskScheduler"

    .line 37
    .line 38
    const-string v4, "JobTaskScheduler.java"

    .line 39
    .line 40
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Llpe;

    .line 45
    .line 46
    invoke-virtual {p2, p1}, Lggp;->j(Ljava/lang/Object;)I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    const-string v1, "Dropped schedule call for %s (dropped so far: %d)"

    .line 51
    .line 52
    invoke-interface {v0, v1, p1, p2}, Llpe;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-virtual {p0, p1, p2}, Liva;->e(Limf;I)V

    .line 57
    .line 58
    .line 59
    :cond_1
    :goto_0
    iget-object p2, p0, Liva;->d:Liuw;

    .line 60
    .line 61
    new-instance v0, Landroid/app/job/JobInfo$Builder;

    .line 62
    .line 63
    const/4 v1, 0x2

    .line 64
    invoke-virtual {p2, p1, v1}, Liuw;->a(Limf;I)I

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    iget-object v2, p0, Liva;->f:Landroid/content/Context;

    .line 69
    .line 70
    iget-object v3, p0, Liva;->g:Ljava/lang/Class;

    .line 71
    .line 72
    new-instance v4, Landroid/content/ComponentName;

    .line 73
    .line 74
    invoke-direct {v4, v2, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 75
    .line 76
    .line 77
    invoke-direct {v0, p2, v4}, Landroid/app/job/JobInfo$Builder;-><init>(ILandroid/content/ComponentName;)V

    .line 78
    .line 79
    .line 80
    check-cast p1, Likt;

    .line 81
    .line 82
    iget-boolean p2, p1, Likt;->b:Z

    .line 83
    .line 84
    invoke-virtual {v0, p2}, Landroid/app/job/JobInfo$Builder;->setRequiresCharging(Z)Landroid/app/job/JobInfo$Builder;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    iget-boolean v0, p1, Likt;->a:Z

    .line 89
    .line 90
    const/4 v2, 0x1

    .line 91
    if-eq v2, v0, :cond_2

    .line 92
    .line 93
    move v1, v2

    .line 94
    :cond_2
    invoke-virtual {p2, v1}, Landroid/app/job/JobInfo$Builder;->setRequiredNetworkType(I)Landroid/app/job/JobInfo$Builder;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    iget-boolean v0, p1, Likt;->c:Z

    .line 99
    .line 100
    invoke-virtual {p2, v0}, Landroid/app/job/JobInfo$Builder;->setRequiresDeviceIdle(Z)Landroid/app/job/JobInfo$Builder;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-virtual {p2, v2}, Landroid/app/job/JobInfo$Builder;->setPersisted(Z)Landroid/app/job/JobInfo$Builder;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    iget v0, p0, Liva;->h:I

    .line 109
    .line 110
    iget v1, p0, Liva;->i:I

    .line 111
    .line 112
    int-to-long v3, v0

    .line 113
    int-to-long v0, v1

    .line 114
    invoke-virtual {p2, v3, v4, v0, v1}, Landroid/app/job/JobInfo$Builder;->setPeriodic(JJ)Landroid/app/job/JobInfo$Builder;

    .line 115
    .line 116
    .line 117
    iget-boolean p1, p1, Likt;->d:Z

    .line 118
    .line 119
    invoke-virtual {p2, p1}, Landroid/app/job/JobInfo$Builder;->setRequiresBatteryNotLow(Z)Landroid/app/job/JobInfo$Builder;

    .line 120
    .line 121
    .line 122
    iget-object p0, p0, Liva;->e:Landroid/app/job/JobScheduler;

    .line 123
    .line 124
    invoke-virtual {p2}, Landroid/app/job/JobInfo$Builder;->build()Landroid/app/job/JobInfo;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p0, p1}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    if-ne p0, v2, :cond_3

    .line 133
    .line 134
    return-void

    .line 135
    :cond_3
    new-instance p0, Livb;

    .line 136
    .line 137
    invoke-direct {p0}, Livb;-><init>()V

    .line 138
    .line 139
    .line 140
    throw p0

    .line 141
    :cond_4
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 142
    .line 143
    const-string p1, "This scheduler does not support running in foreground"

    .line 144
    .line 145
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw p0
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

.method public final d(Limh;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Limh;->b()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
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

.method public final e(Limf;I)V
    .locals 7

    .line 1
    sget-object v0, Lilj;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "doScheduleOneOff"

    .line 8
    .line 9
    const/16 v2, 0xe3

    .line 10
    .line 11
    const-string v3, "com/google/android/libraries/micore/superpacks/scheduling/JobTaskScheduler"

    .line 12
    .line 13
    const-string v4, "JobTaskScheduler.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "Scheduling one-off job for %s with delay: %s"

    .line 22
    .line 23
    invoke-interface {v0, v1, p1, p2}, Llpe;->E(Ljava/lang/String;Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Landroid/app/job/JobInfo$Builder;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    const/4 v2, 0x1

    .line 30
    if-nez p2, :cond_0

    .line 31
    .line 32
    move v3, v1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v3, v2

    .line 35
    :goto_0
    iget-object v4, p0, Liva;->d:Liuw;

    .line 36
    .line 37
    invoke-virtual {v4, p1, v3}, Liuw;->a(Limf;I)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    new-instance v4, Landroid/content/ComponentName;

    .line 42
    .line 43
    iget-object v5, p0, Liva;->f:Landroid/content/Context;

    .line 44
    .line 45
    iget-object v6, p0, Liva;->g:Ljava/lang/Class;

    .line 46
    .line 47
    invoke-direct {v4, v5, v6}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {v0, v3, v4}, Landroid/app/job/JobInfo$Builder;-><init>(ILandroid/content/ComponentName;)V

    .line 51
    .line 52
    .line 53
    int-to-long v3, p2

    .line 54
    const-wide/16 v5, 0x3e8

    .line 55
    .line 56
    mul-long/2addr v3, v5

    .line 57
    invoke-virtual {v0, v3, v4}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    move-object v0, p1

    .line 62
    check-cast v0, Likt;

    .line 63
    .line 64
    iget-boolean v3, v0, Likt;->b:Z

    .line 65
    .line 66
    invoke-virtual {p2, v3}, Landroid/app/job/JobInfo$Builder;->setRequiresCharging(Z)Landroid/app/job/JobInfo$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    iget-boolean v3, v0, Likt;->c:Z

    .line 71
    .line 72
    invoke-virtual {p2, v3}, Landroid/app/job/JobInfo$Builder;->setRequiresDeviceIdle(Z)Landroid/app/job/JobInfo$Builder;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    iget-boolean v3, v0, Likt;->a:Z

    .line 77
    .line 78
    if-eq v2, v3, :cond_1

    .line 79
    .line 80
    move v3, v2

    .line 81
    goto :goto_1

    .line 82
    :cond_1
    const/4 v3, 0x2

    .line 83
    :goto_1
    invoke-virtual {p2, v3}, Landroid/app/job/JobInfo$Builder;->setRequiredNetworkType(I)Landroid/app/job/JobInfo$Builder;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p2, v2}, Landroid/app/job/JobInfo$Builder;->setPersisted(Z)Landroid/app/job/JobInfo$Builder;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    iget-boolean v0, v0, Likt;->d:Z

    .line 92
    .line 93
    invoke-virtual {p2, v0}, Landroid/app/job/JobInfo$Builder;->setRequiresBatteryNotLow(Z)Landroid/app/job/JobInfo$Builder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2}, Landroid/app/job/JobInfo$Builder;->build()Landroid/app/job/JobInfo;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    iget-object p0, p0, Liva;->e:Landroid/app/job/JobScheduler;

    .line 101
    .line 102
    invoke-virtual {p0, p2}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    if-ne p0, v2, :cond_2

    .line 107
    .line 108
    invoke-static {}, Lilh;->a()V

    .line 109
    .line 110
    .line 111
    invoke-static {}, Limh;->c()Limg;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    iput-object p1, p0, Limg;->a:Ljava/lang/Object;

    .line 116
    .line 117
    invoke-virtual {p0, v1}, Limg;->b(Z)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Limg;->a()Limh;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-virtual {p0}, Limh;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :cond_2
    new-instance p0, Livb;

    .line 129
    .line 130
    invoke-direct {p0}, Livb;-><init>()V

    .line 131
    .line 132
    .line 133
    throw p0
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
