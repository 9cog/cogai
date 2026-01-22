.class public final synthetic Lbth;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

.field public final synthetic b:J

.field public final synthetic c:Lbdy;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;Lbdy;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbth;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 5
    .line 6
    iput-object p2, p0, Lbth;->c:Lbdy;

    .line 7
    .line 8
    iput-wide p3, p0, Lbth;->b:J

    .line 9
    .line 10
    return-void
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
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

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
    const-string v1, "onCheckAttention"

    .line 10
    .line 11
    const/16 v2, 0x157

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService"

    .line 14
    .line 15
    const-string v4, "AttentionCheckService.java"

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
    const-string v1, "Trying to open the camera"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lbth;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 29
    .line 30
    iget-object v1, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->e:Lnco;

    .line 31
    .line 32
    invoke-interface {v1}, Lnco;->a()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lhte;

    .line 37
    .line 38
    iget-object v2, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->n:Lhtd;

    .line 39
    .line 40
    invoke-interface {v1, v2}, Lhte;->c(Lhtd;)V

    .line 41
    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    iput v1, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->x:I

    .line 45
    .line 46
    iget-object v2, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->u:Lbtm;

    .line 47
    .line 48
    iput v1, v2, Lbtm;->a:I

    .line 49
    .line 50
    iget-object v1, p0, Lbth;->c:Lbdy;

    .line 51
    .line 52
    iget-object v2, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->j:Lmar;

    .line 53
    .line 54
    new-instance v3, Lbtk;

    .line 55
    .line 56
    const/4 v4, 0x1

    .line 57
    invoke-direct {v3, v0, v1, v4}, Lbtk;-><init>(Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;Ljava/lang/Object;I)V

    .line 58
    .line 59
    .line 60
    iget-object v4, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->c:Lbsx;

    .line 61
    .line 62
    iget v5, v4, Lbsx;->o:I

    .line 63
    .line 64
    iget v4, v4, Lbsx;->c:I

    .line 65
    .line 66
    add-int/2addr v5, v4

    .line 67
    int-to-long v4, v5

    .line 68
    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 69
    .line 70
    invoke-interface {v2, v3, v4, v5, v6}, Lmar;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lmap;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    iput-object v2, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->w:Ljava/util/concurrent/ScheduledFuture;

    .line 75
    .line 76
    iget-object v2, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->d:Lnco;

    .line 77
    .line 78
    invoke-interface {v2}, Lnco;->a()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Lhtn;

    .line 83
    .line 84
    iget-object v3, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->m:Lhtm;

    .line 85
    .line 86
    new-instance v4, Lbtl;

    .line 87
    .line 88
    iget-wide v5, p0, Lbth;->b:J

    .line 89
    .line 90
    invoke-direct {v4, v0, v5, v6, v1}, Lbtl;-><init>(Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;JLbdy;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {v2, v3, v4}, Lhtn;->b(Lhtm;Lbtl;)V

    .line 94
    .line 95
    .line 96
    return-void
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
