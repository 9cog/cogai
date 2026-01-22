.class public final synthetic Ljmj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljmj;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljmj;->a:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Ljmj;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljkw;

    .line 7
    .line 8
    iget-object p0, p0, Ljmj;->a:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object v0, Ljjc;->j:Ljjr;

    .line 11
    .line 12
    check-cast p0, Ljmn;

    .line 13
    .line 14
    iget-object p0, p0, Ljmn;->d:Ljir;

    .line 15
    .line 16
    invoke-interface {p0, v0}, Ljir;->a(Ljjn;)V

    .line 17
    .line 18
    .line 19
    return-object p1

    .line 20
    :pswitch_0
    check-cast p1, Ljla;

    .line 21
    .line 22
    iget-object p0, p0, Ljmj;->a:Ljava/lang/Object;

    .line 23
    .line 24
    sget-object v0, Ljjc;->l:Ljjr;

    .line 25
    .line 26
    check-cast p0, Ljmn;

    .line 27
    .line 28
    iget-object p0, p0, Ljmn;->d:Ljir;

    .line 29
    .line 30
    invoke-interface {p0, v0}, Ljir;->a(Ljjn;)V

    .line 31
    .line 32
    .line 33
    return-object p1

    .line 34
    :pswitch_1
    check-cast p1, Ljla;

    .line 35
    .line 36
    iget-object p0, p0, Ljmj;->a:Ljava/lang/Object;

    .line 37
    .line 38
    sget-object v0, Ljjc;->l:Ljjr;

    .line 39
    .line 40
    check-cast p0, Ljmn;

    .line 41
    .line 42
    iget-object p0, p0, Ljmn;->d:Ljir;

    .line 43
    .line 44
    invoke-interface {p0, v0}, Ljir;->a(Ljjn;)V

    .line 45
    .line 46
    .line 47
    return-object p1

    .line 48
    :pswitch_2
    check-cast p1, Llgq;

    .line 49
    .line 50
    iget-object p0, p0, Ljmj;->a:Ljava/lang/Object;

    .line 51
    .line 52
    sget-object v0, Ljjc;->i:Ljjr;

    .line 53
    .line 54
    check-cast p0, Ljmn;

    .line 55
    .line 56
    iget-object p0, p0, Ljmn;->d:Ljir;

    .line 57
    .line 58
    invoke-interface {p0, v0}, Ljir;->a(Ljjn;)V

    .line 59
    .line 60
    .line 61
    return-object p1

    .line 62
    :pswitch_3
    check-cast p1, Llhz;

    .line 63
    .line 64
    sget-object v0, Ljmn;->a:Llph;

    .line 65
    .line 66
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance v0, Ljmk;

    .line 71
    .line 72
    invoke-direct {v0}, Ljmk;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    sget v0, Llgq;->d:I

    .line 80
    .line 81
    sget-object v0, Lled;->a:Lj$/util/stream/Collector;

    .line 82
    .line 83
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Llgq;

    .line 88
    .line 89
    new-instance v0, Llgl;

    .line 90
    .line 91
    invoke-direct {v0}, Llgl;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, p1}, Llgl;->i(Ljava/lang/Iterable;)V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, Ljmj;->a:Ljava/lang/Object;

    .line 98
    .line 99
    invoke-virtual {v0, p0}, Llgl;->i(Ljava/lang/Iterable;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, Llgl;->g()Llgq;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0

    .line 107
    :pswitch_4
    check-cast p1, Ljkw;

    .line 108
    .line 109
    iget-object p0, p0, Ljmj;->a:Ljava/lang/Object;

    .line 110
    .line 111
    sget-object v0, Ljjc;->k:Ljjr;

    .line 112
    .line 113
    check-cast p0, Ljmn;

    .line 114
    .line 115
    iget-object p0, p0, Ljmn;->d:Ljir;

    .line 116
    .line 117
    invoke-interface {p0, v0}, Ljir;->a(Ljjn;)V

    .line 118
    .line 119
    .line 120
    return-object p1

    .line 121
    :pswitch_5
    check-cast p1, Llgq;

    .line 122
    .line 123
    iget-object p0, p0, Ljmj;->a:Ljava/lang/Object;

    .line 124
    .line 125
    sget-object v0, Ljjc;->h:Ljjr;

    .line 126
    .line 127
    check-cast p0, Ljmn;

    .line 128
    .line 129
    iget-object p0, p0, Ljmn;->d:Ljir;

    .line 130
    .line 131
    invoke-interface {p0, v0}, Ljir;->a(Ljjn;)V

    .line 132
    .line 133
    .line 134
    return-object p1

    .line 135
    :pswitch_6
    check-cast p1, Llgq;

    .line 136
    .line 137
    iget-object p0, p0, Ljmj;->a:Ljava/lang/Object;

    .line 138
    .line 139
    sget-object v0, Ljjc;->g:Ljjr;

    .line 140
    .line 141
    check-cast p0, Ljmn;

    .line 142
    .line 143
    iget-object p0, p0, Ljmn;->d:Ljir;

    .line 144
    .line 145
    invoke-interface {p0, v0}, Ljir;->a(Ljjn;)V

    .line 146
    .line 147
    .line 148
    return-object p1

    .line 149
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
