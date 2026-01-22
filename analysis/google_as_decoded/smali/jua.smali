.class public final synthetic Ljua;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljuo;


# direct methods
.method public synthetic constructor <init>(Ljuo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljua;->a:Ljuo;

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
    .locals 5

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object p0, p0, Ljua;->a:Ljuo;

    .line 4
    .line 5
    iget-object v0, p0, Ljuo;->b:Ljtf;

    .line 6
    .line 7
    invoke-interface {v0}, Ljtf;->g()V

    .line 8
    .line 9
    .line 10
    instance-of v0, p1, Ljsf;

    .line 11
    .line 12
    const-string v1, "handleStartListeningError"

    .line 13
    .line 14
    const-string v2, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer"

    .line 15
    .line 16
    const-string v3, "SodaSpeechRecognizer.java"

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    sget-object v0, Ljuo;->a:Llob;

    .line 21
    .line 22
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Llnz;

    .line 27
    .line 28
    const/16 v4, 0x18a

    .line 29
    .line 30
    invoke-interface {v0, v2, v1, v4, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Llnz;

    .line 35
    .line 36
    check-cast p1, Ljsf;

    .line 37
    .line 38
    iget-object v1, p1, Ljsk;->b:Ljsd;

    .line 39
    .line 40
    iget v1, v1, Ljsd;->a:I

    .line 41
    .line 42
    const-string v2, "Failed to get language pack of required locale: error %d"

    .line 43
    .line 44
    invoke-interface {v0, v2, v1}, Llnz;->t(Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, Ljuo;->l:Ljur;

    .line 48
    .line 49
    invoke-interface {p0, p1}, Ljur;->e(Ljsk;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    instance-of v0, p1, Ljsh;

    .line 54
    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    sget-object v0, Ljuo;->a:Llob;

    .line 58
    .line 59
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Llnz;

    .line 64
    .line 65
    const/16 v4, 0x18f

    .line 66
    .line 67
    invoke-interface {v0, v2, v1, v4, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Llnz;

    .line 72
    .line 73
    check-cast p1, Ljsh;

    .line 74
    .line 75
    iget-object v1, p1, Ljsk;->b:Ljsd;

    .line 76
    .line 77
    iget v1, v1, Ljsd;->a:I

    .line 78
    .line 79
    const-string v2, "Soda recognizer failed to initialize: ConfigStatus %d!"

    .line 80
    .line 81
    invoke-interface {v0, v2, v1}, Llnz;->t(Ljava/lang/String;I)V

    .line 82
    .line 83
    .line 84
    iget-object p0, p0, Ljuo;->l:Ljur;

    .line 85
    .line 86
    invoke-interface {p0, p1}, Ljur;->e(Ljsk;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    sget-object v0, Ljuo;->a:Llob;

    .line 91
    .line 92
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Llnz;

    .line 97
    .line 98
    invoke-interface {v0, p1}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Llnz;

    .line 103
    .line 104
    const/16 v0, 0x194

    .line 105
    .line 106
    invoke-interface {p1, v2, v1, v0, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    check-cast p1, Llnz;

    .line 111
    .line 112
    const-string v0, "Soda recognizer failed to initialize: ConfigStatus UNKNOWN_FAILURE!"

    .line 113
    .line 114
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    iget-object p0, p0, Ljuo;->l:Ljur;

    .line 118
    .line 119
    new-instance p1, Ljsh;

    .line 120
    .line 121
    sget-object v0, Lnat;->b:Lnat;

    .line 122
    .line 123
    invoke-direct {p1, v0}, Ljsh;-><init>(Lnat;)V

    .line 124
    .line 125
    .line 126
    invoke-interface {p0, p1}, Ljur;->e(Ljsk;)V

    .line 127
    .line 128
    .line 129
    :goto_0
    sget-object p0, Lmai;->a:Lman;

    .line 130
    .line 131
    return-object p0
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
