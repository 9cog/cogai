.class final Lj$/util/stream/d0;
.super Lj$/util/stream/t2;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field final synthetic c:Lj$/util/stream/b;


# direct methods
.method public synthetic constructor <init>(Lj$/util/stream/b;Lj$/util/stream/z2;I)V
    .locals 0

    .line 1
    iput p3, p0, Lj$/util/stream/d0;->b:I

    iput-object p1, p0, Lj$/util/stream/d0;->c:Lj$/util/stream/b;

    invoke-direct {p0, p2}, Lj$/util/stream/t2;-><init>(Lj$/util/stream/z2;)V

    return-void
.end method


# virtual methods
.method public final accept(I)V
    .locals 1

    .line 1
    iget v0, p0, Lj$/util/stream/d0;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lj$/util/stream/d0;->c:Lj$/util/stream/b;

    .line 7
    .line 8
    check-cast v0, Lj$/util/stream/e0;

    .line 9
    .line 10
    iget-object v0, v0, Lj$/util/stream/e0;->n:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Ljava/util/function/IntPredicate;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/function/IntPredicate;->test(I)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lj$/util/stream/t2;->a:Lj$/util/stream/z2;

    .line 21
    .line 22
    invoke-interface {v0, p1}, Lj$/util/stream/z2;->accept(I)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void

    .line 26
    :pswitch_0
    iget-object v0, p0, Lj$/util/stream/d0;->c:Lj$/util/stream/b;

    .line 27
    .line 28
    check-cast v0, Lj$/util/stream/B;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-interface {v0, p1}, Ljava/util/function/IntToDoubleFunction;->applyAsDouble(I)D

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :pswitch_1
    iget-object v0, p0, Lj$/util/stream/d0;->c:Lj$/util/stream/b;

    .line 39
    .line 40
    check-cast v0, Lj$/util/stream/D;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    invoke-interface {v0, p1}, Ljava/util/function/IntToLongFunction;->applyAsLong(I)J

    .line 47
    .line 48
    .line 49
    throw v0

    .line 50
    :pswitch_2
    iget-object v0, p0, Lj$/util/stream/d0;->c:Lj$/util/stream/b;

    .line 51
    .line 52
    check-cast v0, Lj$/util/stream/e0;

    .line 53
    .line 54
    iget-object v0, v0, Lj$/util/stream/e0;->n:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, Ljava/util/function/IntUnaryOperator;

    .line 57
    .line 58
    invoke-interface {v0, p1}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    iget-object v0, p0, Lj$/util/stream/t2;->a:Lj$/util/stream/z2;

    .line 63
    .line 64
    invoke-interface {v0, p1}, Lj$/util/stream/z2;->accept(I)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :pswitch_3
    iget-object v0, p0, Lj$/util/stream/d0;->c:Lj$/util/stream/b;

    .line 69
    .line 70
    check-cast v0, Lj$/util/stream/e0;

    .line 71
    .line 72
    iget-object v0, v0, Lj$/util/stream/e0;->n:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, Ljava/util/function/IntConsumer;

    .line 75
    .line 76
    invoke-interface {v0, p1}, Ljava/util/function/IntConsumer;->accept(I)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lj$/util/stream/t2;->a:Lj$/util/stream/z2;

    .line 80
    .line 81
    invoke-interface {v0, p1}, Lj$/util/stream/z2;->accept(I)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :pswitch_4
    iget-object v0, p0, Lj$/util/stream/d0;->c:Lj$/util/stream/b;

    .line 86
    .line 87
    check-cast v0, Lj$/util/stream/A;

    .line 88
    .line 89
    iget-object v0, v0, Lj$/util/stream/A;->n:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v0, Ljava/util/function/IntFunction;

    .line 92
    .line 93
    invoke-interface {v0, p1}, Ljava/util/function/IntFunction;->apply(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    iget-object v0, p0, Lj$/util/stream/t2;->a:Lj$/util/stream/z2;

    .line 98
    .line 99
    invoke-interface {v0, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
.end method

.method public l(J)V
    .locals 2

    .line 1
    iget v0, p0, Lj$/util/stream/d0;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lj$/util/stream/t2;->l(J)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object p1, p0, Lj$/util/stream/t2;->a:Lj$/util/stream/z2;

    .line 11
    .line 12
    const-wide/16 v0, -0x1

    .line 13
    .line 14
    invoke-interface {p1, v0, v1}, Lj$/util/stream/z2;->l(J)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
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
.end method
