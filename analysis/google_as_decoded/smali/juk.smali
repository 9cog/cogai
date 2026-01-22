.class final Ljuk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ljuo;


# direct methods
.method public constructor <init>(Ljuo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ljuk;->a:Ljuo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.method public final a(Ljava/lang/Throwable;)V
    .locals 5

    .line 1
    sget-object v0, Ljuo;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llnz;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Llnz;

    .line 14
    .line 15
    const/16 v1, 0x19d

    .line 16
    .line 17
    const-string v2, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer"

    .line 18
    .line 19
    const-string v3, "handleDetectionError"

    .line 20
    .line 21
    const-string v4, "SodaSpeechRecognizer.java"

    .line 22
    .line 23
    invoke-interface {v0, v2, v3, v1, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Llnz;

    .line 28
    .line 29
    const-string v1, "startDetection failed"

    .line 30
    .line 31
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Ljuk;->a:Ljuo;

    .line 35
    .line 36
    iget-object v0, p0, Ljuo;->b:Ljtf;

    .line 37
    .line 38
    invoke-interface {v0}, Ljtf;->g()V

    .line 39
    .line 40
    .line 41
    move-object v0, p1

    .line 42
    :goto_0
    if-eqz v0, :cond_1

    .line 43
    .line 44
    const-class v1, Ljsk;

    .line 45
    .line 46
    invoke-virtual {v1, v0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_0

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/4 v0, 0x0

    .line 59
    :goto_1
    instance-of v1, v0, Ljsk;

    .line 60
    .line 61
    if-eqz v1, :cond_2

    .line 62
    .line 63
    sget-object v1, Ljuo;->a:Llob;

    .line 64
    .line 65
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Llnz;

    .line 70
    .line 71
    invoke-interface {v1, p1}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    check-cast p1, Llnz;

    .line 76
    .line 77
    const/16 v1, 0x1a1

    .line 78
    .line 79
    invoke-interface {p1, v2, v3, v1, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Llnz;

    .line 84
    .line 85
    const-string v1, "Transcription error"

    .line 86
    .line 87
    invoke-interface {p1, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iget-object p0, p0, Ljuo;->l:Ljur;

    .line 91
    .line 92
    check-cast v0, Ljsk;

    .line 93
    .line 94
    invoke-interface {p0, v0}, Ljur;->e(Ljsk;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_2
    sget-object v0, Ljuo;->a:Llob;

    .line 99
    .line 100
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Llnz;

    .line 105
    .line 106
    invoke-interface {v0, p1}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    check-cast p1, Llnz;

    .line 111
    .line 112
    const/16 v0, 0x1a4

    .line 113
    .line 114
    invoke-interface {p1, v2, v3, v0, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Llnz;

    .line 119
    .line 120
    const-string v0, "Recognizer generic error"

    .line 121
    .line 122
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    iget-object p0, p0, Ljuo;->l:Ljur;

    .line 126
    .line 127
    new-instance p1, Ljsi;

    .line 128
    .line 129
    const/4 v0, 0x1

    .line 130
    invoke-direct {p1, v0}, Ljsi;-><init>(I)V

    .line 131
    .line 132
    .line 133
    invoke-interface {p0, p1}, Ljur;->e(Ljsk;)V

    .line 134
    .line 135
    .line 136
    return-void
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

.method public final b(Ljava/lang/Object;)V
    .locals 3

    .line 1
    sget-object p0, Ljuo;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Llnz;

    .line 8
    .line 9
    const-string p1, "onSuccess"

    .line 10
    .line 11
    const/16 v0, 0x17b

    .line 12
    .line 13
    const-string v1, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer$1"

    .line 14
    .line 15
    const-string v2, "SodaSpeechRecognizer.java"

    .line 16
    .line 17
    invoke-interface {p0, v1, p1, v0, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llnz;

    .line 22
    .line 23
    const-string p1, "Audio process finished, transcription completed."

    .line 24
    .line 25
    invoke-interface {p0, p1}, Llnz;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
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
.end method
