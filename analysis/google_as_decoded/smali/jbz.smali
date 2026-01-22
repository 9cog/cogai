.class final Ljbz;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ljbz;

.field public static final b:Ljbz;

.field public static final c:Ljbz;


# instance fields
.field private final synthetic d:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljbz;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Ljbz;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ljbz;->c:Ljbz;

    .line 8
    .line 9
    new-instance v0, Ljbz;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Ljbz;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ljbz;->b:Ljbz;

    .line 16
    .line 17
    new-instance v0, Ljbz;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-direct {v0, v1}, Ljbz;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Ljbz;->a:Ljbz;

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
    iput p1, p0, Ljbz;->d:I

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
    iget p0, p0, Ljbz;->d:I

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
    invoke-static {p1}, Lhnd;->T(Lizc;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Locn;->a:Locn;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    check-cast p1, Lizc;

    .line 17
    .line 18
    invoke-static {p1}, Lhnd;->T(Lizc;)V

    .line 19
    .line 20
    .line 21
    sget-object p0, Locn;->a:Locn;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_1
    check-cast p1, Lizc;

    .line 25
    .line 26
    const-string p0, "$this$dataTypeDescriptor"

    .line 27
    .line 28
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance p0, Lizt;

    .line 32
    .line 33
    sget v0, Logx;->a:I

    .line 34
    .line 35
    new-instance v0, Logj;

    .line 36
    .line 37
    const-class v1, Ljcn;

    .line 38
    .line 39
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 40
    .line 41
    .line 42
    sget-object v1, Ljbz;->b:Ljbz;

    .line 43
    .line 44
    const-string v2, "com.google.android.libraries.pcc.chronicle.datahub.autofill.ViewId"

    .line 45
    .line 46
    invoke-virtual {p1, v2, v0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-direct {p0, v0}, Lizt;-><init>(Lhie;)V

    .line 51
    .line 52
    .line 53
    const-string v0, "source"

    .line 54
    .line 55
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 56
    .line 57
    .line 58
    new-instance p0, Lizt;

    .line 59
    .line 60
    sget-object v0, Lizr;->c:Lizr;

    .line 61
    .line 62
    invoke-direct {p0, v0}, Lizt;-><init>(Lhie;)V

    .line 63
    .line 64
    .line 65
    const-string v0, "timestampMs"

    .line 66
    .line 67
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 68
    .line 69
    .line 70
    new-instance p0, Lizt;

    .line 71
    .line 72
    sget-object v0, Lizx;->c:Lizx;

    .line 73
    .line 74
    invoke-direct {p0, v0}, Lizt;-><init>(Lhie;)V

    .line 75
    .line 76
    .line 77
    const-string v0, "entityName"

    .line 78
    .line 79
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 80
    .line 81
    .line 82
    new-instance p0, Lizt;

    .line 83
    .line 84
    sget-object v0, Lizx;->c:Lizx;

    .line 85
    .line 86
    invoke-direct {p0, v0}, Lizt;-><init>(Lhie;)V

    .line 87
    .line 88
    .line 89
    const-string v0, "entityType"

    .line 90
    .line 91
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 92
    .line 93
    .line 94
    new-instance p0, Lizt;

    .line 95
    .line 96
    sget-object v0, Lizx;->c:Lizx;

    .line 97
    .line 98
    invoke-direct {p0, v0}, Lizt;-><init>(Lhie;)V

    .line 99
    .line 100
    .line 101
    const-string v0, "entityWebrefMid"

    .line 102
    .line 103
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 104
    .line 105
    .line 106
    sget-object p0, Locn;->a:Locn;

    .line 107
    .line 108
    return-object p0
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
