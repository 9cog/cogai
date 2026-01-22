.class public final enum Lgat;
.super Ljava/lang/Enum;
.source "PG"

# interfaces
.implements Lmob;


# static fields
.field public static final enum a:Lgat;

.field public static final enum b:Lgat;

.field public static final enum c:Lgat;

.field public static final enum d:Lgat;

.field public static final enum e:Lgat;

.field public static final enum f:Lgat;

.field public static final enum g:Lgat;

.field public static final enum h:Lgat;

.field public static final enum i:Lgat;

.field public static final enum j:Lgat;

.field public static final enum k:Lgat;

.field public static final enum l:Lgat;

.field private static final synthetic n:[Lgat;


# instance fields
.field public final m:I


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .line 1
    new-instance v0, Lgat;

    .line 2
    .line 3
    const-string v1, "SR_NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lgat;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lgat;->a:Lgat;

    .line 10
    .line 11
    new-instance v1, Lgat;

    .line 12
    .line 13
    const-string v2, "SR_NO_SCENARIO"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lgat;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lgat;->b:Lgat;

    .line 20
    .line 21
    new-instance v2, Lgat;

    .line 22
    .line 23
    const-string v3, "SR_SUPPRESSED_SOURCE"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lgat;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lgat;->c:Lgat;

    .line 30
    .line 31
    new-instance v3, Lgat;

    .line 32
    .line 33
    const-string v4, "SR_SUPPRESSED_TARGET"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    const/4 v6, 0x4

    .line 37
    invoke-direct {v3, v4, v5, v6}, Lgat;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v3, Lgat;->d:Lgat;

    .line 41
    .line 42
    new-instance v4, Lgat;

    .line 43
    .line 44
    const-string v5, "SR_TEXT_TOO_LONG"

    .line 45
    .line 46
    const/16 v7, 0x8

    .line 47
    .line 48
    invoke-direct {v4, v5, v6, v7}, Lgat;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    sput-object v4, Lgat;->e:Lgat;

    .line 52
    .line 53
    new-instance v5, Lgat;

    .line 54
    .line 55
    const/4 v6, 0x5

    .line 56
    const/16 v8, 0x10

    .line 57
    .line 58
    const-string v9, "SR_ALREADY_ON_SCREEN"

    .line 59
    .line 60
    invoke-direct {v5, v9, v6, v8}, Lgat;-><init>(Ljava/lang/String;II)V

    .line 61
    .line 62
    .line 63
    sput-object v5, Lgat;->f:Lgat;

    .line 64
    .line 65
    new-instance v6, Lgat;

    .line 66
    .line 67
    const/4 v8, 0x6

    .line 68
    const/16 v9, 0x20

    .line 69
    .line 70
    const-string v10, "SR_ALREADY_CONSIDERED"

    .line 71
    .line 72
    invoke-direct {v6, v10, v8, v9}, Lgat;-><init>(Ljava/lang/String;II)V

    .line 73
    .line 74
    .line 75
    sput-object v6, Lgat;->g:Lgat;

    .line 76
    .line 77
    new-instance v8, Lgat;

    .line 78
    .line 79
    const/4 v9, 0x7

    .line 80
    const/16 v10, 0x40

    .line 81
    .line 82
    const-string v11, "SR_TOO_OLD"

    .line 83
    .line 84
    invoke-direct {v8, v11, v9, v10}, Lgat;-><init>(Ljava/lang/String;II)V

    .line 85
    .line 86
    .line 87
    sput-object v8, Lgat;->h:Lgat;

    .line 88
    .line 89
    new-instance v9, Lgat;

    .line 90
    .line 91
    const-string v10, "SR_MODEL_SCORE"

    .line 92
    .line 93
    const/16 v11, 0x80

    .line 94
    .line 95
    invoke-direct {v9, v10, v7, v11}, Lgat;-><init>(Ljava/lang/String;II)V

    .line 96
    .line 97
    .line 98
    sput-object v9, Lgat;->i:Lgat;

    .line 99
    .line 100
    new-instance v10, Lgat;

    .line 101
    .line 102
    const/16 v7, 0x9

    .line 103
    .line 104
    const/16 v11, 0x100

    .line 105
    .line 106
    const-string v12, "SR_UI_MODE"

    .line 107
    .line 108
    invoke-direct {v10, v12, v7, v11}, Lgat;-><init>(Ljava/lang/String;II)V

    .line 109
    .line 110
    .line 111
    sput-object v10, Lgat;->j:Lgat;

    .line 112
    .line 113
    new-instance v11, Lgat;

    .line 114
    .line 115
    const/16 v7, 0xa

    .line 116
    .line 117
    const/16 v12, 0x200

    .line 118
    .line 119
    const-string v13, "SR_TOO_MANY_VIABLE_CANDIDATES"

    .line 120
    .line 121
    invoke-direct {v11, v13, v7, v12}, Lgat;-><init>(Ljava/lang/String;II)V

    .line 122
    .line 123
    .line 124
    sput-object v11, Lgat;->k:Lgat;

    .line 125
    .line 126
    new-instance v12, Lgat;

    .line 127
    .line 128
    const/16 v7, 0xb

    .line 129
    .line 130
    const/16 v13, 0x400

    .line 131
    .line 132
    const-string v14, "SR_PRIORITY"

    .line 133
    .line 134
    invoke-direct {v12, v14, v7, v13}, Lgat;-><init>(Ljava/lang/String;II)V

    .line 135
    .line 136
    .line 137
    sput-object v12, Lgat;->l:Lgat;

    .line 138
    .line 139
    move-object v7, v8

    .line 140
    move-object v8, v9

    .line 141
    move-object v9, v10

    .line 142
    move-object v10, v11

    .line 143
    move-object v11, v12

    .line 144
    filled-new-array/range {v0 .. v11}, [Lgat;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    sput-object v0, Lgat;->n:[Lgat;

    .line 149
    .line 150
    return-void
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

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lgat;->m:I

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

.method public static values()[Lgat;
    .locals 1

    .line 1
    sget-object v0, Lgat;->n:[Lgat;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lgat;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lgat;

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
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, Lgat;->m:I

    .line 2
    .line 3
    return p0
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

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget p0, p0, Lgat;->m:I

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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
