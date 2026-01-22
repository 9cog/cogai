.class public final Lfyy;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfyy;->a:Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 5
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lfww;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lfyy;->a:Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->d:Z

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    sget-object p0, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->a:Llph;

    .line 15
    .line 16
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Llpe;

    .line 21
    .line 22
    const-string p1, "Pecan disabled - processing skipped"

    .line 23
    .line 24
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p1, Lfww;->i:Lj$/time/Instant;

    .line 29
    .line 30
    invoke-virtual {v0}, Lj$/time/Instant;->toEpochMilli()J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    long-to-int v0, v0

    .line 35
    const-string v1, "pecan onConversationTurn"

    .line 36
    .line 37
    invoke-static {v1, v0}, Landroid/os/Trace;->endAsyncSection(Ljava/lang/String;I)V

    .line 38
    .line 39
    .line 40
    sget-object v0, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->a:Llph;

    .line 41
    .line 42
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v1, "[%s] - Conversation Handling Starts: %s "

    .line 47
    .line 48
    sget-object v2, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->b:Ljava/lang/String;

    .line 49
    .line 50
    invoke-interface {v0, v1, v2, p1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->g:I

    .line 54
    .line 55
    const/16 v1, 0x3e8

    .line 56
    .line 57
    if-lt v0, v1, :cond_1

    .line 58
    .line 59
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->e:Ljava/util/concurrent/PriorityBlockingQueue;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/util/concurrent/PriorityBlockingQueue;->poll()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->e:Ljava/util/concurrent/PriorityBlockingQueue;

    .line 65
    .line 66
    invoke-virtual {v0, p1}, Ljava/util/concurrent/PriorityBlockingQueue;->offer(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->f:Lond;

    .line 70
    .line 71
    sget-object p1, Locn;->a:Locn;

    .line 72
    .line 73
    invoke-interface {p0, p1}, Lond;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 77
    .line 78
    return-object p0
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
