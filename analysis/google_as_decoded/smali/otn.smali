.class public final enum Lotn;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lotn;

.field public static final enum b:Lotn;

.field public static final enum c:Lotn;

.field public static final enum d:Lotn;

.field public static final enum e:Lotn;

.field public static final enum f:Lotn;

.field private static final synthetic h:[Lotn;


# instance fields
.field public final g:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Lotn;

    .line 2
    .line 3
    const-string v1, "HTTP_1_0"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "http/1.0"

    .line 7
    .line 8
    invoke-direct {v0, v1, v2, v3}, Lotn;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lotn;->a:Lotn;

    .line 12
    .line 13
    new-instance v1, Lotn;

    .line 14
    .line 15
    const-string v2, "HTTP_1_1"

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    const-string v4, "http/1.1"

    .line 19
    .line 20
    invoke-direct {v1, v2, v3, v4}, Lotn;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lotn;->b:Lotn;

    .line 24
    .line 25
    new-instance v2, Lotn;

    .line 26
    .line 27
    const-string v3, "SPDY_3"

    .line 28
    .line 29
    const/4 v4, 0x2

    .line 30
    const-string v5, "spdy/3.1"

    .line 31
    .line 32
    invoke-direct {v2, v3, v4, v5}, Lotn;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Lotn;->c:Lotn;

    .line 36
    .line 37
    new-instance v3, Lotn;

    .line 38
    .line 39
    const-string v4, "HTTP_2"

    .line 40
    .line 41
    const/4 v5, 0x3

    .line 42
    const-string v6, "h2"

    .line 43
    .line 44
    invoke-direct {v3, v4, v5, v6}, Lotn;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v3, Lotn;->d:Lotn;

    .line 48
    .line 49
    new-instance v4, Lotn;

    .line 50
    .line 51
    const-string v5, "H2_PRIOR_KNOWLEDGE"

    .line 52
    .line 53
    const/4 v6, 0x4

    .line 54
    const-string v7, "h2_prior_knowledge"

    .line 55
    .line 56
    invoke-direct {v4, v5, v6, v7}, Lotn;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v4, Lotn;->e:Lotn;

    .line 60
    .line 61
    new-instance v5, Lotn;

    .line 62
    .line 63
    const-string v6, "QUIC"

    .line 64
    .line 65
    const/4 v7, 0x5

    .line 66
    const-string v8, "quic"

    .line 67
    .line 68
    invoke-direct {v5, v6, v7, v8}, Lotn;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v5, Lotn;->f:Lotn;

    .line 72
    .line 73
    filled-new-array/range {v0 .. v5}, [Lotn;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Lotn;->h:[Lotn;

    .line 78
    .line 79
    invoke-static {v0}, Logl;->D([Ljava/lang/Enum;)Lofc;

    .line 80
    .line 81
    .line 82
    return-void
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
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lotn;->g:Ljava/lang/String;

    .line 5
    .line 6
    return-void
    .line 7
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
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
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
.end method

.method public static values()[Lotn;
    .locals 1

    .line 1
    sget-object v0, Lotn;->h:[Lotn;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lotn;

    .line 8
    .line 9
    return-object v0
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lotn;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
    .line 6
    .line 7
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
.end method
