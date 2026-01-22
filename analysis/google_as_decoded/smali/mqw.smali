.class final Lmqw;
.super Lmnl;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lmnl;-><init>([B)V

    .line 3
    .line 4
    .line 5
    return-void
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


# virtual methods
.method public final b(Lmpk;I)Lmnx;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    sparse-switch p1, :sswitch_data_0

    .line 14
    .line 15
    .line 16
    goto/16 :goto_0

    .line 17
    .line 18
    :sswitch_0
    const-string p1, "naa"

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    const/4 p0, 0x7

    .line 27
    goto :goto_1

    .line 28
    :sswitch_1
    const-string p1, "mzk"

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    const/4 p0, 0x3

    .line 37
    goto :goto_1

    .line 38
    :sswitch_2
    const-string p1, "myq"

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_0

    .line 45
    .line 46
    const/4 p0, 0x2

    .line 47
    goto :goto_1

    .line 48
    :sswitch_3
    const-string p1, "mrj"

    .line 49
    .line 50
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-eqz p0, :cond_0

    .line 55
    .line 56
    const/4 p0, 0x0

    .line 57
    goto :goto_1

    .line 58
    :sswitch_4
    const-string p1, "mbn"

    .line 59
    .line 60
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    if-eqz p0, :cond_0

    .line 65
    .line 66
    const/4 p0, 0x1

    .line 67
    goto :goto_1

    .line 68
    :sswitch_5
    const-string p1, "kgv"

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-eqz p0, :cond_0

    .line 75
    .line 76
    const/16 p0, 0x9

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :sswitch_6
    const-string p1, "kgu"

    .line 80
    .line 81
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    if-eqz p0, :cond_0

    .line 86
    .line 87
    const/16 p0, 0x8

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :sswitch_7
    const-string p1, "hul"

    .line 91
    .line 92
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    if-eqz p0, :cond_0

    .line 97
    .line 98
    const/4 p0, 0x4

    .line 99
    goto :goto_1

    .line 100
    :sswitch_8
    const-string p1, "hue"

    .line 101
    .line 102
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    if-eqz p0, :cond_0

    .line 107
    .line 108
    const/4 p0, 0x5

    .line 109
    goto :goto_1

    .line 110
    :sswitch_9
    const-string p1, "bjk"

    .line 111
    .line 112
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    if-eqz p0, :cond_0

    .line 117
    .line 118
    const/4 p0, 0x6

    .line 119
    goto :goto_1

    .line 120
    :cond_0
    :goto_0
    const/4 p0, -0x1

    .line 121
    :goto_1
    const/16 p1, 0x3e8

    .line 122
    .line 123
    packed-switch p0, :pswitch_data_0

    .line 124
    .line 125
    .line 126
    goto :goto_2

    .line 127
    :pswitch_0
    const p0, 0xe7805db

    .line 128
    .line 129
    .line 130
    if-eq p2, p0, :cond_1

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_1
    sget-object p0, Lkhb;->b:Lmnx;

    .line 134
    .line 135
    return-object p0

    .line 136
    :pswitch_1
    const p0, 0xeaa69e9

    .line 137
    .line 138
    .line 139
    if-eq p2, p0, :cond_2

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_2
    sget-object p0, Lkgl;->b:Lmnx;

    .line 143
    .line 144
    return-object p0

    .line 145
    :pswitch_2
    const p0, 0x190e69be

    .line 146
    .line 147
    .line 148
    if-eq p2, p0, :cond_3

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_3
    sget-object p0, Lmyg;->b:Lmnx;

    .line 152
    .line 153
    return-object p0

    .line 154
    :pswitch_3
    const p0, 0x1f0bd980

    .line 155
    .line 156
    .line 157
    if-eq p2, p0, :cond_4

    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_4
    sget-object p0, Lmsp;->b:Lmnx;

    .line 161
    .line 162
    return-object p0

    .line 163
    :pswitch_4
    if-eq p2, p1, :cond_5

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_5
    sget-object p0, Lhuh;->b:Lmnx;

    .line 167
    .line 168
    return-object p0

    .line 169
    :pswitch_5
    if-eq p2, p1, :cond_6

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_6
    sget-object p0, Lhus;->b:Lmnx;

    .line 173
    .line 174
    return-object p0

    .line 175
    :pswitch_6
    const p0, 0x1708e3d7

    .line 176
    .line 177
    .line 178
    if-eq p2, p0, :cond_7

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_7
    sget-object p0, Lmxr;->b:Lmnx;

    .line 182
    .line 183
    return-object p0

    .line 184
    :pswitch_7
    const p0, 0x1b8d2fdb

    .line 185
    .line 186
    .line 187
    if-eq p2, p0, :cond_8

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_8
    sget-object p0, Lmym;->b:Lmnx;

    .line 191
    .line 192
    return-object p0

    .line 193
    :pswitch_8
    const p0, 0xa4fbe75    # 1.00025084E-32f

    .line 194
    .line 195
    .line 196
    if-eq p2, p0, :cond_9

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_9
    sget-object p0, Lmbt;->b:Lmnx;

    .line 200
    .line 201
    return-object p0

    .line 202
    :pswitch_9
    const p0, 0xeb6ea52

    .line 203
    .line 204
    .line 205
    if-eq p2, p0, :cond_a

    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_a
    sget-object p0, Lmrm;->b:Lmnx;

    .line 209
    .line 210
    return-object p0

    .line 211
    :goto_2
    const/4 p0, 0x0

    .line 212
    return-object p0

    .line 213
    :sswitch_data_0
    .sparse-switch
        0x17d23 -> :sswitch_9
        0x194f8 -> :sswitch_8
        0x194ff -> :sswitch_7
        0x19e99 -> :sswitch_6
        0x19e9a -> :sswitch_5
        0x1a579 -> :sswitch_4
        0x1a765 -> :sswitch_3
        0x1a845 -> :sswitch_2
        0x1a85e -> :sswitch_1
        0x1a90e -> :sswitch_0
    .end sparse-switch

    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
