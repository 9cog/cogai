.class public final Lgjk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lgjk;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p1, p0, Lgjk;->b:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;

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
    sget-object v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v4, "onFailure"

    .line 8
    .line 9
    const/16 v5, 0x82

    .line 10
    .line 11
    const-string v2, "Failed to check Speech Superpacks"

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator$1"

    .line 14
    .line 15
    const-string v6, "SpeechSuperpackDirGenerator.java"

    .line 16
    .line 17
    move-object v7, p1

    .line 18
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lgjk;->b:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->g()V

    .line 24
    .line 25
    .line 26
    return-void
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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lgjk;->b:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;

    .line 2
    .line 3
    check-cast p1, Lj$/util/Optional;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->g()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lj$/util/Optional;->isPresent()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const-string v0, "onSuccess"

    .line 13
    .line 14
    const-string v1, "com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator$1"

    .line 15
    .line 16
    const-string v2, "SpeechSuperpackDirGenerator.java"

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Lgjk;->b:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;

    .line 21
    .line 22
    iget-object v3, p1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->b:Lhdy;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->b()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-interface {v3}, Lhdy;->f()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lgjm;

    .line 33
    .line 34
    iget v3, v3, Lgjm;->f:I

    .line 35
    .line 36
    if-eq p1, v3, :cond_0

    .line 37
    .line 38
    iget-object p0, p0, Lgjk;->b:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->i()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    sget-object p1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->a:Llph;

    .line 45
    .line 46
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Llpe;

    .line 51
    .line 52
    const/16 v3, 0x78

    .line 53
    .line 54
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Llpe;

    .line 59
    .line 60
    iget-object p0, p0, Lgjk;->a:Ljava/lang/String;

    .line 61
    .line 62
    const-string v0, "Language pack in system locale [%s] is up-to-date"

    .line 63
    .line 64
    invoke-interface {p1, v0, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_1
    sget-object p1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->a:Llph;

    .line 69
    .line 70
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Llpe;

    .line 75
    .line 76
    const/16 v3, 0x7b

    .line 77
    .line 78
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    check-cast p1, Llpe;

    .line 83
    .line 84
    iget-object v0, p0, Lgjk;->a:Ljava/lang/String;

    .line 85
    .line 86
    const-string v1, "Pre-download language pack in system locale [%s]"

    .line 87
    .line 88
    invoke-interface {p1, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Lgjk;->b:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;

    .line 92
    .line 93
    iget-object p0, p0, Lgjk;->a:Ljava/lang/String;

    .line 94
    .line 95
    const/4 v0, 0x0

    .line 96
    invoke-virtual {p1, p0, v0}, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->e(Ljava/lang/String;Z)Lman;

    .line 97
    .line 98
    .line 99
    return-void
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
