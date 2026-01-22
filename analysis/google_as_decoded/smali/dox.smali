.class final Ldox;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ldox;

.field public static final b:Ldox;

.field public static final c:Ldox;


# instance fields
.field private final synthetic d:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ldox;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Ldox;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ldox;->c:Ldox;

    .line 8
    .line 9
    new-instance v0, Ldox;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Ldox;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ldox;->b:Ldox;

    .line 16
    .line 17
    new-instance v0, Ldox;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-direct {v0, v1}, Ldox;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Ldox;->a:Ldox;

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
    iput p1, p0, Ldox;->d:I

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
    iget p0, p0, Ldox;->d:I

    .line 2
    .line 3
    const-string v0, "$this$dataTypeDescriptor"

    .line 4
    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq p0, v1, :cond_0

    .line 9
    .line 10
    check-cast p1, Lizc;

    .line 11
    .line 12
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string p0, "sessionId"

    .line 16
    .line 17
    sget-object v0, Lizx;->c:Lizx;

    .line 18
    .line 19
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 20
    .line 21
    .line 22
    const-string p0, "packageName"

    .line 23
    .line 24
    sget-object v0, Lizx;->c:Lizx;

    .line 25
    .line 26
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 27
    .line 28
    .line 29
    const-string p0, "enteredTimestamp"

    .line 30
    .line 31
    sget-object v0, Lizo;->c:Lizo;

    .line 32
    .line 33
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 34
    .line 35
    .line 36
    const-string p0, "exitedTimestamp"

    .line 37
    .line 38
    sget-object v0, Lizo;->c:Lizo;

    .line 39
    .line 40
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 41
    .line 42
    .line 43
    new-instance p0, Lizq;

    .line 44
    .line 45
    sget v0, Logx;->a:I

    .line 46
    .line 47
    new-instance v0, Logj;

    .line 48
    .line 49
    const-class v1, Ldov;

    .line 50
    .line 51
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 52
    .line 53
    .line 54
    sget-object v1, Ldox;->a:Ldox;

    .line 55
    .line 56
    const-string v2, "com.google.android.apps.miphone.aiai.chronicle.data.hub.pecan.federation.conversationsessionevent.Message"

    .line 57
    .line 58
    invoke-virtual {p1, v2, v0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 63
    .line 64
    .line 65
    const-string v0, "messages"

    .line 66
    .line 67
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 68
    .line 69
    .line 70
    sget-object p0, Locn;->a:Locn;

    .line 71
    .line 72
    return-object p0

    .line 73
    :cond_0
    check-cast p1, Lizc;

    .line 74
    .line 75
    invoke-static {p1}, La;->u(Lizc;)V

    .line 76
    .line 77
    .line 78
    sget-object p0, Locn;->a:Locn;

    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_1
    check-cast p1, Lizc;

    .line 82
    .line 83
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string p0, "signature"

    .line 87
    .line 88
    sget-object v0, Lizx;->c:Lizx;

    .line 89
    .line 90
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 91
    .line 92
    .line 93
    const-string p0, "contactName"

    .line 94
    .line 95
    sget-object v0, Lizx;->c:Lizx;

    .line 96
    .line 97
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 98
    .line 99
    .line 100
    const-string p0, "text"

    .line 101
    .line 102
    sget-object v0, Lizx;->c:Lizx;

    .line 103
    .line 104
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 105
    .line 106
    .line 107
    const-string p0, "isSent"

    .line 108
    .line 109
    sget-object v0, Lizg;->c:Lizg;

    .line 110
    .line 111
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 112
    .line 113
    .line 114
    const-string p0, "sentOrReceivedTimestamp"

    .line 115
    .line 116
    sget-object v0, Lizx;->c:Lizx;

    .line 117
    .line 118
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 119
    .line 120
    .line 121
    const-string p0, "lastSeenTimestamp"

    .line 122
    .line 123
    sget-object v0, Lizo;->c:Lizo;

    .line 124
    .line 125
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 126
    .line 127
    .line 128
    new-instance p0, Lizq;

    .line 129
    .line 130
    sget v0, Logx;->a:I

    .line 131
    .line 132
    new-instance v0, Logj;

    .line 133
    .line 134
    const-class v1, Lfwa;

    .line 135
    .line 136
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 137
    .line 138
    .line 139
    sget-object v1, Ldox;->b:Ldox;

    .line 140
    .line 141
    const-string v2, "com.google.android.apps.miphone.aiai.pecan.context.Entity"

    .line 142
    .line 143
    invoke-virtual {p1, v2, v0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 148
    .line 149
    .line 150
    const-string v0, "entities"

    .line 151
    .line 152
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 153
    .line 154
    .line 155
    sget-object p0, Locn;->a:Locn;

    .line 156
    .line 157
    return-object p0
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
