.class public final synthetic Lhwq;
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
    iput p2, p0, Lhwq;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lhwq;->a:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget v0, p0, Lhwq;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_3

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    check-cast p1, Ljava/lang/Void;

    .line 15
    .line 16
    iget-object p0, p0, Lhwq;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Lmns;

    .line 19
    .line 20
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lhug;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    check-cast p1, Lhug;

    .line 28
    .line 29
    iget-object p0, p0, Lhwq;->a:Ljava/lang/Object;

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    move-object v0, p0

    .line 34
    check-cast v0, Llgl;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Llgl;->h(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-object p0

    .line 40
    :cond_2
    check-cast p1, Lhvj;

    .line 41
    .line 42
    iget-object p0, p0, Lhwq;->a:Ljava/lang/Object;

    .line 43
    .line 44
    new-instance v0, Licn;

    .line 45
    .line 46
    check-cast p0, Lhvj;

    .line 47
    .line 48
    invoke-direct {v0, p0, p1}, Licn;-><init>(Lhvj;Lhvj;)V

    .line 49
    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_3
    check-cast p1, Ljava/util/List;

    .line 53
    .line 54
    sget v0, Llgq;->d:I

    .line 55
    .line 56
    new-instance v0, Llgl;

    .line 57
    .line 58
    invoke-direct {v0}, Llgl;-><init>()V

    .line 59
    .line 60
    .line 61
    iget-object p0, p0, Lhwq;->a:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p0, Lhvd;

    .line 64
    .line 65
    iget-boolean p0, p0, Lhvd;->a:Z

    .line 66
    .line 67
    if-eqz p0, :cond_4

    .line 68
    .line 69
    invoke-virtual {v0, p1}, Llgl;->i(Ljava/lang/Iterable;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Llgl;->g()Llgq;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    goto :goto_1

    .line 77
    :cond_4
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_5

    .line 86
    .line 87
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Licm;

    .line 92
    .line 93
    iget-object v1, p1, Licm;->a:Lhvs;

    .line 94
    .line 95
    iget-object v1, p1, Licm;->b:Lhvj;

    .line 96
    .line 97
    invoke-virtual {v0, p1}, Llgl;->h(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_5
    invoke-virtual {v0}, Llgl;->g()Llgq;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    :goto_1
    return-object p0

    .line 106
    :cond_6
    check-cast p1, Lhug;

    .line 107
    .line 108
    if-eqz p1, :cond_7

    .line 109
    .line 110
    iget-object p0, p0, Lhwq;->a:Ljava/lang/Object;

    .line 111
    .line 112
    invoke-static {p1}, Lhxj;->l(Lhug;)Llwo;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    check-cast p0, Lhxj;

    .line 117
    .line 118
    iget-object p0, p0, Lhxj;->b:Liet;

    .line 119
    .line 120
    invoke-interface {p0, v0}, Liet;->h(Llwo;)V

    .line 121
    .line 122
    .line 123
    :cond_7
    return-object p1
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
