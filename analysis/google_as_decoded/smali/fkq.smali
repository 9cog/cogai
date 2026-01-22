.class final Lfkq;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Lfkq;

.field public static final b:Lfkq;


# instance fields
.field private final synthetic c:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfkq;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lfkq;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lfkq;->b:Lfkq;

    .line 8
    .line 9
    new-instance v0, Lfkq;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, Lfkq;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lfkq;->a:Lfkq;

    .line 16
    .line 17
    return-void
    .line 18
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfkq;->c:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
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
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v0, v0, Lfkq;->c:I

    .line 4
    .line 5
    const-string v1, "$this$dataTypeDescriptor"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move-object/from16 v0, p1

    .line 10
    .line 11
    check-cast v0, Lizc;

    .line 12
    .line 13
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "term"

    .line 17
    .line 18
    sget-object v2, Lizx;->c:Lizx;

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Lizm;

    .line 24
    .line 25
    const-string v19, "PROMINENT_SCREEN_ENTITY"

    .line 26
    .line 27
    const-string v20, "PROMINENT_SCREEN_ENTITY_RAW"

    .line 28
    .line 29
    const-string v2, "CALL"

    .line 30
    .line 31
    const-string v3, "COPY_TO_CLIPBOARD"

    .line 32
    .line 33
    const-string v4, "EMAIL_SNIPPET"

    .line 34
    .line 35
    const-string v5, "EMAIL_SENDER"

    .line 36
    .line 37
    const-string v6, "EMAIL_TITLE"

    .line 38
    .line 39
    const-string v7, "FEED_POST_AUTHOR"

    .line 40
    .line 41
    const-string v8, "FOLLOW"

    .line 42
    .line 43
    const-string v9, "LISTEN_TO_MUSIC"

    .line 44
    .line 45
    const-string v10, "NAVIGATE"

    .line 46
    .line 47
    const-string v11, "RECEIVE_CHAT_MESSAGE"

    .line 48
    .line 49
    const-string v12, "SEARCH_ON_GOOGLE"

    .line 50
    .line 51
    const-string v13, "SEND_CHAT_MESSAGE"

    .line 52
    .line 53
    const-string v14, "TYPING"

    .line 54
    .line 55
    const-string v15, "VIEW_ON_SCREEN"

    .line 56
    .line 57
    const-string v16, "VISIT_PROFILE_PAGE"

    .line 58
    .line 59
    const-string v17, "VISIT_WEBSITE"

    .line 60
    .line 61
    const-string v18, "WATCH_VIDEO_CLIP"

    .line 62
    .line 63
    filled-new-array/range {v2 .. v20}, [Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-static {v2}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    const-string v3, "com.google.android.apps.miphone.aiai.interestsmodel.schema.EntityInference.EntityInteractionType"

    .line 72
    .line 73
    invoke-direct {v1, v3, v2}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 74
    .line 75
    .line 76
    const-string v2, "topSupportingInteractionType"

    .line 77
    .line 78
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 79
    .line 80
    .line 81
    new-instance v1, Lizq;

    .line 82
    .line 83
    sget-object v2, Lizx;->c:Lizx;

    .line 84
    .line 85
    invoke-direct {v1, v2}, Lizq;-><init>(Lhie;)V

    .line 86
    .line 87
    .line 88
    const-string v2, "kgCollections"

    .line 89
    .line 90
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 91
    .line 92
    .line 93
    new-instance v1, Lizq;

    .line 94
    .line 95
    sget-object v2, Lizx;->c:Lizx;

    .line 96
    .line 97
    invoke-direct {v1, v2}, Lizq;-><init>(Lhie;)V

    .line 98
    .line 99
    .line 100
    const-string v2, "sourcePackages"

    .line 101
    .line 102
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 103
    .line 104
    .line 105
    const-string v1, "tcConfidenceScore"

    .line 106
    .line 107
    sget-object v2, Lizn;->c:Lizn;

    .line 108
    .line 109
    invoke-virtual {v0, v1, v2}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 110
    .line 111
    .line 112
    const-string v1, "interactionsCount"

    .line 113
    .line 114
    sget-object v2, Lizp;->c:Lizp;

    .line 115
    .line 116
    invoke-virtual {v0, v1, v2}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 117
    .line 118
    .line 119
    sget-object v0, Locn;->a:Locn;

    .line 120
    .line 121
    return-object v0

    .line 122
    :cond_0
    move-object/from16 v0, p1

    .line 123
    .line 124
    check-cast v0, Lizc;

    .line 125
    .line 126
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    new-instance v1, Lizq;

    .line 130
    .line 131
    sget v2, Logx;->a:I

    .line 132
    .line 133
    new-instance v2, Logj;

    .line 134
    .line 135
    const-class v3, Lfko;

    .line 136
    .line 137
    invoke-direct {v2, v3}, Logj;-><init>(Ljava/lang/Class;)V

    .line 138
    .line 139
    .line 140
    sget-object v3, Lfkq;->b:Lfkq;

    .line 141
    .line 142
    const-string v4, "com.google.android.apps.miphone.aiai.interestsmodel.api.AsrBiasingInfo.BiasedTerm"

    .line 143
    .line 144
    invoke-virtual {v0, v4, v2, v3}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-direct {v1, v2}, Lizq;-><init>(Lhie;)V

    .line 149
    .line 150
    .line 151
    const-string v2, "terms"

    .line 152
    .line 153
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 154
    .line 155
    .line 156
    const-string v1, "boostValue"

    .line 157
    .line 158
    sget-object v2, Lizn;->c:Lizn;

    .line 159
    .line 160
    invoke-virtual {v0, v1, v2}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 161
    .line 162
    .line 163
    sget-object v0, Locn;->a:Locn;

    .line 164
    .line 165
    return-object v0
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
