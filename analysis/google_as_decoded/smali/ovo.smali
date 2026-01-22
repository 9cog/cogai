.class public final enum Lovo;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lovo;

.field public static final enum b:Lovo;

.field public static final enum c:Lovo;

.field public static final enum d:Lovo;

.field public static final enum e:Lovo;

.field public static final enum f:Lovo;

.field public static final enum g:Lovo;

.field public static final enum h:Lovo;

.field public static final enum i:Lovo;

.field public static final enum j:Lovo;

.field public static final enum k:Lovo;

.field public static final enum l:Lovo;

.field public static final enum m:Lovo;

.field public static final enum n:Lovo;

.field private static final synthetic p:[Lovo;


# instance fields
.field public final o:I


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v0, Lovo;

    .line 2
    .line 3
    const-string v1, "NO_ERROR"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lovo;->a:Lovo;

    .line 10
    .line 11
    new-instance v1, Lovo;

    .line 12
    .line 13
    const-string v2, "PROTOCOL_ERROR"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lovo;->b:Lovo;

    .line 20
    .line 21
    new-instance v2, Lovo;

    .line 22
    .line 23
    const-string v3, "INTERNAL_ERROR"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lovo;->c:Lovo;

    .line 30
    .line 31
    new-instance v3, Lovo;

    .line 32
    .line 33
    const-string v4, "FLOW_CONTROL_ERROR"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lovo;->d:Lovo;

    .line 40
    .line 41
    new-instance v4, Lovo;

    .line 42
    .line 43
    const-string v5, "SETTINGS_TIMEOUT"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Lovo;->e:Lovo;

    .line 50
    .line 51
    new-instance v5, Lovo;

    .line 52
    .line 53
    const-string v6, "STREAM_CLOSED"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7, v7}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v5, Lovo;->f:Lovo;

    .line 60
    .line 61
    new-instance v6, Lovo;

    .line 62
    .line 63
    const-string v7, "FRAME_SIZE_ERROR"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8, v8}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v6, Lovo;->g:Lovo;

    .line 70
    .line 71
    new-instance v7, Lovo;

    .line 72
    .line 73
    const-string v8, "REFUSED_STREAM"

    .line 74
    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v7, v8, v9, v9}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v7, Lovo;->h:Lovo;

    .line 80
    .line 81
    new-instance v8, Lovo;

    .line 82
    .line 83
    const-string v9, "CANCEL"

    .line 84
    .line 85
    const/16 v10, 0x8

    .line 86
    .line 87
    invoke-direct {v8, v9, v10, v10}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 88
    .line 89
    .line 90
    sput-object v8, Lovo;->i:Lovo;

    .line 91
    .line 92
    new-instance v9, Lovo;

    .line 93
    .line 94
    const-string v10, "COMPRESSION_ERROR"

    .line 95
    .line 96
    const/16 v11, 0x9

    .line 97
    .line 98
    invoke-direct {v9, v10, v11, v11}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 99
    .line 100
    .line 101
    sput-object v9, Lovo;->j:Lovo;

    .line 102
    .line 103
    new-instance v10, Lovo;

    .line 104
    .line 105
    const-string v11, "CONNECT_ERROR"

    .line 106
    .line 107
    const/16 v12, 0xa

    .line 108
    .line 109
    invoke-direct {v10, v11, v12, v12}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 110
    .line 111
    .line 112
    sput-object v10, Lovo;->k:Lovo;

    .line 113
    .line 114
    new-instance v11, Lovo;

    .line 115
    .line 116
    const-string v12, "ENHANCE_YOUR_CALM"

    .line 117
    .line 118
    const/16 v13, 0xb

    .line 119
    .line 120
    invoke-direct {v11, v12, v13, v13}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 121
    .line 122
    .line 123
    sput-object v11, Lovo;->l:Lovo;

    .line 124
    .line 125
    new-instance v12, Lovo;

    .line 126
    .line 127
    const-string v13, "INADEQUATE_SECURITY"

    .line 128
    .line 129
    const/16 v14, 0xc

    .line 130
    .line 131
    invoke-direct {v12, v13, v14, v14}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 132
    .line 133
    .line 134
    sput-object v12, Lovo;->m:Lovo;

    .line 135
    .line 136
    new-instance v13, Lovo;

    .line 137
    .line 138
    const-string v14, "HTTP_1_1_REQUIRED"

    .line 139
    .line 140
    const/16 v15, 0xd

    .line 141
    .line 142
    invoke-direct {v13, v14, v15, v15}, Lovo;-><init>(Ljava/lang/String;II)V

    .line 143
    .line 144
    .line 145
    sput-object v13, Lovo;->n:Lovo;

    .line 146
    .line 147
    filled-new-array/range {v0 .. v13}, [Lovo;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    sput-object v0, Lovo;->p:[Lovo;

    .line 152
    .line 153
    invoke-static {v0}, Logl;->D([Ljava/lang/Enum;)Lofc;

    .line 154
    .line 155
    .line 156
    return-void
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
    iput p3, p0, Lovo;->o:I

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

.method public static values()[Lovo;
    .locals 1

    .line 1
    sget-object v0, Lovo;->p:[Lovo;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lovo;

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
