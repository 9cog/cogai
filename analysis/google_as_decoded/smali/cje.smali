.class public final enum Lcje;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lcje;

.field public static final enum b:Lcje;

.field public static final enum c:Lcje;

.field public static final enum d:Lcje;

.field private static final synthetic f:[Lcje;


# instance fields
.field public final e:Llgq;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lcje;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    new-array v2, v1, [Lcjd;

    .line 5
    .line 6
    new-instance v3, Lcjc;

    .line 7
    .line 8
    const-string v4, "android.permission.RECORD_AUDIO"

    .line 9
    .line 10
    invoke-direct {v3, v4}, Lcjc;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    aput-object v3, v2, v4

    .line 15
    .line 16
    new-instance v3, Lcjf;

    .line 17
    .line 18
    invoke-direct {v3}, Lcjf;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v5, 0x1

    .line 22
    aput-object v3, v2, v5

    .line 23
    .line 24
    const-string v3, "USER_LEVEL_PERMISSIONS"

    .line 25
    .line 26
    invoke-direct {v0, v3, v4, v2}, Lcje;-><init>(Ljava/lang/String;I[Lcjd;)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcje;->a:Lcje;

    .line 30
    .line 31
    new-instance v2, Lcje;

    .line 32
    .line 33
    new-array v3, v1, [Lcjd;

    .line 34
    .line 35
    new-instance v6, Lcjc;

    .line 36
    .line 37
    const-string v7, "android.permission.CAPTURE_MEDIA_OUTPUT"

    .line 38
    .line 39
    invoke-direct {v6, v7}, Lcjc;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    aput-object v6, v3, v4

    .line 43
    .line 44
    new-instance v6, Lcjc;

    .line 45
    .line 46
    const-string v7, "android.permission.MODIFY_AUDIO_ROUTING"

    .line 47
    .line 48
    invoke-direct {v6, v7}, Lcjc;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    aput-object v6, v3, v5

    .line 52
    .line 53
    const-string v6, "PRIVILEGED_PERMISSIONS"

    .line 54
    .line 55
    invoke-direct {v2, v6, v5, v3}, Lcje;-><init>(Ljava/lang/String;I[Lcjd;)V

    .line 56
    .line 57
    .line 58
    sput-object v2, Lcje;->b:Lcje;

    .line 59
    .line 60
    new-instance v3, Lcje;

    .line 61
    .line 62
    const/4 v6, 0x4

    .line 63
    new-array v6, v6, [Lcjd;

    .line 64
    .line 65
    new-instance v8, Lcjc;

    .line 66
    .line 67
    const-string v9, "android.permission.CAPTURE_AUDIO_OUTPUT"

    .line 68
    .line 69
    invoke-direct {v8, v9}, Lcjc;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    aput-object v8, v6, v4

    .line 73
    .line 74
    new-instance v8, Lcjc;

    .line 75
    .line 76
    const-string v9, "android.permission.MODIFY_PHONE_STATE"

    .line 77
    .line 78
    invoke-direct {v8, v9}, Lcjc;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    aput-object v8, v6, v5

    .line 82
    .line 83
    new-instance v8, Lcjc;

    .line 84
    .line 85
    const-string v9, "android.permission.CONTROL_INCALL_EXPERIENCE"

    .line 86
    .line 87
    invoke-direct {v8, v9}, Lcjc;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    aput-object v8, v6, v1

    .line 91
    .line 92
    new-instance v8, Lcjc;

    .line 93
    .line 94
    invoke-direct {v8, v7}, Lcjc;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    const/4 v7, 0x3

    .line 98
    aput-object v8, v6, v7

    .line 99
    .line 100
    const-string v8, "PRIVILEGED_PERMISSIONS_CALLS"

    .line 101
    .line 102
    invoke-direct {v3, v8, v1, v6}, Lcje;-><init>(Ljava/lang/String;I[Lcjd;)V

    .line 103
    .line 104
    .line 105
    sput-object v3, Lcje;->c:Lcje;

    .line 106
    .line 107
    new-instance v1, Lcje;

    .line 108
    .line 109
    new-array v5, v5, [Lcjd;

    .line 110
    .line 111
    new-instance v6, Lcjc;

    .line 112
    .line 113
    const-string v8, "android.permission.CAPTURE_VOICE_COMMUNICATION_OUTPUT"

    .line 114
    .line 115
    invoke-direct {v6, v8}, Lcjc;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    aput-object v6, v5, v4

    .line 119
    .line 120
    const-string v4, "PRIVILEGED_PERMISSIONS_VOIP_CAPTURE"

    .line 121
    .line 122
    invoke-direct {v1, v4, v7, v5}, Lcje;-><init>(Ljava/lang/String;I[Lcjd;)V

    .line 123
    .line 124
    .line 125
    sput-object v1, Lcje;->d:Lcje;

    .line 126
    .line 127
    filled-new-array {v0, v2, v3, v1}, [Lcje;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    sput-object v0, Lcje;->f:[Lcje;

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

.method private varargs constructor <init>(Ljava/lang/String;I[Lcjd;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    invoke-static {p3}, Llgq;->l([Ljava/lang/Object;)Llgq;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcje;->e:Llgq;

    .line 9
    .line 10
    return-void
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

.method public static values()[Lcje;
    .locals 1

    .line 1
    sget-object v0, Lcje;->f:[Lcje;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcje;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcje;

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
