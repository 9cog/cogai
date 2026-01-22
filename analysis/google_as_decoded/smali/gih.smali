.class public final synthetic Lgih;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lgil;


# direct methods
.method public synthetic constructor <init>(Lgil;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgih;->a:Lgil;

    .line 5
    .line 6
    return-void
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


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 7

    .line 1
    check-cast p1, Llgq;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x2

    .line 6
    if-eqz p1, :cond_4

    .line 7
    .line 8
    invoke-virtual {p1}, Llgq;->size()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-eq v3, v2, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    iget-object p0, p0, Lgih;->a:Lgil;

    .line 16
    .line 17
    invoke-virtual {p1, v1}, Llgq;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/Long;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Llgq;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Ljava/lang/Long;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 33
    .line 34
    .line 35
    monitor-enter p0

    .line 36
    :try_start_0
    iget-object v0, p0, Lgil;->d:Leaq;

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-interface {v0, v1}, Leaq;->a(Ljava/lang/Long;)Ljava/io/InputStream;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lgil;->d:Leaq;

    .line 45
    .line 46
    invoke-interface {v1, p1}, Leaq;->a(Ljava/lang/Long;)Ljava/io/InputStream;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    if-nez p1, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    iget-object v1, p0, Lgil;->b:Lmar;

    .line 56
    .line 57
    new-instance v2, Lgii;

    .line 58
    .line 59
    invoke-direct {v2, p0, p1}, Lgii;-><init>(Lgil;Ljava/io/InputStream;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v1, v2}, Lmar;->b(Ljava/util/concurrent/Callable;)Lman;

    .line 63
    .line 64
    .line 65
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    monitor-exit p0

    .line 70
    goto :goto_3

    .line 71
    :cond_2
    :goto_0
    sget-object p1, Lgil;->a:Llph;

    .line 72
    .line 73
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Llpe;

    .line 78
    .line 79
    const-string v0, "com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController"

    .line 80
    .line 81
    const-string v1, "initializeAsync"

    .line 82
    .line 83
    const-string v3, "AiAiAudioController.java"

    .line 84
    .line 85
    const/16 v4, 0xb0

    .line 86
    .line 87
    invoke-interface {p1, v0, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Llpe;

    .line 92
    .line 93
    const-string v0, "Input streams unavailable"

    .line 94
    .line 95
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    new-instance p1, Ljsj;

    .line 99
    .line 100
    invoke-direct {p1, v2}, Ljsj;-><init>(I)V

    .line 101
    .line 102
    .line 103
    invoke-static {p1}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    monitor-exit p0

    .line 108
    goto :goto_3

    .line 109
    :cond_3
    new-instance p1, Ljsj;

    .line 110
    .line 111
    const/4 v0, 0x3

    .line 112
    invoke-direct {p1, v0}, Ljsj;-><init>(I)V

    .line 113
    .line 114
    .line 115
    invoke-static {p1}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    monitor-exit p0

    .line 120
    goto :goto_3

    .line 121
    :catchall_0
    move-exception p1

    .line 122
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 123
    throw p1

    .line 124
    :cond_4
    :goto_1
    sget-object p0, Lgil;->a:Llph;

    .line 125
    .line 126
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    check-cast p0, Llpe;

    .line 131
    .line 132
    const-string v3, "AiAiAudioController.java"

    .line 133
    .line 134
    const-string v4, "com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController"

    .line 135
    .line 136
    const-string v5, "initializeAsync"

    .line 137
    .line 138
    const/16 v6, 0xa1

    .line 139
    .line 140
    invoke-interface {p0, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    check-cast p0, Llpe;

    .line 145
    .line 146
    if-nez p1, :cond_5

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_5
    invoke-virtual {p1}, Llgq;->size()I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    :goto_2
    const-string p1, "Expected %d streams but %d stream(s) created"

    .line 154
    .line 155
    invoke-interface {p0, p1, v2, v1}, Llpe;->x(Ljava/lang/String;II)V

    .line 156
    .line 157
    .line 158
    new-instance p0, Ljsj;

    .line 159
    .line 160
    invoke-direct {p0, v0}, Ljsj;-><init>(I)V

    .line 161
    .line 162
    .line 163
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    :goto_3
    return-object p1
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
