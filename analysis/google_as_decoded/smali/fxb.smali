.class final Lfxb;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Lfxb;

.field public static final b:Lfxb;

.field public static final c:Lfxb;

.field public static final d:Lfxb;

.field public static final e:Lfxb;


# instance fields
.field private final synthetic f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfxb;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Lfxb;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lfxb;->e:Lfxb;

    .line 8
    .line 9
    new-instance v0, Lfxb;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-direct {v0, v1}, Lfxb;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lfxb;->d:Lfxb;

    .line 16
    .line 17
    new-instance v0, Lfxb;

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    invoke-direct {v0, v1}, Lfxb;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lfxb;->c:Lfxb;

    .line 24
    .line 25
    new-instance v0, Lfxb;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-direct {v0, v1}, Lfxb;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lfxb;->b:Lfxb;

    .line 32
    .line 33
    new-instance v0, Lfxb;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-direct {v0, v1}, Lfxb;-><init>(I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lfxb;->a:Lfxb;

    .line 40
    .line 41
    return-void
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
    iput p1, p0, Lfxb;->f:I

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
    .locals 3

    .line 1
    iget p0, p0, Lfxb;->f:I

    .line 2
    .line 3
    if-eqz p0, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p0, v0, :cond_2

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    const-string v1, "id"

    .line 10
    .line 11
    const-string v2, "$this$dataTypeDescriptor"

    .line 12
    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p0, v0, :cond_0

    .line 17
    .line 18
    check-cast p1, Lizc;

    .line 19
    .line 20
    invoke-static {p1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget p0, Logx;->a:I

    .line 24
    .line 25
    new-instance p0, Logj;

    .line 26
    .line 27
    const-class v0, Lfvl;

    .line 28
    .line 29
    invoke-direct {p0, v0}, Logj;-><init>(Ljava/lang/Class;)V

    .line 30
    .line 31
    .line 32
    sget-object v0, Lfxb;->b:Lfxb;

    .line 33
    .line 34
    const-string v2, "com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationThreadId"

    .line 35
    .line 36
    invoke-virtual {p1, v2, p0, v0}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p1, v1, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 41
    .line 42
    .line 43
    const-string p0, "title"

    .line 44
    .line 45
    sget-object v0, Lizx;->c:Lizx;

    .line 46
    .line 47
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 48
    .line 49
    .line 50
    new-instance p0, Logj;

    .line 51
    .line 52
    const-class v0, Lfvu;

    .line 53
    .line 54
    invoke-direct {p0, v0}, Logj;-><init>(Ljava/lang/Class;)V

    .line 55
    .line 56
    .line 57
    sget-object v0, Lfxb;->a:Lfxb;

    .line 58
    .line 59
    const-string v1, "com.google.android.apps.miphone.aiai.pecan.api.SemanticName.PackageName"

    .line 60
    .line 61
    invoke-virtual {p1, v1, p0, v0}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    const-string v0, "packageName"

    .line 66
    .line 67
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 68
    .line 69
    .line 70
    new-instance p0, Lizq;

    .line 71
    .line 72
    new-instance v0, Logj;

    .line 73
    .line 74
    const-class v1, Lfvj;

    .line 75
    .line 76
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 77
    .line 78
    .line 79
    sget-object v1, Lfxb;->c:Lfxb;

    .line 80
    .line 81
    const-string v2, "com.google.android.apps.miphone.aiai.pecan.api.ConversationScopedId"

    .line 82
    .line 83
    invoke-virtual {p1, v2, v0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 88
    .line 89
    .line 90
    const-string v0, "conversationScopedIds"

    .line 91
    .line 92
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 93
    .line 94
    .line 95
    new-instance p0, Lizq;

    .line 96
    .line 97
    new-instance v0, Logj;

    .line 98
    .line 99
    const-class v1, Lfvn;

    .line 100
    .line 101
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 102
    .line 103
    .line 104
    sget-object v1, Lfxb;->d:Lfxb;

    .line 105
    .line 106
    const-string v2, "com.google.android.apps.miphone.aiai.pecan.api.EntityId.ParticipantId"

    .line 107
    .line 108
    invoke-virtual {p1, v2, v0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 113
    .line 114
    .line 115
    const-string v0, "participantIds"

    .line 116
    .line 117
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 118
    .line 119
    .line 120
    const-string p0, "lastUpdateTimestamp"

    .line 121
    .line 122
    sget-object v0, Lizo;->c:Lizo;

    .line 123
    .line 124
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 125
    .line 126
    .line 127
    sget-object p0, Locn;->a:Locn;

    .line 128
    .line 129
    return-object p0

    .line 130
    :cond_0
    invoke-static {p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0

    .line 135
    :cond_1
    check-cast p1, Lizc;

    .line 136
    .line 137
    invoke-static {p1, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    sget-object p0, Lizx;->c:Lizx;

    .line 141
    .line 142
    invoke-virtual {p1, v1, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 143
    .line 144
    .line 145
    const-string p0, "isStatic"

    .line 146
    .line 147
    sget-object v0, Lizg;->c:Lizg;

    .line 148
    .line 149
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 150
    .line 151
    .line 152
    sget-object p0, Locn;->a:Locn;

    .line 153
    .line 154
    return-object p0

    .line 155
    :cond_2
    invoke-static {p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    return-object p0

    .line 160
    :cond_3
    check-cast p1, Lizc;

    .line 161
    .line 162
    invoke-static {p1}, La;->v(Lizc;)V

    .line 163
    .line 164
    .line 165
    sget-object p0, Locn;->a:Locn;

    .line 166
    .line 167
    return-object p0
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
