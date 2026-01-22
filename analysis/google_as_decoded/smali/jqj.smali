.class public final synthetic Ljqj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Ljqk;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(Ljqk;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljqj;->a:Ljqk;

    .line 5
    .line 6
    iput-wide p2, p0, Ljqj;->b:J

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
.method public final a()Lman;
    .locals 6

    .line 1
    iget-object v0, p0, Ljqj;->a:Ljqk;

    .line 2
    .line 3
    iget-boolean v1, v0, Ljqk;->h:Z

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    iget-object v1, v0, Ljqk;->i:Lmap;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-interface {v1, v2}, Lmap;->cancel(Z)Z

    .line 11
    .line 12
    .line 13
    iget-object v1, v0, Ljqk;->e:Lmar;

    .line 14
    .line 15
    new-instance v2, Ljqi;

    .line 16
    .line 17
    invoke-direct {v2, v0}, Ljqi;-><init>(Ljqk;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v2}, Lkwy;->d(Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-wide v3, v0, Ljqk;->c:J

    .line 25
    .line 26
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 27
    .line 28
    invoke-interface {v1, v2, v3, v4, v5}, Lmar;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lmap;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iput-object v1, v0, Ljqk;->i:Lmap;

    .line 33
    .line 34
    iget-boolean v1, v0, Ljqk;->j:Z

    .line 35
    .line 36
    if-nez v1, :cond_0

    .line 37
    .line 38
    iget-object v1, v0, Ljqk;->f:Lj$/util/Optional;

    .line 39
    .line 40
    new-instance v2, Ljqf;

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    invoke-direct {v2, v3}, Ljqf;-><init>(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 47
    .line 48
    .line 49
    iput-boolean v3, v0, Ljqk;->j:Z

    .line 50
    .line 51
    :cond_0
    iget-wide v1, p0, Ljqj;->b:J

    .line 52
    .line 53
    iget-object p0, v0, Ljqk;->b:Ljkw;

    .line 54
    .line 55
    const-wide/16 v3, 0x64

    .line 56
    .line 57
    mul-long/2addr v1, v3

    .line 58
    iget-wide v3, p0, Ljkw;->e:J

    .line 59
    .line 60
    div-long/2addr v1, v3

    .line 61
    long-to-int p0, v1

    .line 62
    iput p0, v0, Ljqk;->g:I

    .line 63
    .line 64
    sget-object p0, Ljqk;->a:Llob;

    .line 65
    .line 66
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    sget-object v1, Llpi;->a:Llot;

    .line 71
    .line 72
    const-string v2, "ModelDownloadCallback"

    .line 73
    .line 74
    invoke-interface {p0, v1, v2}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    check-cast p0, Llnz;

    .line 79
    .line 80
    const-string v1, "onProgress"

    .line 81
    .line 82
    const/16 v2, 0x6a

    .line 83
    .line 84
    const-string v3, "com/google/android/libraries/speech/modelmanager/languagepack/ModelDownloadCallback"

    .line 85
    .line 86
    const-string v4, "ModelDownloadCallback.java"

    .line 87
    .line 88
    invoke-interface {p0, v3, v1, v2, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    check-cast p0, Llnz;

    .line 93
    .line 94
    iget v1, v0, Ljqk;->g:I

    .line 95
    .line 96
    const-string v2, "onProgress: %s"

    .line 97
    .line 98
    invoke-interface {p0, v2, v1}, Llnz;->t(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    iget-object p0, v0, Ljqk;->d:Lj$/util/Optional;

    .line 102
    .line 103
    new-instance v1, Ljqd;

    .line 104
    .line 105
    invoke-direct {v1, v0}, Ljqd;-><init>(Ljqk;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 109
    .line 110
    .line 111
    :cond_1
    sget-object p0, Lmai;->a:Lman;

    .line 112
    .line 113
    return-object p0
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
