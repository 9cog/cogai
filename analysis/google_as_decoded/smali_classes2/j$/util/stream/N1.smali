.class final Lj$/util/stream/N1;
.super Lj$/util/stream/F0;
.source "SourceFile"


# instance fields
.field public final synthetic h:I

.field final synthetic i:Ljava/lang/Object;

.field final synthetic j:Ljava/lang/Object;

.field final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lj$/util/stream/t3;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lj$/util/stream/N1;->h:I

    iput-object p2, p0, Lj$/util/stream/N1;->j:Ljava/lang/Object;

    iput-object p3, p0, Lj$/util/stream/N1;->k:Ljava/lang/Object;

    iput-object p4, p0, Lj$/util/stream/N1;->i:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final T()Lj$/util/stream/d2;
    .locals 4

    .line 1
    iget v0, p0, Lj$/util/stream/N1;->h:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lj$/util/stream/a2;

    .line 7
    .line 8
    iget-object v1, p0, Lj$/util/stream/N1;->j:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lj$/util/stream/y;

    .line 11
    .line 12
    iget-object v2, p0, Lj$/util/stream/N1;->i:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Ljava/util/function/Supplier;

    .line 15
    .line 16
    iget-object v3, p0, Lj$/util/stream/N1;->k:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v3, Ljava/util/function/ObjIntConsumer;

    .line 19
    .line 20
    invoke-direct {v0, v2, v3, v1}, Lj$/util/stream/a2;-><init>(Ljava/util/function/Supplier;Ljava/util/function/ObjIntConsumer;Lj$/util/stream/y;)V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :pswitch_0
    new-instance v0, Lj$/util/stream/W1;

    .line 25
    .line 26
    iget-object v1, p0, Lj$/util/stream/N1;->i:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v1, Ljava/util/function/Supplier;

    .line 29
    .line 30
    iget-object v2, p0, Lj$/util/stream/N1;->k:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v2, Ljava/util/function/BiConsumer;

    .line 33
    .line 34
    iget-object v3, p0, Lj$/util/stream/N1;->j:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v3, Ljava/util/function/BiConsumer;

    .line 37
    .line 38
    invoke-direct {v0, v1, v2, v3}, Lj$/util/stream/W1;-><init>(Ljava/util/function/Supplier;Ljava/util/function/BiConsumer;Ljava/util/function/BiConsumer;)V

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :pswitch_1
    new-instance v0, Lj$/util/stream/S1;

    .line 43
    .line 44
    iget-object v1, p0, Lj$/util/stream/N1;->i:Ljava/lang/Object;

    .line 45
    .line 46
    iget-object v2, p0, Lj$/util/stream/N1;->k:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v2, Ljava/util/function/BiFunction;

    .line 49
    .line 50
    iget-object v3, p0, Lj$/util/stream/N1;->j:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v3, Ljava/util/function/BinaryOperator;

    .line 53
    .line 54
    invoke-direct {v0, v1, v2, v3}, Lj$/util/stream/S1;-><init>(Ljava/lang/Object;Ljava/util/function/BiFunction;Ljava/util/function/BinaryOperator;)V

    .line 55
    .line 56
    .line 57
    return-object v0

    .line 58
    :pswitch_2
    new-instance v0, Lj$/util/stream/Q1;

    .line 59
    .line 60
    iget-object v1, p0, Lj$/util/stream/N1;->j:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v1, Lj$/util/stream/y;

    .line 63
    .line 64
    iget-object v2, p0, Lj$/util/stream/N1;->i:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v2, Ljava/util/function/Supplier;

    .line 67
    .line 68
    iget-object v3, p0, Lj$/util/stream/N1;->k:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v3, Ljava/util/function/ObjDoubleConsumer;

    .line 71
    .line 72
    invoke-direct {v0, v2, v3, v1}, Lj$/util/stream/Q1;-><init>(Ljava/util/function/Supplier;Ljava/util/function/ObjDoubleConsumer;Lj$/util/stream/y;)V

    .line 73
    .line 74
    .line 75
    return-object v0

    .line 76
    :pswitch_3
    new-instance v0, Lj$/util/stream/K1;

    .line 77
    .line 78
    iget-object v1, p0, Lj$/util/stream/N1;->j:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v1, Lj$/util/stream/y;

    .line 81
    .line 82
    iget-object v2, p0, Lj$/util/stream/N1;->i:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v2, Ljava/util/function/Supplier;

    .line 85
    .line 86
    iget-object v3, p0, Lj$/util/stream/N1;->k:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v3, Ljava/util/function/ObjLongConsumer;

    .line 89
    .line 90
    invoke-direct {v0, v2, v3, v1}, Lj$/util/stream/K1;-><init>(Ljava/util/function/Supplier;Ljava/util/function/ObjLongConsumer;Lj$/util/stream/y;)V

    .line 91
    .line 92
    .line 93
    return-object v0

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
.end method
