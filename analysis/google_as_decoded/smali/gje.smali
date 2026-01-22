.class public final synthetic Lgje;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p2, p0, Lgje;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lgje;->a:Ljava/lang/String;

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
    iget v0, p0, Lgje;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljsf;

    .line 6
    .line 7
    sget-object v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->a:Llph;

    .line 8
    .line 9
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Llpe;

    .line 14
    .line 15
    const/16 v1, 0x98

    .line 16
    .line 17
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator"

    .line 18
    .line 19
    const-string v3, "getLanguagePackInfo"

    .line 20
    .line 21
    const-string v4, "SpeechSuperpackDirGenerator.java"

    .line 22
    .line 23
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Llpe;

    .line 28
    .line 29
    iget-object v1, p1, Ljsk;->b:Ljsd;

    .line 30
    .line 31
    iget v1, v1, Ljsd;->a:I

    .line 32
    .line 33
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-object v5, p1, Ljsf;->a:Ljava/lang/String;

    .line 38
    .line 39
    iget-object p0, p0, Lgje;->a:Ljava/lang/String;

    .line 40
    .line 41
    const-string v6, "Failed to get language pack from Superpacks for [%s]. Error: %d; message: %s"

    .line 42
    .line 43
    invoke-interface {v0, v6, p0, v1, v5}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :try_start_0
    const-string v0, ""

    .line 47
    .line 48
    invoke-static {v0, p0}, Lhqf;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 53
    .line 54
    .line 55
    move-result-object p0
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    return-object p0

    .line 57
    :catch_0
    sget-object p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->a:Llph;

    .line 58
    .line 59
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Llpe;

    .line 64
    .line 65
    const/16 v0, 0xa2

    .line 66
    .line 67
    invoke-interface {p0, v2, v3, v0, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, Llpe;

    .line 72
    .line 73
    const-string v0, "No sysimg LP for backup"

    .line 74
    .line 75
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p1

    .line 79
    :cond_0
    check-cast p1, Ljava/lang/String;

    .line 80
    .line 81
    iget-object p0, p0, Lgje;->a:Ljava/lang/String;

    .line 82
    .line 83
    sget-object v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->a:Llph;

    .line 84
    .line 85
    :try_start_1
    sget-object v0, Ljuw;->a:Ljuw;

    .line 86
    .line 87
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {p1, p0}, Lhqf;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 96
    .line 97
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-nez v1, :cond_1

    .line 102
    .line 103
    invoke-virtual {v0}, Lmns;->o()V

    .line 104
    .line 105
    .line 106
    :cond_1
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 107
    .line 108
    check-cast v1, Ljuw;

    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    iget v2, v1, Ljuw;->b:I

    .line 114
    .line 115
    or-int/lit8 v2, v2, 0x2

    .line 116
    .line 117
    iput v2, v1, Ljuw;->b:I

    .line 118
    .line 119
    iput-object p1, v1, Ljuw;->d:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    check-cast p1, Ljuw;

    .line 126
    .line 127
    invoke-static {p0, p1}, Llgy;->j(Ljava/lang/Object;Ljava/lang/Object;)Llgy;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 132
    .line 133
    .line 134
    move-result-object p0
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 135
    goto :goto_0

    .line 136
    :catch_1
    new-instance p0, Ljsf;

    .line 137
    .line 138
    const/16 p1, 0xd

    .line 139
    .line 140
    const-string v0, "Language pack from Superpacks is empty"

    .line 141
    .line 142
    invoke-direct {p0, p1, v0}, Ljsf;-><init>(ILjava/lang/String;)V

    .line 143
    .line 144
    .line 145
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    :goto_0
    return-object p0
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
