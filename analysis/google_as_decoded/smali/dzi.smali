.class public final enum Ldzi;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Ldzi;

.field public static final enum b:Ldzi;

.field public static final enum c:Ldzi;

.field public static final enum d:Ldzi;

.field public static final enum e:Ldzi;

.field public static final enum f:Ldzi;

.field public static final enum g:Ldzi;

.field public static final enum h:Ldzi;

.field private static final synthetic i:[Ldzi;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Ldzi;

    .line 2
    .line 3
    const-string v1, "DETECTION_RESET"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ldzi;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Ldzi;->a:Ldzi;

    .line 10
    .line 11
    new-instance v1, Ldzi;

    .line 12
    .line 13
    const-string v2, "SWITCH_SUCCEEDED"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ldzi;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Ldzi;->b:Ldzi;

    .line 20
    .line 21
    new-instance v2, Ldzi;

    .line 22
    .line 23
    const-string v3, "SWITCH_ERROR"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ldzi;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Ldzi;->c:Ldzi;

    .line 30
    .line 31
    new-instance v3, Ldzi;

    .line 32
    .line 33
    const-string v4, "SWITCH_SKIPPED_NO_LP"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ldzi;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Ldzi;->d:Ldzi;

    .line 40
    .line 41
    new-instance v4, Ldzi;

    .line 42
    .line 43
    const-string v5, "NO_SWITCH_UNREFINED"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Ldzi;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Ldzi;->e:Ldzi;

    .line 50
    .line 51
    new-instance v5, Ldzi;

    .line 52
    .line 53
    const-string v6, "NO_SWITCH_ALREADY_DETECTED"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7}, Ldzi;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v5, Ldzi;->f:Ldzi;

    .line 60
    .line 61
    new-instance v6, Ldzi;

    .line 62
    .line 63
    const-string v7, "NO_SWITCH_NOT_DOWNLOADED"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8}, Ldzi;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v6, Ldzi;->g:Ldzi;

    .line 70
    .line 71
    new-instance v7, Ldzi;

    .line 72
    .line 73
    const-string v8, "NO_SWITCH_DOWNLOADING"

    .line 74
    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v7, v8, v9}, Ldzi;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v7, Ldzi;->h:Ldzi;

    .line 80
    .line 81
    filled-new-array/range {v0 .. v7}, [Ldzi;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Ldzi;->i:[Ldzi;

    .line 86
    .line 87
    return-void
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

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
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
.end method

.method public static values()[Ldzi;
    .locals 1

    .line 1
    sget-object v0, Ldzi;->i:[Ldzi;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ldzi;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ldzi;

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
