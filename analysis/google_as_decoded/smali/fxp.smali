.class final Lfxp;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Lfxp;

.field public static final b:Lfxp;

.field public static final c:Lfxp;


# instance fields
.field private final synthetic d:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfxp;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lfxp;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lfxp;->c:Lfxp;

    .line 8
    .line 9
    new-instance v0, Lfxp;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Lfxp;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lfxp;->b:Lfxp;

    .line 16
    .line 17
    new-instance v0, Lfxp;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-direct {v0, v1}, Lfxp;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lfxp;->a:Lfxp;

    .line 24
    .line 25
    return-void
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
    iput p1, p0, Lfxp;->d:I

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
    iget p0, p0, Lfxp;->d:I

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p0, v0, :cond_0

    .line 7
    .line 8
    check-cast p1, Lizc;

    .line 9
    .line 10
    const-string p0, "$this$dataTypeDescriptor"

    .line 11
    .line 12
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget p0, Logx;->a:I

    .line 16
    .line 17
    new-instance p0, Logj;

    .line 18
    .line 19
    const-class v0, Lfvo;

    .line 20
    .line 21
    invoke-direct {p0, v0}, Logj;-><init>(Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    sget-object v0, Lfxp;->b:Lfxp;

    .line 25
    .line 26
    const-string v1, "com.google.android.apps.miphone.aiai.pecan.api.EntityId.PersonId"

    .line 27
    .line 28
    invoke-virtual {p1, v1, p0, v0}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string v0, "id"

    .line 33
    .line 34
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 35
    .line 36
    .line 37
    const-string p0, "firstName"

    .line 38
    .line 39
    sget-object v0, Lizx;->c:Lizx;

    .line 40
    .line 41
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 42
    .line 43
    .line 44
    const-string p0, "middleName"

    .line 45
    .line 46
    sget-object v0, Lizx;->c:Lizx;

    .line 47
    .line 48
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 49
    .line 50
    .line 51
    const-string p0, "lastName"

    .line 52
    .line 53
    sget-object v0, Lizx;->c:Lizx;

    .line 54
    .line 55
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 56
    .line 57
    .line 58
    new-instance p0, Lizq;

    .line 59
    .line 60
    new-instance v0, Logj;

    .line 61
    .line 62
    const-class v1, Lfvn;

    .line 63
    .line 64
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 65
    .line 66
    .line 67
    sget-object v1, Lfxp;->a:Lfxp;

    .line 68
    .line 69
    const-string v2, "com.google.android.apps.miphone.aiai.pecan.api.EntityId.ParticipantId"

    .line 70
    .line 71
    invoke-virtual {p1, v2, v0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 76
    .line 77
    .line 78
    const-string v0, "participantIds"

    .line 79
    .line 80
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 81
    .line 82
    .line 83
    const-string p0, "lastInteractionTimestamp"

    .line 84
    .line 85
    sget-object v0, Lizo;->c:Lizo;

    .line 86
    .line 87
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 88
    .line 89
    .line 90
    const-string p0, "isDeviceUser"

    .line 91
    .line 92
    sget-object v0, Lizg;->c:Lizg;

    .line 93
    .line 94
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 95
    .line 96
    .line 97
    sget-object p0, Locn;->a:Locn;

    .line 98
    .line 99
    return-object p0

    .line 100
    :cond_0
    invoke-static {p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0

    .line 105
    :cond_1
    invoke-static {p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0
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
