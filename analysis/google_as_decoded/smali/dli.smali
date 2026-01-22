.class public final synthetic Ldli;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Supplier;


# instance fields
.field public final synthetic a:Ldlo;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ldlo;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldli;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldli;->a:Ldlo;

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
.method public final get()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Ldli;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    new-instance v0, Ldmb;

    .line 10
    .line 11
    new-instance v1, Ldlm;

    .line 12
    .line 13
    iget-object p0, p0, Ldli;->a:Ldlo;

    .line 14
    .line 15
    invoke-direct {v1, p0, v2}, Ldlm;-><init>(Ldlo;I)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Ldlo;->e:Lmar;

    .line 19
    .line 20
    iget-object v3, p0, Ldlo;->c:Lcji;

    .line 21
    .line 22
    invoke-interface {v3}, Lcji;->l()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-interface {v3}, Lcji;->m()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-direct {v0, v1, v2, v4, v3}, Ldmb;-><init>(Ldiu;Lmar;II)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v1, p0, Ldlo;->h:Lj$/util/Optional;

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_0
    new-instance v0, Ldlj;

    .line 41
    .line 42
    iget-object p0, p0, Ldli;->a:Ldlo;

    .line 43
    .line 44
    invoke-direct {v0, p0, v2}, Ldlj;-><init>(Ldlo;I)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Ldlo;->f:Lj$/util/Optional;

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Ldlo;->i:Lj$/util/Optional;

    .line 54
    .line 55
    iget-object p0, p0, Ldlo;->i:Lj$/util/Optional;

    .line 56
    .line 57
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Ldiv;

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_1
    new-instance v0, Ldlj;

    .line 65
    .line 66
    iget-object p0, p0, Ldli;->a:Ldlo;

    .line 67
    .line 68
    invoke-direct {v0, p0, v1}, Ldlj;-><init>(Ldlo;I)V

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Ldlo;->f:Lj$/util/Optional;

    .line 72
    .line 73
    invoke-virtual {v1, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    iput-object v0, p0, Ldlo;->j:Lj$/util/Optional;

    .line 78
    .line 79
    iget-object p0, p0, Ldlo;->j:Lj$/util/Optional;

    .line 80
    .line 81
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p0, Ldiv;

    .line 86
    .line 87
    return-object p0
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
.end method
