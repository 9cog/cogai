.class final Ldhc;
.super Landroid/speech/tts/UtteranceProgressListener;
.source "PG"


# instance fields
.field final synthetic a:Ldhe;


# direct methods
.method public constructor <init>(Ldhe;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldhc;->a:Ldhe;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/speech/tts/UtteranceProgressListener;-><init>()V

    .line 4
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
.method public final onDone(Ljava/lang/String;)V
    .locals 5

    .line 1
    sget-object v0, Ldhe;->a:Llph;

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
    const/16 v1, 0x1d2

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsSynthesizerImpl"

    .line 12
    .line 13
    const-string v3, "handleRequestSuccess"

    .line 14
    .line 15
    const-string v4, "TtsSynthesizerImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "TtsSynthesizerImpl::handleRequestSuccess(): requestId: %s"

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Ldhc;->a:Ldhe;

    .line 29
    .line 30
    iget-object v0, p0, Ldhe;->c:Ljava/util/Map;

    .line 31
    .line 32
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ldhd;

    .line 37
    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    sget-object p0, Ldhe;->a:Llph;

    .line 41
    .line 42
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Llpe;

    .line 47
    .line 48
    const/16 v0, 0x1d6

    .line 49
    .line 50
    invoke-interface {p0, v2, v3, v0, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Llpe;

    .line 55
    .line 56
    const-string v0, "TtsSynthesizerImpl::handleRequestSuccess(): Illegal requestId: %s. The entry doesn\'t exist"

    .line 57
    .line 58
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 63
    .line 64
    .line 65
    move-result-wide v1

    .line 66
    iget-wide v3, v0, Ldhd;->b:J

    .line 67
    .line 68
    sub-long/2addr v1, v3

    .line 69
    iget-object p1, v0, Ldhd;->a:Ldgh;

    .line 70
    .line 71
    new-instance v3, Ldgi;

    .line 72
    .line 73
    invoke-direct {v3, p1, v1, v2}, Ldgi;-><init>(Ldgh;J)V

    .line 74
    .line 75
    .line 76
    iput-object v3, v0, Ldhd;->c:Ldgi;

    .line 77
    .line 78
    const/4 p1, 0x2

    .line 79
    iput p1, v0, Ldhd;->f:I

    .line 80
    .line 81
    invoke-virtual {p0}, Ldhe;->h()V

    .line 82
    .line 83
    .line 84
    return-void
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

.method public final onError(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "utteranceProgressListener.onError(): Error synthesizing the text."

    iget-object p0, p0, Ldhc;->a:Ldhe;

    invoke-virtual {p0, p1, v0}, Ldhe;->g(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final onError(Ljava/lang/String;I)V
    .locals 1

    .line 2
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    const-string v0, "utteranceProgressListener.onError(): Error synthesizing the text. Error Code: %s"

    .line 3
    invoke-static {v0, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    iget-object p0, p0, Ldhc;->a:Ldhe;

    .line 4
    invoke-virtual {p0, p1, p2}, Ldhe;->g(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final onStart(Ljava/lang/String;)V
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
