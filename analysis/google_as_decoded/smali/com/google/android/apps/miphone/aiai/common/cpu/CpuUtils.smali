.class public final Lcom/google/android/apps/miphone/aiai/common/cpu/CpuUtils;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llph;

.field public static final b:Z

.field public static final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    sget-object v0, Lfkx;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/common/cpu/CpuUtils;->a:Llph;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    :try_start_0
    const-string v2, "cpuutils"

    .line 8
    .line 9
    invoke-static {v2}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    move v2, v1

    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception v2

    .line 15
    move-object v9, v2

    .line 16
    sget-object v2, Lcom/google/android/apps/miphone/aiai/common/cpu/CpuUtils;->a:Llph;

    .line 17
    .line 18
    invoke-virtual {v2}, Llns;->g()Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const-string v6, "<clinit>"

    .line 23
    .line 24
    const/16 v7, 0x2f

    .line 25
    .line 26
    const-string v4, "Native code library failed to load."

    .line 27
    .line 28
    const-string v5, "com/google/android/apps/miphone/aiai/common/cpu/CpuUtils"

    .line 29
    .line 30
    const-string v8, "CpuUtils.java"

    .line 31
    .line 32
    invoke-static/range {v3 .. v9}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    move v2, v0

    .line 36
    :goto_0
    sput-boolean v2, Lcom/google/android/apps/miphone/aiai/common/cpu/CpuUtils;->b:Z

    .line 37
    .line 38
    sget-object v2, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    const/4 v4, 0x3

    .line 45
    const/4 v5, 0x5

    .line 46
    sparse-switch v3, :sswitch_data_0

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :sswitch_0
    const-string v3, "sailfish"

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_0

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :sswitch_1
    const-string v0, "bramble"

    .line 60
    .line 61
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_0

    .line 66
    .line 67
    move v0, v5

    .line 68
    goto :goto_2

    .line 69
    :sswitch_2
    const-string v0, "sargo"

    .line 70
    .line 71
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_0

    .line 76
    .line 77
    const/4 v0, 0x2

    .line 78
    goto :goto_2

    .line 79
    :sswitch_3
    const-string v0, "redfin"

    .line 80
    .line 81
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_0

    .line 86
    .line 87
    const/4 v0, 0x6

    .line 88
    goto :goto_2

    .line 89
    :sswitch_4
    const-string v0, "marlin"

    .line 90
    .line 91
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_0

    .line 96
    .line 97
    move v0, v1

    .line 98
    goto :goto_2

    .line 99
    :sswitch_5
    const-string v0, "bonito"

    .line 100
    .line 101
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_0

    .line 106
    .line 107
    move v0, v4

    .line 108
    goto :goto_2

    .line 109
    :sswitch_6
    const-string v0, "sunfish"

    .line 110
    .line 111
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_0

    .line 116
    .line 117
    const/4 v0, 0x4

    .line 118
    goto :goto_2

    .line 119
    :cond_0
    :goto_1
    const/4 v0, -0x1

    .line 120
    :goto_2
    packed-switch v0, :pswitch_data_0

    .line 121
    .line 122
    .line 123
    move v1, v4

    .line 124
    goto :goto_3

    .line 125
    :pswitch_0
    move v1, v5

    .line 126
    :goto_3
    :pswitch_1
    sput v1, Lcom/google/android/apps/miphone/aiai/common/cpu/CpuUtils;->c:I

    .line 127
    .line 128
    return-void

    .line 129
    :sswitch_data_0
    .sparse-switch
        -0x6eae515c -> :sswitch_6
        -0x527548bd -> :sswitch_5
        -0x4073678d -> :sswitch_4
        -0x37b94226 -> :sswitch_3
        0x6825fcc -> :sswitch_2
        0x835175f -> :sswitch_1
        0x6eb255c9 -> :sswitch_0
    .end sparse-switch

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
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public static native setAffinityToSpecifiedCores(II)I
.end method
