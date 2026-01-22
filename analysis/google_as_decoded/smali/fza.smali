.class public final Lfza;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfza;->d:Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lofb;-><init>(ILoei;)V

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
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lokh;

    .line 2
    .line 3
    check-cast p2, Loei;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Locn;->a:Locn;

    .line 10
    .line 11
    check-cast p0, Lfza;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lfza;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Loeq;->a:Loeq;

    .line 2
    .line 3
    iget v1, p0, Lfza;->c:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-eq v1, v2, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lfza;->b:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v3, p0, Lfza;->a:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lfza;->d:Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;

    .line 33
    .line 34
    sget-object v1, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->a:Llph;

    .line 35
    .line 36
    iput v3, p0, Lfza;->c:I

    .line 37
    .line 38
    iget-object p1, p1, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->c:Lfzb;

    .line 39
    .line 40
    invoke-interface {p1}, Lfzb;->b()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-ne p1, v0, :cond_3

    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_3
    :goto_0
    sget-object p1, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->a:Llph;

    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    iput-object p1, p0, Lfza;->a:Ljava/lang/Object;

    .line 51
    .line 52
    iput-object p1, p0, Lfza;->b:Ljava/lang/Object;

    .line 53
    .line 54
    iput v2, p0, Lfza;->c:I

    .line 55
    .line 56
    iget-object p1, p0, Lfza;->d:Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;

    .line 57
    .line 58
    iget-object p1, p1, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->f:Lond;

    .line 59
    .line 60
    invoke-interface {p1, p0}, Lond;->c(Loei;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eq p1, v0, :cond_7

    .line 65
    .line 66
    :cond_4
    :goto_1
    sget-object p1, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->a:Llph;

    .line 67
    .line 68
    iget-object p1, p0, Lfza;->d:Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;

    .line 69
    .line 70
    iget-object p1, p1, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->e:Ljava/util/concurrent/PriorityBlockingQueue;

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/util/concurrent/PriorityBlockingQueue;->poll()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    move-object v3, p1

    .line 77
    check-cast v3, Lfww;

    .line 78
    .line 79
    if-eqz v3, :cond_6

    .line 80
    .line 81
    iget-object v1, p0, Lfza;->d:Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;

    .line 82
    .line 83
    new-instance p1, Lfyz;

    .line 84
    .line 85
    invoke-direct {p1, v3}, Lfyz;-><init>(Lfww;)V

    .line 86
    .line 87
    .line 88
    iget-object v4, v1, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->h:Lnzn;

    .line 89
    .line 90
    invoke-virtual {v4, p1}, Lnzn;->F(Lofi;)V

    .line 91
    .line 92
    .line 93
    iput-object v3, p0, Lfza;->a:Ljava/lang/Object;

    .line 94
    .line 95
    iput-object v1, p0, Lfza;->b:Ljava/lang/Object;

    .line 96
    .line 97
    const/4 p1, 0x3

    .line 98
    iput p1, p0, Lfza;->c:I

    .line 99
    .line 100
    iget-object p1, v1, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->c:Lfzb;

    .line 101
    .line 102
    invoke-interface {p1, v3}, Lfzb;->c(Lfww;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    if-ne p1, v0, :cond_5

    .line 107
    .line 108
    return-object v0

    .line 109
    :cond_5
    :goto_2
    sget-object p1, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->a:Llph;

    .line 110
    .line 111
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Llpe;

    .line 116
    .line 117
    check-cast v1, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;

    .line 118
    .line 119
    iget-object v1, v1, Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;->e:Ljava/util/concurrent/PriorityBlockingQueue;

    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/util/concurrent/PriorityBlockingQueue;->size()I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    move-object v4, v3

    .line 126
    check-cast v4, Lfww;

    .line 127
    .line 128
    iget-object v4, v4, Lfww;->f:Lfvc;

    .line 129
    .line 130
    invoke-virtual {v4}, Lfvc;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-static {v4}, Lfye;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    const-string v5, "[%d] fragments remain to process, dispatched event [%s]"

    .line 139
    .line 140
    invoke-interface {p1, v5, v1, v4}, Llpe;->z(Ljava/lang/String;ILjava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    :cond_6
    if-nez v3, :cond_4

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_7
    return-object v0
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 0

    .line 1
    new-instance p1, Lfza;

    .line 2
    .line 3
    iget-object p0, p0, Lfza;->d:Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lfza;-><init>(Lcom/google/android/apps/miphone/aiai/pecan/pipelines/impl/ConversationTaskQueueImpl;Loei;)V

    .line 6
    .line 7
    .line 8
    return-object p1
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
