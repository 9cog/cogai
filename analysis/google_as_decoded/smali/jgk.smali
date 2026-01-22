.class final Ljgk;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ljgk;

.field public static final b:Ljgk;

.field public static final c:Ljgk;

.field public static final d:Ljgk;

.field public static final e:Ljgk;

.field public static final f:Ljgk;

.field public static final g:Ljgk;


# instance fields
.field private final synthetic h:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljgk;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, Ljgk;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ljgk;->g:Ljgk;

    .line 8
    .line 9
    new-instance v0, Ljgk;

    .line 10
    .line 11
    const/4 v1, 0x5

    .line 12
    invoke-direct {v0, v1}, Ljgk;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ljgk;->f:Ljgk;

    .line 16
    .line 17
    new-instance v0, Ljgk;

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    invoke-direct {v0, v1}, Ljgk;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Ljgk;->e:Ljgk;

    .line 24
    .line 25
    new-instance v0, Ljgk;

    .line 26
    .line 27
    const/4 v1, 0x3

    .line 28
    invoke-direct {v0, v1}, Ljgk;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Ljgk;->d:Ljgk;

    .line 32
    .line 33
    new-instance v0, Ljgk;

    .line 34
    .line 35
    const/4 v1, 0x2

    .line 36
    invoke-direct {v0, v1}, Ljgk;-><init>(I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Ljgk;->c:Ljgk;

    .line 40
    .line 41
    new-instance v0, Ljgk;

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    invoke-direct {v0, v1}, Ljgk;-><init>(I)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Ljgk;->b:Ljgk;

    .line 48
    .line 49
    new-instance v0, Ljgk;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-direct {v0, v1}, Ljgk;-><init>(I)V

    .line 53
    .line 54
    .line 55
    sput-object v0, Ljgk;->a:Ljgk;

    .line 56
    .line 57
    return-void
    .line 58
    .line 59
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Ljgk;->h:I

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
    iget p0, p0, Ljgk;->h:I

    .line 2
    .line 3
    if-eqz p0, :cond_5

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p0, v0, :cond_4

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p0, v0, :cond_3

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-eq p0, v0, :cond_2

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    if-eq p0, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x5

    .line 18
    if-eq p0, v0, :cond_0

    .line 19
    .line 20
    check-cast p1, Lnzn;

    .line 21
    .line 22
    const-string p0, "$this$flavoredPolicies"

    .line 23
    .line 24
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string p0, "    Structures for maintaining internal state about conversation participants to help\n    provide more accurate participant information to Pecan clients.\n\nALLOWED EGRESSES: Stays within PCC on-device.\nALLOWED USAGES: Pecan pipeline."

    .line 28
    .line 29
    invoke-virtual {p1, p0}, Lnzn;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Ljgb;->a:[Ljga;

    .line 33
    .line 34
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, [Ljga;

    .line 39
    .line 40
    invoke-virtual {p1, p0}, Lnzn;->r([Ljga;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lfwu;->a:Lizd;

    .line 44
    .line 45
    const-wide/16 v0, 0x2

    .line 46
    .line 47
    invoke-static {v0, v1}, Lj$/time/Duration;->ofDays(J)Lj$/time/Duration;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const-string v1, "ofDays(...)"

    .line 52
    .line 53
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sget-object v1, Ljgk;->f:Ljgk;

    .line 57
    .line 58
    invoke-virtual {p1, p0, v0, v1}, Lnzn;->t(Lizd;Lj$/time/Duration;Loft;)V

    .line 59
    .line 60
    .line 61
    sget-object p0, Locn;->a:Locn;

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_0
    check-cast p1, Lmby;

    .line 65
    .line 66
    const-string p0, "$this$target"

    .line 67
    .line 68
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sget-object p0, Ljbc;->a:Ljbc;

    .line 72
    .line 73
    invoke-virtual {p1, p0}, Lmby;->e(Ljbc;)V

    .line 74
    .line 75
    .line 76
    sget-object p0, Ljah;->a:Ljah;

    .line 77
    .line 78
    invoke-virtual {p1, p0}, Lmby;->c(Ljah;)V

    .line 79
    .line 80
    .line 81
    const-string p0, "contactName"

    .line 82
    .line 83
    sget-object v0, Ljgk;->b:Ljgk;

    .line 84
    .line 85
    invoke-virtual {p1, p0, v0}, Lmby;->d(Ljava/lang/String;Loft;)V

    .line 86
    .line 87
    .line 88
    const-string p0, "packageName"

    .line 89
    .line 90
    sget-object v0, Ljgk;->a:Ljgk;

    .line 91
    .line 92
    invoke-virtual {p1, p0, v0}, Lmby;->d(Ljava/lang/String;Loft;)V

    .line 93
    .line 94
    .line 95
    const-string p0, "isSender"

    .line 96
    .line 97
    sget-object v0, Ljgk;->c:Ljgk;

    .line 98
    .line 99
    invoke-virtual {p1, p0, v0}, Lmby;->d(Ljava/lang/String;Loft;)V

    .line 100
    .line 101
    .line 102
    const-string p0, "conversationThreadIds"

    .line 103
    .line 104
    sget-object v0, Ljgk;->e:Ljgk;

    .line 105
    .line 106
    invoke-virtual {p1, p0, v0}, Lmby;->d(Ljava/lang/String;Loft;)V

    .line 107
    .line 108
    .line 109
    sget-object p0, Locn;->a:Locn;

    .line 110
    .line 111
    return-object p0

    .line 112
    :cond_1
    check-cast p1, Ljbk;

    .line 113
    .line 114
    const-string p0, "$this$invoke"

    .line 115
    .line 116
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    const-string p0, "id"

    .line 120
    .line 121
    sget-object v0, Ljgk;->d:Ljgk;

    .line 122
    .line 123
    invoke-virtual {p1, p0, v0}, Ljbk;->b(Ljava/lang/String;Loft;)V

    .line 124
    .line 125
    .line 126
    sget-object p0, Locn;->a:Locn;

    .line 127
    .line 128
    return-object p0

    .line 129
    :cond_2
    invoke-static {p1}, Lhnd;->R(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    return-object p0

    .line 134
    :cond_3
    invoke-static {p1}, Lhnd;->R(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    return-object p0

    .line 139
    :cond_4
    invoke-static {p1}, Lhnd;->R(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    return-object p0

    .line 144
    :cond_5
    invoke-static {p1}, Lhnd;->R(Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0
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
