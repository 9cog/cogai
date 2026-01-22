.class final Lfxl;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Lfxl;

.field public static final b:Lfxl;

.field public static final c:Lfxl;

.field public static final d:Lfxl;


# instance fields
.field private final synthetic e:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfxl;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Lfxl;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lfxl;->d:Lfxl;

    .line 8
    .line 9
    new-instance v0, Lfxl;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, v1}, Lfxl;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lfxl;->c:Lfxl;

    .line 16
    .line 17
    new-instance v0, Lfxl;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {v0, v1}, Lfxl;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lfxl;->b:Lfxl;

    .line 24
    .line 25
    new-instance v0, Lfxl;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1}, Lfxl;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lfxl;->a:Lfxl;

    .line 32
    .line 33
    return-void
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
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfxl;->e:I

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
    .locals 6

    .line 1
    iget p0, p0, Lfxl;->e:I

    .line 2
    .line 3
    if-eqz p0, :cond_2

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p0, v0, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p0, v0, :cond_0

    .line 10
    .line 11
    check-cast p1, Lizc;

    .line 12
    .line 13
    const-string p0, "$this$dataTypeDescriptor"

    .line 14
    .line 15
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    sget p0, Logx;->a:I

    .line 19
    .line 20
    new-instance p0, Logj;

    .line 21
    .line 22
    const-class v0, Lfvn;

    .line 23
    .line 24
    invoke-direct {p0, v0}, Logj;-><init>(Ljava/lang/Class;)V

    .line 25
    .line 26
    .line 27
    sget-object v0, Lfxl;->b:Lfxl;

    .line 28
    .line 29
    const-string v1, "com.google.android.apps.miphone.aiai.pecan.api.EntityId.ParticipantId"

    .line 30
    .line 31
    invoke-virtual {p1, v1, p0, v0}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string v0, "id"

    .line 36
    .line 37
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 38
    .line 39
    .line 40
    const-string p0, "name"

    .line 41
    .line 42
    sget-object v0, Lizx;->c:Lizx;

    .line 43
    .line 44
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 45
    .line 46
    .line 47
    new-instance p0, Logj;

    .line 48
    .line 49
    const-class v0, Lfvu;

    .line 50
    .line 51
    invoke-direct {p0, v0}, Logj;-><init>(Ljava/lang/Class;)V

    .line 52
    .line 53
    .line 54
    sget-object v0, Lfxl;->a:Lfxl;

    .line 55
    .line 56
    const-string v1, "com.google.android.apps.miphone.aiai.pecan.api.SemanticName.PackageName"

    .line 57
    .line 58
    invoke-virtual {p1, v1, p0, v0}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const-string v0, "packageName"

    .line 63
    .line 64
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 65
    .line 66
    .line 67
    const-string p0, "isDeviceUser"

    .line 68
    .line 69
    sget-object v0, Lizg;->c:Lizg;

    .line 70
    .line 71
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 72
    .line 73
    .line 74
    const-string p0, "lastInteractionTimestamp"

    .line 75
    .line 76
    sget-object v0, Lizo;->c:Lizo;

    .line 77
    .line 78
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 79
    .line 80
    .line 81
    new-instance p0, Lizq;

    .line 82
    .line 83
    new-instance v0, Logj;

    .line 84
    .line 85
    const-class v1, Lfvl;

    .line 86
    .line 87
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 88
    .line 89
    .line 90
    sget-object v1, Lfxl;->c:Lfxl;

    .line 91
    .line 92
    const-string v2, "com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationThreadId"

    .line 93
    .line 94
    invoke-virtual {p1, v2, v0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 99
    .line 100
    .line 101
    const-string v0, "conversationThreadIds"

    .line 102
    .line 103
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 104
    .line 105
    .line 106
    new-instance p0, Lizm;

    .line 107
    .line 108
    const-string v4, "TRANSCRIPTION_CAPTION"

    .line 109
    .line 110
    const-string v5, "AMBIENT_ASR"

    .line 111
    .line 112
    const-string v0, "UNKNOWN"

    .line 113
    .line 114
    const-string v1, "CONVERSATION_NOTIFICATION"

    .line 115
    .line 116
    const-string v2, "CONVERSATION_RECONSTRUCTION"

    .line 117
    .line 118
    const-string v3, "MY_VOICE"

    .line 119
    .line 120
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    const-string v1, "com.google.android.apps.miphone.aiai.pecan.api.ConversationDataSource"

    .line 129
    .line 130
    invoke-direct {p0, v1, v0}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 131
    .line 132
    .line 133
    const-string v0, "creationSource"

    .line 134
    .line 135
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 136
    .line 137
    .line 138
    sget-object p0, Locn;->a:Locn;

    .line 139
    .line 140
    return-object p0

    .line 141
    :cond_0
    invoke-static {p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    return-object p0

    .line 146
    :cond_1
    invoke-static {p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    return-object p0

    .line 151
    :cond_2
    check-cast p1, Lizc;

    .line 152
    .line 153
    invoke-static {p1}, La;->v(Lizc;)V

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
