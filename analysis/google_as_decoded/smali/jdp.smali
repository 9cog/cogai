.class final Ljdp;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ljdp;

.field public static final b:Ljdp;


# instance fields
.field private final synthetic c:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljdp;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljdp;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ljdp;->b:Ljdp;

    .line 8
    .line 9
    new-instance v0, Ljdp;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, Ljdp;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ljdp;->a:Ljdp;

    .line 16
    .line 17
    return-void
    .line 18
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Ljdp;->c:I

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
    iget p0, p0, Ljdp;->c:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lizc;

    .line 6
    .line 7
    invoke-static {p1}, La;->u(Lizc;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Locn;->a:Locn;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    check-cast p1, Lizc;

    .line 14
    .line 15
    const-string p0, "$this$dataTypeDescriptor"

    .line 16
    .line 17
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string p0, "packageName"

    .line 21
    .line 22
    sget-object v0, Lizx;->c:Lizx;

    .line 23
    .line 24
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 25
    .line 26
    .line 27
    const-string p0, "sourceTag"

    .line 28
    .line 29
    sget-object v0, Lizx;->c:Lizx;

    .line 30
    .line 31
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 32
    .line 33
    .line 34
    const-string p0, "searchQueryText"

    .line 35
    .line 36
    sget-object v0, Lizx;->c:Lizx;

    .line 37
    .line 38
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 39
    .line 40
    .line 41
    const-string p0, "timestamp"

    .line 42
    .line 43
    sget-object v0, Lizo;->c:Lizo;

    .line 44
    .line 45
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 46
    .line 47
    .line 48
    new-instance p0, Lizq;

    .line 49
    .line 50
    sget v0, Logx;->a:I

    .line 51
    .line 52
    new-instance v0, Logj;

    .line 53
    .line 54
    const-class v1, Lfwa;

    .line 55
    .line 56
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 57
    .line 58
    .line 59
    sget-object v1, Ljdp;->b:Ljdp;

    .line 60
    .line 61
    const-string v2, "com.google.android.apps.miphone.aiai.pecan.context.Entity"

    .line 62
    .line 63
    invoke-virtual {p1, v2, v0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 68
    .line 69
    .line 70
    const-string v0, "entities"

    .line 71
    .line 72
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Locn;->a:Locn;

    .line 76
    .line 77
    return-object p0
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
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
