.class public final synthetic Libc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field private final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Libc;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget p0, p0, Libc;->a:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/io/IOException;

    .line 12
    .line 13
    return-object v0

    .line 14
    :pswitch_0
    invoke-static {p1}, Ldor;->I(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_1
    check-cast p1, Ljava/io/IOException;

    .line 20
    .line 21
    return-object v0

    .line 22
    :pswitch_2
    check-cast p1, Ljava/io/IOException;

    .line 23
    .line 24
    return-object v0

    .line 25
    :pswitch_3
    invoke-static {p1}, Ldor;->I(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :pswitch_4
    invoke-static {p1}, Ldor;->I(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :pswitch_5
    check-cast p1, Lhvq;

    .line 36
    .line 37
    invoke-virtual {p1}, Lmnz;->toBuilder()Lmns;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    iget-object p1, p0, Lmns;->b:Lmnz;

    .line 42
    .line 43
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_0

    .line 48
    .line 49
    invoke-virtual {p0}, Lmns;->o()V

    .line 50
    .line 51
    .line 52
    :cond_0
    iget-object p1, p0, Lmns;->b:Lmnz;

    .line 53
    .line 54
    check-cast p1, Lhvq;

    .line 55
    .line 56
    invoke-static {}, Lhvq;->emptyProtobufList()Lmoo;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p1, Lhvq;->d:Lmoo;

    .line 61
    .line 62
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast p0, Lhvq;

    .line 67
    .line 68
    return-object p0

    .line 69
    :pswitch_6
    check-cast p1, Lhvq;

    .line 70
    .line 71
    iget-object p0, p1, Lhvq;->d:Lmoo;

    .line 72
    .line 73
    return-object p0

    .line 74
    :pswitch_7
    check-cast p1, Ljava/io/IOException;

    .line 75
    .line 76
    return-object v0

    .line 77
    :pswitch_8
    check-cast p1, Lhvq;

    .line 78
    .line 79
    invoke-virtual {p1}, Lmnz;->toBuilder()Lmns;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    iget-object p1, p0, Lmns;->a:Lmnz;

    .line 84
    .line 85
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_1

    .line 90
    .line 91
    invoke-virtual {p0}, Lmns;->l()Lmnz;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iput-object p1, p0, Lmns;->b:Lmnz;

    .line 96
    .line 97
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    check-cast p0, Lhvq;

    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 105
    .line 106
    const-string p1, "Default instance must be immutable."

    .line 107
    .line 108
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p0

    .line 112
    :pswitch_9
    invoke-static {p1}, Ldor;->I(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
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
    .line 174
.end method
