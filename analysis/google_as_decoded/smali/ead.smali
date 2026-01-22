.class final Lead;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Leae;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Leae;I)V
    .locals 0

    .line 1
    iput p2, p0, Lead;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lead;->a:Leae;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
.method public final a(Ljava/lang/Throwable;)V
    .locals 8

    .line 1
    iget v0, p0, Lead;->b:I

    .line 2
    .line 3
    const-string v1, "onFailure"

    .line 4
    .line 5
    const-string v2, "AsrSessionImpl.java"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Leae;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Llpe;

    .line 20
    .line 21
    const-string v0, "com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl$1"

    .line 22
    .line 23
    const/16 v3, 0x98

    .line 24
    .line 25
    invoke-interface {p1, v0, v1, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Llpe;

    .line 30
    .line 31
    const-string v0, "Couldn\'t get recognitionContext"

    .line 32
    .line 33
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Lead;->a:Leae;

    .line 37
    .line 38
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p0, p1}, Leae;->b(Lj$/util/Optional;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    instance-of v0, p1, Ljava/util/concurrent/CancellationException;

    .line 47
    .line 48
    const-string v3, "com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl$3"

    .line 49
    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    sget-object p1, Leae;->a:Llph;

    .line 53
    .line 54
    invoke-virtual {p1}, Llns;->d()Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Llpe;

    .line 59
    .line 60
    const/16 v0, 0xe6

    .line 61
    .line 62
    invoke-interface {p1, v3, v1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Llpe;

    .line 67
    .line 68
    const-string v0, "runModel(): Runner cancelled"

    .line 69
    .line 70
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    instance-of v0, p1, Ljava/io/InterruptedIOException;

    .line 75
    .line 76
    if-eqz v0, :cond_2

    .line 77
    .line 78
    sget-object p1, Leae;->a:Llph;

    .line 79
    .line 80
    invoke-virtual {p1}, Llns;->d()Lloq;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Llpe;

    .line 85
    .line 86
    const/16 v0, 0xe8

    .line 87
    .line 88
    invoke-interface {p1, v3, v1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Llpe;

    .line 93
    .line 94
    const-string v0, "runModel(): Audio stopped"

    .line 95
    .line 96
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_2
    sget-object v0, Leae;->a:Llph;

    .line 101
    .line 102
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    const-string v4, "onFailure"

    .line 107
    .line 108
    const/16 v5, 0xea

    .line 109
    .line 110
    const-string v2, "runModel(): Error when pushing audio to Soda speech recognizer"

    .line 111
    .line 112
    const-string v3, "com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl$3"

    .line 113
    .line 114
    const-string v6, "AsrSessionImpl.java"

    .line 115
    .line 116
    move-object v7, p1

    .line 117
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    :goto_0
    iget-object p0, p0, Lead;->a:Leae;

    .line 121
    .line 122
    invoke-virtual {p0}, Leae;->c()V

    .line 123
    .line 124
    .line 125
    return-void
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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Lead;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lnbo;

    .line 6
    .line 7
    invoke-static {p1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p0, p0, Lead;->a:Leae;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Leae;->b(Lj$/util/Optional;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    check-cast p1, Ljava/lang/Void;

    .line 18
    .line 19
    sget-object p0, Leae;->a:Llph;

    .line 20
    .line 21
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Llpe;

    .line 26
    .line 27
    const-string p1, "onSuccess"

    .line 28
    .line 29
    const/16 v0, 0xe0

    .line 30
    .line 31
    const-string v1, "com/google/android/apps/miphone/aiai/common/asr/soda/AsrSessionImpl$3"

    .line 32
    .line 33
    const-string v2, "AsrSessionImpl.java"

    .line 34
    .line 35
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Llpe;

    .line 40
    .line 41
    const-string p1, "runModel(): Future completed"

    .line 42
    .line 43
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-void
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
