.class public final synthetic Lbtj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;I)V
    .locals 0

    .line 1
    iput p2, p0, Lbtj;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lbtj;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 7
    .line 8
    return-void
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
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lbtj;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    sget-object v0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a:Llph;

    .line 6
    .line 7
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Llpe;

    .line 12
    .line 13
    const-string v1, "onDestroy"

    .line 14
    .line 15
    const/16 v2, 0xe3

    .line 16
    .line 17
    const-string v3, "com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService"

    .line 18
    .line 19
    const-string v4, "AttentionCheckService.java"

    .line 20
    .line 21
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Llpe;

    .line 26
    .line 27
    const-string v1, "AttentionCheckService.onDestroy()"

    .line 28
    .line 29
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lbtj;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 33
    .line 34
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->v:Ljava/util/concurrent/ScheduledFuture;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/concurrent/ScheduledFuture;->isDone()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->v:Ljava/util/concurrent/ScheduledFuture;

    .line 46
    .line 47
    invoke-interface {v0, v1}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    .line 48
    .line 49
    .line 50
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->w:Ljava/util/concurrent/ScheduledFuture;

    .line 51
    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    invoke-interface {v0}, Ljava/util/concurrent/ScheduledFuture;->isDone()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_1

    .line 59
    .line 60
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->w:Ljava/util/concurrent/ScheduledFuture;

    .line 61
    .line 62
    invoke-interface {v0, v1}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->a()V

    .line 66
    .line 67
    .line 68
    :cond_1
    return-void

    .line 69
    :cond_2
    iget-object p0, p0, Lbtj;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;

    .line 70
    .line 71
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AttentionCheckService;->d:Lnco;

    .line 72
    .line 73
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    check-cast p0, Lhtn;

    .line 78
    .line 79
    invoke-interface {p0}, Lhtn;->a()V

    .line 80
    .line 81
    .line 82
    return-void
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
