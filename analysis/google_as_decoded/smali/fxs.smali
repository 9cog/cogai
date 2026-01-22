.class final Lfxs;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Lfxs;

.field public static final b:Lfxs;

.field public static final c:Lfxs;

.field public static final d:Lfxs;


# instance fields
.field private final synthetic e:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfxs;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Lfxs;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lfxs;->d:Lfxs;

    .line 8
    .line 9
    new-instance v0, Lfxs;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, v1}, Lfxs;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lfxs;->c:Lfxs;

    .line 16
    .line 17
    new-instance v0, Lfxs;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {v0, v1}, Lfxs;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lfxs;->b:Lfxs;

    .line 24
    .line 25
    new-instance v0, Lfxs;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1}, Lfxs;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lfxs;->a:Lfxs;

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
    iput p1, p0, Lfxs;->e:I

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
    .locals 2

    .line 1
    iget p0, p0, Lfxs;->e:I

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
    const-class v0, Lfvp;

    .line 23
    .line 24
    invoke-direct {p0, v0}, Logj;-><init>(Ljava/lang/Class;)V

    .line 25
    .line 26
    .line 27
    sget-object v0, Lfxs;->b:Lfxs;

    .line 28
    .line 29
    const-string v1, "com.google.android.apps.miphone.aiai.pecan.api.EntityId.RelationshipId"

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
    new-instance p0, Logj;

    .line 41
    .line 42
    const-class v0, Lfvo;

    .line 43
    .line 44
    invoke-direct {p0, v0}, Logj;-><init>(Ljava/lang/Class;)V

    .line 45
    .line 46
    .line 47
    sget-object v0, Lfxs;->a:Lfxs;

    .line 48
    .line 49
    const-string v1, "com.google.android.apps.miphone.aiai.pecan.api.EntityId.PersonId"

    .line 50
    .line 51
    invoke-virtual {p1, v1, p0, v0}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    const-string v0, "personOneId"

    .line 56
    .line 57
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 58
    .line 59
    .line 60
    new-instance p0, Logj;

    .line 61
    .line 62
    const-class v0, Lfvo;

    .line 63
    .line 64
    invoke-direct {p0, v0}, Logj;-><init>(Ljava/lang/Class;)V

    .line 65
    .line 66
    .line 67
    sget-object v0, Lfxs;->c:Lfxs;

    .line 68
    .line 69
    invoke-virtual {p1, v1, p0, v0}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    const-string v0, "personTwoId"

    .line 74
    .line 75
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 76
    .line 77
    .line 78
    const-string p0, "lastInteractionTimestamp"

    .line 79
    .line 80
    sget-object v0, Lizo;->c:Lizo;

    .line 81
    .line 82
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 83
    .line 84
    .line 85
    sget-object p0, Locn;->a:Locn;

    .line 86
    .line 87
    return-object p0

    .line 88
    :cond_0
    invoke-static {p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0

    .line 93
    :cond_1
    invoke-static {p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0

    .line 98
    :cond_2
    invoke-static {p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    return-object p0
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
