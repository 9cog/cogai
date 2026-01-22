.class final Lhgd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Function;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.end method


# virtual methods
.method public final synthetic andThen(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$andThen(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
.end method

.method public final bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lhft;

    .line 2
    .line 3
    invoke-virtual {p1}, Lhft;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v0, "unknown enum value: "

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :pswitch_0
    sget-object p0, Lmrz;->bt:Lmrz;

    .line 31
    .line 32
    goto/16 :goto_0

    .line 33
    .line 34
    :pswitch_1
    sget-object p0, Lmrz;->bs:Lmrz;

    .line 35
    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :pswitch_2
    sget-object p0, Lmrz;->br:Lmrz;

    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :pswitch_3
    sget-object p0, Lmrz;->bq:Lmrz;

    .line 43
    .line 44
    goto/16 :goto_0

    .line 45
    .line 46
    :pswitch_4
    sget-object p0, Lmrz;->bp:Lmrz;

    .line 47
    .line 48
    goto/16 :goto_0

    .line 49
    .line 50
    :pswitch_5
    sget-object p0, Lmrz;->bo:Lmrz;

    .line 51
    .line 52
    goto/16 :goto_0

    .line 53
    .line 54
    :pswitch_6
    sget-object p0, Lmrz;->bn:Lmrz;

    .line 55
    .line 56
    goto/16 :goto_0

    .line 57
    .line 58
    :pswitch_7
    sget-object p0, Lmrz;->bm:Lmrz;

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :pswitch_8
    sget-object p0, Lmrz;->bl:Lmrz;

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :pswitch_9
    sget-object p0, Lmrz;->bk:Lmrz;

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :pswitch_a
    sget-object p0, Lmrz;->bj:Lmrz;

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :pswitch_b
    sget-object p0, Lmrz;->bi:Lmrz;

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :pswitch_c
    sget-object p0, Lmrz;->bh:Lmrz;

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :pswitch_d
    sget-object p0, Lmrz;->bg:Lmrz;

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :pswitch_e
    sget-object p0, Lmrz;->bf:Lmrz;

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :pswitch_f
    sget-object p0, Lmrz;->be:Lmrz;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :pswitch_10
    sget-object p0, Lmrz;->bd:Lmrz;

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :pswitch_11
    sget-object p0, Lmrz;->bc:Lmrz;

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :pswitch_12
    sget-object p0, Lmrz;->bb:Lmrz;

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :pswitch_13
    sget-object p0, Lmrz;->ba:Lmrz;

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :pswitch_14
    sget-object p0, Lmrz;->aZ:Lmrz;

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :pswitch_15
    sget-object p0, Lmrz;->aY:Lmrz;

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :pswitch_16
    sget-object p0, Lmrz;->aX:Lmrz;

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :pswitch_17
    sget-object p0, Lmrz;->aV:Lmrz;

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :pswitch_18
    sget-object p0, Lmrz;->u:Lmrz;

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :pswitch_19
    sget-object p0, Lmrz;->t:Lmrz;

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :pswitch_1a
    sget-object p0, Lmrz;->s:Lmrz;

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :pswitch_1b
    sget-object p0, Lmrz;->r:Lmrz;

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :pswitch_1c
    sget-object p0, Lmrz;->q:Lmrz;

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :pswitch_1d
    sget-object p0, Lmrz;->p:Lmrz;

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :pswitch_1e
    sget-object p0, Lmrz;->o:Lmrz;

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :pswitch_1f
    sget-object p0, Lmrz;->n:Lmrz;

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :pswitch_20
    sget-object p0, Lmrz;->a:Lmrz;

    .line 134
    .line 135
    :goto_0
    return-object p0

    .line 136
    nop

    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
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

.method public final synthetic compose(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$compose(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
.end method
