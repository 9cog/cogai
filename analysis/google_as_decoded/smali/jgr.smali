.class final Ljgr;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ljgr;

.field public static final b:Ljgr;

.field public static final c:Ljgr;

.field public static final d:Ljgr;


# instance fields
.field private final synthetic e:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljgr;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Ljgr;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ljgr;->d:Ljgr;

    .line 8
    .line 9
    new-instance v0, Ljgr;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, v1}, Ljgr;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ljgr;->c:Ljgr;

    .line 16
    .line 17
    new-instance v0, Ljgr;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {v0, v1}, Ljgr;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Ljgr;->b:Ljgr;

    .line 24
    .line 25
    new-instance v0, Ljgr;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1}, Ljgr;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Ljgr;->a:Ljgr;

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
    iput p1, p0, Ljgr;->e:I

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
    iget p0, p0, Ljgr;->e:I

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
    check-cast p1, Lnzn;

    .line 12
    .line 13
    const-string p0, "$this$flavoredPolicies"

    .line 14
    .line 15
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string p0, "Track Visualcortex output data.\n\nALLOWED EGRESSES: Stays within PCC on-device.\nALLOWED USAGES: Visualcortex pipeline."

    .line 19
    .line 20
    invoke-virtual {p1, p0}, Lnzn;->s(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Ljgb;->a:[Ljga;

    .line 24
    .line 25
    const/4 v0, 0x5

    .line 26
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, [Ljga;

    .line 31
    .line 32
    invoke-virtual {p1, p0}, Lnzn;->r([Ljga;)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Ljec;->a:Lizd;

    .line 36
    .line 37
    sget-object v0, Lj$/time/Duration;->ZERO:Lj$/time/Duration;

    .line 38
    .line 39
    const-string v1, "ZERO"

    .line 40
    .line 41
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sget-object v1, Ljgr;->c:Ljgr;

    .line 45
    .line 46
    invoke-virtual {p1, p0, v0, v1}, Lnzn;->t(Lizd;Lj$/time/Duration;Loft;)V

    .line 47
    .line 48
    .line 49
    sget-object p0, Locn;->a:Locn;

    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_0
    check-cast p1, Lmby;

    .line 53
    .line 54
    const-string p0, "$this$target"

    .line 55
    .line 56
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sget-object p0, Ljbc;->a:Ljbc;

    .line 60
    .line 61
    invoke-virtual {p1, p0}, Lmby;->e(Ljbc;)V

    .line 62
    .line 63
    .line 64
    const-string p0, "id"

    .line 65
    .line 66
    sget-object v0, Ljgr;->b:Ljgr;

    .line 67
    .line 68
    invoke-virtual {p1, p0, v0}, Lmby;->d(Ljava/lang/String;Loft;)V

    .line 69
    .line 70
    .line 71
    const-string p0, "isProcessed"

    .line 72
    .line 73
    sget-object v0, Ljgr;->a:Ljgr;

    .line 74
    .line 75
    invoke-virtual {p1, p0, v0}, Lmby;->d(Ljava/lang/String;Loft;)V

    .line 76
    .line 77
    .line 78
    sget-object p0, Locn;->a:Locn;

    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_1
    invoke-static {p1}, Lhnd;->R(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :cond_2
    invoke-static {p1}, Lhnd;->R(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0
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
