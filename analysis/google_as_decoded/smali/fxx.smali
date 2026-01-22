.class final Lfxx;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Lfxx;

.field public static final b:Lfxx;

.field public static final c:Lfxx;

.field public static final d:Lfxx;


# instance fields
.field private final synthetic e:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfxx;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Lfxx;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lfxx;->d:Lfxx;

    .line 8
    .line 9
    new-instance v0, Lfxx;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, v1}, Lfxx;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lfxx;->c:Lfxx;

    .line 16
    .line 17
    new-instance v0, Lfxx;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {v0, v1}, Lfxx;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lfxx;->b:Lfxx;

    .line 24
    .line 25
    new-instance v0, Lfxx;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1}, Lfxx;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lfxx;->a:Lfxx;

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
    iput p1, p0, Lfxx;->e:I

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
    iget p0, p0, Lfxx;->e:I

    .line 2
    .line 3
    const-string v0, "$this$dataTypeDescriptor"

    .line 4
    .line 5
    if-eqz p0, :cond_2

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq p0, v1, :cond_1

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq p0, v1, :cond_0

    .line 12
    .line 13
    check-cast p1, Lizc;

    .line 14
    .line 15
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string p0, "version"

    .line 19
    .line 20
    sget-object v0, Lizr;->c:Lizr;

    .line 21
    .line 22
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 23
    .line 24
    .line 25
    sget p0, Logx;->a:I

    .line 26
    .line 27
    new-instance p0, Logj;

    .line 28
    .line 29
    const-class v0, Lfvl;

    .line 30
    .line 31
    invoke-direct {p0, v0}, Logj;-><init>(Ljava/lang/Class;)V

    .line 32
    .line 33
    .line 34
    sget-object v0, Lfxx;->b:Lfxx;

    .line 35
    .line 36
    const-string v1, "com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationThreadId"

    .line 37
    .line 38
    invoke-virtual {p1, v1, p0, v0}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const-string v0, "conversationThreadId"

    .line 43
    .line 44
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 45
    .line 46
    .line 47
    new-instance p0, Lizq;

    .line 48
    .line 49
    new-instance v0, Logj;

    .line 50
    .line 51
    const-class v1, Lfya;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 54
    .line 55
    .line 56
    sget-object v1, Lfxx;->c:Lfxx;

    .line 57
    .line 58
    const-string v2, "com.google.android.apps.miphone.aiai.pecan.labelers.entityextraction.ScoredEntityPrediction"

    .line 59
    .line 60
    invoke-virtual {p1, v2, v0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 65
    .line 66
    .line 67
    const-string v0, "entityPredictions"

    .line 68
    .line 69
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Locn;->a:Locn;

    .line 73
    .line 74
    return-object p0

    .line 75
    :cond_0
    check-cast p1, Lizc;

    .line 76
    .line 77
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    sget p0, Logx;->a:I

    .line 81
    .line 82
    new-instance p0, Logj;

    .line 83
    .line 84
    const-class v0, Lfxz;

    .line 85
    .line 86
    invoke-direct {p0, v0}, Logj;-><init>(Ljava/lang/Class;)V

    .line 87
    .line 88
    .line 89
    sget-object v0, Lfxx;->a:Lfxx;

    .line 90
    .line 91
    const-string v1, "com.google.android.apps.miphone.aiai.pecan.labelers.entityextraction.EntityPrediction"

    .line 92
    .line 93
    invoke-virtual {p1, v1, p0, v0}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    const-string v0, "prediction"

    .line 98
    .line 99
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 100
    .line 101
    .line 102
    const-string p0, "score"

    .line 103
    .line 104
    sget-object v0, Lizn;->c:Lizn;

    .line 105
    .line 106
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 107
    .line 108
    .line 109
    sget-object p0, Locn;->a:Locn;

    .line 110
    .line 111
    return-object p0

    .line 112
    :cond_1
    invoke-static {p1}, Ldor;->H(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
    :cond_2
    check-cast p1, Lizc;

    .line 118
    .line 119
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    const-string p0, "entityString"

    .line 123
    .line 124
    sget-object v0, Lizx;->c:Lizx;

    .line 125
    .line 126
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 127
    .line 128
    .line 129
    const-string p0, "entityClass"

    .line 130
    .line 131
    sget-object v0, Lizx;->c:Lizx;

    .line 132
    .line 133
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 134
    .line 135
    .line 136
    sget-object p0, Locn;->a:Locn;

    .line 137
    .line 138
    return-object p0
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
