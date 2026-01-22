.class public final enum Lmxu;
.super Ljava/lang/Enum;
.source "PG"

# interfaces
.implements Lmob;


# static fields
.field public static final enum a:Lmxu;

.field public static final enum b:Lmxu;

.field public static final enum c:Lmxu;

.field public static final enum d:Lmxu;

.field public static final enum e:Lmxu;

.field public static final enum f:Lmxu;

.field public static final enum g:Lmxu;

.field public static final enum h:Lmxu;

.field public static final enum i:Lmxu;

.field public static final enum j:Lmxu;

.field public static final enum k:Lmxu;

.field public static final l:Lmoc;

.field private static final synthetic n:[Lmxu;


# instance fields
.field public final m:I


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v0, Lmxu;

    .line 2
    .line 3
    const-string v1, "UNKNOWN"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lmxu;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lmxu;->a:Lmxu;

    .line 10
    .line 11
    new-instance v1, Lmxu;

    .line 12
    .line 13
    const-string v2, "DEFAULT_ONESHOT"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lmxu;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lmxu;->b:Lmxu;

    .line 20
    .line 21
    new-instance v2, Lmxu;

    .line 22
    .line 23
    const-string v3, "DEFAULT_CONTINUOUS"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lmxu;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lmxu;->c:Lmxu;

    .line 30
    .line 31
    new-instance v3, Lmxu;

    .line 32
    .line 33
    const-string v4, "AMBIENT_ONESHOT"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, Lmxu;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lmxu;->d:Lmxu;

    .line 40
    .line 41
    new-instance v4, Lmxu;

    .line 42
    .line 43
    const-string v5, "AMBIENT_CONTINUOUS"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6}, Lmxu;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Lmxu;->e:Lmxu;

    .line 50
    .line 51
    new-instance v5, Lmxu;

    .line 52
    .line 53
    const-string v6, "AMBIENT_TELEPHONY"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    const/4 v8, 0x7

    .line 57
    invoke-direct {v5, v6, v7, v8}, Lmxu;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v5, Lmxu;->f:Lmxu;

    .line 61
    .line 62
    new-instance v6, Lmxu;

    .line 63
    .line 64
    const-string v9, "FARFIELD_ONESHOT"

    .line 65
    .line 66
    const/4 v10, 0x6

    .line 67
    invoke-direct {v6, v9, v10, v7}, Lmxu;-><init>(Ljava/lang/String;II)V

    .line 68
    .line 69
    .line 70
    sput-object v6, Lmxu;->g:Lmxu;

    .line 71
    .line 72
    new-instance v7, Lmxu;

    .line 73
    .line 74
    const-string v9, "FARFIELD_CONTINUOUS"

    .line 75
    .line 76
    invoke-direct {v7, v9, v8, v10}, Lmxu;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v7, Lmxu;->h:Lmxu;

    .line 80
    .line 81
    new-instance v8, Lmxu;

    .line 82
    .line 83
    const-string v9, "NATCON_ONESHOT"

    .line 84
    .line 85
    const/16 v10, 0x8

    .line 86
    .line 87
    const/16 v11, 0x9

    .line 88
    .line 89
    invoke-direct {v8, v9, v10, v11}, Lmxu;-><init>(Ljava/lang/String;II)V

    .line 90
    .line 91
    .line 92
    sput-object v8, Lmxu;->i:Lmxu;

    .line 93
    .line 94
    new-instance v9, Lmxu;

    .line 95
    .line 96
    const-string v10, "HIGH_QUALITY_CONTINUOUS"

    .line 97
    .line 98
    const/16 v12, 0xa

    .line 99
    .line 100
    invoke-direct {v9, v10, v11, v12}, Lmxu;-><init>(Ljava/lang/String;II)V

    .line 101
    .line 102
    .line 103
    sput-object v9, Lmxu;->j:Lmxu;

    .line 104
    .line 105
    new-instance v10, Lmxu;

    .line 106
    .line 107
    const-string v11, "BALANCED_CONTINUOUS"

    .line 108
    .line 109
    const/16 v13, 0xb

    .line 110
    .line 111
    invoke-direct {v10, v11, v12, v13}, Lmxu;-><init>(Ljava/lang/String;II)V

    .line 112
    .line 113
    .line 114
    sput-object v10, Lmxu;->k:Lmxu;

    .line 115
    .line 116
    filled-new-array/range {v0 .. v10}, [Lmxu;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    sput-object v0, Lmxu;->n:[Lmxu;

    .line 121
    .line 122
    new-instance v0, Lmxs;

    .line 123
    .line 124
    invoke-direct {v0}, Lmxs;-><init>()V

    .line 125
    .line 126
    .line 127
    sput-object v0, Lmxu;->l:Lmoc;

    .line 128
    .line 129
    return-void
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

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lmxu;->m:I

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

.method public static b(I)Lmxu;
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const/4 p0, 0x0

    .line 5
    return-object p0

    .line 6
    :pswitch_1
    sget-object p0, Lmxu;->k:Lmxu;

    .line 7
    .line 8
    return-object p0

    .line 9
    :pswitch_2
    sget-object p0, Lmxu;->j:Lmxu;

    .line 10
    .line 11
    return-object p0

    .line 12
    :pswitch_3
    sget-object p0, Lmxu;->i:Lmxu;

    .line 13
    .line 14
    return-object p0

    .line 15
    :pswitch_4
    sget-object p0, Lmxu;->f:Lmxu;

    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_5
    sget-object p0, Lmxu;->h:Lmxu;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_6
    sget-object p0, Lmxu;->g:Lmxu;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_7
    sget-object p0, Lmxu;->e:Lmxu;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_8
    sget-object p0, Lmxu;->d:Lmxu;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_9
    sget-object p0, Lmxu;->c:Lmxu;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_a
    sget-object p0, Lmxu;->b:Lmxu;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_b
    sget-object p0, Lmxu;->a:Lmxu;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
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
.end method

.method public static values()[Lmxu;
    .locals 1

    .line 1
    sget-object v0, Lmxu;->n:[Lmxu;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lmxu;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lmxu;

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
    iget p0, p0, Lmxu;->m:I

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
    iget p0, p0, Lmxu;->m:I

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
