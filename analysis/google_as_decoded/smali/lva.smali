.class public final synthetic Llva;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Llvf;

.field public final synthetic b:Lman;


# direct methods
.method public synthetic constructor <init>(Llvf;Lman;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Llva;->a:Llvf;

    .line 5
    .line 6
    iput-object p2, p0, Llva;->b:Lman;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 7

    .line 1
    iget-object v0, p0, Llva;->b:Lman;

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Exception;

    .line 4
    .line 5
    invoke-interface {v0}, Lman;->isCancelled()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object p0, p0, Llva;->a:Llvf;

    .line 13
    .line 14
    iget-object v0, p0, Llvf;->e:Lkzz;

    .line 15
    .line 16
    iget v1, p0, Llvf;->g:I

    .line 17
    .line 18
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lkzz;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Llvf;->c:Lluy;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lluy;->bx(I)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const-wide/16 v3, 0x0

    .line 30
    .line 31
    const-wide/16 v5, -0x1

    .line 32
    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v2, 0x1

    .line 37
    invoke-virtual {v0, v1}, Lluy;->bx(I)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eq v2, v0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    move-wide v5, v3

    .line 45
    :goto_0
    cmp-long v0, v5, v3

    .line 46
    .line 47
    const-string v1, "com/google/android/libraries/micore/superpacks/packs/DownloadFetcher$1"

    .line 48
    .line 49
    const-string v2, "DownloadFetcher.java"

    .line 50
    .line 51
    if-ltz v0, :cond_3

    .line 52
    .line 53
    iget-object v0, p0, Llvf;->d:Lkzk;

    .line 54
    .line 55
    invoke-interface {v0, p1}, Lkzk;->a(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    sget-object v0, Lilj;->a:Llph;

    .line 62
    .line 63
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-interface {v0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Llpe;

    .line 72
    .line 73
    const-string v0, "retryableExceptionCaught"

    .line 74
    .line 75
    const/16 v3, 0x42

    .line 76
    .line 77
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Llpe;

    .line 82
    .line 83
    const-string v0, "Retriable exception caught"

    .line 84
    .line 85
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Llvf;->e()V

    .line 89
    .line 90
    .line 91
    sget-object p0, Llvf;->a:Ljava/lang/Object;

    .line 92
    .line 93
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    :goto_1
    return-object v0

    .line 98
    :cond_3
    sget-object v0, Lilj;->a:Llph;

    .line 99
    .line 100
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-interface {v0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Llpe;

    .line 109
    .line 110
    const-string v3, "terminalExceptionCaught"

    .line 111
    .line 112
    const/16 v4, 0x48

    .line 113
    .line 114
    invoke-interface {v0, v1, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    check-cast v0, Llpe;

    .line 119
    .line 120
    const-string v1, "Terminal exception caught"

    .line 121
    .line 122
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    new-instance v0, Lluu;

    .line 126
    .line 127
    iget p0, p0, Llvf;->g:I

    .line 128
    .line 129
    invoke-direct {v0, p1}, Lluu;-><init>(Ljava/lang/Exception;)V

    .line 130
    .line 131
    .line 132
    throw v0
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
