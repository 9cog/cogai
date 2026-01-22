.class final Lj$/util/stream/v;
.super Lj$/util/stream/v2;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lj$/util/stream/b;Lj$/util/stream/z2;I)V
    .locals 0

    .line 1
    iput p3, p0, Lj$/util/stream/v;->b:I

    iput-object p1, p0, Lj$/util/stream/v;->c:Ljava/lang/Object;

    invoke-direct {p0, p2}, Lj$/util/stream/v2;-><init>(Lj$/util/stream/z2;)V

    return-void
.end method

.method public synthetic constructor <init>(Lj$/util/stream/z2;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lj$/util/stream/v;->b:I

    invoke-direct {p0, p1}, Lj$/util/stream/v2;-><init>(Lj$/util/stream/z2;)V

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Lj$/util/stream/v;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lj$/util/stream/v;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lj$/util/stream/F;

    .line 9
    .line 10
    iget-object v0, v0, Lj$/util/stream/F;->n:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Ljava/util/function/ToDoubleFunction;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/function/ToDoubleFunction;->applyAsDouble(Ljava/lang/Object;)D

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    iget-object p1, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 19
    .line 20
    invoke-interface {p1, v0, v1}, Lj$/util/stream/z2;->accept(D)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    iget-object v0, p0, Lj$/util/stream/v;->c:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lj$/util/stream/q0;

    .line 27
    .line 28
    iget-object v0, v0, Lj$/util/stream/q0;->n:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Ljava/util/function/ToLongFunction;

    .line 31
    .line 32
    invoke-interface {v0, p1}, Ljava/util/function/ToLongFunction;->applyAsLong(Ljava/lang/Object;)J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    iget-object p1, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 37
    .line 38
    invoke-interface {p1, v0, v1}, Lj$/util/stream/z2;->accept(J)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :pswitch_1
    iget-object v0, p0, Lj$/util/stream/v;->c:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lj$/util/stream/e0;

    .line 45
    .line 46
    iget-object v0, v0, Lj$/util/stream/e0;->n:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Ljava/util/function/ToIntFunction;

    .line 49
    .line 50
    invoke-interface {v0, p1}, Ljava/util/function/ToIntFunction;->applyAsInt(Ljava/lang/Object;)I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    iget-object v0, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 55
    .line 56
    invoke-interface {v0, p1}, Lj$/util/stream/z2;->accept(I)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_2
    iget-object v0, p0, Lj$/util/stream/v;->c:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, Lj$/util/stream/n2;

    .line 63
    .line 64
    iget-object v0, v0, Lj$/util/stream/n2;->n:Ljava/util/function/Function;

    .line 65
    .line 66
    invoke-interface {v0, p1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iget-object v0, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 71
    .line 72
    invoke-interface {v0, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :pswitch_3
    iget-object v0, p0, Lj$/util/stream/v;->c:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v0, Lj$/util/stream/A;

    .line 79
    .line 80
    iget-object v0, v0, Lj$/util/stream/A;->n:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v0, Ljava/util/function/Predicate;

    .line 83
    .line 84
    invoke-interface {v0, p1}, Ljava/util/function/Predicate;->test(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_0

    .line 89
    .line 90
    iget-object v0, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 91
    .line 92
    invoke-interface {v0, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    :cond_0
    return-void

    .line 96
    :pswitch_4
    iget-object v0, p0, Lj$/util/stream/v;->c:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v0, Lj$/util/stream/A;

    .line 99
    .line 100
    iget-object v0, v0, Lj$/util/stream/A;->n:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v0, Ljava/util/function/Consumer;

    .line 103
    .line 104
    invoke-interface {v0, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 108
    .line 109
    invoke-interface {v0, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :pswitch_5
    iget-object v0, p0, Lj$/util/stream/v;->c:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v0, Ljava/util/HashSet;

    .line 116
    .line 117
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-nez v0, :cond_1

    .line 122
    .line 123
    iget-object v0, p0, Lj$/util/stream/v;->c:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v0, Ljava/util/HashSet;

    .line 126
    .line 127
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 131
    .line 132
    invoke-interface {v0, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_1
    return-void

    .line 136
    nop

    .line 137
    :pswitch_data_0
    .packed-switch 0x0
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
.end method

.method public k()V
    .locals 1

    .line 1
    iget v0, p0, Lj$/util/stream/v;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lj$/util/stream/v2;->k()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lj$/util/stream/v;->c:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v0, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 14
    .line 15
    invoke-interface {v0}, Lj$/util/stream/z2;->k()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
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

.method public l(J)V
    .locals 2

    .line 1
    iget v0, p0, Lj$/util/stream/v;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    invoke-super {p0, p1, p2}, Lj$/util/stream/v2;->l(J)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_1
    iget-object p1, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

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
    :pswitch_2
    new-instance p1, Ljava/util/HashSet;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lj$/util/stream/v;->c:Ljava/lang/Object;

    .line 24
    .line 25
    iget-object p1, p0, Lj$/util/stream/v2;->a:Lj$/util/stream/z2;

    .line 26
    .line 27
    const-wide/16 v0, -0x1

    .line 28
    .line 29
    invoke-interface {p1, v0, v1}, Lj$/util/stream/z2;->l(J)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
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
