.class final Ldrk;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ldrk;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ldrk;

    .line 2
    .line 3
    invoke-direct {v0}, Ldrk;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ldrk;->a:Ldrk;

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
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Logp;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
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
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, Lizc;

    .line 2
    .line 3
    const-string p0, "$this$dataTypeDescriptor"

    .line 4
    .line 5
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "timestampMillis"

    .line 9
    .line 10
    sget-object v0, Lizr;->c:Lizr;

    .line 11
    .line 12
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 13
    .line 14
    .line 15
    const-string p0, "countryCode"

    .line 16
    .line 17
    sget-object v0, Lizx;->c:Lizx;

    .line 18
    .line 19
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 20
    .line 21
    .line 22
    const-string p0, "shardVersion"

    .line 23
    .line 24
    sget-object v0, Lizp;->c:Lizp;

    .line 25
    .line 26
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 27
    .line 28
    .line 29
    const-string p0, "shardCountry"

    .line 30
    .line 31
    sget-object v0, Lizx;->c:Lizx;

    .line 32
    .line 33
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 34
    .line 35
    .line 36
    const-string p0, "packageName"

    .line 37
    .line 38
    sget-object v0, Lizx;->c:Lizx;

    .line 39
    .line 40
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 41
    .line 42
    .line 43
    new-instance p0, Lizm;

    .line 44
    .line 45
    const-string v10, "DELAYED"

    .line 46
    .line 47
    const-string v11, "UNRECOGNIZED"

    .line 48
    .line 49
    const-string v0, "RECOGNITION_RESULT_UNSPECIFIED"

    .line 50
    .line 51
    const-string v1, "RECOGNIZED"

    .line 52
    .line 53
    const-string v2, "NOT_RECOGNIZED"

    .line 54
    .line 55
    const-string v3, "NOT_MUSIC"

    .line 56
    .line 57
    const-string v4, "RECOGNIZED_DENYLISTED"

    .line 58
    .line 59
    const-string v5, "SUPPRESSED_AUDIO_PLAYING"

    .line 60
    .line 61
    const-string v6, "SUPPRESSED_AUDIO_RECORDING"

    .line 62
    .line 63
    const-string v7, "SUPPRESSED_PHONE_CALL"

    .line 64
    .line 65
    const-string v8, "SUPPRESSED_NOT_SYSTEM_USER"

    .line 66
    .line 67
    const-string v9, "SUPPRESSED_AUDIO_CASTING"

    .line 68
    .line 69
    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const-string v1, "com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.NowPlayingFederatedRecognitionResult"

    .line 78
    .line 79
    invoke-direct {p0, v1, v0}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 80
    .line 81
    .line 82
    const-string v0, "recognitionResult"

    .line 83
    .line 84
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 85
    .line 86
    .line 87
    new-instance p0, Lizm;

    .line 88
    .line 89
    const-string v5, "DSP_MUSIC_BREAK_MODEL"

    .line 90
    .line 91
    const-string v6, "UNRECOGNIZED"

    .line 92
    .line 93
    const-string v0, "UNSPECIFIED"

    .line 94
    .line 95
    const-string v1, "DSP_MODEL"

    .line 96
    .line 97
    const-string v2, "GET_MODEL_STATE_SCREEN_ON"

    .line 98
    .line 99
    const-string v3, "CLOUD_SEARCH"

    .line 100
    .line 101
    const-string v4, "DSP_NEGATIVE_EVENT"

    .line 102
    .line 103
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    const-string v1, "com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.NowPlayingFederatedRecognitionTrigger"

    .line 112
    .line 113
    invoke-direct {p0, v1, v0}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 114
    .line 115
    .line 116
    const-string v0, "recognitionTrigger"

    .line 117
    .line 118
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 119
    .line 120
    .line 121
    const-string p0, "detectedMusicScore"

    .line 122
    .line 123
    sget-object v0, Lizn;->c:Lizn;

    .line 124
    .line 125
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 126
    .line 127
    .line 128
    new-instance p0, Lizm;

    .line 129
    .line 130
    const-string v0, "DIFFERENT_FROM_LAST_MATCH"

    .line 131
    .line 132
    const-string v1, "UNRECOGNIZED"

    .line 133
    .line 134
    const-string v2, "LAST_MATCH_COMPARISON_UNSPECIFIED"

    .line 135
    .line 136
    const-string v3, "SAME_AS_LAST_MATCH"

    .line 137
    .line 138
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    const-string v1, "com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.NowPlayingFederatedLastMatchComparison"

    .line 147
    .line 148
    invoke-direct {p0, v1, v0}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 149
    .line 150
    .line 151
    const-string v0, "comparisonToLastMatch"

    .line 152
    .line 153
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 154
    .line 155
    .line 156
    sget-object p0, Locn;->a:Locn;

    .line 157
    .line 158
    return-object p0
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
