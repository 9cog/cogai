.class final Lfyc;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Lfyc;

.field public static final b:Lfyc;

.field public static final c:Lfyc;


# instance fields
.field private final synthetic d:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfyc;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lfyc;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lfyc;->c:Lfyc;

    .line 8
    .line 9
    new-instance v0, Lfyc;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Lfyc;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lfyc;->b:Lfyc;

    .line 16
    .line 17
    new-instance v0, Lfyc;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-direct {v0, v1}, Lfyc;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lfyc;->a:Lfyc;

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
    iput p1, p0, Lfyc;->d:I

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
    .locals 4

    .line 1
    iget p0, p0, Lfyc;->d:I

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    const-string v1, "$this$dataTypeDescriptor"

    .line 7
    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    check-cast p1, Lizc;

    .line 11
    .line 12
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lizr;->c:Lizr;

    .line 16
    .line 17
    const-string v0, "version"

    .line 18
    .line 19
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 20
    .line 21
    .line 22
    new-instance p0, Lizq;

    .line 23
    .line 24
    sget v1, Logx;->a:I

    .line 25
    .line 26
    new-instance v1, Logj;

    .line 27
    .line 28
    const-class v2, Lfye;

    .line 29
    .line 30
    invoke-direct {v1, v2}, Logj;-><init>(Ljava/lang/Class;)V

    .line 31
    .line 32
    .line 33
    sget-object v2, Lfyc;->b:Lfyc;

    .line 34
    .line 35
    const-string v3, "com.google.android.apps.miphone.aiai.pecan.labelers.kgentityextraction.PecanKgEntity"

    .line 36
    .line 37
    invoke-virtual {p1, v3, v1, v2}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-direct {p0, v1}, Lizq;-><init>(Lhie;)V

    .line 42
    .line 43
    .line 44
    const-string v1, "entities"

    .line 45
    .line 46
    invoke-virtual {p1, v1, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 47
    .line 48
    .line 49
    const-string p0, "isSent"

    .line 50
    .line 51
    sget-object v1, Lizg;->c:Lizg;

    .line 52
    .line 53
    invoke-virtual {p1, p0, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 54
    .line 55
    .line 56
    new-instance p0, Logj;

    .line 57
    .line 58
    const-class v1, Lfvu;

    .line 59
    .line 60
    invoke-direct {p0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 61
    .line 62
    .line 63
    sget-object v1, Lfyc;->a:Lfyc;

    .line 64
    .line 65
    const-string v2, "com.google.android.apps.miphone.aiai.pecan.api.SemanticName.PackageName"

    .line 66
    .line 67
    invoke-virtual {p1, v2, p0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const-string v1, "appPackageName"

    .line 72
    .line 73
    invoke-virtual {p1, v1, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 74
    .line 75
    .line 76
    sget-object p0, Lizr;->c:Lizr;

    .line 77
    .line 78
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 79
    .line 80
    .line 81
    sget-object p0, Locn;->a:Locn;

    .line 82
    .line 83
    return-object p0

    .line 84
    :cond_0
    check-cast p1, Lizc;

    .line 85
    .line 86
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    new-instance p0, Lizt;

    .line 90
    .line 91
    sget-object v0, Lizx;->c:Lizx;

    .line 92
    .line 93
    invoke-direct {p0, v0}, Lizt;-><init>(Lhie;)V

    .line 94
    .line 95
    .line 96
    const-string v0, "canonicalName"

    .line 97
    .line 98
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 99
    .line 100
    .line 101
    const-string p0, "mid"

    .line 102
    .line 103
    sget-object v0, Lizx;->c:Lizx;

    .line 104
    .line 105
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 106
    .line 107
    .line 108
    new-instance p0, Lizq;

    .line 109
    .line 110
    sget-object v0, Lizx;->c:Lizx;

    .line 111
    .line 112
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 113
    .line 114
    .line 115
    const-string v0, "collections"

    .line 116
    .line 117
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 118
    .line 119
    .line 120
    new-instance p0, Lizt;

    .line 121
    .line 122
    sget-object v0, Lizn;->c:Lizn;

    .line 123
    .line 124
    invoke-direct {p0, v0}, Lizt;-><init>(Lhie;)V

    .line 125
    .line 126
    .line 127
    const-string v0, "topicalityScore"

    .line 128
    .line 129
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 130
    .line 131
    .line 132
    sget-object p0, Locn;->a:Locn;

    .line 133
    .line 134
    return-object p0

    .line 135
    :cond_1
    check-cast p1, Lizc;

    .line 136
    .line 137
    invoke-static {p1}, La;->v(Lizc;)V

    .line 138
    .line 139
    .line 140
    sget-object p0, Locn;->a:Locn;

    .line 141
    .line 142
    return-object p0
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
