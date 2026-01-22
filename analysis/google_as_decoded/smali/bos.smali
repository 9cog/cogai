.class public final enum Lbos;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lbos;

.field public static final enum b:Lbos;

.field public static final enum c:Lbos;

.field public static final enum d:Lbos;

.field public static final enum e:Lbos;

.field public static final enum f:Lbos;

.field public static final enum g:Lbos;

.field public static final enum h:Lbos;

.field public static final enum i:Lbos;

.field public static final enum j:Lbos;

.field public static final enum k:Lbos;

.field private static final synthetic m:[Lbos;


# instance fields
.field public final l:I


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v0, Lbos;

    .line 2
    .line 3
    const-string v1, "RESPOND_OK"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lbos;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lbos;->a:Lbos;

    .line 11
    .line 12
    new-instance v1, Lbos;

    .line 13
    .line 14
    const-string v2, "RESPOND_NULL"

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    invoke-direct {v1, v2, v3, v4}, Lbos;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v1, Lbos;->b:Lbos;

    .line 21
    .line 22
    new-instance v2, Lbos;

    .line 23
    .line 24
    const-string v3, "AUTOFILL_DISABLED"

    .line 25
    .line 26
    const/4 v5, 0x3

    .line 27
    invoke-direct {v2, v3, v4, v5}, Lbos;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v2, Lbos;->c:Lbos;

    .line 31
    .line 32
    new-instance v3, Lbos;

    .line 33
    .line 34
    const-string v4, "INVALID_REQUEST"

    .line 35
    .line 36
    const/4 v6, 0x4

    .line 37
    invoke-direct {v3, v4, v5, v6}, Lbos;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v3, Lbos;->d:Lbos;

    .line 41
    .line 42
    new-instance v4, Lbos;

    .line 43
    .line 44
    const-string v5, "RESPOND_TIMEOUT"

    .line 45
    .line 46
    const/4 v7, 0x5

    .line 47
    invoke-direct {v4, v5, v6, v7}, Lbos;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v4, Lbos;->e:Lbos;

    .line 51
    .line 52
    new-instance v5, Lbos;

    .line 53
    .line 54
    const-string v6, "EXCEPTION"

    .line 55
    .line 56
    const/4 v8, 0x6

    .line 57
    invoke-direct {v5, v6, v7, v8}, Lbos;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v5, Lbos;->f:Lbos;

    .line 61
    .line 62
    new-instance v6, Lbos;

    .line 63
    .line 64
    const-string v7, "H_RESPOND_OK"

    .line 65
    .line 66
    const/16 v9, 0xb

    .line 67
    .line 68
    invoke-direct {v6, v7, v8, v9}, Lbos;-><init>(Ljava/lang/String;II)V

    .line 69
    .line 70
    .line 71
    sput-object v6, Lbos;->g:Lbos;

    .line 72
    .line 73
    new-instance v7, Lbos;

    .line 74
    .line 75
    const/4 v8, 0x7

    .line 76
    const/16 v9, 0xc

    .line 77
    .line 78
    const-string v10, "H_NO_CANDIDATE_PROVIDER"

    .line 79
    .line 80
    invoke-direct {v7, v10, v8, v9}, Lbos;-><init>(Ljava/lang/String;II)V

    .line 81
    .line 82
    .line 83
    sput-object v7, Lbos;->h:Lbos;

    .line 84
    .line 85
    new-instance v8, Lbos;

    .line 86
    .line 87
    const/16 v9, 0x8

    .line 88
    .line 89
    const/16 v10, 0xd

    .line 90
    .line 91
    const-string v11, "H_UNSUPPORTED_UI_MODE"

    .line 92
    .line 93
    invoke-direct {v8, v11, v9, v10}, Lbos;-><init>(Ljava/lang/String;II)V

    .line 94
    .line 95
    .line 96
    sput-object v8, Lbos;->i:Lbos;

    .line 97
    .line 98
    new-instance v9, Lbos;

    .line 99
    .line 100
    const/16 v10, 0x9

    .line 101
    .line 102
    const/16 v11, 0xe

    .line 103
    .line 104
    const-string v12, "H_TARGET_SLOT_BLACKLISTED"

    .line 105
    .line 106
    invoke-direct {v9, v12, v10, v11}, Lbos;-><init>(Ljava/lang/String;II)V

    .line 107
    .line 108
    .line 109
    sput-object v9, Lbos;->j:Lbos;

    .line 110
    .line 111
    new-instance v10, Lbos;

    .line 112
    .line 113
    const/16 v11, 0xa

    .line 114
    .line 115
    const/16 v12, 0x1f

    .line 116
    .line 117
    const-string v13, "HAS_VIEW_NODE_FROM_AUTOFILL_REQUEST"

    .line 118
    .line 119
    invoke-direct {v10, v13, v11, v12}, Lbos;-><init>(Ljava/lang/String;II)V

    .line 120
    .line 121
    .line 122
    sput-object v10, Lbos;->k:Lbos;

    .line 123
    .line 124
    filled-new-array/range {v0 .. v10}, [Lbos;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    sput-object v0, Lbos;->m:[Lbos;

    .line 129
    .line 130
    invoke-static {v0}, Logl;->D([Ljava/lang/Enum;)Lofc;

    .line 131
    .line 132
    .line 133
    return-void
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

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lbos;->l:I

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

.method public static values()[Lbos;
    .locals 1

    .line 1
    sget-object v0, Lbos;->m:[Lbos;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lbos;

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
